package org.nevertouchgrass.protocol.javafxcontroller;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import lombok.Setter;
import org.nevertouchgrass.protocol.annotation.Initialize;
import org.nevertouchgrass.protocol.annotation.StageComponent;
import org.nevertouchgrass.protocol.constants.Filters;
import org.nevertouchgrass.protocol.model.Project;
import org.nevertouchgrass.protocol.service.localization.LocalizationHolder;
import org.nevertouchgrass.protocol.service.localization.LocalizationProvider;
import org.nevertouchgrass.protocol.service.searching.filters.ProjectFilterService;
import org.springframework.beans.factory.annotation.Autowired;
import reactor.core.publisher.Flux;
import reactor.core.publisher.FluxSink;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Predicate;

import static org.nevertouchgrass.protocol.constants.Filters.BY_NAME;

@StageComponent
public class SearchBarController {
    @FXML
    public HBox root;
    @FXML
    public TextField textField;
    @FXML
    public StackPane cancel;
    @FXML
    public StackPane search;
    @FXML
    public StackPane regex;
    @FXML
    public StackPane filterPane;
    @FXML
    public HBox filterSection;

    private boolean isRegex = false;

    @Setter(onMethod_ = @Autowired)
    private LocalizationProvider localizationProvider;
    @Setter(onMethod_ = @Autowired)
    private ProjectFilterService filterService;
    @Setter(onMethod_ = @Autowired)
    private ProjectsPanelController projectsPanelController;
    @Setter(onMethod_ = {@Autowired})
    private Parent filtersDropdownParent;
    @Setter(onMethod_ = {@Autowired})
    private LocalizationHolder localizationHolder;
    private Filters filterType = BY_NAME;
    private final ObservableList<Filters> appliedFilters = FXCollections.observableArrayList();

    private ContextMenu contextMenu = new ContextMenu();
    FluxSink<String> textSink;

    @FXML
    public void initialize() {
        search.setOnMouseClicked(ignored -> handleAction(new ActionEvent()));
        cancel.setOnMouseClicked(ignored -> {
            textField.clear();
            handleAction(new ActionEvent());
        });
        regex.setOnMouseClicked(ignored -> {
            isRegex = !isRegex;
            if (isRegex) {
                regex.getStyleClass().add("selected");
            } else {
                regex.getStyleClass().remove("selected");
            }
            filterType = isRegex ? Filters.BY_NAME_REGEX : BY_NAME;
            handleAction(new ActionEvent());
        });
        filterPane.setOnMouseClicked(event -> {
            contextMenu = getContextMenu();
            contextMenu.show(filterPane, event.getScreenX() + 8, event.getScreenY() + 8);
        });


        Flux<String> debouncedFlux = Flux.<String>create(sink -> textSink = sink)
                .sampleTimeout(ignored -> Mono.delay(Duration.ofMillis(200)))
                .publish()
                .autoConnect();

        debouncedFlux.subscribe(ignored -> Platform.runLater(() -> handleAction(new ActionEvent())));

        textField.textProperty().addListener((obs, oldVal, newText) -> {
            if (textSink != null) {
                textSink.next(newText);
            }
        });

        appliedFilters.addListener((ListChangeListener<? super Filters>) change -> {
            while (change.next()) {
                if (change.wasAdded()) {
                    change.getAddedSubList().forEach(added -> {
                        var label = new Label();
                        label.textProperty().bind(localizationHolder.getLocalization(added.name()));
                        label.setUserData("filterPane:" + added.name());
                        label.getStyleClass().add("icon-button");
                        label.setOnMouseClicked(ignored -> {
                            appliedFilters.remove(added);
                            filterSection.getChildren().remove(label);
                            handleAction(new ActionEvent());
                        });
                        filterSection.getChildren().add(label);
                    });
                }
            }
        });
    }

    @Initialize
    public void init() {
        textField.promptTextProperty().bind(localizationProvider.search());
    }

    private void updateFiltering(Predicate<Project> filterFunction) {
        projectsPanelController.filterProjects(filterFunction);
    }

    public void handleAction(ActionEvent actionEvent) {
        if (actionEvent.getEventType() == ActionEvent.ACTION) {
            String searchText = textField.getText();
            var f = new ArrayList<ProjectFilterService.FilterOption>();
            f.add(new ProjectFilterService.FilterOption(filterType, searchText));
            appliedFilters.forEach(it -> f.add(new ProjectFilterService.FilterOption(it, true)));
            updateFiltering(filterService.getFilter(f.toArray(ProjectFilterService.FilterOption[]::new)));
        }
    }

    public ContextMenu getContextMenu() {
        contextMenu.getItems().clear();
        filtersDropdownParent.getChildrenUnmodifiable().forEach(node -> {
            Label label = (Label) node;
            var filter = extractUserData(label);
            if (appliedFilters.contains(filter)) {
                return;
            }
            MenuItem menuItem = new MenuItem();
            menuItem.textProperty().bind(label.textProperty());
            menuItem.setGraphic(label.getGraphic());
            menuItem.setOnAction(ignored -> {
                appliedFilters.add(filter);
                contextMenu.getItems().remove(menuItem);
                handleAction(new ActionEvent());
            });
            contextMenu.getItems().addAll(menuItem);
        });
        return contextMenu;
    }

    private Filters extractUserData(Label label) {
        var userData = (String) label.getUserData();
        var data = Arrays.stream(userData.split(",")).filter(s -> s.contains("filter")).map(s -> s.split(":")[1]).findFirst().get();
        return Filters.valueOf(data);
    }
}

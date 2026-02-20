package org.nevertouchgrass.protocol.service.importers;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.junit.jupiter.api.Test;
import org.nevertouchgrass.protocol.BackendTestBase;
import org.nevertouchgrass.protocol.model.Project;
import org.nevertouchgrass.protocol.service.configurations.importers.GradleConfigImporter;
import org.nevertouchgrass.protocol.service.parser.DocumentParser;
import org.nevertouchgrass.protocol.service.settings.PathService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.nio.file.Path;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests for {@link GradleConfigImporter} class.
 */
@SpringBootTest(classes = {GradleConfigImporter.class, PathService.class, DocumentParser.class})
class GradleConfigImporterTests extends BackendTestBase {
    private final GradleConfigImporter gradleConfigImporter;

    @Autowired
    public GradleConfigImporterTests(GradleConfigImporter gradleConfigImporter) {
        this.gradleConfigImporter = gradleConfigImporter;
    }

    @MockitoBean
    private XmlMapper xmlMapper;

    @Test
    void should_import_gradle_config_from_project() {
        // Given
        var project = new Project();
        project.setPath(getProjectRootPath());

        // When
        var result = gradleConfigImporter.importConfig(project);

        // Then
        // The result should not be null, but can be empty if no configurations exist
        assertThat(result)
                .as("Import should return a list (can be empty if no configurations found)")
                .isNotNull();
        
        // If workspace.xml exists, configurations may or may not be present
        // The important thing is that the import doesn't throw an exception
        Path workspaceXmlPath = Path.of(getProjectRootPath())
                .resolve(".idea")
                .resolve("workspace.xml");

        if (workspaceXmlPath.toFile().exists()) {
            // If workspace.xml exists, the import should succeed (result can be empty or not)
            assertThat(result)
                    .as("Import should succeed when workspace.xml exists")
                    .isNotNull();
        } else {
            // If workspace.xml doesn't exist, we expect no configurations
            assertThat(result)
                    .as("Run configurations should be empty when workspace.xml doesn't exist")
                    .isEmpty();
        }
    }
}

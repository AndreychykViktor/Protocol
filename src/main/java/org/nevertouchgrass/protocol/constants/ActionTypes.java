package org.nevertouchgrass.protocol.constants;

import org.nevertouchgrass.protocol.annotation.OnDelete;
import org.nevertouchgrass.protocol.annotation.OnSave;
import org.nevertouchgrass.protocol.annotation.OnUpdate;
import org.nevertouchgrass.protocol.aspect.AnnotationValueExtractor;

import java.lang.annotation.Annotation;

public enum ActionTypes {
    SAVE((annotation -> ((OnSave) annotation).value())),

    DELETE((annotation -> ((OnDelete) annotation).value())),

    UPDATE((annotation -> ((OnUpdate) annotation).value()));

    public final AnnotationValueExtractor<Annotation, Class<?>> extractor;

    ActionTypes(AnnotationValueExtractor<Annotation, Class<?>> extractor) {
        this.extractor = extractor;
    }
}

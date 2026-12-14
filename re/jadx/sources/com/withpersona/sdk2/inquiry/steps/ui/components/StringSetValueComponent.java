package com.withpersona.sdk2.inquiry.steps.ui.components;

import com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent;
import com.withpersona.sdk2.inquiry.steps.ui.components.utils.StringSetController;
import java.util.Set;

/* JADX INFO: compiled from: StringSetValueComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface StringSetValueComponent<T extends UiComponent> {
    StringSetController getStringSetController();

    InputCheckboxGroupComponent update(Set set);
}

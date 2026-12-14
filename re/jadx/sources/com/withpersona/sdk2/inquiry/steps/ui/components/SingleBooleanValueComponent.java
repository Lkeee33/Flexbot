package com.withpersona.sdk2.inquiry.steps.ui.components;

import com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent;
import com.withpersona.sdk2.inquiry.steps.ui.components.utils.TwoStateViewController;

/* JADX INFO: compiled from: SingleBooleanValueComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface SingleBooleanValueComponent<T extends UiComponent> {
    TwoStateViewController getTwoStateViewController();

    InputCheckboxComponent update(boolean z2);
}

package com.withpersona.sdk2.inquiry.steps.ui.components;

import com.squareup.workflow1.ui.TextController;
import com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent;

/* JADX INFO: compiled from: SingleTextValueComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface SingleTextValueComponent<T extends UiComponent> {
    TextController getTextController();

    T update(String str);
}

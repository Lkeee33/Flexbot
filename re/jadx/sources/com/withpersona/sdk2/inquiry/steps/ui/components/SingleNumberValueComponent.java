package com.withpersona.sdk2.inquiry.steps.ui.components;

import com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent;
import com.withpersona.sdk2.inquiry.steps.ui.components.utils.NumberController;

/* JADX INFO: compiled from: SingleNumberValueComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface SingleNumberValueComponent<T extends UiComponent> {
    NumberController getNumberController();

    T update(Number number);
}

package com.withpersona.sdk2.inquiry.steps.ui.components;

import com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent;
import com.withpersona.sdk2.inquiry.steps.ui.components.utils.DateController;

/* JADX INFO: compiled from: DateValueComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface DateValueComponent<T extends UiComponent> {
    DateController getDateController();

    T update(String str);
}

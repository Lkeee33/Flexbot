package com.squareup.workflow1.ui;

import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: TextController.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface TextController {
    Flow<String> getOnTextChanged();

    String getTextValue();

    void setTextValue(String str);
}

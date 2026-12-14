package com.squareup.workflow1.ui;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: TextController.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class TextControllerImpl implements TextController {
    public final Object _textValue;
    public final Object onTextChanged;

    public TextControllerImpl(Object obj) {
        this._textValue = obj;
        this.onTextChanged = Thread.currentThread();
    }

    public TextControllerImpl(String initialValue) {
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(initialValue);
        this._textValue = MutableStateFlow;
        this.onTextChanged = FlowKt.drop(MutableStateFlow, 1);
    }

    @Override // com.squareup.workflow1.ui.TextController
    public Flow getOnTextChanged() {
        return (Flow) this.onTextChanged;
    }

    @Override // com.squareup.workflow1.ui.TextController
    public String getTextValue() {
        return (String) ((MutableStateFlow) this._textValue).getValue();
    }

    @Override // com.squareup.workflow1.ui.TextController
    public void setTextValue(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ((MutableStateFlow) this._textValue).setValue(value);
    }
}

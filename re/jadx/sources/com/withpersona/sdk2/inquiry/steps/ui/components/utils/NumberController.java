package com.withpersona.sdk2.inquiry.steps.ui.components.utils;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: NumberController.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class NumberController {
    public final MutableStateFlow<Number> _value;
    public final Flow<Number> onChanged;

    public NumberController(Number number) {
        MutableStateFlow<Number> MutableStateFlow = StateFlowKt.MutableStateFlow(number);
        this._value = MutableStateFlow;
        this.onChanged = FlowKt.drop(MutableStateFlow, 1);
    }
}

package com.withpersona.sdk2.inquiry.steps.ui.components.utils;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: TwoStateViewController.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class TwoStateViewController {
    public final MutableStateFlow<Boolean> _boolValue;
    public final Flow<Boolean> onChanged;

    public TwoStateViewController(boolean z2) {
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(z2));
        this._boolValue = MutableStateFlow;
        this.onChanged = FlowKt.drop(MutableStateFlow, 1);
    }
}

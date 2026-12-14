package com.withpersona.sdk2.inquiry.steps.ui.components.utils;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: StringSetController.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class StringSetController {
    public final MutableStateFlow<Set<String>> _stringSetValue;
    public final Flow<Set<String>> onChanged;

    public StringSetController(Set<String> initialValue) {
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        MutableStateFlow<Set<String>> MutableStateFlow = StateFlowKt.MutableStateFlow(initialValue);
        this._stringSetValue = MutableStateFlow;
        this.onChanged = FlowKt.drop(MutableStateFlow, 1);
    }
}

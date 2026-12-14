package com.amazon.rabbitjj.common;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: JJDsnTracker.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbitjj/common/JJDsnTrackerImpl;", "Lcom/amazon/rabbitjj/common/JJDsnTracker;", "<init>", "()V", "_dsnFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "dsnFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getDsnFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "update", "", "dsn", "Companion", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class JJDsnTrackerImpl implements JJDsnTracker {
    private static final String TAG = "JJDsnTracker";
    private final MutableStateFlow<String> _dsnFlow;
    private final StateFlow<String> dsnFlow;

    public JJDsnTrackerImpl() {
        MutableStateFlow<String> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._dsnFlow = MutableStateFlow;
        this.dsnFlow = MutableStateFlow;
    }

    @Override // com.amazon.rabbitjj.common.JJDsnTracker
    public StateFlow<String> getDsnFlow() {
        return this.dsnFlow;
    }

    @Override // com.amazon.rabbitjj.common.JJDsnTracker
    public void update(String dsn) {
        Log.i(TAG, "update dsn from " + ((Object) getDsnFlow().getValue()) + " to " + dsn);
        if (Intrinsics.areEqual(this._dsnFlow.getValue(), dsn)) {
            return;
        }
        this._dsnFlow.setValue(dsn);
    }
}

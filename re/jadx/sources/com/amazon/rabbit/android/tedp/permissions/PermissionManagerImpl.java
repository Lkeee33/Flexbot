package com.amazon.rabbit.android.tedp.permissions;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PermissionManagerImpl.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/tedp/permissions/PermissionManagerImpl;", "Lcom/amazon/rabbit/android/tedp/permissions/PermissionManager;", "<init>", "()V", "_hasPermissions", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "hasPermissions", "Lkotlinx/coroutines/flow/StateFlow;", "getHasPermissions", "()Lkotlinx/coroutines/flow/StateFlow;", "updatePermissions", "", "hasAllPermissions", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PermissionManagerImpl implements PermissionManager {
    public static final int $stable = 8;
    private final MutableStateFlow<Boolean> _hasPermissions;
    private final StateFlow<Boolean> hasPermissions;

    public PermissionManagerImpl() {
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._hasPermissions = MutableStateFlow;
        this.hasPermissions = MutableStateFlow;
    }

    @Override // com.amazon.rabbit.android.tedp.permissions.PermissionManager
    public StateFlow<Boolean> getHasPermissions() {
        return this.hasPermissions;
    }

    @Override // com.amazon.rabbit.android.tedp.permissions.PermissionManager
    public void updatePermissions(boolean hasAllPermissions) {
        Boolean value;
        MutableStateFlow<Boolean> mutableStateFlow = this._hasPermissions;
        do {
            value = mutableStateFlow.getValue();
            value.getClass();
        } while (!mutableStateFlow.compareAndSet(value, Boolean.valueOf(hasAllPermissions)));
    }
}

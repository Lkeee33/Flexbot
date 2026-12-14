package com.amazon.rabbitjj.common;

import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: DeviceAccessAllowedState.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0005¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/common/DeviceAccessAllowedState;", "", "isDeviceAccessAllowed", "Lkotlinx/coroutines/flow/StateFlow;", "", "()Lkotlinx/coroutines/flow/StateFlow;", "setDeviceAccessAllowed", "", "allowed", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeviceAccessAllowedState {
    StateFlow<Boolean> isDeviceAccessAllowed();

    void setDeviceAccessAllowed(boolean allowed);
}

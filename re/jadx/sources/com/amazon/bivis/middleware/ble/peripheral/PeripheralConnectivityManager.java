package com.amazon.bivis.middleware.ble.peripheral;

import com.amazon.bivis.middleware.messaging.ConnectivityManager;
import com.amazon.eva.core.internal.config.ConfigurationConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: PeripheralConnectivityManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u000eJ\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\bH&J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\bH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/middleware/ble/peripheral/PeripheralConnectivityManager;", "Lcom/amazon/bivis/middleware/messaging/ConnectivityManager;", "states", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/bivis/middleware/ble/peripheral/State;", "getStates", "()Lkotlinx/coroutines/flow/Flow;", "startAdvertising", "", "stopAdvertising", "setHandshakeMode", ConfigurationConstants.AttrKeys.mode, "Lcom/amazon/bivis/middleware/ble/peripheral/PeripheralConnectivityManager$HandShakeMode;", "disconnect", "HandShakeMode", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PeripheralConnectivityManager extends ConnectivityManager {

    /* JADX INFO: compiled from: PeripheralConnectivityManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void setHandshakeMode(PeripheralConnectivityManager peripheralConnectivityManager, HandShakeMode mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            PeripheralConnectivityManager.super.setHandshakeMode(mode);
        }
    }

    /* JADX INFO: compiled from: PeripheralConnectivityManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/bivis/middleware/ble/peripheral/PeripheralConnectivityManager$HandShakeMode;", "", "<init>", "(Ljava/lang/String;I)V", "Provisioning", "AlreadyProvisioned", "SessionBasedProvisioning", "KeyAttestationProvisioning", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum HandShakeMode {
        Provisioning,
        AlreadyProvisioned,
        SessionBasedProvisioning,
        KeyAttestationProvisioning;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<HandShakeMode> getEntries() {
            return $ENTRIES;
        }
    }

    void disconnect();

    Flow<State> getStates();

    default void setHandshakeMode(HandShakeMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        throw new UnsupportedOperationException("Not Implemented");
    }

    void startAdvertising();

    void stopAdvertising();
}

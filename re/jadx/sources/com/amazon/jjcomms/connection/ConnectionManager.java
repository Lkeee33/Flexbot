package com.amazon.jjcomms.connection;

import com.amazon.jjcomms.datamodels.ConnectionState;
import com.amazon.jjcomms.datamodels.DeviceType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: ConnectionManager.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019J+\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\f2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001a\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0013H&J\u0016\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/amazon/jjcomms/connection/ConnectionManager;", "", "initialPair", "", "type", "Lcom/amazon/jjcomms/datamodels/DeviceType;", "name", "", "duration", "", "(Lcom/amazon/jjcomms/datamodels/DeviceType;Ljava/lang/String;Ljava/lang/Long;)V", "observeConnectionState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/jjcomms/datamodels/ConnectionState;", "observeConnection", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$Connection;", "forget", "disconnect", "isManually", "", "resetConnection", "(Lcom/amazon/jjcomms/datamodels/DeviceType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cleanup", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "Factory", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ConnectionManager {
    public static final long AUTO_CONNECT_TIMEOUT = 60000;
    public static final long BOND_TIMEOUT = 20000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final long RECONNECT_DELAY = 3000;

    /* JADX INFO: compiled from: ConnectionManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/jjcomms/connection/ConnectionManager$Companion;", "", "<init>", "()V", "RECONNECT_DELAY", "", "AUTO_CONNECT_TIMEOUT", "BOND_TIMEOUT", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final long AUTO_CONNECT_TIMEOUT = 60000;
        public static final long BOND_TIMEOUT = 20000;
        public static final long RECONNECT_DELAY = 3000;

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ConnectionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Object cleanup(ConnectionManager connectionManager, Continuation<? super Unit> continuation) {
            return Unit.INSTANCE;
        }

        public static /* synthetic */ void disconnect$default(ConnectionManager connectionManager, DeviceType deviceType, boolean z2, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: disconnect");
            }
            if ((i2 & 2) != 0) {
                z2 = false;
            }
            connectionManager.disconnect(deviceType, z2);
        }

        public static void forget(ConnectionManager connectionManager, DeviceType type) {
            Intrinsics.checkNotNullParameter(type, "type");
        }
    }

    /* JADX INFO: compiled from: ConnectionManager.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/amazon/jjcomms/connection/ConnectionManager$Factory;", "", "create", "Lcom/amazon/jjcomms/connection/ConnectionManager;", "type", "Lcom/amazon/jjcomms/datamodels/DeviceType;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Factory {
        ConnectionManager create(DeviceType type);
    }

    Object cleanup(Continuation<? super Unit> continuation);

    void disconnect(DeviceType type, boolean isManually);

    void forget(DeviceType type);

    void initialPair(DeviceType type, String name, Long duration);

    StateFlow<BluetoothConnector.ConnectionAttempt.Connection> observeConnection(DeviceType type);

    StateFlow<ConnectionState> observeConnectionState(DeviceType type);

    Object resetConnection(DeviceType deviceType, Continuation<? super Unit> continuation);
}

package com.amazon.bivis.connectivity.ditto;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.metrics.StateEventScope;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: DittoManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0003\u0012\u0013\u0014J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH¦@¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/connectivity/ditto/DittoManager;", "", "dittoState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/bivis/connectivity/ditto/DittoManager$State;", "getDittoState", "()Lkotlinx/coroutines/flow/StateFlow;", "bluetoothState", "", "getBluetoothState", "syncWithDitto", "", "dittoSyncGroup", "Lkotlin/UInt;", "peerIdentifier", "", "syncWithDitto-OzbTU-A", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", StateEventScope.eventScopeName, "BinaryMessage", "Peer", "bivis-connectivity-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DittoManager {

    /* JADX INFO: compiled from: DittoManager.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\b\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/amazon/bivis/connectivity/ditto/DittoManager$BinaryMessage;", "", "type", "", "payload", "", "<init>", "(Ljava/lang/String;[B)V", "getType", "()Ljava/lang/String;", "getPayload", "()[B", "Companion", "bivis-connectivity-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class BinaryMessage {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final byte[] payload;
        private final String type;

        /* JADX INFO: compiled from: DittoManager.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/bivis/connectivity/ditto/DittoManager$BinaryMessage$Companion;", "", "<init>", "()V", "bivis-connectivity-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public BinaryMessage(String type, byte[] payload) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.type = type;
            this.payload = payload;
        }

        public final byte[] getPayload() {
            return this.payload;
        }

        public final String getType() {
            return this.type;
        }
    }

    /* JADX INFO: compiled from: DittoManager.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/bivis/connectivity/ditto/DittoManager$Peer;", "", "type", "Lcom/amazon/bivis/connectivity/ditto/DittoManager$Peer$Type;", "vin", "", "<init>", "(Lcom/amazon/bivis/connectivity/ditto/DittoManager$Peer$Type;Ljava/lang/String;)V", "getType", "()Lcom/amazon/bivis/connectivity/ditto/DittoManager$Peer$Type;", "getVin", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Type", "bivis-connectivity-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Peer {
        private final Type type;
        private final String vin;

        /* JADX INFO: compiled from: DittoManager.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/bivis/connectivity/ditto/DittoManager$Peer$Type;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "BUNNY", "RABBIT", "bivis-connectivity-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public enum Type {
            BUNNY("bunny"),
            RABBIT("rabbit");

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
            private final String value;

            Type(String str) {
                this.value = str;
            }

            public static EnumEntries<Type> getEntries() {
                return $ENTRIES;
            }

            public final String getValue() {
                return this.value;
            }
        }

        public Peer(Type type, String str) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
            this.vin = str;
        }

        public static /* synthetic */ Peer copy$default(Peer peer, Type type, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                type = peer.type;
            }
            if ((i2 & 2) != 0) {
                str = peer.vin;
            }
            return peer.copy(type, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Type getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getVin() {
            return this.vin;
        }

        public final Peer copy(Type type, String vin) {
            Intrinsics.checkNotNullParameter(type, "type");
            return new Peer(type, vin);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Peer)) {
                return false;
            }
            Peer peer = (Peer) other;
            return this.type == peer.type && Intrinsics.areEqual(this.vin, peer.vin);
        }

        public final Type getType() {
            return this.type;
        }

        public final String getVin() {
            return this.vin;
        }

        public int hashCode() {
            int iHashCode = this.type.hashCode() * 31;
            String str = this.vin;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Peer(type=" + this.type + ", vin=" + this.vin + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: DittoManager.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/connectivity/ditto/DittoManager$State;", "", "Uninitialized", "Initialized", "Lcom/amazon/bivis/connectivity/ditto/DittoManager$State$Initialized;", "Lcom/amazon/bivis/connectivity/ditto/DittoManager$State$Uninitialized;", "bivis-connectivity-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface State {

        /* JADX INFO: compiled from: DittoManager.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u0010R\u001e\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/connectivity/ditto/DittoManager$State$Initialized;", "Lcom/amazon/bivis/connectivity/ditto/DittoManager$State;", "peers", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/amazon/bivis/connectivity/ditto/DittoManager$Peer;", "getPeers", "()Lkotlinx/coroutines/flow/StateFlow;", "receiveMessage", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/amazon/bivis/connectivity/ditto/DittoManager$BinaryMessage;", "getReceiveMessage", "()Lkotlinx/coroutines/flow/SharedFlow;", "sendMessage", "", "message", "(Lcom/amazon/bivis/connectivity/ditto/DittoManager$BinaryMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bivis-connectivity-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public interface Initialized extends State {
            StateFlow<List<Peer>> getPeers();

            SharedFlow<BinaryMessage> getReceiveMessage();

            Object sendMessage(BinaryMessage binaryMessage, Continuation<? super Unit> continuation);
        }

        /* JADX INFO: compiled from: DittoManager.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/bivis/connectivity/ditto/DittoManager$State$Uninitialized;", "Lcom/amazon/bivis/connectivity/ditto/DittoManager$State;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "bivis-connectivity-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Uninitialized implements State {
            public static final Uninitialized INSTANCE = new Uninitialized();

            private Uninitialized() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Uninitialized);
            }

            public int hashCode() {
                return -1053073124;
            }

            public String toString() {
                return "Uninitialized";
            }
        }
    }

    StateFlow<Boolean> getBluetoothState();

    StateFlow<State> getDittoState();

    /* JADX INFO: renamed from: syncWithDitto-OzbTU-A, reason: not valid java name */
    Object mo10705syncWithDittoOzbTUA(int i2, String str, Continuation<?> continuation);
}

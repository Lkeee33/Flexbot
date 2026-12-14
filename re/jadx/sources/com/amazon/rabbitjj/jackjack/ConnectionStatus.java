package com.amazon.rabbitjj.jackjack;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.jjcomms.datamodels.ConnectionState;
import kotlin.Metadata;

/* JADX INFO: compiled from: JackJackControllerImpl.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/ConnectionStatus;", "", "NoPairedDevice", "Connected", "Connecting", "Pairing", "Disconnected", "Lcom/amazon/rabbitjj/jackjack/ConnectionStatus$Connected;", "Lcom/amazon/rabbitjj/jackjack/ConnectionStatus$Connecting;", "Lcom/amazon/rabbitjj/jackjack/ConnectionStatus$Disconnected;", "Lcom/amazon/rabbitjj/jackjack/ConnectionStatus$NoPairedDevice;", "Lcom/amazon/rabbitjj/jackjack/ConnectionStatus$Pairing;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ConnectionStatus {

    /* JADX INFO: compiled from: JackJackControllerImpl.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/ConnectionStatus$Connected;", "Lcom/amazon/rabbitjj/jackjack/ConnectionStatus;", "<init>", "()V", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Connected implements ConnectionStatus {
        public static final int $stable = 0;
        public static final Connected INSTANCE = new Connected();

        private Connected() {
        }
    }

    /* JADX INFO: compiled from: JackJackControllerImpl.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/ConnectionStatus$Connecting;", "Lcom/amazon/rabbitjj/jackjack/ConnectionStatus;", "<init>", "()V", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Connecting implements ConnectionStatus {
        public static final int $stable = 0;
        public static final Connecting INSTANCE = new Connecting();

        private Connecting() {
        }
    }

    /* JADX INFO: compiled from: JackJackControllerImpl.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/ConnectionStatus$Disconnected;", "Lcom/amazon/rabbitjj/jackjack/ConnectionStatus;", "reason", "Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError;", "<init>", "(Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError;)V", "getReason", "()Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Disconnected implements ConnectionStatus {
        public static final int $stable = 8;
        private final ConnectionState.ConnectionError reason;

        public Disconnected(ConnectionState.ConnectionError connectionError) {
            this.reason = connectionError;
        }

        public final ConnectionState.ConnectionError getReason() {
            return this.reason;
        }
    }

    /* JADX INFO: compiled from: JackJackControllerImpl.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/ConnectionStatus$NoPairedDevice;", "Lcom/amazon/rabbitjj/jackjack/ConnectionStatus;", "<init>", "()V", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NoPairedDevice implements ConnectionStatus {
        public static final int $stable = 0;
        public static final NoPairedDevice INSTANCE = new NoPairedDevice();

        private NoPairedDevice() {
        }
    }

    /* JADX INFO: compiled from: JackJackControllerImpl.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/ConnectionStatus$Pairing;", "Lcom/amazon/rabbitjj/jackjack/ConnectionStatus;", "<init>", "()V", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Pairing implements ConnectionStatus {
        public static final int $stable = 0;
        public static final Pairing INSTANCE = new Pairing();

        private Pairing() {
        }
    }
}

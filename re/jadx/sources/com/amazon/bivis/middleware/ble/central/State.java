package com.amazon.bivis.middleware.ble.central;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StatesEvents.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0007\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/State;", "", "<init>", "()V", "name", "", "getName", "()Ljava/lang/String;", "toString", "BluetoothOff", "Connecting", "Connected", "Disconnecting", "Disconnected", "Discovering", "Autoconnecting", "Lcom/amazon/bivis/middleware/ble/central/State$Autoconnecting;", "Lcom/amazon/bivis/middleware/ble/central/State$BluetoothOff;", "Lcom/amazon/bivis/middleware/ble/central/State$Connected;", "Lcom/amazon/bivis/middleware/ble/central/State$Connecting;", "Lcom/amazon/bivis/middleware/ble/central/State$Disconnected;", "Lcom/amazon/bivis/middleware/ble/central/State$Disconnecting;", "Lcom/amazon/bivis/middleware/ble/central/State$Discovering;", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class State {

    /* JADX INFO: compiled from: StatesEvents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/State$Autoconnecting;", "Lcom/amazon/bivis/middleware/ble/central/State;", "<init>", "()V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Autoconnecting extends State {
        public static final Autoconnecting INSTANCE = new Autoconnecting();

        private Autoconnecting() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StatesEvents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/State$BluetoothOff;", "Lcom/amazon/bivis/middleware/ble/central/State;", "<init>", "()V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class BluetoothOff extends State {
        public static final BluetoothOff INSTANCE = new BluetoothOff();

        private BluetoothOff() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StatesEvents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/State$Connected;", "Lcom/amazon/bivis/middleware/ble/central/State;", "<init>", "()V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Connected extends State {
        public static final Connected INSTANCE = new Connected();

        private Connected() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StatesEvents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/State$Connecting;", "Lcom/amazon/bivis/middleware/ble/central/State;", "<init>", "()V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Connecting extends State {
        public static final Connecting INSTANCE = new Connecting();

        private Connecting() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StatesEvents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/State$Disconnected;", "Lcom/amazon/bivis/middleware/ble/central/State;", "<init>", "()V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Disconnected extends State {
        public static final Disconnected INSTANCE = new Disconnected();

        private Disconnected() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StatesEvents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/State$Disconnecting;", "Lcom/amazon/bivis/middleware/ble/central/State;", "<init>", "()V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Disconnecting extends State {
        public static final Disconnecting INSTANCE = new Disconnecting();

        private Disconnecting() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StatesEvents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/State$Discovering;", "Lcom/amazon/bivis/middleware/ble/central/State;", "<init>", "()V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Discovering extends State {
        public static final Discovering INSTANCE = new Discovering();

        private Discovering() {
            super(null);
        }
    }

    private State() {
    }

    public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final String getName() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public String toString() {
        return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("State.", getName());
    }
}

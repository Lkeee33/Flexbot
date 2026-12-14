package com.amazon.bivis.middleware.ble.peripheral;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StatesEvents.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0007\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/amazon/bivis/middleware/ble/peripheral/State;", "", "<init>", "()V", "name", "", "getName", "()Ljava/lang/String;", "toString", "Init", "BluetoothOff", "Disconnected", "StartingAdvertising", "Advertising", "ShakingHands", "Connected", "Lcom/amazon/bivis/middleware/ble/peripheral/State$Advertising;", "Lcom/amazon/bivis/middleware/ble/peripheral/State$BluetoothOff;", "Lcom/amazon/bivis/middleware/ble/peripheral/State$Connected;", "Lcom/amazon/bivis/middleware/ble/peripheral/State$Disconnected;", "Lcom/amazon/bivis/middleware/ble/peripheral/State$Init;", "Lcom/amazon/bivis/middleware/ble/peripheral/State$ShakingHands;", "Lcom/amazon/bivis/middleware/ble/peripheral/State$StartingAdvertising;", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class State {

    /* JADX INFO: compiled from: StatesEvents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/bivis/middleware/ble/peripheral/State$Advertising;", "Lcom/amazon/bivis/middleware/ble/peripheral/State;", "<init>", "()V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Advertising extends State {
        public static final Advertising INSTANCE = new Advertising();

        private Advertising() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StatesEvents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/bivis/middleware/ble/peripheral/State$BluetoothOff;", "Lcom/amazon/bivis/middleware/ble/peripheral/State;", "<init>", "()V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class BluetoothOff extends State {
        public static final BluetoothOff INSTANCE = new BluetoothOff();

        private BluetoothOff() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StatesEvents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/bivis/middleware/ble/peripheral/State$Connected;", "Lcom/amazon/bivis/middleware/ble/peripheral/State;", "<init>", "()V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Connected extends State {
        public static final Connected INSTANCE = new Connected();

        private Connected() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StatesEvents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/bivis/middleware/ble/peripheral/State$Disconnected;", "Lcom/amazon/bivis/middleware/ble/peripheral/State;", "<init>", "()V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Disconnected extends State {
        public static final Disconnected INSTANCE = new Disconnected();

        private Disconnected() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StatesEvents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/bivis/middleware/ble/peripheral/State$Init;", "Lcom/amazon/bivis/middleware/ble/peripheral/State;", "<init>", "()V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Init extends State {
        public static final Init INSTANCE = new Init();

        private Init() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StatesEvents.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/bivis/middleware/ble/peripheral/State$ShakingHands;", "Lcom/amazon/bivis/middleware/ble/peripheral/State;", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "", "<init>", "(Ljava/lang/String;)V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShakingHands extends State {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShakingHands(String address) {
            super(null);
            Intrinsics.checkNotNullParameter(address, "address");
        }
    }

    /* JADX INFO: compiled from: StatesEvents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/bivis/middleware/ble/peripheral/State$StartingAdvertising;", "Lcom/amazon/bivis/middleware/ble/peripheral/State;", "<init>", "()V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StartingAdvertising extends State {
        public static final StartingAdvertising INSTANCE = new StartingAdvertising();

        private StartingAdvertising() {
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

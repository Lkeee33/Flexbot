package com.amazon.lastmile.mobile.network.ble;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BluetoothCentralRequest.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentralRequest;", "", "central", "Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentral;", "getCentral", "()Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentral;", "ReadCharacteristic", "WriteCharacteristic", "SubscribeCharacteristic", "UnsubscribeCharacteristic", "Connected", "Disconnected", "Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentralRequest$Connected;", "Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentralRequest$Disconnected;", "Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentralRequest$ReadCharacteristic;", "Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentralRequest$SubscribeCharacteristic;", "Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentralRequest$UnsubscribeCharacteristic;", "Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentralRequest$WriteCharacteristic;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BluetoothCentralRequest {

    /* JADX INFO: compiled from: BluetoothCentralRequest.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentralRequest$Connected;", "Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentralRequest;", "central", "Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentral;", "<init>", "(Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentral;)V", "getCentral", "()Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentral;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Connected implements BluetoothCentralRequest {
        private final BluetoothCentral central;

        public Connected(BluetoothCentral central) {
            Intrinsics.checkNotNullParameter(central, "central");
            this.central = central;
        }

        @Override // com.amazon.lastmile.mobile.network.ble.BluetoothCentralRequest
        public BluetoothCentral getCentral() {
            return this.central;
        }
    }

    /* JADX INFO: compiled from: BluetoothCentralRequest.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentralRequest$Disconnected;", "Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentralRequest;", "central", "Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentral;", "<init>", "(Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentral;)V", "getCentral", "()Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentral;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Disconnected implements BluetoothCentralRequest {
        private final BluetoothCentral central;

        public Disconnected(BluetoothCentral central) {
            Intrinsics.checkNotNullParameter(central, "central");
            this.central = central;
        }

        @Override // com.amazon.lastmile.mobile.network.ble.BluetoothCentralRequest
        public BluetoothCentral getCentral() {
            return this.central;
        }
    }

    /* JADX INFO: compiled from: BluetoothCentralRequest.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentralRequest$ReadCharacteristic;", "Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentralRequest;", "characteristic", "Lcom/amazon/lastmile/mobile/network/ble/Characteristic;", "getCharacteristic", "()Lcom/amazon/lastmile/mobile/network/ble/Characteristic;", "sendFailure", "", "sendResponse", "value", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ReadCharacteristic extends BluetoothCentralRequest {
        Characteristic getCharacteristic();

        void sendFailure();

        void sendResponse(byte[] value);
    }

    /* JADX INFO: compiled from: BluetoothCentralRequest.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentralRequest$SubscribeCharacteristic;", "Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentralRequest;", "central", "Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentral;", "characteristic", "Lcom/amazon/lastmile/mobile/network/ble/Characteristic;", "<init>", "(Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentral;Lcom/amazon/lastmile/mobile/network/ble/Characteristic;)V", "getCentral", "()Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentral;", "getCharacteristic", "()Lcom/amazon/lastmile/mobile/network/ble/Characteristic;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SubscribeCharacteristic implements BluetoothCentralRequest {
        private final BluetoothCentral central;
        private final Characteristic characteristic;

        public SubscribeCharacteristic(BluetoothCentral central, Characteristic characteristic) {
            Intrinsics.checkNotNullParameter(central, "central");
            Intrinsics.checkNotNullParameter(characteristic, "characteristic");
            this.central = central;
            this.characteristic = characteristic;
        }

        @Override // com.amazon.lastmile.mobile.network.ble.BluetoothCentralRequest
        public BluetoothCentral getCentral() {
            return this.central;
        }

        public final Characteristic getCharacteristic() {
            return this.characteristic;
        }
    }

    /* JADX INFO: compiled from: BluetoothCentralRequest.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentralRequest$UnsubscribeCharacteristic;", "Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentralRequest;", "central", "Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentral;", "characteristic", "Lcom/amazon/lastmile/mobile/network/ble/Characteristic;", "<init>", "(Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentral;Lcom/amazon/lastmile/mobile/network/ble/Characteristic;)V", "getCentral", "()Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentral;", "getCharacteristic", "()Lcom/amazon/lastmile/mobile/network/ble/Characteristic;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UnsubscribeCharacteristic implements BluetoothCentralRequest {
        private final BluetoothCentral central;
        private final Characteristic characteristic;

        public UnsubscribeCharacteristic(BluetoothCentral central, Characteristic characteristic) {
            Intrinsics.checkNotNullParameter(central, "central");
            Intrinsics.checkNotNullParameter(characteristic, "characteristic");
            this.central = central;
            this.characteristic = characteristic;
        }

        @Override // com.amazon.lastmile.mobile.network.ble.BluetoothCentralRequest
        public BluetoothCentral getCentral() {
            return this.central;
        }

        public final Characteristic getCharacteristic() {
            return this.characteristic;
        }
    }

    /* JADX INFO: compiled from: BluetoothCentralRequest.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentralRequest$WriteCharacteristic;", "Lcom/amazon/lastmile/mobile/network/ble/BluetoothCentralRequest;", "characteristic", "Lcom/amazon/lastmile/mobile/network/ble/Characteristic;", "getCharacteristic", "()Lcom/amazon/lastmile/mobile/network/ble/Characteristic;", "value", "", "getValue", "()[B", "sendFailure", "", "sendResponse", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface WriteCharacteristic extends BluetoothCentralRequest {
        Characteristic getCharacteristic();

        byte[] getValue();

        void sendFailure();

        void sendResponse();
    }

    BluetoothCentral getCentral();
}

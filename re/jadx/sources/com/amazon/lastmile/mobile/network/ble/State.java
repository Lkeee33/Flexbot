package com.amazon.lastmile.mobile.network.ble;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: State.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/State;", "", "<init>", "()V", "Disconnected", "Connecting", "Connected", "Disconnecting", "Lcom/amazon/lastmile/mobile/network/ble/State$Connected;", "Lcom/amazon/lastmile/mobile/network/ble/State$Connecting;", "Lcom/amazon/lastmile/mobile/network/ble/State$Disconnected;", "Lcom/amazon/lastmile/mobile/network/ble/State$Disconnecting;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class State {

    /* JADX INFO: compiled from: State.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/State$Connected;", "Lcom/amazon/lastmile/mobile/network/ble/State;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Connected extends State {
        public static final Connected INSTANCE = new Connected();

        private Connected() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Connected);
        }

        public int hashCode() {
            return 1163174355;
        }

        public String toString() {
            return "Connected";
        }
    }

    /* JADX INFO: compiled from: State.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/State$Connecting;", "Lcom/amazon/lastmile/mobile/network/ble/State;", "<init>", "()V", "Bluetooth", "Connection", "NegotiatingMTU", "SettingPreferredPhy", "ServicesDiscovering", "ServicesDiscovered", "Lcom/amazon/lastmile/mobile/network/ble/State$Connecting$Bluetooth;", "Lcom/amazon/lastmile/mobile/network/ble/State$Connecting$Connection;", "Lcom/amazon/lastmile/mobile/network/ble/State$Connecting$NegotiatingMTU;", "Lcom/amazon/lastmile/mobile/network/ble/State$Connecting$ServicesDiscovered;", "Lcom/amazon/lastmile/mobile/network/ble/State$Connecting$ServicesDiscovering;", "Lcom/amazon/lastmile/mobile/network/ble/State$Connecting$SettingPreferredPhy;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Connecting extends State {

        /* JADX INFO: compiled from: State.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/State$Connecting$Bluetooth;", "Lcom/amazon/lastmile/mobile/network/ble/State$Connecting;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Bluetooth extends Connecting {
            public static final Bluetooth INSTANCE = new Bluetooth();

            private Bluetooth() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Bluetooth);
            }

            public int hashCode() {
                return -1349009970;
            }

            public String toString() {
                return "Bluetooth";
            }
        }

        /* JADX INFO: compiled from: State.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/State$Connecting$Connection;", "Lcom/amazon/lastmile/mobile/network/ble/State$Connecting;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Connection extends Connecting {
            public static final Connection INSTANCE = new Connection();

            private Connection() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Connection);
            }

            public int hashCode() {
                return -551098434;
            }

            public String toString() {
                return "Connection";
            }
        }

        /* JADX INFO: compiled from: State.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/State$Connecting$NegotiatingMTU;", "Lcom/amazon/lastmile/mobile/network/ble/State$Connecting;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NegotiatingMTU extends Connecting {
            public static final NegotiatingMTU INSTANCE = new NegotiatingMTU();

            private NegotiatingMTU() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof NegotiatingMTU);
            }

            public int hashCode() {
                return -1337144621;
            }

            public String toString() {
                return "NegotiatingMTU";
            }
        }

        /* JADX INFO: compiled from: State.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/State$Connecting$ServicesDiscovered;", "Lcom/amazon/lastmile/mobile/network/ble/State$Connecting;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ServicesDiscovered extends Connecting {
            public static final ServicesDiscovered INSTANCE = new ServicesDiscovered();

            private ServicesDiscovered() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ServicesDiscovered);
            }

            public int hashCode() {
                return 1985103398;
            }

            public String toString() {
                return "ServicesDiscovered";
            }
        }

        /* JADX INFO: compiled from: State.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/State$Connecting$ServicesDiscovering;", "Lcom/amazon/lastmile/mobile/network/ble/State$Connecting;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ServicesDiscovering extends Connecting {
            public static final ServicesDiscovering INSTANCE = new ServicesDiscovering();

            private ServicesDiscovering() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ServicesDiscovering);
            }

            public int hashCode() {
                return 1408667451;
            }

            public String toString() {
                return "ServicesDiscovering";
            }
        }

        /* JADX INFO: compiled from: State.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/State$Connecting$SettingPreferredPhy;", "Lcom/amazon/lastmile/mobile/network/ble/State$Connecting;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SettingPreferredPhy extends Connecting {
            public static final SettingPreferredPhy INSTANCE = new SettingPreferredPhy();

            private SettingPreferredPhy() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof SettingPreferredPhy);
            }

            public int hashCode() {
                return -2038542640;
            }

            public String toString() {
                return "SettingPreferredPhy";
            }
        }

        private Connecting() {
            super(null);
        }

        public /* synthetic */ Connecting(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: State.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/State$Disconnected;", "Lcom/amazon/lastmile/mobile/network/ble/State;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Disconnected extends State {
        public static final Disconnected INSTANCE = new Disconnected();

        private Disconnected() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Disconnected);
        }

        public int hashCode() {
            return 1325667121;
        }

        public String toString() {
            return "Disconnected";
        }
    }

    /* JADX INFO: compiled from: State.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/State$Disconnecting;", "Lcom/amazon/lastmile/mobile/network/ble/State;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Disconnecting extends State {
        public static final Disconnecting INSTANCE = new Disconnecting();

        private Disconnecting() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Disconnecting);
        }

        public int hashCode() {
            return -1853987952;
        }

        public String toString() {
            return "Disconnecting";
        }
    }

    private State() {
    }

    public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

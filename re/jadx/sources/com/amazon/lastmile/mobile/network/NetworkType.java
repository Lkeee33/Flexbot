package com.amazon.lastmile.mobile.network;

import com.amazon.coral.profiler.ProfilerCategory;
import com.amazon.geospatial.offline.discovery.OfflineMapsDiscoveryManager;
import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkType.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u000b\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\u0082\u0001\n\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkType;", "", "Bluetooth", OfflineMapsDiscoveryManager.CURRENT_NETWORK_MODE, "Ethernet", ProfilerCategory.OTHER, "Satellite", "Usb", "Vpn", "Wifi", "WifiAware", StandardDeliveryMetrics.NONE, "CellularType", "Lcom/amazon/lastmile/mobile/network/NetworkType$Bluetooth;", "Lcom/amazon/lastmile/mobile/network/NetworkType$Cellular;", "Lcom/amazon/lastmile/mobile/network/NetworkType$Ethernet;", "Lcom/amazon/lastmile/mobile/network/NetworkType$None;", "Lcom/amazon/lastmile/mobile/network/NetworkType$Other;", "Lcom/amazon/lastmile/mobile/network/NetworkType$Satellite;", "Lcom/amazon/lastmile/mobile/network/NetworkType$Usb;", "Lcom/amazon/lastmile/mobile/network/NetworkType$Vpn;", "Lcom/amazon/lastmile/mobile/network/NetworkType$Wifi;", "Lcom/amazon/lastmile/mobile/network/NetworkType$WifiAware;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface NetworkType {

    /* JADX INFO: compiled from: NetworkType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkType$Bluetooth;", "Lcom/amazon/lastmile/mobile/network/NetworkType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Bluetooth implements NetworkType {
        public static final Bluetooth INSTANCE = new Bluetooth();

        private Bluetooth() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Bluetooth);
        }

        public int hashCode() {
            return -968751422;
        }

        public String toString() {
            return "Bluetooth";
        }
    }

    /* JADX INFO: compiled from: NetworkType.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkType$Cellular;", "Lcom/amazon/lastmile/mobile/network/NetworkType;", "type", "Lcom/amazon/lastmile/mobile/network/NetworkType$CellularType;", "<init>", "(Lcom/amazon/lastmile/mobile/network/NetworkType$CellularType;)V", "getType", "()Lcom/amazon/lastmile/mobile/network/NetworkType$CellularType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Cellular implements NetworkType {
        private final CellularType type;

        public Cellular(CellularType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
        }

        public static /* synthetic */ Cellular copy$default(Cellular cellular, CellularType cellularType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                cellularType = cellular.type;
            }
            return cellular.copy(cellularType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CellularType getType() {
            return this.type;
        }

        public final Cellular copy(CellularType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return new Cellular(type);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Cellular) && Intrinsics.areEqual(this.type, ((Cellular) other).type);
        }

        public final CellularType getType() {
            return this.type;
        }

        public int hashCode() {
            return this.type.hashCode();
        }

        public String toString() {
            return "Cellular(type=" + this.type + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: NetworkType.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkType$CellularType;", "", "Unknown", "TwoG", "ThreeG", "FourG", "FiveG", "Lcom/amazon/lastmile/mobile/network/NetworkType$CellularType$FiveG;", "Lcom/amazon/lastmile/mobile/network/NetworkType$CellularType$FourG;", "Lcom/amazon/lastmile/mobile/network/NetworkType$CellularType$ThreeG;", "Lcom/amazon/lastmile/mobile/network/NetworkType$CellularType$TwoG;", "Lcom/amazon/lastmile/mobile/network/NetworkType$CellularType$Unknown;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface CellularType {

        /* JADX INFO: compiled from: NetworkType.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkType$CellularType$FiveG;", "Lcom/amazon/lastmile/mobile/network/NetworkType$CellularType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class FiveG implements CellularType {
            public static final FiveG INSTANCE = new FiveG();

            private FiveG() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof FiveG);
            }

            public int hashCode() {
                return 913056631;
            }

            public String toString() {
                return "FiveG";
            }
        }

        /* JADX INFO: compiled from: NetworkType.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkType$CellularType$FourG;", "Lcom/amazon/lastmile/mobile/network/NetworkType$CellularType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class FourG implements CellularType {
            public static final FourG INSTANCE = new FourG();

            private FourG() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof FourG);
            }

            public int hashCode() {
                return 913234819;
            }

            public String toString() {
                return "FourG";
            }
        }

        /* JADX INFO: compiled from: NetworkType.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkType$CellularType$ThreeG;", "Lcom/amazon/lastmile/mobile/network/NetworkType$CellularType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ThreeG implements CellularType {
            public static final ThreeG INSTANCE = new ThreeG();

            private ThreeG() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ThreeG);
            }

            public int hashCode() {
                return -1360249081;
            }

            public String toString() {
                return "ThreeG";
            }
        }

        /* JADX INFO: compiled from: NetworkType.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkType$CellularType$TwoG;", "Lcom/amazon/lastmile/mobile/network/NetworkType$CellularType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class TwoG implements CellularType {
            public static final TwoG INSTANCE = new TwoG();

            private TwoG() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof TwoG);
            }

            public int hashCode() {
                return -1494136935;
            }

            public String toString() {
                return "TwoG";
            }
        }

        /* JADX INFO: compiled from: NetworkType.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkType$CellularType$Unknown;", "Lcom/amazon/lastmile/mobile/network/NetworkType$CellularType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Unknown implements CellularType {
            public static final Unknown INSTANCE = new Unknown();

            private Unknown() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Unknown);
            }

            public int hashCode() {
                return 1835044716;
            }

            public String toString() {
                return "Unknown";
            }
        }
    }

    /* JADX INFO: compiled from: NetworkType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkType$Ethernet;", "Lcom/amazon/lastmile/mobile/network/NetworkType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Ethernet implements NetworkType {
        public static final Ethernet INSTANCE = new Ethernet();

        private Ethernet() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Ethernet);
        }

        public int hashCode() {
            return -1791215293;
        }

        public String toString() {
            return "Ethernet";
        }
    }

    /* JADX INFO: compiled from: NetworkType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkType$None;", "Lcom/amazon/lastmile/mobile/network/NetworkType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class None implements NetworkType {
        public static final None INSTANCE = new None();

        private None() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof None);
        }

        public int hashCode() {
            return 1005530788;
        }

        public String toString() {
            return StandardDeliveryMetrics.NONE;
        }
    }

    /* JADX INFO: compiled from: NetworkType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkType$Other;", "Lcom/amazon/lastmile/mobile/network/NetworkType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Other implements NetworkType {
        public static final Other INSTANCE = new Other();

        private Other() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Other);
        }

        public int hashCode() {
            return 1107750180;
        }

        public String toString() {
            return ProfilerCategory.OTHER;
        }
    }

    /* JADX INFO: compiled from: NetworkType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkType$Satellite;", "Lcom/amazon/lastmile/mobile/network/NetworkType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Satellite implements NetworkType {
        public static final Satellite INSTANCE = new Satellite();

        private Satellite() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Satellite);
        }

        public int hashCode() {
            return -221770417;
        }

        public String toString() {
            return "Satellite";
        }
    }

    /* JADX INFO: compiled from: NetworkType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkType$Usb;", "Lcom/amazon/lastmile/mobile/network/NetworkType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Usb implements NetworkType {
        public static final Usb INSTANCE = new Usb();

        private Usb() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Usb);
        }

        public int hashCode() {
            return -798840680;
        }

        public String toString() {
            return "Usb";
        }
    }

    /* JADX INFO: compiled from: NetworkType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkType$Vpn;", "Lcom/amazon/lastmile/mobile/network/NetworkType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Vpn implements NetworkType {
        public static final Vpn INSTANCE = new Vpn();

        private Vpn() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Vpn);
        }

        public int hashCode() {
            return -798839800;
        }

        public String toString() {
            return "Vpn";
        }
    }

    /* JADX INFO: compiled from: NetworkType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkType$Wifi;", "Lcom/amazon/lastmile/mobile/network/NetworkType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Wifi implements NetworkType {
        public static final Wifi INSTANCE = new Wifi();

        private Wifi() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Wifi);
        }

        public int hashCode() {
            return 1005792897;
        }

        public String toString() {
            return "Wifi";
        }
    }

    /* JADX INFO: compiled from: NetworkType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkType$WifiAware;", "Lcom/amazon/lastmile/mobile/network/NetworkType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class WifiAware implements NetworkType {
        public static final WifiAware INSTANCE = new WifiAware();

        private WifiAware() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof WifiAware);
        }

        public int hashCode() {
            return -1564064675;
        }

        public String toString() {
            return "WifiAware";
        }
    }
}

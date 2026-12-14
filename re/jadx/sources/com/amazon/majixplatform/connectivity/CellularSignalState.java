package com.amazon.majixplatform.connectivity;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import android.telephony.SignalStrength;
import com.amazon.flex.scheduling.offers.offerdetails.OfferGroupMetricKeys;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CellularSignalState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/majixplatform/connectivity/CellularSignalState;", "", "carrierName", "", "signalType", "signalStrength", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCarrierName", "()Ljava/lang/String;", "getSignalType", "getSignalStrength", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CellularSignalState {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CellularSignalState EMPTY = new CellularSignalState(null, null, null, 7, null);
    private static final String GOOD = "good";
    private static final String GREAT = "great";
    private static final String MODERATE = "moderate";
    private static final String POOR = "poor";
    public static final String UNKNOWN_STRENGTH = "unknown";
    private final String carrierName;
    private final String signalStrength;
    private final String signalType;

    /* JADX INFO: compiled from: CellularSignalState.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0011J\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0014J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/amazon/majixplatform/connectivity/CellularSignalState$Companion;", "", "<init>", "()V", OfferGroupMetricKeys.EMPTY, "Lcom/amazon/majixplatform/connectivity/CellularSignalState;", "getEMPTY", "()Lcom/amazon/majixplatform/connectivity/CellularSignalState;", "UNKNOWN_STRENGTH", "", "POOR", "MODERATE", "GOOD", "GREAT", "levelToString", "level", "", "levelToString$MajixAndroidPlatform_ProdRelease", "networkTypeToSignalType", "networkType", "networkTypeToSignalType$MajixAndroidPlatform_ProdRelease", "strengthLevel", "signalStrength", "Landroid/telephony/SignalStrength;", "strengthLevel$MajixAndroidPlatform_ProdRelease", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CellularSignalState getEMPTY() {
            return CellularSignalState.EMPTY;
        }

        public final String levelToString$MajixAndroidPlatform_ProdRelease(int level) {
            if (level == 1) {
                return CellularSignalState.POOR;
            }
            if (level == 2) {
                return CellularSignalState.MODERATE;
            }
            if (level != 3) {
                return level != 4 ? "unknown" : CellularSignalState.GREAT;
            }
            return CellularSignalState.GOOD;
        }

        public final String networkTypeToSignalType$MajixAndroidPlatform_ProdRelease(int networkType) {
            switch (networkType) {
                case 1:
                case 2:
                case 16:
                    return "gsm";
                case 3:
                case 8:
                case 9:
                case 10:
                case 15:
                    return "wcdma";
                case 4:
                case 5:
                case 6:
                case 7:
                case 12:
                case 14:
                    return "cdma";
                case 11:
                case 17:
                case 19:
                default:
                    return "";
                case 13:
                case 18:
                    return "lte";
                case 20:
                    return "nr";
            }
        }

        public final int strengthLevel$MajixAndroidPlatform_ProdRelease(SignalStrength signalStrength) {
            Intrinsics.checkNotNullParameter(signalStrength, "signalStrength");
            return signalStrength.getLevel();
        }
    }

    public CellularSignalState() {
        this(null, null, null, 7, null);
    }

    public CellularSignalState(String carrierName, String signalType, String signalStrength) {
        Intrinsics.checkNotNullParameter(carrierName, "carrierName");
        Intrinsics.checkNotNullParameter(signalType, "signalType");
        Intrinsics.checkNotNullParameter(signalStrength, "signalStrength");
        this.carrierName = carrierName;
        this.signalType = signalType;
        this.signalStrength = signalStrength;
    }

    public /* synthetic */ CellularSignalState(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "unknown" : str3);
    }

    public static /* synthetic */ CellularSignalState copy$default(CellularSignalState cellularSignalState, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cellularSignalState.carrierName;
        }
        if ((i2 & 2) != 0) {
            str2 = cellularSignalState.signalType;
        }
        if ((i2 & 4) != 0) {
            str3 = cellularSignalState.signalStrength;
        }
        return cellularSignalState.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCarrierName() {
        return this.carrierName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSignalType() {
        return this.signalType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSignalStrength() {
        return this.signalStrength;
    }

    public final CellularSignalState copy(String carrierName, String signalType, String signalStrength) {
        Intrinsics.checkNotNullParameter(carrierName, "carrierName");
        Intrinsics.checkNotNullParameter(signalType, "signalType");
        Intrinsics.checkNotNullParameter(signalStrength, "signalStrength");
        return new CellularSignalState(carrierName, signalType, signalStrength);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CellularSignalState)) {
            return false;
        }
        CellularSignalState cellularSignalState = (CellularSignalState) other;
        return Intrinsics.areEqual(this.carrierName, cellularSignalState.carrierName) && Intrinsics.areEqual(this.signalType, cellularSignalState.signalType) && Intrinsics.areEqual(this.signalStrength, cellularSignalState.signalStrength);
    }

    public final String getCarrierName() {
        return this.carrierName;
    }

    public final String getSignalStrength() {
        return this.signalStrength;
    }

    public final String getSignalType() {
        return this.signalType;
    }

    public int hashCode() {
        return this.signalStrength.hashCode() + c$$ExternalSyntheticOutline0.m(this.carrierName.hashCode() * 31, 31, this.signalType);
    }

    public String toString() {
        String str = this.carrierName;
        String str2 = this.signalType;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("CellularSignalState(carrierName=", str, ", signalType=", str2, ", signalStrength="), this.signalStrength, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

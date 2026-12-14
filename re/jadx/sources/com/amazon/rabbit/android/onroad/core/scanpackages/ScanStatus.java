package com.amazon.rabbit.android.onroad.core.scanpackages;

import com.amazon.lastmile.itinerary.models.FulfillmentReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanPackagesConstants.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \f2\u00020\u0001:\u0005\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScanStatus;", "", "<init>", "()V", "name", "", "getName", "()Ljava/lang/String;", "NOT_SCANNED", "SCANNED", "GENERIC_LABEL", "EXTRA_HAUL_PICKUP_AWARE", "Companion", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScanStatus$EXTRA_HAUL_PICKUP_AWARE;", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScanStatus$GENERIC_LABEL;", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScanStatus$NOT_SCANNED;", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScanStatus$SCANNED;", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ScanPackagesConstants.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScanStatus$Companion;", "", "<init>", "()V", "valueOf", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScanStatus;", "value", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ScanStatus valueOf(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return Intrinsics.areEqual(value, "SCANNED") ? SCANNED.INSTANCE : NOT_SCANNED.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: ScanPackagesConstants.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScanStatus$EXTRA_HAUL_PICKUP_AWARE;", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScanStatus;", "reasonCode", "Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentReason;", "<init>", "(Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;)V", "getReasonCode", "()Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class EXTRA_HAUL_PICKUP_AWARE extends ScanStatus {
        private final FulfillmentReason reasonCode;

        /* JADX WARN: Multi-variable type inference failed */
        public EXTRA_HAUL_PICKUP_AWARE() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public EXTRA_HAUL_PICKUP_AWARE(FulfillmentReason fulfillmentReason) {
            super(null);
            this.reasonCode = fulfillmentReason;
        }

        public /* synthetic */ EXTRA_HAUL_PICKUP_AWARE(FulfillmentReason fulfillmentReason, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : fulfillmentReason);
        }

        public static /* synthetic */ EXTRA_HAUL_PICKUP_AWARE copy$default(EXTRA_HAUL_PICKUP_AWARE extra_haul_pickup_aware, FulfillmentReason fulfillmentReason, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                fulfillmentReason = extra_haul_pickup_aware.reasonCode;
            }
            return extra_haul_pickup_aware.copy(fulfillmentReason);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FulfillmentReason getReasonCode() {
            return this.reasonCode;
        }

        public final EXTRA_HAUL_PICKUP_AWARE copy(FulfillmentReason reasonCode) {
            return new EXTRA_HAUL_PICKUP_AWARE(reasonCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EXTRA_HAUL_PICKUP_AWARE) && this.reasonCode == ((EXTRA_HAUL_PICKUP_AWARE) other).reasonCode;
        }

        public final FulfillmentReason getReasonCode() {
            return this.reasonCode;
        }

        public int hashCode() {
            FulfillmentReason fulfillmentReason = this.reasonCode;
            if (fulfillmentReason == null) {
                return 0;
            }
            return fulfillmentReason.hashCode();
        }

        public String toString() {
            return "EXTRA_HAUL_PICKUP_AWARE(reasonCode=" + this.reasonCode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ScanPackagesConstants.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScanStatus$GENERIC_LABEL;", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScanStatus;", "scannedText", "", "<init>", "(Ljava/lang/String;)V", "getScannedText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GENERIC_LABEL extends ScanStatus {
        private final String scannedText;

        /* JADX WARN: Multi-variable type inference failed */
        public GENERIC_LABEL() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GENERIC_LABEL(String scannedText) {
            super(null);
            Intrinsics.checkNotNullParameter(scannedText, "scannedText");
            this.scannedText = scannedText;
        }

        public /* synthetic */ GENERIC_LABEL(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str);
        }

        public static /* synthetic */ GENERIC_LABEL copy$default(GENERIC_LABEL generic_label, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = generic_label.scannedText;
            }
            return generic_label.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScannedText() {
            return this.scannedText;
        }

        public final GENERIC_LABEL copy(String scannedText) {
            Intrinsics.checkNotNullParameter(scannedText, "scannedText");
            return new GENERIC_LABEL(scannedText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GENERIC_LABEL) && Intrinsics.areEqual(this.scannedText, ((GENERIC_LABEL) other).scannedText);
        }

        public final String getScannedText() {
            return this.scannedText;
        }

        public int hashCode() {
            return this.scannedText.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("GENERIC_LABEL(scannedText=", this.scannedText, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ScanPackagesConstants.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScanStatus$NOT_SCANNED;", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScanStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NOT_SCANNED extends ScanStatus {
        public static final NOT_SCANNED INSTANCE = new NOT_SCANNED();

        private NOT_SCANNED() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NOT_SCANNED);
        }

        public int hashCode() {
            return 342479283;
        }

        public String toString() {
            return "NOT_SCANNED";
        }
    }

    /* JADX INFO: compiled from: ScanPackagesConstants.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScanStatus$SCANNED;", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScanStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SCANNED extends ScanStatus {
        public static final SCANNED INSTANCE = new SCANNED();

        private SCANNED() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SCANNED);
        }

        public int hashCode() {
            return 440102591;
        }

        public String toString() {
            return "SCANNED";
        }
    }

    private ScanStatus() {
    }

    public /* synthetic */ ScanStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final String getName() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }
}

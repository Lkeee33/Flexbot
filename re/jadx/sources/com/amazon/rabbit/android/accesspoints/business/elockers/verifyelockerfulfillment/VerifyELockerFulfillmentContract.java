package com.amazon.rabbit.android.accesspoints.business.elockers.verifyelockerfulfillment;

import com.amazon.lastmile.itinerary.models.FulfillmentType;
import com.amazon.rabbit.android.accesspoints.data.elockers.ELockerReattemptOpenReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.presentgenericcontent.PresentGenericContentContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VerifyELockerFulfillmentContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0015\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0016J\u0012\u0010\u0017\u001a\u00060\u0005j\u0002`\u0006HÀ\u0003¢\u0006\u0002\b\u0018J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bHÀ\u0003¢\u0006\u0002\b\u001aJ\u000e\u0010\u001b\u001a\u00020\nHÀ\u0003¢\u0006\u0002\b\u001cJ7\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\t\u001a\u00020\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/verifyelockerfulfillment/VerifyELockerFulfillmentContract;", "", "scannableId", "", "fulfillmentType", "Lcom/amazon/lastmile/itinerary/models/FulfillmentType;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentType;", "eLockerReattemptOpenReason", "Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerReattemptOpenReason;", "primaryResources", "Lcom/amazon/rabbit/android/presentation/presentgenericcontent/PresentGenericContentContract;", "<init>", "(Ljava/lang/String;Lcom/amazon/lastmile/itinerary/models/FulfillmentType;Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerReattemptOpenReason;Lcom/amazon/rabbit/android/presentation/presentgenericcontent/PresentGenericContentContract;)V", "getScannableId$RabbitAndroidAccessPoints_release", "()Ljava/lang/String;", "getFulfillmentType$RabbitAndroidAccessPoints_release", "()Lcom/amazon/lastmile/itinerary/models/FulfillmentType;", "getELockerReattemptOpenReason$RabbitAndroidAccessPoints_release", "()Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerReattemptOpenReason;", "getPrimaryResources$RabbitAndroidAccessPoints_release", "()Lcom/amazon/rabbit/android/presentation/presentgenericcontent/PresentGenericContentContract;", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "component4", "component4$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VerifyELockerFulfillmentContract {
    private final ELockerReattemptOpenReason eLockerReattemptOpenReason;
    private final FulfillmentType fulfillmentType;
    private final PresentGenericContentContract primaryResources;
    private final String scannableId;

    public VerifyELockerFulfillmentContract(String scannableId, FulfillmentType fulfillmentType, ELockerReattemptOpenReason eLockerReattemptOpenReason, PresentGenericContentContract primaryResources) {
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(fulfillmentType, "fulfillmentType");
        Intrinsics.checkNotNullParameter(primaryResources, "primaryResources");
        this.scannableId = scannableId;
        this.fulfillmentType = fulfillmentType;
        this.eLockerReattemptOpenReason = eLockerReattemptOpenReason;
        this.primaryResources = primaryResources;
    }

    public static /* synthetic */ VerifyELockerFulfillmentContract copy$default(VerifyELockerFulfillmentContract verifyELockerFulfillmentContract, String str, FulfillmentType fulfillmentType, ELockerReattemptOpenReason eLockerReattemptOpenReason, PresentGenericContentContract presentGenericContentContract, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = verifyELockerFulfillmentContract.scannableId;
        }
        if ((i2 & 2) != 0) {
            fulfillmentType = verifyELockerFulfillmentContract.fulfillmentType;
        }
        if ((i2 & 4) != 0) {
            eLockerReattemptOpenReason = verifyELockerFulfillmentContract.eLockerReattemptOpenReason;
        }
        if ((i2 & 8) != 0) {
            presentGenericContentContract = verifyELockerFulfillmentContract.primaryResources;
        }
        return verifyELockerFulfillmentContract.copy(str, fulfillmentType, eLockerReattemptOpenReason, presentGenericContentContract);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
    public final FulfillmentType getFulfillmentType() {
        return this.fulfillmentType;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidAccessPoints_release, reason: from getter */
    public final ELockerReattemptOpenReason getELockerReattemptOpenReason() {
        return this.eLockerReattemptOpenReason;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidAccessPoints_release, reason: from getter */
    public final PresentGenericContentContract getPrimaryResources() {
        return this.primaryResources;
    }

    public final VerifyELockerFulfillmentContract copy(String scannableId, FulfillmentType fulfillmentType, ELockerReattemptOpenReason eLockerReattemptOpenReason, PresentGenericContentContract primaryResources) {
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(fulfillmentType, "fulfillmentType");
        Intrinsics.checkNotNullParameter(primaryResources, "primaryResources");
        return new VerifyELockerFulfillmentContract(scannableId, fulfillmentType, eLockerReattemptOpenReason, primaryResources);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerifyELockerFulfillmentContract)) {
            return false;
        }
        VerifyELockerFulfillmentContract verifyELockerFulfillmentContract = (VerifyELockerFulfillmentContract) other;
        return Intrinsics.areEqual(this.scannableId, verifyELockerFulfillmentContract.scannableId) && this.fulfillmentType == verifyELockerFulfillmentContract.fulfillmentType && this.eLockerReattemptOpenReason == verifyELockerFulfillmentContract.eLockerReattemptOpenReason && Intrinsics.areEqual(this.primaryResources, verifyELockerFulfillmentContract.primaryResources);
    }

    public final ELockerReattemptOpenReason getELockerReattemptOpenReason$RabbitAndroidAccessPoints_release() {
        return this.eLockerReattemptOpenReason;
    }

    public final FulfillmentType getFulfillmentType$RabbitAndroidAccessPoints_release() {
        return this.fulfillmentType;
    }

    public final PresentGenericContentContract getPrimaryResources$RabbitAndroidAccessPoints_release() {
        return this.primaryResources;
    }

    public final String getScannableId$RabbitAndroidAccessPoints_release() {
        return this.scannableId;
    }

    public int hashCode() {
        int iHashCode = (this.fulfillmentType.hashCode() + (this.scannableId.hashCode() * 31)) * 31;
        ELockerReattemptOpenReason eLockerReattemptOpenReason = this.eLockerReattemptOpenReason;
        return this.primaryResources.hashCode() + ((iHashCode + (eLockerReattemptOpenReason == null ? 0 : eLockerReattemptOpenReason.hashCode())) * 31);
    }

    public String toString() {
        return "VerifyELockerFulfillmentContract(scannableId=" + this.scannableId + ", fulfillmentType=" + this.fulfillmentType + ", eLockerReattemptOpenReason=" + this.eLockerReattemptOpenReason + ", primaryResources=" + this.primaryResources + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

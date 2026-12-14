package com.amazon.rabbit.android.accesspoints.presentation.scanlockercheckout;

import a.D$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import com.amazon.lastmile.itinerary.models.FulfillmentReason;
import com.amazon.lastmile.itinerary.models.bundles.FulfillmentBundle;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanLockerCheckoutContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u001c\u0010\u0002\u001a\u0018\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\b\u0012\u00060\fj\u0002`\r\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0016\u001a\u0018\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0003HÀ\u0003¢\u0006\u0002\b\u0017J\u000e\u0010\u0018\u001a\u00020\tHÀ\u0003¢\u0006\u0002\b\u0019J\u001a\u0010\u001a\u001a\u000e\u0012\b\u0012\u00060\fj\u0002`\r\u0018\u00010\u000bHÀ\u0003¢\u0006\u0002\b\u001bJI\u0010\u001c\u001a\u00020\u00002\u001e\b\u0002\u0010\u0002\u001a\u0018\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\b\u0012\u00060\fj\u0002`\r\u0018\u00010\u000bHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0007HÖ\u0081\u0004R*\u0010\u0002\u001a\u0018\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R \u0010\n\u001a\u000e\u0012\b\u0012\u00060\fj\u0002`\r\u0018\u00010\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutResult;", "", "reasonToScannableIds", "", "Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentReason;", "", "", "requiresReconciliation", "", "reconcilePackages", "", "Lcom/amazon/lastmile/itinerary/models/bundles/FulfillmentBundle;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentBundle;", "<init>", "(Ljava/util/Map;ZLjava/util/List;)V", "getReasonToScannableIds$RabbitAndroidAccessPoints_release", "()Ljava/util/Map;", "getRequiresReconciliation$RabbitAndroidAccessPoints_release", "()Z", "getReconcilePackages$RabbitAndroidAccessPoints_release", "()Ljava/util/List;", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanLockerCheckoutResult {
    private final Map<FulfillmentReason, Set<String>> reasonToScannableIds;
    private final List<FulfillmentBundle> reconcilePackages;
    private final boolean requiresReconciliation;

    /* JADX WARN: Multi-variable type inference failed */
    public ScanLockerCheckoutResult(Map<FulfillmentReason, ? extends Set<String>> reasonToScannableIds, boolean z2, List<FulfillmentBundle> list) {
        Intrinsics.checkNotNullParameter(reasonToScannableIds, "reasonToScannableIds");
        this.reasonToScannableIds = reasonToScannableIds;
        this.requiresReconciliation = z2;
        this.reconcilePackages = list;
    }

    public /* synthetic */ ScanLockerCheckoutResult(Map map, boolean z2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScanLockerCheckoutResult copy$default(ScanLockerCheckoutResult scanLockerCheckoutResult, Map map, boolean z2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = scanLockerCheckoutResult.reasonToScannableIds;
        }
        if ((i2 & 2) != 0) {
            z2 = scanLockerCheckoutResult.requiresReconciliation;
        }
        if ((i2 & 4) != 0) {
            list = scanLockerCheckoutResult.reconcilePackages;
        }
        return scanLockerCheckoutResult.copy(map, z2, list);
    }

    public final Map<FulfillmentReason, Set<String>> component1$RabbitAndroidAccessPoints_release() {
        return this.reasonToScannableIds;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
    public final boolean getRequiresReconciliation() {
        return this.requiresReconciliation;
    }

    public final List<FulfillmentBundle> component3$RabbitAndroidAccessPoints_release() {
        return this.reconcilePackages;
    }

    public final ScanLockerCheckoutResult copy(Map<FulfillmentReason, ? extends Set<String>> reasonToScannableIds, boolean requiresReconciliation, List<FulfillmentBundle> reconcilePackages) {
        Intrinsics.checkNotNullParameter(reasonToScannableIds, "reasonToScannableIds");
        return new ScanLockerCheckoutResult(reasonToScannableIds, requiresReconciliation, reconcilePackages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanLockerCheckoutResult)) {
            return false;
        }
        ScanLockerCheckoutResult scanLockerCheckoutResult = (ScanLockerCheckoutResult) other;
        return Intrinsics.areEqual(this.reasonToScannableIds, scanLockerCheckoutResult.reasonToScannableIds) && this.requiresReconciliation == scanLockerCheckoutResult.requiresReconciliation && Intrinsics.areEqual(this.reconcilePackages, scanLockerCheckoutResult.reconcilePackages);
    }

    public final Map<FulfillmentReason, Set<String>> getReasonToScannableIds$RabbitAndroidAccessPoints_release() {
        return this.reasonToScannableIds;
    }

    public final List<FulfillmentBundle> getReconcilePackages$RabbitAndroidAccessPoints_release() {
        return this.reconcilePackages;
    }

    public final boolean getRequiresReconciliation$RabbitAndroidAccessPoints_release() {
        return this.requiresReconciliation;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m(this.reasonToScannableIds.hashCode() * 31, 31, this.requiresReconciliation);
        List<FulfillmentBundle> list = this.reconcilePackages;
        return iM + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        Map<FulfillmentReason, Set<String>> map = this.reasonToScannableIds;
        boolean z2 = this.requiresReconciliation;
        List<FulfillmentBundle> list = this.reconcilePackages;
        StringBuilder sb = new StringBuilder("ScanLockerCheckoutResult(reasonToScannableIds=");
        sb.append(map);
        sb.append(", requiresReconciliation=");
        sb.append(z2);
        sb.append(", reconcilePackages=");
        return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

package com.amazon.flex.scheduling.instantoffers.reach;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.meridian.compose.select.PreviewsKt$$ExternalSyntheticLambda24;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationHealthEvaluator.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0014HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038F¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001e"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthReport;", "", "checks", "", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthCheck;", "<init>", "(Ljava/util/List;)V", "getChecks", "()Ljava/util/List;", "failingChecks", "getFailingChecks", "hasPendingChecks", "", "getHasPendingChecks", "()Z", "summary", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthSummary;", "getSummary", "()Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthSummary;", "statusDescription", "", "getStatusDescription", "()Ljava/lang/String;", "component1", "copy", "equals", "other", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LocationHealthReport {
    public static final int $stable = 8;
    private final List<LocationHealthCheck> checks;

    public LocationHealthReport(List<LocationHealthCheck> checks) {
        Intrinsics.checkNotNullParameter(checks, "checks");
        this.checks = checks;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence _get_statusDescription_$lambda$0(LocationHealthCheck it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Exif$$ExternalSyntheticOutline0.m(it.getId().getId(), "=", it.getStatus().getId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LocationHealthReport copy$default(LocationHealthReport locationHealthReport, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = locationHealthReport.checks;
        }
        return locationHealthReport.copy(list);
    }

    public final List<LocationHealthCheck> component1() {
        return this.checks;
    }

    public final LocationHealthReport copy(List<LocationHealthCheck> checks) {
        Intrinsics.checkNotNullParameter(checks, "checks");
        return new LocationHealthReport(checks);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LocationHealthReport) && Intrinsics.areEqual(this.checks, ((LocationHealthReport) other).checks);
    }

    public final List<LocationHealthCheck> getChecks() {
        return this.checks;
    }

    public final List<LocationHealthCheck> getFailingChecks() {
        List<LocationHealthCheck> list = this.checks;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((LocationHealthCheck) obj).getStatus() == LocationHealthStatus.FAILED) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean getHasPendingChecks() {
        List<LocationHealthCheck> list = this.checks;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((LocationHealthCheck) it.next()).getStatus() == LocationHealthStatus.PENDING) {
                return true;
            }
        }
        return false;
    }

    public final String getStatusDescription() {
        return CollectionsKt___CollectionsKt.joinToString$default(this.checks, ",", null, null, 0, null, new PreviewsKt$$ExternalSyntheticLambda24(2), 30, null);
    }

    public final LocationHealthSummary getSummary() {
        if (getFailingChecks().isEmpty()) {
            return getHasPendingChecks() ? LocationHealthSummary.Checking.INSTANCE : LocationHealthSummary.AllClear.INSTANCE;
        }
        return new LocationHealthSummary.Issues(getFailingChecks().size());
    }

    public int hashCode() {
        return this.checks.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("LocationHealthReport(checks=", CrashDetailKeys.CLOSED_PARENTHESIS, this.checks);
    }
}

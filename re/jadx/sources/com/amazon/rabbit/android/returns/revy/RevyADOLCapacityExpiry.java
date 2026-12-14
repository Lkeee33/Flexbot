package com.amazon.rabbit.android.returns.revy;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.motivation.utils.QueryValidator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RevyADOLCapacityExpiry.kt */
/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/returns/revy/RevyADOLCapacityExpiry;", "", "locationName", "", QueryValidator.TR_ID_PARAM, "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getLocationName", "()Ljava/lang/String;", "getTransportRequestIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RevyADOLCapacityExpiry {
    public static final int $stable = 8;
    private final String locationName;
    private final List<String> transportRequestIds;

    public RevyADOLCapacityExpiry(String locationName, List<String> transportRequestIds) {
        Intrinsics.checkNotNullParameter(locationName, "locationName");
        Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
        this.locationName = locationName;
        this.transportRequestIds = transportRequestIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RevyADOLCapacityExpiry copy$default(RevyADOLCapacityExpiry revyADOLCapacityExpiry, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = revyADOLCapacityExpiry.locationName;
        }
        if ((i2 & 2) != 0) {
            list = revyADOLCapacityExpiry.transportRequestIds;
        }
        return revyADOLCapacityExpiry.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLocationName() {
        return this.locationName;
    }

    public final List<String> component2() {
        return this.transportRequestIds;
    }

    public final RevyADOLCapacityExpiry copy(String locationName, List<String> transportRequestIds) {
        Intrinsics.checkNotNullParameter(locationName, "locationName");
        Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
        return new RevyADOLCapacityExpiry(locationName, transportRequestIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RevyADOLCapacityExpiry)) {
            return false;
        }
        RevyADOLCapacityExpiry revyADOLCapacityExpiry = (RevyADOLCapacityExpiry) other;
        return Intrinsics.areEqual(this.locationName, revyADOLCapacityExpiry.locationName) && Intrinsics.areEqual(this.transportRequestIds, revyADOLCapacityExpiry.transportRequestIds);
    }

    public final String getLocationName() {
        return this.locationName;
    }

    public final List<String> getTransportRequestIds() {
        return this.transportRequestIds;
    }

    public int hashCode() {
        return this.transportRequestIds.hashCode() + (this.locationName.hashCode() * 31);
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("RevyADOLCapacityExpiry(locationName=", this.locationName, ", transportRequestIds=", CrashDetailKeys.CLOSED_PARENTHESIS, this.transportRequestIds);
    }
}

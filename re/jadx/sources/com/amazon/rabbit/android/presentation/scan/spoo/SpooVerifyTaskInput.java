package com.amazon.rabbit.android.presentation.scan.spoo;

import a.B$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.accesscommontypes.DeviceSetting$Builder$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitjj.locationProvider.LocationFusionMetricConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpooVerifyTaskHandler.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J=\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyTaskInput;", "", "trIdsToScan", "", "", "stopId", LocationFusionMetricConstants.KEY_SUBSTOP_IDS, "spooVerifyTaskListener", "Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyTaskListener;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyTaskListener;)V", "getTrIdsToScan", "()Ljava/util/List;", "getStopId", "()Ljava/lang/String;", "getSubstopIds", "getSpooVerifyTaskListener", "()Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyTaskListener;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SpooVerifyTaskInput {
    public static final int $stable = 8;
    private final SpooVerifyTaskListener spooVerifyTaskListener;
    private final String stopId;
    private final List<String> substopIds;
    private final List<String> trIdsToScan;

    public SpooVerifyTaskInput(List<String> trIdsToScan, String stopId, List<String> substopIds, SpooVerifyTaskListener spooVerifyTaskListener) {
        Intrinsics.checkNotNullParameter(trIdsToScan, "trIdsToScan");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(substopIds, "substopIds");
        Intrinsics.checkNotNullParameter(spooVerifyTaskListener, "spooVerifyTaskListener");
        this.trIdsToScan = trIdsToScan;
        this.stopId = stopId;
        this.substopIds = substopIds;
        this.spooVerifyTaskListener = spooVerifyTaskListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpooVerifyTaskInput copy$default(SpooVerifyTaskInput spooVerifyTaskInput, List list, String str, List list2, SpooVerifyTaskListener spooVerifyTaskListener, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = spooVerifyTaskInput.trIdsToScan;
        }
        if ((i2 & 2) != 0) {
            str = spooVerifyTaskInput.stopId;
        }
        if ((i2 & 4) != 0) {
            list2 = spooVerifyTaskInput.substopIds;
        }
        if ((i2 & 8) != 0) {
            spooVerifyTaskListener = spooVerifyTaskInput.spooVerifyTaskListener;
        }
        return spooVerifyTaskInput.copy(list, str, list2, spooVerifyTaskListener);
    }

    public final List<String> component1() {
        return this.trIdsToScan;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    public final List<String> component3() {
        return this.substopIds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SpooVerifyTaskListener getSpooVerifyTaskListener() {
        return this.spooVerifyTaskListener;
    }

    public final SpooVerifyTaskInput copy(List<String> trIdsToScan, String stopId, List<String> substopIds, SpooVerifyTaskListener spooVerifyTaskListener) {
        Intrinsics.checkNotNullParameter(trIdsToScan, "trIdsToScan");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(substopIds, "substopIds");
        Intrinsics.checkNotNullParameter(spooVerifyTaskListener, "spooVerifyTaskListener");
        return new SpooVerifyTaskInput(trIdsToScan, stopId, substopIds, spooVerifyTaskListener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpooVerifyTaskInput)) {
            return false;
        }
        SpooVerifyTaskInput spooVerifyTaskInput = (SpooVerifyTaskInput) other;
        return Intrinsics.areEqual(this.trIdsToScan, spooVerifyTaskInput.trIdsToScan) && Intrinsics.areEqual(this.stopId, spooVerifyTaskInput.stopId) && Intrinsics.areEqual(this.substopIds, spooVerifyTaskInput.substopIds) && Intrinsics.areEqual(this.spooVerifyTaskListener, spooVerifyTaskInput.spooVerifyTaskListener);
    }

    public final SpooVerifyTaskListener getSpooVerifyTaskListener() {
        return this.spooVerifyTaskListener;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final List<String> getSubstopIds() {
        return this.substopIds;
    }

    public final List<String> getTrIdsToScan() {
        return this.trIdsToScan;
    }

    public int hashCode() {
        return this.spooVerifyTaskListener.hashCode() + B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.trIdsToScan.hashCode() * 31, 31, this.stopId), 31, this.substopIds);
    }

    public String toString() {
        List<String> list = this.trIdsToScan;
        String str = this.stopId;
        List<String> list2 = this.substopIds;
        SpooVerifyTaskListener spooVerifyTaskListener = this.spooVerifyTaskListener;
        StringBuilder sbM = DeviceSetting$Builder$$ExternalSyntheticOutline0.m("SpooVerifyTaskInput(trIdsToScan=", ", stopId=", str, ", substopIds=", list);
        sbM.append(list2);
        sbM.append(", spooVerifyTaskListener=");
        sbM.append(spooVerifyTaskListener);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}

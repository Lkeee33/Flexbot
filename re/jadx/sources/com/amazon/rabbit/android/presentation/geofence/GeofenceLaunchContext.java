package com.amazon.rabbit.android.presentation.geofence;

import a.D$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeofenceEnforcementMetric.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0081\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/presentation/geofence/GeofenceLaunchContext;", "", "actionSource", "", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getActionSource", "()Ljava/lang/String;", "getTrIds", "()Ljava/util/List;", "getScannableIds", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GeofenceLaunchContext {
    private final String actionSource;
    private final List<String> scannableIds;
    private final List<String> trIds;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: GeofenceEnforcementMetric.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/geofence/GeofenceLaunchContext$Companion;", "", "<init>", "()V", "fromBundle", "Lcom/amazon/rabbit/android/presentation/geofence/GeofenceLaunchContext;", "bundle", "Landroid/os/Bundle;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GeofenceLaunchContext fromBundle(Bundle bundle) {
            return new GeofenceLaunchContext(bundle != null ? bundle.getString(GeofenceBaseFragment.GEOFENCE_FRAGMENT_ACTION_SOURCE) : null, bundle != null ? bundle.getStringArrayList(GeofenceBaseFragment.GEOFENCE_FRAGMENT_TR_IDS) : null, bundle != null ? bundle.getStringArrayList(GeofenceBaseFragment.GEOFENCE_FRAGMENT_SCANNABLE_IDS) : null);
        }
    }

    public GeofenceLaunchContext() {
        this(null, null, null, 7, null);
    }

    public GeofenceLaunchContext(String str, List<String> list, List<String> list2) {
        this.actionSource = str;
        this.trIds = list;
        this.scannableIds = list2;
    }

    public /* synthetic */ GeofenceLaunchContext(String str, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : list, (i2 & 4) != 0 ? null : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GeofenceLaunchContext copy$default(GeofenceLaunchContext geofenceLaunchContext, String str, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = geofenceLaunchContext.actionSource;
        }
        if ((i2 & 2) != 0) {
            list = geofenceLaunchContext.trIds;
        }
        if ((i2 & 4) != 0) {
            list2 = geofenceLaunchContext.scannableIds;
        }
        return geofenceLaunchContext.copy(str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActionSource() {
        return this.actionSource;
    }

    public final List<String> component2() {
        return this.trIds;
    }

    public final List<String> component3() {
        return this.scannableIds;
    }

    public final GeofenceLaunchContext copy(String actionSource, List<String> trIds, List<String> scannableIds) {
        return new GeofenceLaunchContext(actionSource, trIds, scannableIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeofenceLaunchContext)) {
            return false;
        }
        GeofenceLaunchContext geofenceLaunchContext = (GeofenceLaunchContext) other;
        return Intrinsics.areEqual(this.actionSource, geofenceLaunchContext.actionSource) && Intrinsics.areEqual(this.trIds, geofenceLaunchContext.trIds) && Intrinsics.areEqual(this.scannableIds, geofenceLaunchContext.scannableIds);
    }

    public final String getActionSource() {
        return this.actionSource;
    }

    public final List<String> getScannableIds() {
        return this.scannableIds;
    }

    public final List<String> getTrIds() {
        return this.trIds;
    }

    public int hashCode() {
        String str = this.actionSource;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.trIds;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.scannableIds;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        String str = this.actionSource;
        List<String> list = this.trIds;
        return D$$ExternalSyntheticOutline0.m(V$$ExternalSyntheticOutline0.m("GeofenceLaunchContext(actionSource=", str, ", trIds=", ", scannableIds=", list), this.scannableIds, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

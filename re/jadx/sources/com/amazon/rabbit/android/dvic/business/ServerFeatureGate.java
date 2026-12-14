package com.amazon.rabbit.android.dvic.business;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.common.constants.DVICStateMachineParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServerFeatureGate.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\r\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/ServerFeatureGate;", "", "enabledFeatures", "", "", DVICStateMachineParams.DEPENDENT_INSPECTION_IDS, "hasVippData", "", "<init>", "(Ljava/util/List;Ljava/util/List;Z)V", "getHasVippData", "()Z", "isUsingPostTripAvi", "isAviScanPresent", "vippEnabled", "getVippEnabled", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ServerFeatureGate {
    public static final int $stable = 8;
    private final List<String> dependentInspectionIds;
    private final List<String> enabledFeatures;
    private final boolean hasVippData;

    public ServerFeatureGate(List<String> enabledFeatures, List<String> dependentInspectionIds, boolean z2) {
        Intrinsics.checkNotNullParameter(enabledFeatures, "enabledFeatures");
        Intrinsics.checkNotNullParameter(dependentInspectionIds, "dependentInspectionIds");
        this.enabledFeatures = enabledFeatures;
        this.dependentInspectionIds = dependentInspectionIds;
        this.hasVippData = z2;
    }

    public /* synthetic */ ServerFeatureGate(List list, List list2, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, (i2 & 4) != 0 ? false : z2);
    }

    public final boolean getHasVippData() {
        return this.hasVippData;
    }

    public final boolean getVippEnabled() {
        return this.enabledFeatures.contains("VIPP");
    }

    public final boolean isAviScanPresent() {
        return !this.dependentInspectionIds.isEmpty();
    }

    public final boolean isUsingPostTripAvi() {
        return this.enabledFeatures.contains("POST_TRIP_AVI");
    }
}

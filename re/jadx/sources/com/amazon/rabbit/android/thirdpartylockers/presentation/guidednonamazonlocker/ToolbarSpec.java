package com.amazon.rabbit.android.thirdpartylockers.presentation.guidednonamazonlocker;

import androidx.annotation.StringRes;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.stops.model.StopType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.stops.DeliveryActivity;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuidedNonAmazonLockerToolbarHelper.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0014J>\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\nHÖ\u0081\u0004J\n\u0010 \u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/ToolbarSpec;", "", "step", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/WorkflowStep;", DeliveryActivity.STOP_TYPE, "Lcom/amazon/rabbit/android/data/stops/model/StopType;", "hiddenRecoverTags", "", "", "titleOverrideRes", "", "<init>", "(Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/WorkflowStep;Lcom/amazon/rabbit/android/data/stops/model/StopType;Ljava/util/Set;Ljava/lang/Integer;)V", "getStep", "()Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/WorkflowStep;", "getStopType", "()Lcom/amazon/rabbit/android/data/stops/model/StopType;", "getHiddenRecoverTags", "()Ljava/util/Set;", "getTitleOverrideRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/WorkflowStep;Lcom/amazon/rabbit/android/data/stops/model/StopType;Ljava/util/Set;Ljava/lang/Integer;)Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/ToolbarSpec;", "equals", "", "other", "hashCode", "toString", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ToolbarSpec {
    private final Set<String> hiddenRecoverTags;
    private final WorkflowStep step;
    private final StopType stopType;
    private final Integer titleOverrideRes;

    public ToolbarSpec(WorkflowStep step, StopType stopType, Set<String> hiddenRecoverTags, @StringRes Integer num) {
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        Intrinsics.checkNotNullParameter(hiddenRecoverTags, "hiddenRecoverTags");
        this.step = step;
        this.stopType = stopType;
        this.hiddenRecoverTags = hiddenRecoverTags;
        this.titleOverrideRes = num;
    }

    public /* synthetic */ ToolbarSpec(WorkflowStep workflowStep, StopType stopType, Set set, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(workflowStep, stopType, (i2 & 4) != 0 ? SetsKt__SetsKt.emptySet() : set, (i2 & 8) != 0 ? null : num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ToolbarSpec copy$default(ToolbarSpec toolbarSpec, WorkflowStep workflowStep, StopType stopType, Set set, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            workflowStep = toolbarSpec.step;
        }
        if ((i2 & 2) != 0) {
            stopType = toolbarSpec.stopType;
        }
        if ((i2 & 4) != 0) {
            set = toolbarSpec.hiddenRecoverTags;
        }
        if ((i2 & 8) != 0) {
            num = toolbarSpec.titleOverrideRes;
        }
        return toolbarSpec.copy(workflowStep, stopType, set, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WorkflowStep getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StopType getStopType() {
        return this.stopType;
    }

    public final Set<String> component3() {
        return this.hiddenRecoverTags;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getTitleOverrideRes() {
        return this.titleOverrideRes;
    }

    public final ToolbarSpec copy(WorkflowStep step, StopType stopType, Set<String> hiddenRecoverTags, @StringRes Integer titleOverrideRes) {
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        Intrinsics.checkNotNullParameter(hiddenRecoverTags, "hiddenRecoverTags");
        return new ToolbarSpec(step, stopType, hiddenRecoverTags, titleOverrideRes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToolbarSpec)) {
            return false;
        }
        ToolbarSpec toolbarSpec = (ToolbarSpec) other;
        return this.step == toolbarSpec.step && this.stopType == toolbarSpec.stopType && Intrinsics.areEqual(this.hiddenRecoverTags, toolbarSpec.hiddenRecoverTags) && Intrinsics.areEqual(this.titleOverrideRes, toolbarSpec.titleOverrideRes);
    }

    public final Set<String> getHiddenRecoverTags() {
        return this.hiddenRecoverTags;
    }

    public final WorkflowStep getStep() {
        return this.step;
    }

    public final StopType getStopType() {
        return this.stopType;
    }

    public final Integer getTitleOverrideRes() {
        return this.titleOverrideRes;
    }

    public int hashCode() {
        int iM = FtsTableInfo$$ExternalSyntheticOutline0.m(this.hiddenRecoverTags, (this.stopType.hashCode() + (this.step.hashCode() * 31)) * 31, 31);
        Integer num = this.titleOverrideRes;
        return iM + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "ToolbarSpec(step=" + this.step + ", stopType=" + this.stopType + ", hiddenRecoverTags=" + this.hiddenRecoverTags + ", titleOverrideRes=" + this.titleOverrideRes + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

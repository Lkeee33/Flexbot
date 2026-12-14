package com.amazon.rabbit.android.shared.workflowblocker;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.guidance.carousel.bric.views.ViewGuidanceCarouselImageHelperKt;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FullscreenWorkflowBlockerInput.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003JH\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/android/shared/workflowblocker/FullscreenWorkflowBlockerInput;", "", "titleResourceId", "", "subtitleResourceId", ViewGuidanceCarouselImageHelperKt.RESOURCE_DEF_TYPE_DRAWABLE, "instructionResourceIds", "", "refreshable", "", "<init>", "(ILjava/lang/Integer;ILjava/util/List;Z)V", "getTitleResourceId", "()I", "getSubtitleResourceId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDrawable", "getInstructionResourceIds", "()Ljava/util/List;", "getRefreshable", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "(ILjava/lang/Integer;ILjava/util/List;Z)Lcom/amazon/rabbit/android/shared/workflowblocker/FullscreenWorkflowBlockerInput;", "equals", "other", "hashCode", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FullscreenWorkflowBlockerInput {
    public static final int $stable = 8;
    private final int drawable;
    private final List<Integer> instructionResourceIds;
    private final boolean refreshable;
    private final Integer subtitleResourceId;
    private final int titleResourceId;

    public FullscreenWorkflowBlockerInput(int i2, Integer num, int i3, List<Integer> instructionResourceIds, boolean z2) {
        Intrinsics.checkNotNullParameter(instructionResourceIds, "instructionResourceIds");
        this.titleResourceId = i2;
        this.subtitleResourceId = num;
        this.drawable = i3;
        this.instructionResourceIds = instructionResourceIds;
        this.refreshable = z2;
    }

    public /* synthetic */ FullscreenWorkflowBlockerInput(int i2, Integer num, int i3, List list, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, num, i3, list, (i4 & 16) != 0 ? false : z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FullscreenWorkflowBlockerInput copy$default(FullscreenWorkflowBlockerInput fullscreenWorkflowBlockerInput, int i2, Integer num, int i3, List list, boolean z2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = fullscreenWorkflowBlockerInput.titleResourceId;
        }
        if ((i4 & 2) != 0) {
            num = fullscreenWorkflowBlockerInput.subtitleResourceId;
        }
        if ((i4 & 4) != 0) {
            i3 = fullscreenWorkflowBlockerInput.drawable;
        }
        if ((i4 & 8) != 0) {
            list = fullscreenWorkflowBlockerInput.instructionResourceIds;
        }
        if ((i4 & 16) != 0) {
            z2 = fullscreenWorkflowBlockerInput.refreshable;
        }
        boolean z3 = z2;
        int i5 = i3;
        return fullscreenWorkflowBlockerInput.copy(i2, num, i5, list, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTitleResourceId() {
        return this.titleResourceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getSubtitleResourceId() {
        return this.subtitleResourceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDrawable() {
        return this.drawable;
    }

    public final List<Integer> component4() {
        return this.instructionResourceIds;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getRefreshable() {
        return this.refreshable;
    }

    public final FullscreenWorkflowBlockerInput copy(int titleResourceId, Integer subtitleResourceId, int drawable, List<Integer> instructionResourceIds, boolean refreshable) {
        Intrinsics.checkNotNullParameter(instructionResourceIds, "instructionResourceIds");
        return new FullscreenWorkflowBlockerInput(titleResourceId, subtitleResourceId, drawable, instructionResourceIds, refreshable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FullscreenWorkflowBlockerInput)) {
            return false;
        }
        FullscreenWorkflowBlockerInput fullscreenWorkflowBlockerInput = (FullscreenWorkflowBlockerInput) other;
        return this.titleResourceId == fullscreenWorkflowBlockerInput.titleResourceId && Intrinsics.areEqual(this.subtitleResourceId, fullscreenWorkflowBlockerInput.subtitleResourceId) && this.drawable == fullscreenWorkflowBlockerInput.drawable && Intrinsics.areEqual(this.instructionResourceIds, fullscreenWorkflowBlockerInput.instructionResourceIds) && this.refreshable == fullscreenWorkflowBlockerInput.refreshable;
    }

    public final int getDrawable() {
        return this.drawable;
    }

    public final List<Integer> getInstructionResourceIds() {
        return this.instructionResourceIds;
    }

    public final boolean getRefreshable() {
        return this.refreshable;
    }

    public final Integer getSubtitleResourceId() {
        return this.subtitleResourceId;
    }

    public final int getTitleResourceId() {
        return this.titleResourceId;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.titleResourceId) * 31;
        Integer num = this.subtitleResourceId;
        return Boolean.hashCode(this.refreshable) + B$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.drawable, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31), 31, this.instructionResourceIds);
    }

    public String toString() {
        int i2 = this.titleResourceId;
        Integer num = this.subtitleResourceId;
        int i3 = this.drawable;
        List<Integer> list = this.instructionResourceIds;
        boolean z2 = this.refreshable;
        StringBuilder sb = new StringBuilder("FullscreenWorkflowBlockerInput(titleResourceId=");
        sb.append(i2);
        sb.append(", subtitleResourceId=");
        sb.append(num);
        sb.append(", drawable=");
        sb.append(i3);
        sb.append(", instructionResourceIds=");
        sb.append(list);
        sb.append(", refreshable=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

package com.amazon.flex.scheduling.offers.common.model;

import a.F$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PillContentModel.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJF\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0012\u0010\u000eR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0013\u0010\u000e¨\u0006 "}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/model/PillContentModel;", "", "label", "", "textColorRes", "", "backgroundColorRes", "pillIcon", "pillIconTint", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/Integer;Ljava/lang/Integer;)V", "getLabel", "()Ljava/lang/String;", "getTextColorRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBackgroundColorRes", "()I", "getPillIcon", "getPillIconTint", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/Integer;Ljava/lang/Integer;)Lcom/amazon/flex/scheduling/offers/common/model/PillContentModel;", "equals", "", "other", "hashCode", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PillContentModel {
    public static final int $stable = 0;
    private final int backgroundColorRes;
    private final String label;
    private final Integer pillIcon;
    private final Integer pillIconTint;
    private final Integer textColorRes;

    public PillContentModel(String label, Integer num, int i2, Integer num2, Integer num3) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
        this.textColorRes = num;
        this.backgroundColorRes = i2;
        this.pillIcon = num2;
        this.pillIconTint = num3;
    }

    public /* synthetic */ PillContentModel(String str, Integer num, int i2, Integer num2, Integer num3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : num, i2, (i3 & 8) != 0 ? null : num2, (i3 & 16) != 0 ? null : num3);
    }

    public static /* synthetic */ PillContentModel copy$default(PillContentModel pillContentModel, String str, Integer num, int i2, Integer num2, Integer num3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = pillContentModel.label;
        }
        if ((i3 & 2) != 0) {
            num = pillContentModel.textColorRes;
        }
        if ((i3 & 4) != 0) {
            i2 = pillContentModel.backgroundColorRes;
        }
        if ((i3 & 8) != 0) {
            num2 = pillContentModel.pillIcon;
        }
        if ((i3 & 16) != 0) {
            num3 = pillContentModel.pillIconTint;
        }
        Integer num4 = num3;
        int i4 = i2;
        return pillContentModel.copy(str, num, i4, num2, num4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getTextColorRes() {
        return this.textColorRes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBackgroundColorRes() {
        return this.backgroundColorRes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getPillIcon() {
        return this.pillIcon;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getPillIconTint() {
        return this.pillIconTint;
    }

    public final PillContentModel copy(String label, Integer textColorRes, int backgroundColorRes, Integer pillIcon, Integer pillIconTint) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new PillContentModel(label, textColorRes, backgroundColorRes, pillIcon, pillIconTint);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PillContentModel)) {
            return false;
        }
        PillContentModel pillContentModel = (PillContentModel) other;
        return Intrinsics.areEqual(this.label, pillContentModel.label) && Intrinsics.areEqual(this.textColorRes, pillContentModel.textColorRes) && this.backgroundColorRes == pillContentModel.backgroundColorRes && Intrinsics.areEqual(this.pillIcon, pillContentModel.pillIcon) && Intrinsics.areEqual(this.pillIconTint, pillContentModel.pillIconTint);
    }

    public final int getBackgroundColorRes() {
        return this.backgroundColorRes;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Integer getPillIcon() {
        return this.pillIcon;
    }

    public final Integer getPillIconTint() {
        return this.pillIconTint;
    }

    public final Integer getTextColorRes() {
        return this.textColorRes;
    }

    public int hashCode() {
        int iHashCode = this.label.hashCode() * 31;
        Integer num = this.textColorRes;
        int iM = F$$ExternalSyntheticOutline0.m(this.backgroundColorRes, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31);
        Integer num2 = this.pillIcon;
        int iHashCode2 = (iM + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.pillIconTint;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        String str = this.label;
        Integer num = this.textColorRes;
        int i2 = this.backgroundColorRes;
        Integer num2 = this.pillIcon;
        Integer num3 = this.pillIconTint;
        StringBuilder sb = new StringBuilder("PillContentModel(label=");
        sb.append(str);
        sb.append(", textColorRes=");
        sb.append(num);
        sb.append(", backgroundColorRes=");
        sb.append(i2);
        sb.append(", pillIcon=");
        sb.append(num2);
        sb.append(", pillIconTint=");
        return Transition$$ExternalSyntheticLambda2.m(sb, num3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

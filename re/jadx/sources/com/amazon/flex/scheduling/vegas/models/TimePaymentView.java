package com.amazon.flex.scheduling.vegas.models;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VegasModels.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006#"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/models/TimePaymentView;", "Lcom/amazon/flex/scheduling/vegas/models/ContainerView;", "leftPrimaryLabel", "", "leftSecondaryLabel", "leftTertiaryLabel", "rightPrimaryLabel", "rightSecondaryLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLeftPrimaryLabel", "()Ljava/lang/String;", "setLeftPrimaryLabel", "(Ljava/lang/String;)V", "getLeftSecondaryLabel", "setLeftSecondaryLabel", "getLeftTertiaryLabel", "setLeftTertiaryLabel", "getRightPrimaryLabel", "setRightPrimaryLabel", "getRightSecondaryLabel", "setRightSecondaryLabel", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TimePaymentView implements ContainerView {
    public static final int $stable = 8;
    private String leftPrimaryLabel;
    private String leftSecondaryLabel;
    private String leftTertiaryLabel;
    private String rightPrimaryLabel;
    private String rightSecondaryLabel;

    public TimePaymentView() {
        this(null, null, null, null, null, 31, null);
    }

    public TimePaymentView(String str, String str2, String str3, String str4, String str5) {
        this.leftPrimaryLabel = str;
        this.leftSecondaryLabel = str2;
        this.leftTertiaryLabel = str3;
        this.rightPrimaryLabel = str4;
        this.rightSecondaryLabel = str5;
    }

    public /* synthetic */ TimePaymentView(String str, String str2, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5);
    }

    public static /* synthetic */ TimePaymentView copy$default(TimePaymentView timePaymentView, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = timePaymentView.leftPrimaryLabel;
        }
        if ((i2 & 2) != 0) {
            str2 = timePaymentView.leftSecondaryLabel;
        }
        if ((i2 & 4) != 0) {
            str3 = timePaymentView.leftTertiaryLabel;
        }
        if ((i2 & 8) != 0) {
            str4 = timePaymentView.rightPrimaryLabel;
        }
        if ((i2 & 16) != 0) {
            str5 = timePaymentView.rightSecondaryLabel;
        }
        String str6 = str5;
        String str7 = str3;
        return timePaymentView.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLeftPrimaryLabel() {
        return this.leftPrimaryLabel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLeftSecondaryLabel() {
        return this.leftSecondaryLabel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLeftTertiaryLabel() {
        return this.leftTertiaryLabel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRightPrimaryLabel() {
        return this.rightPrimaryLabel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRightSecondaryLabel() {
        return this.rightSecondaryLabel;
    }

    public final TimePaymentView copy(String leftPrimaryLabel, String leftSecondaryLabel, String leftTertiaryLabel, String rightPrimaryLabel, String rightSecondaryLabel) {
        return new TimePaymentView(leftPrimaryLabel, leftSecondaryLabel, leftTertiaryLabel, rightPrimaryLabel, rightSecondaryLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimePaymentView)) {
            return false;
        }
        TimePaymentView timePaymentView = (TimePaymentView) other;
        return Intrinsics.areEqual(this.leftPrimaryLabel, timePaymentView.leftPrimaryLabel) && Intrinsics.areEqual(this.leftSecondaryLabel, timePaymentView.leftSecondaryLabel) && Intrinsics.areEqual(this.leftTertiaryLabel, timePaymentView.leftTertiaryLabel) && Intrinsics.areEqual(this.rightPrimaryLabel, timePaymentView.rightPrimaryLabel) && Intrinsics.areEqual(this.rightSecondaryLabel, timePaymentView.rightSecondaryLabel);
    }

    public final String getLeftPrimaryLabel() {
        return this.leftPrimaryLabel;
    }

    public final String getLeftSecondaryLabel() {
        return this.leftSecondaryLabel;
    }

    public final String getLeftTertiaryLabel() {
        return this.leftTertiaryLabel;
    }

    public final String getRightPrimaryLabel() {
        return this.rightPrimaryLabel;
    }

    public final String getRightSecondaryLabel() {
        return this.rightSecondaryLabel;
    }

    public int hashCode() {
        String str = this.leftPrimaryLabel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.leftSecondaryLabel;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.leftTertiaryLabel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rightPrimaryLabel;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.rightSecondaryLabel;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setLeftPrimaryLabel(String str) {
        this.leftPrimaryLabel = str;
    }

    public final void setLeftSecondaryLabel(String str) {
        this.leftSecondaryLabel = str;
    }

    public final void setLeftTertiaryLabel(String str) {
        this.leftTertiaryLabel = str;
    }

    public final void setRightPrimaryLabel(String str) {
        this.rightPrimaryLabel = str;
    }

    public final void setRightSecondaryLabel(String str) {
        this.rightSecondaryLabel = str;
    }

    public String toString() {
        String str = this.leftPrimaryLabel;
        String str2 = this.leftSecondaryLabel;
        String str3 = this.leftTertiaryLabel;
        String str4 = this.rightPrimaryLabel;
        String str5 = this.rightSecondaryLabel;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("TimePaymentView(leftPrimaryLabel=", str, ", leftSecondaryLabel=", str2, ", leftTertiaryLabel=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", rightPrimaryLabel=", str4, ", rightSecondaryLabel=");
        return G$$ExternalSyntheticOutline0.m(sbM, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

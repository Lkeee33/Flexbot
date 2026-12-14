package com.amazon.flex.scheduling.vegas.models;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VegasModels.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/models/LabelAndAlertModel;", "Lcom/amazon/flex/scheduling/vegas/models/ContainerView;", "leftPrimaryLabel", "", "imageName", "rightPrimaryLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLeftPrimaryLabel", "()Ljava/lang/String;", "setLeftPrimaryLabel", "(Ljava/lang/String;)V", "getImageName", "setImageName", "getRightPrimaryLabel", "setRightPrimaryLabel", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LabelAndAlertModel implements ContainerView {
    public static final int $stable = 8;
    private String imageName;
    private String leftPrimaryLabel;
    private String rightPrimaryLabel;

    public LabelAndAlertModel(String leftPrimaryLabel, String str, String str2) {
        Intrinsics.checkNotNullParameter(leftPrimaryLabel, "leftPrimaryLabel");
        this.leftPrimaryLabel = leftPrimaryLabel;
        this.imageName = str;
        this.rightPrimaryLabel = str2;
    }

    public /* synthetic */ LabelAndAlertModel(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ LabelAndAlertModel copy$default(LabelAndAlertModel labelAndAlertModel, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = labelAndAlertModel.leftPrimaryLabel;
        }
        if ((i2 & 2) != 0) {
            str2 = labelAndAlertModel.imageName;
        }
        if ((i2 & 4) != 0) {
            str3 = labelAndAlertModel.rightPrimaryLabel;
        }
        return labelAndAlertModel.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLeftPrimaryLabel() {
        return this.leftPrimaryLabel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImageName() {
        return this.imageName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRightPrimaryLabel() {
        return this.rightPrimaryLabel;
    }

    public final LabelAndAlertModel copy(String leftPrimaryLabel, String imageName, String rightPrimaryLabel) {
        Intrinsics.checkNotNullParameter(leftPrimaryLabel, "leftPrimaryLabel");
        return new LabelAndAlertModel(leftPrimaryLabel, imageName, rightPrimaryLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LabelAndAlertModel)) {
            return false;
        }
        LabelAndAlertModel labelAndAlertModel = (LabelAndAlertModel) other;
        return Intrinsics.areEqual(this.leftPrimaryLabel, labelAndAlertModel.leftPrimaryLabel) && Intrinsics.areEqual(this.imageName, labelAndAlertModel.imageName) && Intrinsics.areEqual(this.rightPrimaryLabel, labelAndAlertModel.rightPrimaryLabel);
    }

    public final String getImageName() {
        return this.imageName;
    }

    public final String getLeftPrimaryLabel() {
        return this.leftPrimaryLabel;
    }

    public final String getRightPrimaryLabel() {
        return this.rightPrimaryLabel;
    }

    public int hashCode() {
        int iHashCode = this.leftPrimaryLabel.hashCode() * 31;
        String str = this.imageName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.rightPrimaryLabel;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setImageName(String str) {
        this.imageName = str;
    }

    public final void setLeftPrimaryLabel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.leftPrimaryLabel = str;
    }

    public final void setRightPrimaryLabel(String str) {
        this.rightPrimaryLabel = str;
    }

    public String toString() {
        String str = this.leftPrimaryLabel;
        String str2 = this.imageName;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("LabelAndAlertModel(leftPrimaryLabel=", str, ", imageName=", str2, ", rightPrimaryLabel="), this.rightPrimaryLabel, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

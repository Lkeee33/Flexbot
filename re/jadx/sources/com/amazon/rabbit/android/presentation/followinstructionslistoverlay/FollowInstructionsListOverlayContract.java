package com.amazon.rabbit.android.presentation.followinstructionslistoverlay;

import a.B$$ExternalSyntheticOutline0;
import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FollowInstructionsListOverlayContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003JO\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayContract;", "", "title", "", "heading", "steps", "", "stepsType", "Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayStepsType;", "buttonTitle", "secondaryButtonTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayStepsType;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getHeading", "getSteps", "()Ljava/util/List;", "getStepsType", "()Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayStepsType;", "getButtonTitle", "getSecondaryButtonTitle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FollowInstructionsListOverlayContract {
    public static final int $stable = 8;
    private final String buttonTitle;
    private final String heading;
    private final String secondaryButtonTitle;
    private final List<String> steps;
    private final FollowInstructionsListOverlayStepsType stepsType;
    private final String title;

    public FollowInstructionsListOverlayContract(String title, String heading, List<String> steps, FollowInstructionsListOverlayStepsType stepsType, String str, String str2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(steps, "steps");
        Intrinsics.checkNotNullParameter(stepsType, "stepsType");
        this.title = title;
        this.heading = heading;
        this.steps = steps;
        this.stepsType = stepsType;
        this.buttonTitle = str;
        this.secondaryButtonTitle = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FollowInstructionsListOverlayContract copy$default(FollowInstructionsListOverlayContract followInstructionsListOverlayContract, String str, String str2, List list, FollowInstructionsListOverlayStepsType followInstructionsListOverlayStepsType, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = followInstructionsListOverlayContract.title;
        }
        if ((i2 & 2) != 0) {
            str2 = followInstructionsListOverlayContract.heading;
        }
        if ((i2 & 4) != 0) {
            list = followInstructionsListOverlayContract.steps;
        }
        if ((i2 & 8) != 0) {
            followInstructionsListOverlayStepsType = followInstructionsListOverlayContract.stepsType;
        }
        if ((i2 & 16) != 0) {
            str3 = followInstructionsListOverlayContract.buttonTitle;
        }
        if ((i2 & 32) != 0) {
            str4 = followInstructionsListOverlayContract.secondaryButtonTitle;
        }
        String str5 = str3;
        String str6 = str4;
        return followInstructionsListOverlayContract.copy(str, str2, list, followInstructionsListOverlayStepsType, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    public final List<String> component3() {
        return this.steps;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FollowInstructionsListOverlayStepsType getStepsType() {
        return this.stepsType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSecondaryButtonTitle() {
        return this.secondaryButtonTitle;
    }

    public final FollowInstructionsListOverlayContract copy(String title, String heading, List<String> steps, FollowInstructionsListOverlayStepsType stepsType, String buttonTitle, String secondaryButtonTitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(steps, "steps");
        Intrinsics.checkNotNullParameter(stepsType, "stepsType");
        return new FollowInstructionsListOverlayContract(title, heading, steps, stepsType, buttonTitle, secondaryButtonTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FollowInstructionsListOverlayContract)) {
            return false;
        }
        FollowInstructionsListOverlayContract followInstructionsListOverlayContract = (FollowInstructionsListOverlayContract) other;
        return Intrinsics.areEqual(this.title, followInstructionsListOverlayContract.title) && Intrinsics.areEqual(this.heading, followInstructionsListOverlayContract.heading) && Intrinsics.areEqual(this.steps, followInstructionsListOverlayContract.steps) && this.stepsType == followInstructionsListOverlayContract.stepsType && Intrinsics.areEqual(this.buttonTitle, followInstructionsListOverlayContract.buttonTitle) && Intrinsics.areEqual(this.secondaryButtonTitle, followInstructionsListOverlayContract.secondaryButtonTitle);
    }

    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final String getSecondaryButtonTitle() {
        return this.secondaryButtonTitle;
    }

    public final List<String> getSteps() {
        return this.steps;
    }

    public final FollowInstructionsListOverlayStepsType getStepsType() {
        return this.stepsType;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = (this.stepsType.hashCode() + B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.heading), 31, this.steps)) * 31;
        String str = this.buttonTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.secondaryButtonTitle;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.heading;
        List<String> list = this.steps;
        FollowInstructionsListOverlayStepsType followInstructionsListOverlayStepsType = this.stepsType;
        String str3 = this.buttonTitle;
        String str4 = this.secondaryButtonTitle;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("FollowInstructionsListOverlayContract(title=", str, ", heading=", str2, ", steps=");
        sbM.append(list);
        sbM.append(", stepsType=");
        sbM.append(followInstructionsListOverlayStepsType);
        sbM.append(", buttonTitle=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str3, ", secondaryButtonTitle=", str4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

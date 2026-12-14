package com.amazon.rabbit.android.onroad.core.selectexceptionreason;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectExceptionReasonContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0010\u001a\u00020\bJ\u000e\u0010\u0011\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0012J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0014J\u000e\u0010\u0015\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0016J\u000e\u0010\u0017\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0018J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÂ\u0003J?\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/selectexceptionreason/ProblemWithOptionResources;", "", "title", "", "subtitle", "problemExplanation", "primaryButtonTitle", "displayType", "Lcom/amazon/rabbit/android/onroad/core/selectexceptionreason/ProblemDisplayType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/core/selectexceptionreason/ProblemDisplayType;)V", "getTitle$RabbitAndroidOnRoadCore_release", "()Ljava/lang/String;", "getSubtitle$RabbitAndroidOnRoadCore_release", "getProblemExplanation$RabbitAndroidOnRoadCore_release", "getPrimaryButtonTitle$RabbitAndroidOnRoadCore_release", "getDisplayType", "component1", "component1$RabbitAndroidOnRoadCore_release", "component2", "component2$RabbitAndroidOnRoadCore_release", "component3", "component3$RabbitAndroidOnRoadCore_release", "component4", "component4$RabbitAndroidOnRoadCore_release", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ProblemWithOptionResources {
    private final ProblemDisplayType displayType;
    private final String primaryButtonTitle;
    private final String problemExplanation;
    private final String subtitle;
    private final String title;

    public ProblemWithOptionResources(String title, String str, String problemExplanation, String primaryButtonTitle, ProblemDisplayType problemDisplayType) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(problemExplanation, "problemExplanation");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        this.title = title;
        this.subtitle = str;
        this.problemExplanation = problemExplanation;
        this.primaryButtonTitle = primaryButtonTitle;
        this.displayType = problemDisplayType;
    }

    public /* synthetic */ ProblemWithOptionResources(String str, String str2, String str3, String str4, ProblemDisplayType problemDisplayType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i2 & 16) != 0 ? ProblemDisplayType.TEXT : problemDisplayType);
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final ProblemDisplayType getDisplayType() {
        return this.displayType;
    }

    public static /* synthetic */ ProblemWithOptionResources copy$default(ProblemWithOptionResources problemWithOptionResources, String str, String str2, String str3, String str4, ProblemDisplayType problemDisplayType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = problemWithOptionResources.title;
        }
        if ((i2 & 2) != 0) {
            str2 = problemWithOptionResources.subtitle;
        }
        if ((i2 & 4) != 0) {
            str3 = problemWithOptionResources.problemExplanation;
        }
        if ((i2 & 8) != 0) {
            str4 = problemWithOptionResources.primaryButtonTitle;
        }
        if ((i2 & 16) != 0) {
            problemDisplayType = problemWithOptionResources.displayType;
        }
        ProblemDisplayType problemDisplayType2 = problemDisplayType;
        String str5 = str3;
        return problemWithOptionResources.copy(str, str2, str5, str4, problemDisplayType2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidOnRoadCore_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidOnRoadCore_release, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidOnRoadCore_release, reason: from getter */
    public final String getProblemExplanation() {
        return this.problemExplanation;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidOnRoadCore_release, reason: from getter */
    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    public final ProblemWithOptionResources copy(String title, String subtitle, String problemExplanation, String primaryButtonTitle, ProblemDisplayType displayType) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(problemExplanation, "problemExplanation");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        return new ProblemWithOptionResources(title, subtitle, problemExplanation, primaryButtonTitle, displayType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProblemWithOptionResources)) {
            return false;
        }
        ProblemWithOptionResources problemWithOptionResources = (ProblemWithOptionResources) other;
        return Intrinsics.areEqual(this.title, problemWithOptionResources.title) && Intrinsics.areEqual(this.subtitle, problemWithOptionResources.subtitle) && Intrinsics.areEqual(this.problemExplanation, problemWithOptionResources.problemExplanation) && Intrinsics.areEqual(this.primaryButtonTitle, problemWithOptionResources.primaryButtonTitle) && this.displayType == problemWithOptionResources.displayType;
    }

    public final ProblemDisplayType getDisplayType() {
        ProblemDisplayType problemDisplayType = this.displayType;
        return problemDisplayType == null ? ProblemDisplayType.TEXT : problemDisplayType;
    }

    public final String getPrimaryButtonTitle$RabbitAndroidOnRoadCore_release() {
        return this.primaryButtonTitle;
    }

    public final String getProblemExplanation$RabbitAndroidOnRoadCore_release() {
        return this.problemExplanation;
    }

    public final String getSubtitle$RabbitAndroidOnRoadCore_release() {
        return this.subtitle;
    }

    public final String getTitle$RabbitAndroidOnRoadCore_release() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.subtitle;
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.problemExplanation), 31, this.primaryButtonTitle);
        ProblemDisplayType problemDisplayType = this.displayType;
        return iM + (problemDisplayType != null ? problemDisplayType.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.problemExplanation;
        String str4 = this.primaryButtonTitle;
        ProblemDisplayType problemDisplayType = this.displayType;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ProblemWithOptionResources(title=", str, ", subtitle=", str2, ", problemExplanation=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", primaryButtonTitle=", str4, ", displayType=");
        sbM.append(problemDisplayType);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}

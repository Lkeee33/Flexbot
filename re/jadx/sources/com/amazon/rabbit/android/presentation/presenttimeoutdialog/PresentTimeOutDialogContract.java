package com.amazon.rabbit.android.presentation.presenttimeoutdialog;

import a.c$$ExternalSyntheticOutline0;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentTimeOutDialogContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogContract;", "", "title", "", "formattableBody", "primaryButtonLabel", "secondaryButtonLabel", "countDownInSecs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getTitle", "()Ljava/lang/String;", "getFormattableBody", "getPrimaryButtonLabel", "getSecondaryButtonLabel", "getCountDownInSecs", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PresentTimeOutDialogContract {
    public static final int $stable = 0;
    private final long countDownInSecs;
    private final String formattableBody;
    private final String primaryButtonLabel;
    private final String secondaryButtonLabel;
    private final String title;

    public PresentTimeOutDialogContract(String title, String formattableBody, String primaryButtonLabel, String secondaryButtonLabel, long j2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(formattableBody, "formattableBody");
        Intrinsics.checkNotNullParameter(primaryButtonLabel, "primaryButtonLabel");
        Intrinsics.checkNotNullParameter(secondaryButtonLabel, "secondaryButtonLabel");
        this.title = title;
        this.formattableBody = formattableBody;
        this.primaryButtonLabel = primaryButtonLabel;
        this.secondaryButtonLabel = secondaryButtonLabel;
        this.countDownInSecs = j2;
    }

    public /* synthetic */ PresentTimeOutDialogContract(String str, String str2, String str3, String str4, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i2 & 16) != 0 ? 30L : j2);
    }

    public static /* synthetic */ PresentTimeOutDialogContract copy$default(PresentTimeOutDialogContract presentTimeOutDialogContract, String str, String str2, String str3, String str4, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = presentTimeOutDialogContract.title;
        }
        if ((i2 & 2) != 0) {
            str2 = presentTimeOutDialogContract.formattableBody;
        }
        if ((i2 & 4) != 0) {
            str3 = presentTimeOutDialogContract.primaryButtonLabel;
        }
        if ((i2 & 8) != 0) {
            str4 = presentTimeOutDialogContract.secondaryButtonLabel;
        }
        if ((i2 & 16) != 0) {
            j2 = presentTimeOutDialogContract.countDownInSecs;
        }
        long j3 = j2;
        return presentTimeOutDialogContract.copy(str, str2, str3, str4, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFormattableBody() {
        return this.formattableBody;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrimaryButtonLabel() {
        return this.primaryButtonLabel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSecondaryButtonLabel() {
        return this.secondaryButtonLabel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getCountDownInSecs() {
        return this.countDownInSecs;
    }

    public final PresentTimeOutDialogContract copy(String title, String formattableBody, String primaryButtonLabel, String secondaryButtonLabel, long countDownInSecs) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(formattableBody, "formattableBody");
        Intrinsics.checkNotNullParameter(primaryButtonLabel, "primaryButtonLabel");
        Intrinsics.checkNotNullParameter(secondaryButtonLabel, "secondaryButtonLabel");
        return new PresentTimeOutDialogContract(title, formattableBody, primaryButtonLabel, secondaryButtonLabel, countDownInSecs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PresentTimeOutDialogContract)) {
            return false;
        }
        PresentTimeOutDialogContract presentTimeOutDialogContract = (PresentTimeOutDialogContract) other;
        return Intrinsics.areEqual(this.title, presentTimeOutDialogContract.title) && Intrinsics.areEqual(this.formattableBody, presentTimeOutDialogContract.formattableBody) && Intrinsics.areEqual(this.primaryButtonLabel, presentTimeOutDialogContract.primaryButtonLabel) && Intrinsics.areEqual(this.secondaryButtonLabel, presentTimeOutDialogContract.secondaryButtonLabel) && this.countDownInSecs == presentTimeOutDialogContract.countDownInSecs;
    }

    public final long getCountDownInSecs() {
        return this.countDownInSecs;
    }

    public final String getFormattableBody() {
        return this.formattableBody;
    }

    public final String getPrimaryButtonLabel() {
        return this.primaryButtonLabel;
    }

    public final String getSecondaryButtonLabel() {
        return this.secondaryButtonLabel;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return Long.hashCode(this.countDownInSecs) + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.formattableBody), 31, this.primaryButtonLabel), 31, this.secondaryButtonLabel);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.formattableBody;
        String str3 = this.primaryButtonLabel;
        String str4 = this.secondaryButtonLabel;
        long j2 = this.countDownInSecs;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PresentTimeOutDialogContract(title=", str, ", formattableBody=", str2, ", primaryButtonLabel=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", secondaryButtonLabel=", str4, ", countDownInSecs=");
        return PendingValue$$ExternalSyntheticOutline0.m(j2, CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
    }
}

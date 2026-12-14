package com.amazon.rabbit.android.presentation.presenttimeoutdialog;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentTimeOutDialogInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogResources;", "", "title", "", ExtendedNewsfeedRow.BODY, "primaryButtonLabel", "secondaryButtonLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getBody", "getPrimaryButtonLabel", "getSecondaryButtonLabel", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PresentTimeOutDialogResources {
    public static final int $stable = 0;
    private final String body;
    private final String primaryButtonLabel;
    private final String secondaryButtonLabel;
    private final String title;

    public PresentTimeOutDialogResources(String title, String body, String primaryButtonLabel, String secondaryButtonLabel) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(primaryButtonLabel, "primaryButtonLabel");
        Intrinsics.checkNotNullParameter(secondaryButtonLabel, "secondaryButtonLabel");
        this.title = title;
        this.body = body;
        this.primaryButtonLabel = primaryButtonLabel;
        this.secondaryButtonLabel = secondaryButtonLabel;
    }

    public static /* synthetic */ PresentTimeOutDialogResources copy$default(PresentTimeOutDialogResources presentTimeOutDialogResources, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = presentTimeOutDialogResources.title;
        }
        if ((i2 & 2) != 0) {
            str2 = presentTimeOutDialogResources.body;
        }
        if ((i2 & 4) != 0) {
            str3 = presentTimeOutDialogResources.primaryButtonLabel;
        }
        if ((i2 & 8) != 0) {
            str4 = presentTimeOutDialogResources.secondaryButtonLabel;
        }
        return presentTimeOutDialogResources.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrimaryButtonLabel() {
        return this.primaryButtonLabel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSecondaryButtonLabel() {
        return this.secondaryButtonLabel;
    }

    public final PresentTimeOutDialogResources copy(String title, String body, String primaryButtonLabel, String secondaryButtonLabel) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(primaryButtonLabel, "primaryButtonLabel");
        Intrinsics.checkNotNullParameter(secondaryButtonLabel, "secondaryButtonLabel");
        return new PresentTimeOutDialogResources(title, body, primaryButtonLabel, secondaryButtonLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PresentTimeOutDialogResources)) {
            return false;
        }
        PresentTimeOutDialogResources presentTimeOutDialogResources = (PresentTimeOutDialogResources) other;
        return Intrinsics.areEqual(this.title, presentTimeOutDialogResources.title) && Intrinsics.areEqual(this.body, presentTimeOutDialogResources.body) && Intrinsics.areEqual(this.primaryButtonLabel, presentTimeOutDialogResources.primaryButtonLabel) && Intrinsics.areEqual(this.secondaryButtonLabel, presentTimeOutDialogResources.secondaryButtonLabel);
    }

    public final String getBody() {
        return this.body;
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
        return this.secondaryButtonLabel.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.body), 31, this.primaryButtonLabel);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.body;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("PresentTimeOutDialogResources(title=", str, ", body=", str2, ", primaryButtonLabel="), this.primaryButtonLabel, ", secondaryButtonLabel=", this.secondaryButtonLabel, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

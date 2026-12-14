package com.amazon.rabbit.android.accesspoints.business.elockers.monitorstatus;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.alert.dialog.SingleActionFloatingDialog;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MonitorELockerStatusContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerDialogResources;", "", SingleActionFloatingDialog.TITLE_ID, "", "dialogBody", "dialogButtonLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDialogTitle", "()Ljava/lang/String;", "getDialogBody", "getDialogButtonLabel", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MonitorELockerDialogResources {
    private final String dialogBody;
    private final String dialogButtonLabel;
    private final String dialogTitle;

    public MonitorELockerDialogResources(String dialogTitle, String dialogBody, String dialogButtonLabel) {
        Intrinsics.checkNotNullParameter(dialogTitle, "dialogTitle");
        Intrinsics.checkNotNullParameter(dialogBody, "dialogBody");
        Intrinsics.checkNotNullParameter(dialogButtonLabel, "dialogButtonLabel");
        this.dialogTitle = dialogTitle;
        this.dialogBody = dialogBody;
        this.dialogButtonLabel = dialogButtonLabel;
    }

    public static /* synthetic */ MonitorELockerDialogResources copy$default(MonitorELockerDialogResources monitorELockerDialogResources, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = monitorELockerDialogResources.dialogTitle;
        }
        if ((i2 & 2) != 0) {
            str2 = monitorELockerDialogResources.dialogBody;
        }
        if ((i2 & 4) != 0) {
            str3 = monitorELockerDialogResources.dialogButtonLabel;
        }
        return monitorELockerDialogResources.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDialogTitle() {
        return this.dialogTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDialogBody() {
        return this.dialogBody;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDialogButtonLabel() {
        return this.dialogButtonLabel;
    }

    public final MonitorELockerDialogResources copy(String dialogTitle, String dialogBody, String dialogButtonLabel) {
        Intrinsics.checkNotNullParameter(dialogTitle, "dialogTitle");
        Intrinsics.checkNotNullParameter(dialogBody, "dialogBody");
        Intrinsics.checkNotNullParameter(dialogButtonLabel, "dialogButtonLabel");
        return new MonitorELockerDialogResources(dialogTitle, dialogBody, dialogButtonLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MonitorELockerDialogResources)) {
            return false;
        }
        MonitorELockerDialogResources monitorELockerDialogResources = (MonitorELockerDialogResources) other;
        return Intrinsics.areEqual(this.dialogTitle, monitorELockerDialogResources.dialogTitle) && Intrinsics.areEqual(this.dialogBody, monitorELockerDialogResources.dialogBody) && Intrinsics.areEqual(this.dialogButtonLabel, monitorELockerDialogResources.dialogButtonLabel);
    }

    public final String getDialogBody() {
        return this.dialogBody;
    }

    public final String getDialogButtonLabel() {
        return this.dialogButtonLabel;
    }

    public final String getDialogTitle() {
        return this.dialogTitle;
    }

    public int hashCode() {
        return this.dialogButtonLabel.hashCode() + c$$ExternalSyntheticOutline0.m(this.dialogTitle.hashCode() * 31, 31, this.dialogBody);
    }

    public String toString() {
        String str = this.dialogTitle;
        String str2 = this.dialogBody;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("MonitorELockerDialogResources(dialogTitle=", str, ", dialogBody=", str2, ", dialogButtonLabel="), this.dialogButtonLabel, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

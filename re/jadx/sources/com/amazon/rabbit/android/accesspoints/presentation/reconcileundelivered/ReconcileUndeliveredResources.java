package com.amazon.rabbit.android.accesspoints.presentation.reconcileundelivered;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReconcileUndeliveredContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/reconcileundelivered/ReconcileUndeliveredResources;", "", "title", "", ExtendedNewsfeedRow.BODY, "primaryButtonTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle$RabbitAndroidAccessPoints_release", "()Ljava/lang/String;", "getBody$RabbitAndroidAccessPoints_release", "getPrimaryButtonTitle$RabbitAndroidAccessPoints_release", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReconcileUndeliveredResources {
    private final String body;
    private final String primaryButtonTitle;
    private final String title;

    public ReconcileUndeliveredResources(String title, String body, String primaryButtonTitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        this.title = title;
        this.body = body;
        this.primaryButtonTitle = primaryButtonTitle;
    }

    public static /* synthetic */ ReconcileUndeliveredResources copy$default(ReconcileUndeliveredResources reconcileUndeliveredResources, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = reconcileUndeliveredResources.title;
        }
        if ((i2 & 2) != 0) {
            str2 = reconcileUndeliveredResources.body;
        }
        if ((i2 & 4) != 0) {
            str3 = reconcileUndeliveredResources.primaryButtonTitle;
        }
        return reconcileUndeliveredResources.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    public final ReconcileUndeliveredResources copy(String title, String body, String primaryButtonTitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        return new ReconcileUndeliveredResources(title, body, primaryButtonTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReconcileUndeliveredResources)) {
            return false;
        }
        ReconcileUndeliveredResources reconcileUndeliveredResources = (ReconcileUndeliveredResources) other;
        return Intrinsics.areEqual(this.title, reconcileUndeliveredResources.title) && Intrinsics.areEqual(this.body, reconcileUndeliveredResources.body) && Intrinsics.areEqual(this.primaryButtonTitle, reconcileUndeliveredResources.primaryButtonTitle);
    }

    public final String getBody$RabbitAndroidAccessPoints_release() {
        return this.body;
    }

    public final String getPrimaryButtonTitle$RabbitAndroidAccessPoints_release() {
        return this.primaryButtonTitle;
    }

    public final String getTitle$RabbitAndroidAccessPoints_release() {
        return this.title;
    }

    public int hashCode() {
        return this.primaryButtonTitle.hashCode() + c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.body);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.body;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("ReconcileUndeliveredResources(title=", str, ", body=", str2, ", primaryButtonTitle="), this.primaryButtonTitle, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

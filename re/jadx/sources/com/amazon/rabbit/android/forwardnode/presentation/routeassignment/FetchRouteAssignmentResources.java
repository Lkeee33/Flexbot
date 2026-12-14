package com.amazon.rabbit.android.forwardnode.presentation.routeassignment;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchRouteAssignmentContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentResources;", "", "title", "", "bodyMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getBodyMessage", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FetchRouteAssignmentResources {
    private final String bodyMessage;
    private final String title;

    public FetchRouteAssignmentResources(String title, String bodyMessage) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(bodyMessage, "bodyMessage");
        this.title = title;
        this.bodyMessage = bodyMessage;
    }

    public static /* synthetic */ FetchRouteAssignmentResources copy$default(FetchRouteAssignmentResources fetchRouteAssignmentResources, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = fetchRouteAssignmentResources.title;
        }
        if ((i2 & 2) != 0) {
            str2 = fetchRouteAssignmentResources.bodyMessage;
        }
        return fetchRouteAssignmentResources.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBodyMessage() {
        return this.bodyMessage;
    }

    public final FetchRouteAssignmentResources copy(String title, String bodyMessage) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(bodyMessage, "bodyMessage");
        return new FetchRouteAssignmentResources(title, bodyMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchRouteAssignmentResources)) {
            return false;
        }
        FetchRouteAssignmentResources fetchRouteAssignmentResources = (FetchRouteAssignmentResources) other;
        return Intrinsics.areEqual(this.title, fetchRouteAssignmentResources.title) && Intrinsics.areEqual(this.bodyMessage, fetchRouteAssignmentResources.bodyMessage);
    }

    public final String getBodyMessage() {
        return this.bodyMessage;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.bodyMessage.hashCode() + (this.title.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("FetchRouteAssignmentResources(title=", this.title, ", bodyMessage=", this.bodyMessage, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

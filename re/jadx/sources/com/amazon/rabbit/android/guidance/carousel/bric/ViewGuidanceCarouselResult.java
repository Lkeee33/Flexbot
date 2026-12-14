package com.amazon.rabbit.android.guidance.carousel.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.CarouselGuidanceStatusEventContent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewGuidanceCarouselContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselResult;", "", "action", "", "status", "Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidanceStatusEventContent$Status;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidanceStatusEventContent$Status;)V", "getAction", "()Ljava/lang/String;", "getStatus", "()Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidanceStatusEventContent$Status;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ViewGuidanceCarouselResult {
    private final String action;
    private final CarouselGuidanceStatusEventContent.Status status;

    public ViewGuidanceCarouselResult(String action, CarouselGuidanceStatusEventContent.Status status) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(status, "status");
        this.action = action;
        this.status = status;
    }

    public /* synthetic */ ViewGuidanceCarouselResult(String str, CarouselGuidanceStatusEventContent.Status status, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? CarouselGuidanceStatusEventContent.Status.NOT_STARTED : status);
    }

    public static /* synthetic */ ViewGuidanceCarouselResult copy$default(ViewGuidanceCarouselResult viewGuidanceCarouselResult, String str, CarouselGuidanceStatusEventContent.Status status, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = viewGuidanceCarouselResult.action;
        }
        if ((i2 & 2) != 0) {
            status = viewGuidanceCarouselResult.status;
        }
        return viewGuidanceCarouselResult.copy(str, status);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CarouselGuidanceStatusEventContent.Status getStatus() {
        return this.status;
    }

    public final ViewGuidanceCarouselResult copy(String action, CarouselGuidanceStatusEventContent.Status status) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(status, "status");
        return new ViewGuidanceCarouselResult(action, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewGuidanceCarouselResult)) {
            return false;
        }
        ViewGuidanceCarouselResult viewGuidanceCarouselResult = (ViewGuidanceCarouselResult) other;
        return Intrinsics.areEqual(this.action, viewGuidanceCarouselResult.action) && this.status == viewGuidanceCarouselResult.status;
    }

    public final String getAction() {
        return this.action;
    }

    public final CarouselGuidanceStatusEventContent.Status getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.status.hashCode() + (this.action.hashCode() * 31);
    }

    public String toString() {
        return "ViewGuidanceCarouselResult(action=" + this.action + ", status=" + this.status + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

package com.amazon.rabbit.android.taskhandlers.carousel;

import a.c$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.CarouselGuidance;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewGuidanceCarouselTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/taskhandlers/carousel/ViewGuidanceCarouselTaskHandlerContract;", "", "carouselGuidance", "Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidance;", "workflowType", "", "isFullScreen", "", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidance;Ljava/lang/String;Z)V", "getCarouselGuidance", "()Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidance;", "getWorkflowType", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidGuidanceTaskHandlers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ViewGuidanceCarouselTaskHandlerContract {
    private final CarouselGuidance carouselGuidance;
    private final boolean isFullScreen;
    private final String workflowType;

    public ViewGuidanceCarouselTaskHandlerContract(CarouselGuidance carouselGuidance, String workflowType, boolean z2) {
        Intrinsics.checkNotNullParameter(carouselGuidance, "carouselGuidance");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        this.carouselGuidance = carouselGuidance;
        this.workflowType = workflowType;
        this.isFullScreen = z2;
    }

    public /* synthetic */ ViewGuidanceCarouselTaskHandlerContract(CarouselGuidance carouselGuidance, String str, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(carouselGuidance, str, (i2 & 4) != 0 ? false : z2);
    }

    public static /* synthetic */ ViewGuidanceCarouselTaskHandlerContract copy$default(ViewGuidanceCarouselTaskHandlerContract viewGuidanceCarouselTaskHandlerContract, CarouselGuidance carouselGuidance, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            carouselGuidance = viewGuidanceCarouselTaskHandlerContract.carouselGuidance;
        }
        if ((i2 & 2) != 0) {
            str = viewGuidanceCarouselTaskHandlerContract.workflowType;
        }
        if ((i2 & 4) != 0) {
            z2 = viewGuidanceCarouselTaskHandlerContract.isFullScreen;
        }
        return viewGuidanceCarouselTaskHandlerContract.copy(carouselGuidance, str, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CarouselGuidance getCarouselGuidance() {
        return this.carouselGuidance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWorkflowType() {
        return this.workflowType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsFullScreen() {
        return this.isFullScreen;
    }

    public final ViewGuidanceCarouselTaskHandlerContract copy(CarouselGuidance carouselGuidance, String workflowType, boolean isFullScreen) {
        Intrinsics.checkNotNullParameter(carouselGuidance, "carouselGuidance");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        return new ViewGuidanceCarouselTaskHandlerContract(carouselGuidance, workflowType, isFullScreen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewGuidanceCarouselTaskHandlerContract)) {
            return false;
        }
        ViewGuidanceCarouselTaskHandlerContract viewGuidanceCarouselTaskHandlerContract = (ViewGuidanceCarouselTaskHandlerContract) other;
        return Intrinsics.areEqual(this.carouselGuidance, viewGuidanceCarouselTaskHandlerContract.carouselGuidance) && Intrinsics.areEqual(this.workflowType, viewGuidanceCarouselTaskHandlerContract.workflowType) && this.isFullScreen == viewGuidanceCarouselTaskHandlerContract.isFullScreen;
    }

    public final CarouselGuidance getCarouselGuidance() {
        return this.carouselGuidance;
    }

    public final String getWorkflowType() {
        return this.workflowType;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isFullScreen) + c$$ExternalSyntheticOutline0.m(this.carouselGuidance.hashCode() * 31, 31, this.workflowType);
    }

    public final boolean isFullScreen() {
        return this.isFullScreen;
    }

    public String toString() {
        CarouselGuidance carouselGuidance = this.carouselGuidance;
        String str = this.workflowType;
        boolean z2 = this.isFullScreen;
        StringBuilder sb = new StringBuilder("ViewGuidanceCarouselTaskHandlerContract(carouselGuidance=");
        sb.append(carouselGuidance);
        sb.append(", workflowType=");
        sb.append(str);
        sb.append(", isFullScreen=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

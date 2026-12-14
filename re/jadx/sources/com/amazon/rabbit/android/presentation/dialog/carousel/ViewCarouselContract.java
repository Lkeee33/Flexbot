package com.amazon.rabbit.android.presentation.dialog.carousel;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.dialog.CarouselItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewCarouselContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\u000eJ\u000e\u0010\u000f\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b\u0010J#\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dialog/carousel/ViewCarouselContract;", "", "pages", "", "Lcom/amazon/rabbit/android/presentation/dialog/CarouselItem;", "status", "Lcom/amazon/rabbit/android/presentation/dialog/carousel/Acknowledgement;", "<init>", "(Ljava/util/List;Lcom/amazon/rabbit/android/presentation/dialog/carousel/Acknowledgement;)V", "getPages$RabbitAndroidCommon_release", "()Ljava/util/List;", "getStatus$RabbitAndroidCommon_release", "()Lcom/amazon/rabbit/android/presentation/dialog/carousel/Acknowledgement;", "component1", "component1$RabbitAndroidCommon_release", "component2", "component2$RabbitAndroidCommon_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ViewCarouselContract {
    public static final int $stable = 8;
    private final List<CarouselItem> pages;
    private final Acknowledgement status;

    public ViewCarouselContract(List<CarouselItem> pages, Acknowledgement status) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(status, "status");
        this.pages = pages;
        this.status = status;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ViewCarouselContract copy$default(ViewCarouselContract viewCarouselContract, List list, Acknowledgement acknowledgement, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = viewCarouselContract.pages;
        }
        if ((i2 & 2) != 0) {
            acknowledgement = viewCarouselContract.status;
        }
        return viewCarouselContract.copy(list, acknowledgement);
    }

    public final List<CarouselItem> component1$RabbitAndroidCommon_release() {
        return this.pages;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidCommon_release, reason: from getter */
    public final Acknowledgement getStatus() {
        return this.status;
    }

    public final ViewCarouselContract copy(List<CarouselItem> pages, Acknowledgement status) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(status, "status");
        return new ViewCarouselContract(pages, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewCarouselContract)) {
            return false;
        }
        ViewCarouselContract viewCarouselContract = (ViewCarouselContract) other;
        return Intrinsics.areEqual(this.pages, viewCarouselContract.pages) && Intrinsics.areEqual(this.status, viewCarouselContract.status);
    }

    public final List<CarouselItem> getPages$RabbitAndroidCommon_release() {
        return this.pages;
    }

    public final Acknowledgement getStatus$RabbitAndroidCommon_release() {
        return this.status;
    }

    public int hashCode() {
        return this.status.hashCode() + (this.pages.hashCode() * 31);
    }

    public String toString() {
        return "ViewCarouselContract(pages=" + this.pages + ", status=" + this.status + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

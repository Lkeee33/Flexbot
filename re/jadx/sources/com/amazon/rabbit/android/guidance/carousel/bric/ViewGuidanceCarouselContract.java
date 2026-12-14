package com.amazon.rabbit.android.guidance.carousel.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewGuidanceCarouselContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\nHÆ\u0003JM\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselContract;", "", "carouselGuidance", "Lcom/amazon/rabbit/android/guidance/carousel/bric/Carousel;", "standardEventAttributes", "", "", "standardEventMetrics", "", "isFullScreen", "", "<init>", "(Lcom/amazon/rabbit/android/guidance/carousel/bric/Carousel;Ljava/util/Map;Ljava/util/Map;Z)V", "getCarouselGuidance", "()Lcom/amazon/rabbit/android/guidance/carousel/bric/Carousel;", "getStandardEventAttributes", "()Ljava/util/Map;", "getStandardEventMetrics", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ViewGuidanceCarouselContract {
    private final Carousel carouselGuidance;
    private final boolean isFullScreen;
    private final Map<String, String> standardEventAttributes;
    private final Map<String, Number> standardEventMetrics;

    /* JADX WARN: Multi-variable type inference failed */
    public ViewGuidanceCarouselContract(Carousel carouselGuidance, Map<String, String> map, Map<String, ? extends Number> map2, boolean z2) {
        Intrinsics.checkNotNullParameter(carouselGuidance, "carouselGuidance");
        this.carouselGuidance = carouselGuidance;
        this.standardEventAttributes = map;
        this.standardEventMetrics = map2;
        this.isFullScreen = z2;
    }

    public /* synthetic */ ViewGuidanceCarouselContract(Carousel carousel, Map map, Map map2, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(carousel, (i2 & 2) != 0 ? new HashMap() : map, (i2 & 4) != 0 ? new HashMap() : map2, (i2 & 8) != 0 ? false : z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ViewGuidanceCarouselContract copy$default(ViewGuidanceCarouselContract viewGuidanceCarouselContract, Carousel carousel, Map map, Map map2, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            carousel = viewGuidanceCarouselContract.carouselGuidance;
        }
        if ((i2 & 2) != 0) {
            map = viewGuidanceCarouselContract.standardEventAttributes;
        }
        if ((i2 & 4) != 0) {
            map2 = viewGuidanceCarouselContract.standardEventMetrics;
        }
        if ((i2 & 8) != 0) {
            z2 = viewGuidanceCarouselContract.isFullScreen;
        }
        return viewGuidanceCarouselContract.copy(carousel, map, map2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Carousel getCarouselGuidance() {
        return this.carouselGuidance;
    }

    public final Map<String, String> component2() {
        return this.standardEventAttributes;
    }

    public final Map<String, Number> component3() {
        return this.standardEventMetrics;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsFullScreen() {
        return this.isFullScreen;
    }

    public final ViewGuidanceCarouselContract copy(Carousel carouselGuidance, Map<String, String> standardEventAttributes, Map<String, ? extends Number> standardEventMetrics, boolean isFullScreen) {
        Intrinsics.checkNotNullParameter(carouselGuidance, "carouselGuidance");
        return new ViewGuidanceCarouselContract(carouselGuidance, standardEventAttributes, standardEventMetrics, isFullScreen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewGuidanceCarouselContract)) {
            return false;
        }
        ViewGuidanceCarouselContract viewGuidanceCarouselContract = (ViewGuidanceCarouselContract) other;
        return Intrinsics.areEqual(this.carouselGuidance, viewGuidanceCarouselContract.carouselGuidance) && Intrinsics.areEqual(this.standardEventAttributes, viewGuidanceCarouselContract.standardEventAttributes) && Intrinsics.areEqual(this.standardEventMetrics, viewGuidanceCarouselContract.standardEventMetrics) && this.isFullScreen == viewGuidanceCarouselContract.isFullScreen;
    }

    public final Carousel getCarouselGuidance() {
        return this.carouselGuidance;
    }

    public final Map<String, String> getStandardEventAttributes() {
        return this.standardEventAttributes;
    }

    public final Map<String, Number> getStandardEventMetrics() {
        return this.standardEventMetrics;
    }

    public int hashCode() {
        int iHashCode = this.carouselGuidance.hashCode() * 31;
        Map<String, String> map = this.standardEventAttributes;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Number> map2 = this.standardEventMetrics;
        return Boolean.hashCode(this.isFullScreen) + ((iHashCode2 + (map2 != null ? map2.hashCode() : 0)) * 31);
    }

    public final boolean isFullScreen() {
        return this.isFullScreen;
    }

    public String toString() {
        return "ViewGuidanceCarouselContract(carouselGuidance=" + this.carouselGuidance + ", standardEventAttributes=" + this.standardEventAttributes + ", standardEventMetrics=" + this.standardEventMetrics + ", isFullScreen=" + this.isFullScreen + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

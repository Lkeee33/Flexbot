package com.amazon.rabbit.android.guidance.carousel.bric;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.CarouselGuidancePage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewGuidanceCarouselContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/guidance/carousel/bric/Carousel;", "", "carouselGuidanceType", "", "carouselGuidancePages", "", "Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidancePage;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getCarouselGuidanceType", "()Ljava/lang/String;", "getCarouselGuidancePages", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Carousel {
    private final List<CarouselGuidancePage> carouselGuidancePages;
    private final String carouselGuidanceType;

    public Carousel(String carouselGuidanceType, List<CarouselGuidancePage> carouselGuidancePages) {
        Intrinsics.checkNotNullParameter(carouselGuidanceType, "carouselGuidanceType");
        Intrinsics.checkNotNullParameter(carouselGuidancePages, "carouselGuidancePages");
        this.carouselGuidanceType = carouselGuidanceType;
        this.carouselGuidancePages = carouselGuidancePages;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Carousel copy$default(Carousel carousel, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = carousel.carouselGuidanceType;
        }
        if ((i2 & 2) != 0) {
            list = carousel.carouselGuidancePages;
        }
        return carousel.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCarouselGuidanceType() {
        return this.carouselGuidanceType;
    }

    public final List<CarouselGuidancePage> component2() {
        return this.carouselGuidancePages;
    }

    public final Carousel copy(String carouselGuidanceType, List<CarouselGuidancePage> carouselGuidancePages) {
        Intrinsics.checkNotNullParameter(carouselGuidanceType, "carouselGuidanceType");
        Intrinsics.checkNotNullParameter(carouselGuidancePages, "carouselGuidancePages");
        return new Carousel(carouselGuidanceType, carouselGuidancePages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Carousel)) {
            return false;
        }
        Carousel carousel = (Carousel) other;
        return Intrinsics.areEqual(this.carouselGuidanceType, carousel.carouselGuidanceType) && Intrinsics.areEqual(this.carouselGuidancePages, carousel.carouselGuidancePages);
    }

    public final List<CarouselGuidancePage> getCarouselGuidancePages() {
        return this.carouselGuidancePages;
    }

    public final String getCarouselGuidanceType() {
        return this.carouselGuidanceType;
    }

    public int hashCode() {
        return this.carouselGuidancePages.hashCode() + (this.carouselGuidanceType.hashCode() * 31);
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("Carousel(carouselGuidanceType=", this.carouselGuidanceType, ", carouselGuidancePages=", CrashDetailKeys.CLOSED_PARENTHESIS, this.carouselGuidancePages);
    }
}

package com.amazon.rabbit.android.taskhandlers.groupedstops;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.CarouselGuidance;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnrichGroupedStopsGuidanceTaskHandlerInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/taskhandlers/groupedstops/EnrichGroupedStopsGuidanceOutput;", "", "carouselGuidance", "Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidance;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidance;)V", "getCarouselGuidance", "()Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidance;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidGuidanceTaskHandlers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EnrichGroupedStopsGuidanceOutput {
    private final CarouselGuidance carouselGuidance;

    public EnrichGroupedStopsGuidanceOutput(CarouselGuidance carouselGuidance) {
        Intrinsics.checkNotNullParameter(carouselGuidance, "carouselGuidance");
        this.carouselGuidance = carouselGuidance;
    }

    public static /* synthetic */ EnrichGroupedStopsGuidanceOutput copy$default(EnrichGroupedStopsGuidanceOutput enrichGroupedStopsGuidanceOutput, CarouselGuidance carouselGuidance, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            carouselGuidance = enrichGroupedStopsGuidanceOutput.carouselGuidance;
        }
        return enrichGroupedStopsGuidanceOutput.copy(carouselGuidance);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CarouselGuidance getCarouselGuidance() {
        return this.carouselGuidance;
    }

    public final EnrichGroupedStopsGuidanceOutput copy(CarouselGuidance carouselGuidance) {
        Intrinsics.checkNotNullParameter(carouselGuidance, "carouselGuidance");
        return new EnrichGroupedStopsGuidanceOutput(carouselGuidance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof EnrichGroupedStopsGuidanceOutput) && Intrinsics.areEqual(this.carouselGuidance, ((EnrichGroupedStopsGuidanceOutput) other).carouselGuidance);
    }

    public final CarouselGuidance getCarouselGuidance() {
        return this.carouselGuidance;
    }

    public int hashCode() {
        return this.carouselGuidance.hashCode();
    }

    public String toString() {
        return "EnrichGroupedStopsGuidanceOutput(carouselGuidance=" + this.carouselGuidance + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

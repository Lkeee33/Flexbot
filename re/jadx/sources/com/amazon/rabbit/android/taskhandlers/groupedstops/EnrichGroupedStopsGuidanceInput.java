package com.amazon.rabbit.android.taskhandlers.groupedstops;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.wayfinding.overview.WayfindingOverviewFirstTimeHelper;
import com.amazon.rabbit.instruction.client.kotlin.CarouselGuidance;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnrichGroupedStopsGuidanceTaskHandlerInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/taskhandlers/groupedstops/EnrichGroupedStopsGuidanceInput;", "", WayfindingOverviewFirstTimeHelper.STOP_ARRIVAL_GUIDANCE_KEY_SUBSTOP_COUNT, "", "carouselGuidance", "Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidance;", "<init>", "(ILcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidance;)V", "getSubstopCount", "()I", "getCarouselGuidance", "()Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidance;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroidGuidanceTaskHandlers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EnrichGroupedStopsGuidanceInput {
    private final CarouselGuidance carouselGuidance;
    private final int substopCount;

    public EnrichGroupedStopsGuidanceInput(int i2, CarouselGuidance carouselGuidance) {
        Intrinsics.checkNotNullParameter(carouselGuidance, "carouselGuidance");
        this.substopCount = i2;
        this.carouselGuidance = carouselGuidance;
    }

    public static /* synthetic */ EnrichGroupedStopsGuidanceInput copy$default(EnrichGroupedStopsGuidanceInput enrichGroupedStopsGuidanceInput, int i2, CarouselGuidance carouselGuidance, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = enrichGroupedStopsGuidanceInput.substopCount;
        }
        if ((i3 & 2) != 0) {
            carouselGuidance = enrichGroupedStopsGuidanceInput.carouselGuidance;
        }
        return enrichGroupedStopsGuidanceInput.copy(i2, carouselGuidance);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSubstopCount() {
        return this.substopCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CarouselGuidance getCarouselGuidance() {
        return this.carouselGuidance;
    }

    public final EnrichGroupedStopsGuidanceInput copy(int substopCount, CarouselGuidance carouselGuidance) {
        Intrinsics.checkNotNullParameter(carouselGuidance, "carouselGuidance");
        return new EnrichGroupedStopsGuidanceInput(substopCount, carouselGuidance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnrichGroupedStopsGuidanceInput)) {
            return false;
        }
        EnrichGroupedStopsGuidanceInput enrichGroupedStopsGuidanceInput = (EnrichGroupedStopsGuidanceInput) other;
        return this.substopCount == enrichGroupedStopsGuidanceInput.substopCount && Intrinsics.areEqual(this.carouselGuidance, enrichGroupedStopsGuidanceInput.carouselGuidance);
    }

    public final CarouselGuidance getCarouselGuidance() {
        return this.carouselGuidance;
    }

    public final int getSubstopCount() {
        return this.substopCount;
    }

    public int hashCode() {
        return this.carouselGuidance.hashCode() + (Integer.hashCode(this.substopCount) * 31);
    }

    public String toString() {
        return "EnrichGroupedStopsGuidanceInput(substopCount=" + this.substopCount + ", carouselGuidance=" + this.carouselGuidance + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

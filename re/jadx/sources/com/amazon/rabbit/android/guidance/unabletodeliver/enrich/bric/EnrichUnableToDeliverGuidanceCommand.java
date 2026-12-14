package com.amazon.rabbit.android.guidance.unabletodeliver.enrich.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.CarouselGuidance;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnrichUnableToDeliverGuidanceInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/guidance/unabletodeliver/enrich/bric/EnrichUnableToDeliverGuidanceCommand;", "", "<init>", "()V", "Complete", "Lcom/amazon/rabbit/android/guidance/unabletodeliver/enrich/bric/EnrichUnableToDeliverGuidanceCommand$Complete;", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EnrichUnableToDeliverGuidanceCommand {

    /* JADX INFO: compiled from: EnrichUnableToDeliverGuidanceInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/guidance/unabletodeliver/enrich/bric/EnrichUnableToDeliverGuidanceCommand$Complete;", "Lcom/amazon/rabbit/android/guidance/unabletodeliver/enrich/bric/EnrichUnableToDeliverGuidanceCommand;", "carouselGuidance", "Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidance;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidance;)V", "getCarouselGuidance$RabbitAndroidGuidance_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidance;", "component1", "component1$RabbitAndroidGuidance_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends EnrichUnableToDeliverGuidanceCommand {
        private final CarouselGuidance carouselGuidance;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(CarouselGuidance carouselGuidance) {
            super(null);
            Intrinsics.checkNotNullParameter(carouselGuidance, "carouselGuidance");
            this.carouselGuidance = carouselGuidance;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, CarouselGuidance carouselGuidance, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                carouselGuidance = complete.carouselGuidance;
            }
            return complete.copy(carouselGuidance);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidGuidance_release, reason: from getter */
        public final CarouselGuidance getCarouselGuidance() {
            return this.carouselGuidance;
        }

        public final Complete copy(CarouselGuidance carouselGuidance) {
            Intrinsics.checkNotNullParameter(carouselGuidance, "carouselGuidance");
            return new Complete(carouselGuidance);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.carouselGuidance, ((Complete) other).carouselGuidance);
        }

        public final CarouselGuidance getCarouselGuidance$RabbitAndroidGuidance_release() {
            return this.carouselGuidance;
        }

        public int hashCode() {
            return this.carouselGuidance.hashCode();
        }

        public String toString() {
            return "Complete(carouselGuidance=" + this.carouselGuidance + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private EnrichUnableToDeliverGuidanceCommand() {
    }

    public /* synthetic */ EnrichUnableToDeliverGuidanceCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

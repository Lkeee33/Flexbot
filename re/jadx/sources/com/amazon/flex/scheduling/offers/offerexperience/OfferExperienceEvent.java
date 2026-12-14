package com.amazon.flex.scheduling.offers.offerexperience;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfferExperienceInteractor.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerexperience/OfferExperienceEvent;", "", "<init>", "()V", "LoadingOfferExperienceSchedulingOptions", "ReceivedOfferExperienceSchedulingOptions", "Lcom/amazon/flex/scheduling/offers/offerexperience/OfferExperienceEvent$LoadingOfferExperienceSchedulingOptions;", "Lcom/amazon/flex/scheduling/offers/offerexperience/OfferExperienceEvent$ReceivedOfferExperienceSchedulingOptions;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class OfferExperienceEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: OfferExperienceInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerexperience/OfferExperienceEvent$LoadingOfferExperienceSchedulingOptions;", "Lcom/amazon/flex/scheduling/offers/offerexperience/OfferExperienceEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LoadingOfferExperienceSchedulingOptions extends OfferExperienceEvent {
        public static final int $stable = 0;
        public static final LoadingOfferExperienceSchedulingOptions INSTANCE = new LoadingOfferExperienceSchedulingOptions();

        private LoadingOfferExperienceSchedulingOptions() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OfferExperienceInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerexperience/OfferExperienceEvent$ReceivedOfferExperienceSchedulingOptions;", "Lcom/amazon/flex/scheduling/offers/offerexperience/OfferExperienceEvent;", "options", "", "Lcom/amazon/flex/scheduling/offers/offerexperience/OfferExperienceDataModel;", "<init>", "(Ljava/util/List;)V", "getOptions", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReceivedOfferExperienceSchedulingOptions extends OfferExperienceEvent {
        public static final int $stable = 8;
        private final List<OfferExperienceDataModel> options;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReceivedOfferExperienceSchedulingOptions(List<OfferExperienceDataModel> options) {
            super(null);
            Intrinsics.checkNotNullParameter(options, "options");
            this.options = options;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ReceivedOfferExperienceSchedulingOptions copy$default(ReceivedOfferExperienceSchedulingOptions receivedOfferExperienceSchedulingOptions, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = receivedOfferExperienceSchedulingOptions.options;
            }
            return receivedOfferExperienceSchedulingOptions.copy(list);
        }

        public final List<OfferExperienceDataModel> component1() {
            return this.options;
        }

        public final ReceivedOfferExperienceSchedulingOptions copy(List<OfferExperienceDataModel> options) {
            Intrinsics.checkNotNullParameter(options, "options");
            return new ReceivedOfferExperienceSchedulingOptions(options);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReceivedOfferExperienceSchedulingOptions) && Intrinsics.areEqual(this.options, ((ReceivedOfferExperienceSchedulingOptions) other).options);
        }

        public final List<OfferExperienceDataModel> getOptions() {
            return this.options;
        }

        public int hashCode() {
            return this.options.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("ReceivedOfferExperienceSchedulingOptions(options=", CrashDetailKeys.CLOSED_PARENTHESIS, this.options);
        }
    }

    private OfferExperienceEvent() {
    }

    public /* synthetic */ OfferExperienceEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

package com.amazon.flex.scheduling.offers.reserveoffers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.data.offer.ReserveNowModel;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReserveOffersInteractor.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/offers/reserveoffers/ReserveOffersCommand;", "", "<init>", "()V", "GetReserveNowOffers", "RefreshReserveNowOffers", "ProcessReserveNowOffers", "Lcom/amazon/flex/scheduling/offers/reserveoffers/CalendarOffersCommand;", "Lcom/amazon/flex/scheduling/offers/reserveoffers/ReserveOffersCommand$GetReserveNowOffers;", "Lcom/amazon/flex/scheduling/offers/reserveoffers/ReserveOffersCommand$ProcessReserveNowOffers;", "Lcom/amazon/flex/scheduling/offers/reserveoffers/ReserveOffersCommand$RefreshReserveNowOffers;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReserveOffersCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ReserveOffersInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/reserveoffers/ReserveOffersCommand$GetReserveNowOffers;", "Lcom/amazon/flex/scheduling/offers/reserveoffers/ReserveOffersCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GetReserveNowOffers extends ReserveOffersCommand {
        public static final int $stable = 0;
        public static final GetReserveNowOffers INSTANCE = new GetReserveNowOffers();

        private GetReserveNowOffers() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof GetReserveNowOffers);
        }

        public int hashCode() {
            return -1532105375;
        }

        public String toString() {
            return "GetReserveNowOffers";
        }
    }

    /* JADX INFO: compiled from: ReserveOffersInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/flex/scheduling/offers/reserveoffers/ReserveOffersCommand$ProcessReserveNowOffers;", "Lcom/amazon/flex/scheduling/offers/reserveoffers/ReserveOffersCommand;", HistoryManagerImpl.INPUT_KEY, "Lcom/amazon/flex/scheduling/data/offer/ReserveNowModel;", "availableNowInfo", "Lcom/amazon/flex/scheduling/offers/reserveoffers/AvailableNowInfo;", "<init>", "(Lcom/amazon/flex/scheduling/data/offer/ReserveNowModel;Lcom/amazon/flex/scheduling/offers/reserveoffers/AvailableNowInfo;)V", "getInput", "()Lcom/amazon/flex/scheduling/data/offer/ReserveNowModel;", "getAvailableNowInfo", "()Lcom/amazon/flex/scheduling/offers/reserveoffers/AvailableNowInfo;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ProcessReserveNowOffers extends ReserveOffersCommand {
        public static final int $stable = 8;
        private final AvailableNowInfo availableNowInfo;
        private final ReserveNowModel input;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProcessReserveNowOffers(ReserveNowModel input, AvailableNowInfo availableNowInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(availableNowInfo, "availableNowInfo");
            this.input = input;
            this.availableNowInfo = availableNowInfo;
        }

        public static /* synthetic */ ProcessReserveNowOffers copy$default(ProcessReserveNowOffers processReserveNowOffers, ReserveNowModel reserveNowModel, AvailableNowInfo availableNowInfo, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                reserveNowModel = processReserveNowOffers.input;
            }
            if ((i2 & 2) != 0) {
                availableNowInfo = processReserveNowOffers.availableNowInfo;
            }
            return processReserveNowOffers.copy(reserveNowModel, availableNowInfo);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ReserveNowModel getInput() {
            return this.input;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AvailableNowInfo getAvailableNowInfo() {
            return this.availableNowInfo;
        }

        public final ProcessReserveNowOffers copy(ReserveNowModel input, AvailableNowInfo availableNowInfo) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(availableNowInfo, "availableNowInfo");
            return new ProcessReserveNowOffers(input, availableNowInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProcessReserveNowOffers)) {
                return false;
            }
            ProcessReserveNowOffers processReserveNowOffers = (ProcessReserveNowOffers) other;
            return Intrinsics.areEqual(this.input, processReserveNowOffers.input) && Intrinsics.areEqual(this.availableNowInfo, processReserveNowOffers.availableNowInfo);
        }

        public final AvailableNowInfo getAvailableNowInfo() {
            return this.availableNowInfo;
        }

        public final ReserveNowModel getInput() {
            return this.input;
        }

        public int hashCode() {
            return this.availableNowInfo.hashCode() + (this.input.hashCode() * 31);
        }

        public String toString() {
            return "ProcessReserveNowOffers(input=" + this.input + ", availableNowInfo=" + this.availableNowInfo + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ReserveOffersInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/reserveoffers/ReserveOffersCommand$RefreshReserveNowOffers;", "Lcom/amazon/flex/scheduling/offers/reserveoffers/ReserveOffersCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RefreshReserveNowOffers extends ReserveOffersCommand {
        public static final int $stable = 0;
        public static final RefreshReserveNowOffers INSTANCE = new RefreshReserveNowOffers();

        private RefreshReserveNowOffers() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof RefreshReserveNowOffers);
        }

        public int hashCode() {
            return 1481316838;
        }

        public String toString() {
            return "RefreshReserveNowOffers";
        }
    }

    private ReserveOffersCommand() {
    }

    public /* synthetic */ ReserveOffersCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

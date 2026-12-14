package com.amazon.flex.scheduling.unified.models;

import android.os.Parcelable;
import com.amazon.flex.scheduling.shared.models.DataFailure;
import com.amazon.rabbit.android.bunny.DeltaItinerarySyncManager;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import kotlin.Metadata;

/* JADX INFO: compiled from: CardActionResult.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bR\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\t\t\n\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/unified/models/CardActionResult;", "Landroid/os/Parcelable;", "needsRefresh", "", "getNeedsRefresh", "()Z", "Cancelled", CommunicationMetricFailedReason.SUCCESS, "Failure", "Lcom/amazon/flex/scheduling/unified/models/AcceptReplacementResult;", "Lcom/amazon/flex/scheduling/unified/models/AcceptResult;", "Lcom/amazon/flex/scheduling/unified/models/CardActionResult$Cancelled;", "Lcom/amazon/flex/scheduling/unified/models/CardActionResult$Failure;", "Lcom/amazon/flex/scheduling/unified/models/CardActionResult$Success;", "Lcom/amazon/flex/scheduling/unified/models/ChallengeValidationResult;", "Lcom/amazon/flex/scheduling/unified/models/DeclineResult;", "Lcom/amazon/flex/scheduling/unified/models/RequestResult;", "Lcom/amazon/flex/scheduling/unified/models/WithdrawResult;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CardActionResult extends Parcelable {

    /* JADX INFO: compiled from: CardActionResult.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/unified/models/CardActionResult$Cancelled;", "Lcom/amazon/flex/scheduling/unified/models/CardActionResult;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Cancelled extends CardActionResult {

        /* JADX INFO: compiled from: CardActionResult.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static boolean getNeedsRefresh(Cancelled cancelled) {
                return Cancelled.super.getNeedsRefresh();
            }
        }
    }

    /* JADX INFO: compiled from: CardActionResult.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean getNeedsRefresh(CardActionResult cardActionResult) {
            return CardActionResult.super.getNeedsRefresh();
        }
    }

    /* JADX INFO: compiled from: CardActionResult.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/unified/models/CardActionResult$Failure;", "Lcom/amazon/flex/scheduling/unified/models/CardActionResult;", DeltaItinerarySyncManager.METRIC_ITINERARY_SYNC_ATTEMPT_FAILURE, "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "getFailure", "()Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Failure extends CardActionResult {

        /* JADX INFO: compiled from: CardActionResult.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static boolean getNeedsRefresh(Failure failure) {
                return Failure.super.getNeedsRefresh();
            }
        }

        DataFailure getFailure();
    }

    /* JADX INFO: compiled from: CardActionResult.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/unified/models/CardActionResult$Success;", "Lcom/amazon/flex/scheduling/unified/models/CardActionResult;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Success extends CardActionResult {

        /* JADX INFO: compiled from: CardActionResult.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static boolean getNeedsRefresh(Success success) {
                return Success.super.getNeedsRefresh();
            }
        }
    }

    default boolean getNeedsRefresh() {
        return true;
    }
}

package com.amazon.flex.scheduling.unified.details;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.mvi.ViewState;
import com.amazon.flex.scheduling.unified.models.CardActionResult;
import com.amazon.flex.scheduling.validation.models.ChallengeType;
import com.amazon.flex.scheduling.vegas.models.CardDetails;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.eze.api.EzeAPIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetailsViewState.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/unified/details/DetailsViewState;", "Lcom/amazon/flex/scheduling/mvi/ViewState;", "DisplayDetails", "ValidationRequiredDialog", "OnActionResult", "Lcom/amazon/flex/scheduling/unified/details/DetailsViewState$DisplayDetails;", "Lcom/amazon/flex/scheduling/unified/details/DetailsViewState$OnActionResult;", "Lcom/amazon/flex/scheduling/unified/details/DetailsViewState$ValidationRequiredDialog;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DetailsViewState extends ViewState {

    /* JADX INFO: compiled from: DetailsViewState.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/unified/details/DetailsViewState$DisplayDetails;", "Lcom/amazon/flex/scheduling/unified/details/DetailsViewState;", EzeAPIConstants.KEY_CARD_DETAILS, "Lcom/amazon/flex/scheduling/vegas/models/CardDetails;", "<init>", "(Lcom/amazon/flex/scheduling/vegas/models/CardDetails;)V", "getCardDetails", "()Lcom/amazon/flex/scheduling/vegas/models/CardDetails;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayDetails implements DetailsViewState {
        public static final int $stable = 8;
        private final CardDetails cardDetails;

        public DisplayDetails(CardDetails cardDetails) {
            Intrinsics.checkNotNullParameter(cardDetails, "cardDetails");
            this.cardDetails = cardDetails;
        }

        public static /* synthetic */ DisplayDetails copy$default(DisplayDetails displayDetails, CardDetails cardDetails, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                cardDetails = displayDetails.cardDetails;
            }
            return displayDetails.copy(cardDetails);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CardDetails getCardDetails() {
            return this.cardDetails;
        }

        public final DisplayDetails copy(CardDetails cardDetails) {
            Intrinsics.checkNotNullParameter(cardDetails, "cardDetails");
            return new DisplayDetails(cardDetails);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayDetails) && Intrinsics.areEqual(this.cardDetails, ((DisplayDetails) other).cardDetails);
        }

        public final CardDetails getCardDetails() {
            return this.cardDetails;
        }

        public int hashCode() {
            return this.cardDetails.hashCode();
        }

        public String toString() {
            return "DisplayDetails(cardDetails=" + this.cardDetails + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: DetailsViewState.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/unified/details/DetailsViewState$OnActionResult;", "Lcom/amazon/flex/scheduling/unified/details/DetailsViewState;", "result", "Lcom/amazon/flex/scheduling/unified/models/CardActionResult;", "<init>", "(Lcom/amazon/flex/scheduling/unified/models/CardActionResult;)V", "getResult", "()Lcom/amazon/flex/scheduling/unified/models/CardActionResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnActionResult implements DetailsViewState {
        public static final int $stable = 8;
        private final CardActionResult result;

        public OnActionResult(CardActionResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ OnActionResult copy$default(OnActionResult onActionResult, CardActionResult cardActionResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                cardActionResult = onActionResult.result;
            }
            return onActionResult.copy(cardActionResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CardActionResult getResult() {
            return this.result;
        }

        public final OnActionResult copy(CardActionResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new OnActionResult(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnActionResult) && Intrinsics.areEqual(this.result, ((OnActionResult) other).result);
        }

        public final CardActionResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "OnActionResult(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: DetailsViewState.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/unified/details/DetailsViewState$ValidationRequiredDialog;", "Lcom/amazon/flex/scheduling/unified/details/DetailsViewState;", "challengeType", "Lcom/amazon/flex/scheduling/validation/models/ChallengeType;", "<init>", "(Lcom/amazon/flex/scheduling/validation/models/ChallengeType;)V", "getChallengeType", "()Lcom/amazon/flex/scheduling/validation/models/ChallengeType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ValidationRequiredDialog implements DetailsViewState {
        public static final int $stable = 8;
        private final ChallengeType challengeType;

        public ValidationRequiredDialog(ChallengeType challengeType) {
            Intrinsics.checkNotNullParameter(challengeType, "challengeType");
            this.challengeType = challengeType;
        }

        public static /* synthetic */ ValidationRequiredDialog copy$default(ValidationRequiredDialog validationRequiredDialog, ChallengeType challengeType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                challengeType = validationRequiredDialog.challengeType;
            }
            return validationRequiredDialog.copy(challengeType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ChallengeType getChallengeType() {
            return this.challengeType;
        }

        public final ValidationRequiredDialog copy(ChallengeType challengeType) {
            Intrinsics.checkNotNullParameter(challengeType, "challengeType");
            return new ValidationRequiredDialog(challengeType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ValidationRequiredDialog) && Intrinsics.areEqual(this.challengeType, ((ValidationRequiredDialog) other).challengeType);
        }

        public final ChallengeType getChallengeType() {
            return this.challengeType;
        }

        public int hashCode() {
            return this.challengeType.hashCode();
        }

        public String toString() {
            return "ValidationRequiredDialog(challengeType=" + this.challengeType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }
}

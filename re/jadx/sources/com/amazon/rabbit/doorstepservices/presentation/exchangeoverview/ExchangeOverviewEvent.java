package com.amazon.rabbit.doorstepservices.presentation.exchangeoverview;

import com.amazon.rabbit.android.bunny.DeltaItinerarySyncManager;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.doorstepservices.business.exchange.assessment.PersistedEVCOutcomePayload;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeOverviewInteractor.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewEvent;", "", "<init>", "()V", "Init", "RetryAssessmentCheck", "AssessmentCheckCompleted", "AssessmentCheckFailed", "ExchangeVerifyButtonPressed", "VerifyExchange", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewEvent$AssessmentCheckCompleted;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewEvent$AssessmentCheckFailed;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewEvent$ExchangeVerifyButtonPressed;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewEvent$Init;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewEvent$RetryAssessmentCheck;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewEvent$VerifyExchange;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ExchangeOverviewEvent {

    /* JADX INFO: compiled from: ExchangeOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewEvent$AssessmentCheckCompleted;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewEvent;", "persistedEVCOutcome", "Lcom/amazon/rabbit/doorstepservices/business/exchange/assessment/PersistedEVCOutcomePayload;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/business/exchange/assessment/PersistedEVCOutcomePayload;)V", "getPersistedEVCOutcome", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/assessment/PersistedEVCOutcomePayload;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AssessmentCheckCompleted extends ExchangeOverviewEvent {
        private final PersistedEVCOutcomePayload persistedEVCOutcome;

        public AssessmentCheckCompleted(PersistedEVCOutcomePayload persistedEVCOutcomePayload) {
            super(null);
            this.persistedEVCOutcome = persistedEVCOutcomePayload;
        }

        public static /* synthetic */ AssessmentCheckCompleted copy$default(AssessmentCheckCompleted assessmentCheckCompleted, PersistedEVCOutcomePayload persistedEVCOutcomePayload, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                persistedEVCOutcomePayload = assessmentCheckCompleted.persistedEVCOutcome;
            }
            return assessmentCheckCompleted.copy(persistedEVCOutcomePayload);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PersistedEVCOutcomePayload getPersistedEVCOutcome() {
            return this.persistedEVCOutcome;
        }

        public final AssessmentCheckCompleted copy(PersistedEVCOutcomePayload persistedEVCOutcome) {
            return new AssessmentCheckCompleted(persistedEVCOutcome);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AssessmentCheckCompleted) && Intrinsics.areEqual(this.persistedEVCOutcome, ((AssessmentCheckCompleted) other).persistedEVCOutcome);
        }

        public final PersistedEVCOutcomePayload getPersistedEVCOutcome() {
            return this.persistedEVCOutcome;
        }

        public int hashCode() {
            PersistedEVCOutcomePayload persistedEVCOutcomePayload = this.persistedEVCOutcome;
            if (persistedEVCOutcomePayload == null) {
                return 0;
            }
            return persistedEVCOutcomePayload.hashCode();
        }

        public String toString() {
            return "AssessmentCheckCompleted(persistedEVCOutcome=" + this.persistedEVCOutcome + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ExchangeOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewEvent$AssessmentCheckFailed;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewEvent;", DeltaItinerarySyncManager.METRIC_ITINERARY_SYNC_ATTEMPT_FAILURE, "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeAssessmentCheckFailure;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeAssessmentCheckFailure;)V", "getFailure", "()Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeAssessmentCheckFailure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AssessmentCheckFailed extends ExchangeOverviewEvent {
        private final ExchangeAssessmentCheckFailure failure;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssessmentCheckFailed(ExchangeAssessmentCheckFailure failure) {
            super(null);
            Intrinsics.checkNotNullParameter(failure, "failure");
            this.failure = failure;
        }

        public static /* synthetic */ AssessmentCheckFailed copy$default(AssessmentCheckFailed assessmentCheckFailed, ExchangeAssessmentCheckFailure exchangeAssessmentCheckFailure, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                exchangeAssessmentCheckFailure = assessmentCheckFailed.failure;
            }
            return assessmentCheckFailed.copy(exchangeAssessmentCheckFailure);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ExchangeAssessmentCheckFailure getFailure() {
            return this.failure;
        }

        public final AssessmentCheckFailed copy(ExchangeAssessmentCheckFailure failure) {
            Intrinsics.checkNotNullParameter(failure, "failure");
            return new AssessmentCheckFailed(failure);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AssessmentCheckFailed) && this.failure == ((AssessmentCheckFailed) other).failure;
        }

        public final ExchangeAssessmentCheckFailure getFailure() {
            return this.failure;
        }

        public int hashCode() {
            return this.failure.hashCode();
        }

        public String toString() {
            return "AssessmentCheckFailed(failure=" + this.failure + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ExchangeOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewEvent$ExchangeVerifyButtonPressed;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewEvent;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ExchangeVerifyButtonPressed extends ExchangeOverviewEvent {
        public static final ExchangeVerifyButtonPressed INSTANCE = new ExchangeVerifyButtonPressed();

        private ExchangeVerifyButtonPressed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ExchangeOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewEvent$Init;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewEvent;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Init extends ExchangeOverviewEvent {
        public static final Init INSTANCE = new Init();

        private Init() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ExchangeOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewEvent$RetryAssessmentCheck;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewEvent;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RetryAssessmentCheck extends ExchangeOverviewEvent {
        public static final RetryAssessmentCheck INSTANCE = new RetryAssessmentCheck();

        private RetryAssessmentCheck() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ExchangeOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewEvent$VerifyExchange;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewEvent;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class VerifyExchange extends ExchangeOverviewEvent {
        public static final VerifyExchange INSTANCE = new VerifyExchange();

        private VerifyExchange() {
            super(null);
        }
    }

    private ExchangeOverviewEvent() {
    }

    public /* synthetic */ ExchangeOverviewEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

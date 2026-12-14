package com.amazon.rabbit.doorstepservices.presentation.exchangeoverview;

import com.amazon.rabbit.android.bunny.DeltaItinerarySyncManager;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeOverviewInteractor.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewViewState;", "", "<init>", "()V", "Idle", "LoadingAssessment", "Ready", "AssessmentCheckFailed", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewViewState$AssessmentCheckFailed;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewViewState$Idle;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewViewState$LoadingAssessment;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewViewState$Ready;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ExchangeOverviewViewState {

    /* JADX INFO: compiled from: ExchangeOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewViewState$AssessmentCheckFailed;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewViewState;", DeltaItinerarySyncManager.METRIC_ITINERARY_SYNC_ATTEMPT_FAILURE, "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeAssessmentCheckFailure;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeAssessmentCheckFailure;)V", "getFailure", "()Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeAssessmentCheckFailure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AssessmentCheckFailed extends ExchangeOverviewViewState {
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
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewViewState$Idle;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewViewState;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Idle extends ExchangeOverviewViewState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ExchangeOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewViewState$LoadingAssessment;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewViewState;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LoadingAssessment extends ExchangeOverviewViewState {
        public static final LoadingAssessment INSTANCE = new LoadingAssessment();

        private LoadingAssessment() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ExchangeOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewViewState$Ready;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewViewState;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Ready extends ExchangeOverviewViewState {
        public static final Ready INSTANCE = new Ready();

        private Ready() {
            super(null);
        }
    }

    private ExchangeOverviewViewState() {
    }

    public /* synthetic */ ExchangeOverviewViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

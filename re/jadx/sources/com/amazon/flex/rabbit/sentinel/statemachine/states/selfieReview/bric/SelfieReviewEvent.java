package com.amazon.flex.rabbit.sentinel.statemachine.states.selfieReview.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SelfieReviewInteractor.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewEvent;", "", "<init>", "()V", "RetakePhotoRequested", "SelfieConfirmed", "OnViewPaused", "OnViewResumed", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewEvent$OnViewPaused;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewEvent$OnViewResumed;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewEvent$RetakePhotoRequested;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewEvent$SelfieConfirmed;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SelfieReviewEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: SelfieReviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewEvent$OnViewPaused;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewEvent;", "<init>", "()V", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnViewPaused extends SelfieReviewEvent {
        public static final int $stable = 0;
        public static final OnViewPaused INSTANCE = new OnViewPaused();

        private OnViewPaused() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SelfieReviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewEvent$OnViewResumed;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewEvent;", "<init>", "()V", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnViewResumed extends SelfieReviewEvent {
        public static final int $stable = 0;
        public static final OnViewResumed INSTANCE = new OnViewResumed();

        private OnViewResumed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SelfieReviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewEvent$RetakePhotoRequested;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewEvent;", "<init>", "()V", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RetakePhotoRequested extends SelfieReviewEvent {
        public static final int $stable = 0;
        public static final RetakePhotoRequested INSTANCE = new RetakePhotoRequested();

        private RetakePhotoRequested() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SelfieReviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewEvent$SelfieConfirmed;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewEvent;", "<init>", "()V", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SelfieConfirmed extends SelfieReviewEvent {
        public static final int $stable = 0;
        public static final SelfieConfirmed INSTANCE = new SelfieConfirmed();

        private SelfieConfirmed() {
            super(null);
        }
    }

    private SelfieReviewEvent() {
    }

    public /* synthetic */ SelfieReviewEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

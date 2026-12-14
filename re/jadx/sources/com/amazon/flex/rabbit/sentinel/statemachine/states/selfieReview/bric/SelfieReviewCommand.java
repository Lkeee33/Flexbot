package com.amazon.flex.rabbit.sentinel.statemachine.states.selfieReview.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SelfieReviewInteractor.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewCommand;", "", "<init>", "()V", "RetakePhoto", "SelfieConfirmed", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewCommand$RetakePhoto;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewCommand$SelfieConfirmed;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SelfieReviewCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: SelfieReviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewCommand$RetakePhoto;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewCommand;", "<init>", "()V", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RetakePhoto extends SelfieReviewCommand {
        public static final int $stable = 0;
        public static final RetakePhoto INSTANCE = new RetakePhoto();

        private RetakePhoto() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SelfieReviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewCommand$SelfieConfirmed;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/selfieReview/bric/SelfieReviewCommand;", "<init>", "()V", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SelfieConfirmed extends SelfieReviewCommand {
        public static final int $stable = 0;
        public static final SelfieConfirmed INSTANCE = new SelfieConfirmed();

        private SelfieConfirmed() {
            super(null);
        }
    }

    private SelfieReviewCommand() {
    }

    public /* synthetic */ SelfieReviewCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

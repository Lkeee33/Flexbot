package com.amazon.rabbit.android.instacheck.bric.photofeedback;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DisplayPhotoFeedbackInteractor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/photofeedback/DisplayPhotoFeedbackCommand;", "", "<init>", "()V", "Retake", "Continue", "Lcom/amazon/rabbit/android/instacheck/bric/photofeedback/DisplayPhotoFeedbackCommand$Continue;", "Lcom/amazon/rabbit/android/instacheck/bric/photofeedback/DisplayPhotoFeedbackCommand$Retake;", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DisplayPhotoFeedbackCommand {

    /* JADX INFO: compiled from: DisplayPhotoFeedbackInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/photofeedback/DisplayPhotoFeedbackCommand$Continue;", "Lcom/amazon/rabbit/android/instacheck/bric/photofeedback/DisplayPhotoFeedbackCommand;", "<init>", "()V", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Continue extends DisplayPhotoFeedbackCommand {
        public static final Continue INSTANCE = new Continue();

        private Continue() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DisplayPhotoFeedbackInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/photofeedback/DisplayPhotoFeedbackCommand$Retake;", "Lcom/amazon/rabbit/android/instacheck/bric/photofeedback/DisplayPhotoFeedbackCommand;", "<init>", "()V", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Retake extends DisplayPhotoFeedbackCommand {
        public static final Retake INSTANCE = new Retake();

        private Retake() {
            super(null);
        }
    }

    private DisplayPhotoFeedbackCommand() {
    }

    public /* synthetic */ DisplayPhotoFeedbackCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

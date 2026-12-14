package com.amazon.rabbit.android.instacheck.bric.photofeedback;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DisplayPhotoFeedbackInteractor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/photofeedback/DisplayPhotoFeedbackEvent;", "", "<init>", "()V", "InitializeView", "ContinueButtonPressed", "RetakeButtonPressed", "Lcom/amazon/rabbit/android/instacheck/bric/photofeedback/DisplayPhotoFeedbackEvent$ContinueButtonPressed;", "Lcom/amazon/rabbit/android/instacheck/bric/photofeedback/DisplayPhotoFeedbackEvent$InitializeView;", "Lcom/amazon/rabbit/android/instacheck/bric/photofeedback/DisplayPhotoFeedbackEvent$RetakeButtonPressed;", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DisplayPhotoFeedbackEvent {

    /* JADX INFO: compiled from: DisplayPhotoFeedbackInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/photofeedback/DisplayPhotoFeedbackEvent$ContinueButtonPressed;", "Lcom/amazon/rabbit/android/instacheck/bric/photofeedback/DisplayPhotoFeedbackEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ContinueButtonPressed extends DisplayPhotoFeedbackEvent {
        public static final ContinueButtonPressed INSTANCE = new ContinueButtonPressed();

        private ContinueButtonPressed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ContinueButtonPressed);
        }

        public int hashCode() {
            return 64202128;
        }

        public String toString() {
            return "ContinueButtonPressed";
        }
    }

    /* JADX INFO: compiled from: DisplayPhotoFeedbackInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/photofeedback/DisplayPhotoFeedbackEvent$InitializeView;", "Lcom/amazon/rabbit/android/instacheck/bric/photofeedback/DisplayPhotoFeedbackEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InitializeView extends DisplayPhotoFeedbackEvent {
        public static final InitializeView INSTANCE = new InitializeView();

        private InitializeView() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof InitializeView);
        }

        public int hashCode() {
            return -104239666;
        }

        public String toString() {
            return "InitializeView";
        }
    }

    /* JADX INFO: compiled from: DisplayPhotoFeedbackInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/photofeedback/DisplayPhotoFeedbackEvent$RetakeButtonPressed;", "Lcom/amazon/rabbit/android/instacheck/bric/photofeedback/DisplayPhotoFeedbackEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RetakeButtonPressed extends DisplayPhotoFeedbackEvent {
        public static final RetakeButtonPressed INSTANCE = new RetakeButtonPressed();

        private RetakeButtonPressed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof RetakeButtonPressed);
        }

        public int hashCode() {
            return -1739483747;
        }

        public String toString() {
            return "RetakeButtonPressed";
        }
    }

    private DisplayPhotoFeedbackEvent() {
    }

    public /* synthetic */ DisplayPhotoFeedbackEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

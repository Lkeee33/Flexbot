package com.amazon.rabbit.android.communication.iris.parentlist;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackParentListInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/parentlist/FeedbackParentListEvent;", "", "<init>", "()V", "OptionSelected", "FeedbackParentListSetup", "Lcom/amazon/rabbit/android/communication/iris/parentlist/FeedbackParentListEvent$FeedbackParentListSetup;", "Lcom/amazon/rabbit/android/communication/iris/parentlist/FeedbackParentListEvent$OptionSelected;", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FeedbackParentListEvent {

    /* JADX INFO: compiled from: FeedbackParentListInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/parentlist/FeedbackParentListEvent$FeedbackParentListSetup;", "Lcom/amazon/rabbit/android/communication/iris/parentlist/FeedbackParentListEvent;", "<init>", "()V", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FeedbackParentListSetup extends FeedbackParentListEvent {
        public static final FeedbackParentListSetup INSTANCE = new FeedbackParentListSetup();

        private FeedbackParentListSetup() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: FeedbackParentListInteractor.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/parentlist/FeedbackParentListEvent$OptionSelected;", "Lcom/amazon/rabbit/android/communication/iris/parentlist/FeedbackParentListEvent;", "answerId", "", "<init>", "(Ljava/lang/String;)V", "getAnswerId", "()Ljava/lang/String;", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OptionSelected extends FeedbackParentListEvent {
        private final String answerId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OptionSelected(String answerId) {
            super(null);
            Intrinsics.checkNotNullParameter(answerId, "answerId");
            this.answerId = answerId;
        }

        public final String getAnswerId() {
            return this.answerId;
        }
    }

    private FeedbackParentListEvent() {
    }

    public /* synthetic */ FeedbackParentListEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

package com.amazon.feedback.widgets.parentlistwithstatus;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ParentListWithStatusInteractor.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/feedback/widgets/parentlistwithstatus/ParentListWithStatusEvent;", "", "<init>", "()V", "FeedbackParentListWithStatusSetup", "Lcom/amazon/feedback/widgets/parentlistwithstatus/ParentListWithStatusEvent$FeedbackParentListWithStatusSetup;", "RabbitDeliveryInstructionFeedbackIngress-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ParentListWithStatusEvent {

    /* JADX INFO: compiled from: ParentListWithStatusInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/feedback/widgets/parentlistwithstatus/ParentListWithStatusEvent$FeedbackParentListWithStatusSetup;", "Lcom/amazon/feedback/widgets/parentlistwithstatus/ParentListWithStatusEvent;", "<init>", "()V", "RabbitDeliveryInstructionFeedbackIngress-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FeedbackParentListWithStatusSetup extends ParentListWithStatusEvent {
        public static final FeedbackParentListWithStatusSetup INSTANCE = new FeedbackParentListWithStatusSetup();

        private FeedbackParentListWithStatusSetup() {
            super(null);
        }
    }

    private ParentListWithStatusEvent() {
    }

    public /* synthetic */ ParentListWithStatusEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

package com.amazon.rabbit.android.communication.iris.parentlist;

import com.amazon.rabbit.android.communication.iris.models.FeedbackEventData;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackParentListInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/parentlist/FeedbackParentListCommand;", "", "answerEventData", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackEventData;", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "Lcom/amazon/rabbit/android/communication/iris/parentlist/EventType;", "<init>", "(Lcom/amazon/rabbit/android/communication/iris/models/FeedbackEventData;Lcom/amazon/rabbit/android/communication/iris/parentlist/EventType;)V", "getAnswerEventData", "()Lcom/amazon/rabbit/android/communication/iris/models/FeedbackEventData;", "getEventType", "()Lcom/amazon/rabbit/android/communication/iris/parentlist/EventType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FeedbackParentListCommand {
    private final FeedbackEventData answerEventData;
    private final EventType eventType;

    public FeedbackParentListCommand(FeedbackEventData answerEventData, EventType eventType) {
        Intrinsics.checkNotNullParameter(answerEventData, "answerEventData");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.answerEventData = answerEventData;
        this.eventType = eventType;
    }

    public static /* synthetic */ FeedbackParentListCommand copy$default(FeedbackParentListCommand feedbackParentListCommand, FeedbackEventData feedbackEventData, EventType eventType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            feedbackEventData = feedbackParentListCommand.answerEventData;
        }
        if ((i2 & 2) != 0) {
            eventType = feedbackParentListCommand.eventType;
        }
        return feedbackParentListCommand.copy(feedbackEventData, eventType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FeedbackEventData getAnswerEventData() {
        return this.answerEventData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EventType getEventType() {
        return this.eventType;
    }

    public final FeedbackParentListCommand copy(FeedbackEventData answerEventData, EventType eventType) {
        Intrinsics.checkNotNullParameter(answerEventData, "answerEventData");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new FeedbackParentListCommand(answerEventData, eventType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackParentListCommand)) {
            return false;
        }
        FeedbackParentListCommand feedbackParentListCommand = (FeedbackParentListCommand) other;
        return Intrinsics.areEqual(this.answerEventData, feedbackParentListCommand.answerEventData) && this.eventType == feedbackParentListCommand.eventType;
    }

    public final FeedbackEventData getAnswerEventData() {
        return this.answerEventData;
    }

    public final EventType getEventType() {
        return this.eventType;
    }

    public int hashCode() {
        return this.eventType.hashCode() + (this.answerEventData.hashCode() * 31);
    }

    public String toString() {
        return "FeedbackParentListCommand(answerEventData=" + this.answerEventData + ", eventType=" + this.eventType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

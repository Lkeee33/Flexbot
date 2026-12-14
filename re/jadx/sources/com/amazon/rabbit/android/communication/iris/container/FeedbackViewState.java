package com.amazon.rabbit.android.communication.iris.container;

import com.amazon.rabbit.android.communication.iris.models.FeedbackEventData;
import com.amazon.rabbit.android.communication.iris.models.FeedbackSheet;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackContainerInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/container/FeedbackViewState;", "", "<init>", "()V", "DisplayQuestion", "UpdateDisplay", "Lcom/amazon/rabbit/android/communication/iris/container/FeedbackViewState$DisplayQuestion;", "Lcom/amazon/rabbit/android/communication/iris/container/FeedbackViewState$UpdateDisplay;", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FeedbackViewState {

    /* JADX INFO: compiled from: FeedbackContainerInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/container/FeedbackViewState$DisplayQuestion;", "Lcom/amazon/rabbit/android/communication/iris/container/FeedbackViewState;", "sheet", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackSheet;", "<init>", "(Lcom/amazon/rabbit/android/communication/iris/models/FeedbackSheet;)V", "getSheet", "()Lcom/amazon/rabbit/android/communication/iris/models/FeedbackSheet;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayQuestion extends FeedbackViewState {
        private final FeedbackSheet sheet;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayQuestion(FeedbackSheet sheet) {
            super(null);
            Intrinsics.checkNotNullParameter(sheet, "sheet");
            this.sheet = sheet;
        }

        public static /* synthetic */ DisplayQuestion copy$default(DisplayQuestion displayQuestion, FeedbackSheet feedbackSheet, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                feedbackSheet = displayQuestion.sheet;
            }
            return displayQuestion.copy(feedbackSheet);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FeedbackSheet getSheet() {
            return this.sheet;
        }

        public final DisplayQuestion copy(FeedbackSheet sheet) {
            Intrinsics.checkNotNullParameter(sheet, "sheet");
            return new DisplayQuestion(sheet);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayQuestion) && Intrinsics.areEqual(this.sheet, ((DisplayQuestion) other).sheet);
        }

        public final FeedbackSheet getSheet() {
            return this.sheet;
        }

        public int hashCode() {
            return this.sheet.hashCode();
        }

        public String toString() {
            return "DisplayQuestion(sheet=" + this.sheet + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: FeedbackContainerInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/container/FeedbackViewState$UpdateDisplay;", "Lcom/amazon/rabbit/android/communication/iris/container/FeedbackViewState;", "feedbackEventData", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackEventData;", "<init>", "(Lcom/amazon/rabbit/android/communication/iris/models/FeedbackEventData;)V", "getFeedbackEventData", "()Lcom/amazon/rabbit/android/communication/iris/models/FeedbackEventData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdateDisplay extends FeedbackViewState {
        private final FeedbackEventData feedbackEventData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateDisplay(FeedbackEventData feedbackEventData) {
            super(null);
            Intrinsics.checkNotNullParameter(feedbackEventData, "feedbackEventData");
            this.feedbackEventData = feedbackEventData;
        }

        public static /* synthetic */ UpdateDisplay copy$default(UpdateDisplay updateDisplay, FeedbackEventData feedbackEventData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                feedbackEventData = updateDisplay.feedbackEventData;
            }
            return updateDisplay.copy(feedbackEventData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FeedbackEventData getFeedbackEventData() {
            return this.feedbackEventData;
        }

        public final UpdateDisplay copy(FeedbackEventData feedbackEventData) {
            Intrinsics.checkNotNullParameter(feedbackEventData, "feedbackEventData");
            return new UpdateDisplay(feedbackEventData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateDisplay) && Intrinsics.areEqual(this.feedbackEventData, ((UpdateDisplay) other).feedbackEventData);
        }

        public final FeedbackEventData getFeedbackEventData() {
            return this.feedbackEventData;
        }

        public int hashCode() {
            return this.feedbackEventData.hashCode();
        }

        public String toString() {
            return "UpdateDisplay(feedbackEventData=" + this.feedbackEventData + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private FeedbackViewState() {
    }

    public /* synthetic */ FeedbackViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

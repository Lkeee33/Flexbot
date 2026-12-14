package com.amazon.rabbit.android.shared.view;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.shared.ValidationType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidationFeedbackAnimationView.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/shared/view/FeedbackViewPropertyCustomStringWrapper;", "Lcom/amazon/rabbit/android/shared/view/FeedbackViewProperty;", "validationType", "Lcom/amazon/rabbit/android/shared/ValidationType;", FeedbackDaoConstants.COL_APP_FEEDBACK_TEXT, "", "<init>", "(Lcom/amazon/rabbit/android/shared/ValidationType;Ljava/lang/String;)V", "getValidationType", "()Lcom/amazon/rabbit/android/shared/ValidationType;", "getFeedbackText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FeedbackViewPropertyCustomStringWrapper implements FeedbackViewProperty {
    public static final int $stable = 0;
    private final String feedbackText;
    private final ValidationType validationType;

    public FeedbackViewPropertyCustomStringWrapper(ValidationType validationType, String str) {
        Intrinsics.checkNotNullParameter(validationType, "validationType");
        this.validationType = validationType;
        this.feedbackText = str;
    }

    public static /* synthetic */ FeedbackViewPropertyCustomStringWrapper copy$default(FeedbackViewPropertyCustomStringWrapper feedbackViewPropertyCustomStringWrapper, ValidationType validationType, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            validationType = feedbackViewPropertyCustomStringWrapper.validationType;
        }
        if ((i2 & 2) != 0) {
            str = feedbackViewPropertyCustomStringWrapper.feedbackText;
        }
        return feedbackViewPropertyCustomStringWrapper.copy(validationType, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ValidationType getValidationType() {
        return this.validationType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFeedbackText() {
        return this.feedbackText;
    }

    public final FeedbackViewPropertyCustomStringWrapper copy(ValidationType validationType, String feedbackText) {
        Intrinsics.checkNotNullParameter(validationType, "validationType");
        return new FeedbackViewPropertyCustomStringWrapper(validationType, feedbackText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackViewPropertyCustomStringWrapper)) {
            return false;
        }
        FeedbackViewPropertyCustomStringWrapper feedbackViewPropertyCustomStringWrapper = (FeedbackViewPropertyCustomStringWrapper) other;
        return this.validationType == feedbackViewPropertyCustomStringWrapper.validationType && Intrinsics.areEqual(this.feedbackText, feedbackViewPropertyCustomStringWrapper.feedbackText);
    }

    public final String getFeedbackText() {
        return this.feedbackText;
    }

    @Override // com.amazon.rabbit.android.shared.view.FeedbackViewProperty
    public ValidationType getValidationType() {
        return this.validationType;
    }

    public int hashCode() {
        int iHashCode = this.validationType.hashCode() * 31;
        String str = this.feedbackText;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "FeedbackViewPropertyCustomStringWrapper(validationType=" + this.validationType + ", feedbackText=" + this.feedbackText + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

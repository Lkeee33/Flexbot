package com.amazon.rabbit.android.shared.view;

import androidx.annotation.StringRes;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.shared.ValidationType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidationFeedbackAnimationView.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/shared/view/FeedbackViewPropertyWrapper;", "Lcom/amazon/rabbit/android/shared/view/FeedbackViewProperty;", "validationType", "Lcom/amazon/rabbit/android/shared/ValidationType;", "feedbackTextId", "", "<init>", "(Lcom/amazon/rabbit/android/shared/ValidationType;Ljava/lang/Integer;)V", "getValidationType", "()Lcom/amazon/rabbit/android/shared/ValidationType;", "getFeedbackTextId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Lcom/amazon/rabbit/android/shared/ValidationType;Ljava/lang/Integer;)Lcom/amazon/rabbit/android/shared/view/FeedbackViewPropertyWrapper;", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FeedbackViewPropertyWrapper implements FeedbackViewProperty {
    public static final int $stable = 0;
    private final Integer feedbackTextId;
    private final ValidationType validationType;

    public FeedbackViewPropertyWrapper(ValidationType validationType, @StringRes Integer num) {
        Intrinsics.checkNotNullParameter(validationType, "validationType");
        this.validationType = validationType;
        this.feedbackTextId = num;
    }

    public static /* synthetic */ FeedbackViewPropertyWrapper copy$default(FeedbackViewPropertyWrapper feedbackViewPropertyWrapper, ValidationType validationType, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            validationType = feedbackViewPropertyWrapper.validationType;
        }
        if ((i2 & 2) != 0) {
            num = feedbackViewPropertyWrapper.feedbackTextId;
        }
        return feedbackViewPropertyWrapper.copy(validationType, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ValidationType getValidationType() {
        return this.validationType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getFeedbackTextId() {
        return this.feedbackTextId;
    }

    public final FeedbackViewPropertyWrapper copy(ValidationType validationType, @StringRes Integer feedbackTextId) {
        Intrinsics.checkNotNullParameter(validationType, "validationType");
        return new FeedbackViewPropertyWrapper(validationType, feedbackTextId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackViewPropertyWrapper)) {
            return false;
        }
        FeedbackViewPropertyWrapper feedbackViewPropertyWrapper = (FeedbackViewPropertyWrapper) other;
        return this.validationType == feedbackViewPropertyWrapper.validationType && Intrinsics.areEqual(this.feedbackTextId, feedbackViewPropertyWrapper.feedbackTextId);
    }

    public final Integer getFeedbackTextId() {
        return this.feedbackTextId;
    }

    @Override // com.amazon.rabbit.android.shared.view.FeedbackViewProperty
    public ValidationType getValidationType() {
        return this.validationType;
    }

    public int hashCode() {
        int iHashCode = this.validationType.hashCode() * 31;
        Integer num = this.feedbackTextId;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "FeedbackViewPropertyWrapper(validationType=" + this.validationType + ", feedbackTextId=" + this.feedbackTextId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

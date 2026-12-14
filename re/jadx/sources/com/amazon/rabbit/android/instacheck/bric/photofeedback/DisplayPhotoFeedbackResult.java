package com.amazon.rabbit.android.instacheck.bric.photofeedback;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayPhotoFeedbackContract.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/photofeedback/DisplayPhotoFeedbackResult;", "", "action", "Lcom/amazon/rabbit/android/instacheck/bric/photofeedback/DisplayPhotoFeedbackAction;", "<init>", "(Lcom/amazon/rabbit/android/instacheck/bric/photofeedback/DisplayPhotoFeedbackAction;)V", "getAction", "()Lcom/amazon/rabbit/android/instacheck/bric/photofeedback/DisplayPhotoFeedbackAction;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DisplayPhotoFeedbackResult {
    private final DisplayPhotoFeedbackAction action;

    public DisplayPhotoFeedbackResult(DisplayPhotoFeedbackAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
    }

    public static /* synthetic */ DisplayPhotoFeedbackResult copy$default(DisplayPhotoFeedbackResult displayPhotoFeedbackResult, DisplayPhotoFeedbackAction displayPhotoFeedbackAction, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            displayPhotoFeedbackAction = displayPhotoFeedbackResult.action;
        }
        return displayPhotoFeedbackResult.copy(displayPhotoFeedbackAction);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DisplayPhotoFeedbackAction getAction() {
        return this.action;
    }

    public final DisplayPhotoFeedbackResult copy(DisplayPhotoFeedbackAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new DisplayPhotoFeedbackResult(action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DisplayPhotoFeedbackResult) && this.action == ((DisplayPhotoFeedbackResult) other).action;
    }

    public final DisplayPhotoFeedbackAction getAction() {
        return this.action;
    }

    public int hashCode() {
        return this.action.hashCode();
    }

    public String toString() {
        return "DisplayPhotoFeedbackResult(action=" + this.action + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

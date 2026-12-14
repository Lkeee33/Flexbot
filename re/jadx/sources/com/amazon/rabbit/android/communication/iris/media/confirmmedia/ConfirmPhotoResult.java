package com.amazon.rabbit.android.communication.iris.media.confirmmedia;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfirmPhotoContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoResult;", "", "action", "Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoAction;", "retakeCount", "", "<init>", "(Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoAction;I)V", "getAction$RabbitFeedback_Android_release", "()Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoAction;", "getRetakeCount$RabbitFeedback_Android_release", "()I", "component1", "component1$RabbitFeedback_Android_release", "component2", "component2$RabbitFeedback_Android_release", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ConfirmPhotoResult {
    private final ConfirmPhotoAction action;
    private final int retakeCount;

    public ConfirmPhotoResult(ConfirmPhotoAction action, int i2) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
        this.retakeCount = i2;
    }

    public static /* synthetic */ ConfirmPhotoResult copy$default(ConfirmPhotoResult confirmPhotoResult, ConfirmPhotoAction confirmPhotoAction, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            confirmPhotoAction = confirmPhotoResult.action;
        }
        if ((i3 & 2) != 0) {
            i2 = confirmPhotoResult.retakeCount;
        }
        return confirmPhotoResult.copy(confirmPhotoAction, i2);
    }

    /* JADX INFO: renamed from: component1$RabbitFeedback_Android_release, reason: from getter */
    public final ConfirmPhotoAction getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2$RabbitFeedback_Android_release, reason: from getter */
    public final int getRetakeCount() {
        return this.retakeCount;
    }

    public final ConfirmPhotoResult copy(ConfirmPhotoAction action, int retakeCount) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new ConfirmPhotoResult(action, retakeCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfirmPhotoResult)) {
            return false;
        }
        ConfirmPhotoResult confirmPhotoResult = (ConfirmPhotoResult) other;
        return this.action == confirmPhotoResult.action && this.retakeCount == confirmPhotoResult.retakeCount;
    }

    public final ConfirmPhotoAction getAction$RabbitFeedback_Android_release() {
        return this.action;
    }

    public final int getRetakeCount$RabbitFeedback_Android_release() {
        return this.retakeCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.retakeCount) + (this.action.hashCode() * 31);
    }

    public String toString() {
        return "ConfirmPhotoResult(action=" + this.action + ", retakeCount=" + this.retakeCount + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

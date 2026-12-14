package com.amazon.rabbit.android.routingFeedback.models;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackDataModels.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/routingFeedback/models/AlertMessageInput;", "", "confirmationTitle", "", "confirmationMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getConfirmationTitle", "()Ljava/lang/String;", "setConfirmationTitle", "(Ljava/lang/String;)V", "getConfirmationMessage", "setConfirmationMessage", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitRoutingFeedbackIngress-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AlertMessageInput {
    private String confirmationMessage;
    private String confirmationTitle;

    public AlertMessageInput(String confirmationTitle, String confirmationMessage) {
        Intrinsics.checkNotNullParameter(confirmationTitle, "confirmationTitle");
        Intrinsics.checkNotNullParameter(confirmationMessage, "confirmationMessage");
        this.confirmationTitle = confirmationTitle;
        this.confirmationMessage = confirmationMessage;
    }

    public static /* synthetic */ AlertMessageInput copy$default(AlertMessageInput alertMessageInput, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = alertMessageInput.confirmationTitle;
        }
        if ((i2 & 2) != 0) {
            str2 = alertMessageInput.confirmationMessage;
        }
        return alertMessageInput.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfirmationTitle() {
        return this.confirmationTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConfirmationMessage() {
        return this.confirmationMessage;
    }

    public final AlertMessageInput copy(String confirmationTitle, String confirmationMessage) {
        Intrinsics.checkNotNullParameter(confirmationTitle, "confirmationTitle");
        Intrinsics.checkNotNullParameter(confirmationMessage, "confirmationMessage");
        return new AlertMessageInput(confirmationTitle, confirmationMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlertMessageInput)) {
            return false;
        }
        AlertMessageInput alertMessageInput = (AlertMessageInput) other;
        return Intrinsics.areEqual(this.confirmationTitle, alertMessageInput.confirmationTitle) && Intrinsics.areEqual(this.confirmationMessage, alertMessageInput.confirmationMessage);
    }

    public final String getConfirmationMessage() {
        return this.confirmationMessage;
    }

    public final String getConfirmationTitle() {
        return this.confirmationTitle;
    }

    public int hashCode() {
        return this.confirmationMessage.hashCode() + (this.confirmationTitle.hashCode() * 31);
    }

    public final void setConfirmationMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.confirmationMessage = str;
    }

    public final void setConfirmationTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.confirmationTitle = str;
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("AlertMessageInput(confirmationTitle=", this.confirmationTitle, ", confirmationMessage=", this.confirmationMessage, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

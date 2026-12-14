package com.amazon.rabbit.android.communication.iris.utils;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;

/* JADX INFO: compiled from: CheckSkipStatusTaskHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/utils/CheckSkipStatusTaskHandlerOutput;", "", "userSkippedSurvey", "", "<init>", "(Z)V", "getUserSkippedSurvey", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CheckSkipStatusTaskHandlerOutput {
    private final boolean userSkippedSurvey;

    public CheckSkipStatusTaskHandlerOutput(boolean z2) {
        this.userSkippedSurvey = z2;
    }

    public static /* synthetic */ CheckSkipStatusTaskHandlerOutput copy$default(CheckSkipStatusTaskHandlerOutput checkSkipStatusTaskHandlerOutput, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = checkSkipStatusTaskHandlerOutput.userSkippedSurvey;
        }
        return checkSkipStatusTaskHandlerOutput.copy(z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getUserSkippedSurvey() {
        return this.userSkippedSurvey;
    }

    public final CheckSkipStatusTaskHandlerOutput copy(boolean userSkippedSurvey) {
        return new CheckSkipStatusTaskHandlerOutput(userSkippedSurvey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CheckSkipStatusTaskHandlerOutput) && this.userSkippedSurvey == ((CheckSkipStatusTaskHandlerOutput) other).userSkippedSurvey;
    }

    public final boolean getUserSkippedSurvey() {
        return this.userSkippedSurvey;
    }

    public int hashCode() {
        return Boolean.hashCode(this.userSkippedSurvey);
    }

    public String toString() {
        return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("CheckSkipStatusTaskHandlerOutput(userSkippedSurvey=", CrashDetailKeys.CLOSED_PARENTHESIS, this.userSkippedSurvey);
    }
}

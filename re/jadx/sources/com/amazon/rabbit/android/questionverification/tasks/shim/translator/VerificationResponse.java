package com.amazon.rabbit.android.questionverification.tasks.shim.translator;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemVerificationShimTranslationModels.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/VerificationResponse;", "", "verificationResponseLabel", "", "verificationResponseData", "Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/VerificationResponseData;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/VerificationResponseData;)V", "getVerificationResponseLabel", "()Ljava/lang/String;", "getVerificationResponseData", "()Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/VerificationResponseData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VerificationResponse {
    private final VerificationResponseData verificationResponseData;
    private final String verificationResponseLabel;

    public VerificationResponse(String str, VerificationResponseData verificationResponseData) {
        this.verificationResponseLabel = str;
        this.verificationResponseData = verificationResponseData;
    }

    public static /* synthetic */ VerificationResponse copy$default(VerificationResponse verificationResponse, String str, VerificationResponseData verificationResponseData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = verificationResponse.verificationResponseLabel;
        }
        if ((i2 & 2) != 0) {
            verificationResponseData = verificationResponse.verificationResponseData;
        }
        return verificationResponse.copy(str, verificationResponseData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVerificationResponseLabel() {
        return this.verificationResponseLabel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VerificationResponseData getVerificationResponseData() {
        return this.verificationResponseData;
    }

    public final VerificationResponse copy(String verificationResponseLabel, VerificationResponseData verificationResponseData) {
        return new VerificationResponse(verificationResponseLabel, verificationResponseData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerificationResponse)) {
            return false;
        }
        VerificationResponse verificationResponse = (VerificationResponse) other;
        return Intrinsics.areEqual(this.verificationResponseLabel, verificationResponse.verificationResponseLabel) && Intrinsics.areEqual(this.verificationResponseData, verificationResponse.verificationResponseData);
    }

    public final VerificationResponseData getVerificationResponseData() {
        return this.verificationResponseData;
    }

    public final String getVerificationResponseLabel() {
        return this.verificationResponseLabel;
    }

    public int hashCode() {
        String str = this.verificationResponseLabel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        VerificationResponseData verificationResponseData = this.verificationResponseData;
        return iHashCode + (verificationResponseData != null ? verificationResponseData.hashCode() : 0);
    }

    public String toString() {
        return "VerificationResponse(verificationResponseLabel=" + this.verificationResponseLabel + ", verificationResponseData=" + this.verificationResponseData + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

package com.amazon.rabbit.android.questionverification.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Question.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/models/QuestionVerificationResult;", "", "primaryResult", "", "associatedResults", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getPrimaryResult$RabbitAndroidQuestionVerification_release", "()Ljava/lang/String;", "getAssociatedResults$RabbitAndroidQuestionVerification_release", "()Ljava/util/Map;", "component1", "component1$RabbitAndroidQuestionVerification_release", "component2", "component2$RabbitAndroidQuestionVerification_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QuestionVerificationResult {
    private final Map<String, String> associatedResults;
    private final String primaryResult;

    public QuestionVerificationResult(String primaryResult, Map<String, String> associatedResults) {
        Intrinsics.checkNotNullParameter(primaryResult, "primaryResult");
        Intrinsics.checkNotNullParameter(associatedResults, "associatedResults");
        this.primaryResult = primaryResult;
        this.associatedResults = associatedResults;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuestionVerificationResult copy$default(QuestionVerificationResult questionVerificationResult, String str, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = questionVerificationResult.primaryResult;
        }
        if ((i2 & 2) != 0) {
            map = questionVerificationResult.associatedResults;
        }
        return questionVerificationResult.copy(str, map);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidQuestionVerification_release, reason: from getter */
    public final String getPrimaryResult() {
        return this.primaryResult;
    }

    public final Map<String, String> component2$RabbitAndroidQuestionVerification_release() {
        return this.associatedResults;
    }

    public final QuestionVerificationResult copy(String primaryResult, Map<String, String> associatedResults) {
        Intrinsics.checkNotNullParameter(primaryResult, "primaryResult");
        Intrinsics.checkNotNullParameter(associatedResults, "associatedResults");
        return new QuestionVerificationResult(primaryResult, associatedResults);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionVerificationResult)) {
            return false;
        }
        QuestionVerificationResult questionVerificationResult = (QuestionVerificationResult) other;
        return Intrinsics.areEqual(this.primaryResult, questionVerificationResult.primaryResult) && Intrinsics.areEqual(this.associatedResults, questionVerificationResult.associatedResults);
    }

    public final Map<String, String> getAssociatedResults$RabbitAndroidQuestionVerification_release() {
        return this.associatedResults;
    }

    public final String getPrimaryResult$RabbitAndroidQuestionVerification_release() {
        return this.primaryResult;
    }

    public int hashCode() {
        return this.associatedResults.hashCode() + (this.primaryResult.hashCode() * 31);
    }

    public String toString() {
        return "QuestionVerificationResult(primaryResult=" + this.primaryResult + ", associatedResults=" + this.associatedResults + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

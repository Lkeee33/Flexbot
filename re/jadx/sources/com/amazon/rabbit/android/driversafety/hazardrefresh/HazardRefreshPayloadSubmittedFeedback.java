package com.amazon.rabbit.android.driversafety.hazardrefresh;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HazardRefreshPayload.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/driversafety/hazardrefresh/HazardRefreshPayloadSubmittedFeedback;", "", "questionId", "", "answerIdList", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getQuestionId", "()Ljava/lang/String;", "getAnswerIdList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitHazardFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HazardRefreshPayloadSubmittedFeedback {
    private final List<String> answerIdList;
    private final String questionId;

    public HazardRefreshPayloadSubmittedFeedback(String questionId, List<String> answerIdList) {
        Intrinsics.checkNotNullParameter(questionId, "questionId");
        Intrinsics.checkNotNullParameter(answerIdList, "answerIdList");
        this.questionId = questionId;
        this.answerIdList = answerIdList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HazardRefreshPayloadSubmittedFeedback copy$default(HazardRefreshPayloadSubmittedFeedback hazardRefreshPayloadSubmittedFeedback, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = hazardRefreshPayloadSubmittedFeedback.questionId;
        }
        if ((i2 & 2) != 0) {
            list = hazardRefreshPayloadSubmittedFeedback.answerIdList;
        }
        return hazardRefreshPayloadSubmittedFeedback.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    public final List<String> component2() {
        return this.answerIdList;
    }

    public final HazardRefreshPayloadSubmittedFeedback copy(String questionId, List<String> answerIdList) {
        Intrinsics.checkNotNullParameter(questionId, "questionId");
        Intrinsics.checkNotNullParameter(answerIdList, "answerIdList");
        return new HazardRefreshPayloadSubmittedFeedback(questionId, answerIdList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HazardRefreshPayloadSubmittedFeedback)) {
            return false;
        }
        HazardRefreshPayloadSubmittedFeedback hazardRefreshPayloadSubmittedFeedback = (HazardRefreshPayloadSubmittedFeedback) other;
        return Intrinsics.areEqual(this.questionId, hazardRefreshPayloadSubmittedFeedback.questionId) && Intrinsics.areEqual(this.answerIdList, hazardRefreshPayloadSubmittedFeedback.answerIdList);
    }

    public final List<String> getAnswerIdList() {
        return this.answerIdList;
    }

    public final String getQuestionId() {
        return this.questionId;
    }

    public int hashCode() {
        return this.answerIdList.hashCode() + (this.questionId.hashCode() * 31);
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("HazardRefreshPayloadSubmittedFeedback(questionId=", this.questionId, ", answerIdList=", CrashDetailKeys.CLOSED_PARENTHESIS, this.answerIdList);
    }
}

package com.amazon.rabbit.android.data.feedback.model;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.accesscommontypes.DeviceSetting$Builder$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BusinessHourSubmittedFeedback.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003J/\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0004HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/data/feedback/model/BusinessHourSubmittedFeedback;", "", "answerIdList", "", "", "questionId", "metadata", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getAnswerIdList", "()Ljava/util/List;", "getQuestionId", "()Ljava/lang/String;", "getMetadata", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BusinessHourSubmittedFeedback {
    public static final int $stable = 8;

    @SerializedName("answerIdList")
    private final List<String> answerIdList;

    @SerializedName("metadata")
    private final String metadata;

    @SerializedName("questionId")
    private final String questionId;

    public BusinessHourSubmittedFeedback(List<String> answerIdList, String questionId, String str) {
        Intrinsics.checkNotNullParameter(answerIdList, "answerIdList");
        Intrinsics.checkNotNullParameter(questionId, "questionId");
        this.answerIdList = answerIdList;
        this.questionId = questionId;
        this.metadata = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BusinessHourSubmittedFeedback copy$default(BusinessHourSubmittedFeedback businessHourSubmittedFeedback, List list, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = businessHourSubmittedFeedback.answerIdList;
        }
        if ((i2 & 2) != 0) {
            str = businessHourSubmittedFeedback.questionId;
        }
        if ((i2 & 4) != 0) {
            str2 = businessHourSubmittedFeedback.metadata;
        }
        return businessHourSubmittedFeedback.copy(list, str, str2);
    }

    public final List<String> component1() {
        return this.answerIdList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMetadata() {
        return this.metadata;
    }

    public final BusinessHourSubmittedFeedback copy(List<String> answerIdList, String questionId, String metadata) {
        Intrinsics.checkNotNullParameter(answerIdList, "answerIdList");
        Intrinsics.checkNotNullParameter(questionId, "questionId");
        return new BusinessHourSubmittedFeedback(answerIdList, questionId, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BusinessHourSubmittedFeedback)) {
            return false;
        }
        BusinessHourSubmittedFeedback businessHourSubmittedFeedback = (BusinessHourSubmittedFeedback) other;
        return Intrinsics.areEqual(this.answerIdList, businessHourSubmittedFeedback.answerIdList) && Intrinsics.areEqual(this.questionId, businessHourSubmittedFeedback.questionId) && Intrinsics.areEqual(this.metadata, businessHourSubmittedFeedback.metadata);
    }

    public final List<String> getAnswerIdList() {
        return this.answerIdList;
    }

    public final String getMetadata() {
        return this.metadata;
    }

    public final String getQuestionId() {
        return this.questionId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.answerIdList.hashCode() * 31, 31, this.questionId);
        String str = this.metadata;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        List<String> list = this.answerIdList;
        String str = this.questionId;
        return G$$ExternalSyntheticOutline0.m(DeviceSetting$Builder$$ExternalSyntheticOutline0.m("BusinessHourSubmittedFeedback(answerIdList=", ", questionId=", str, ", metadata=", list), this.metadata, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

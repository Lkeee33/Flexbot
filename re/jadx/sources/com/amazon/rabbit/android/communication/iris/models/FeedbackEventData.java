package com.amazon.rabbit.android.communication.iris.models;

import a.J$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.core.graphics.CanvasKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackModels.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003Jm\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\u0007HÆ\u0001J\u0014\u0010#\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0014R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0016\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014¨\u0006("}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/models/FeedbackEventData;", "", "freeFormAnswer", "", "answerIdList", "", "isFulfilled", "", "optional", "showSubmitButton", "next", "submittedFeedback", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackComponentContent;", "skipped", "<init>", "(Ljava/lang/String;Ljava/util/List;ZZZLjava/lang/String;Ljava/util/List;Z)V", "getFreeFormAnswer", "()Ljava/lang/String;", "getAnswerIdList", "()Ljava/util/List;", "()Z", "getOptional", "getShowSubmitButton", "getNext", "getSubmittedFeedback", "getSkipped", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FeedbackEventData {

    @SerializedName("answerIdList")
    private final List<String> answerIdList;

    @SerializedName("freeFormAnswer")
    private final String freeFormAnswer;

    @SerializedName("isFulfilled")
    private final boolean isFulfilled;

    @SerializedName("next")
    private final String next;

    @SerializedName("optional")
    private final boolean optional;

    @SerializedName("showSubmitButton")
    private final boolean showSubmitButton;

    @SerializedName("skipped")
    private final boolean skipped;

    @SerializedName("submittedFeedback")
    private final List<FeedbackComponentContent> submittedFeedback;

    public FeedbackEventData() {
        this(null, null, false, false, false, null, null, false, 255, null);
    }

    public FeedbackEventData(String str, List<String> list, boolean z2, boolean z3, boolean z4, String str2, List<FeedbackComponentContent> list2, boolean z5) {
        this.freeFormAnswer = str;
        this.answerIdList = list;
        this.isFulfilled = z2;
        this.optional = z3;
        this.showSubmitButton = z4;
        this.next = str2;
        this.submittedFeedback = list2;
        this.skipped = z5;
    }

    public /* synthetic */ FeedbackEventData(String str, List list, boolean z2, boolean z3, boolean z4, String str2, List list2, boolean z5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : list, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? false : z3, (i2 & 16) != 0 ? false : z4, (i2 & 32) != 0 ? null : str2, (i2 & 64) != 0 ? null : list2, (i2 & 128) != 0 ? false : z5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeedbackEventData copy$default(FeedbackEventData feedbackEventData, String str, List list, boolean z2, boolean z3, boolean z4, String str2, List list2, boolean z5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = feedbackEventData.freeFormAnswer;
        }
        if ((i2 & 2) != 0) {
            list = feedbackEventData.answerIdList;
        }
        if ((i2 & 4) != 0) {
            z2 = feedbackEventData.isFulfilled;
        }
        if ((i2 & 8) != 0) {
            z3 = feedbackEventData.optional;
        }
        if ((i2 & 16) != 0) {
            z4 = feedbackEventData.showSubmitButton;
        }
        if ((i2 & 32) != 0) {
            str2 = feedbackEventData.next;
        }
        if ((i2 & 64) != 0) {
            list2 = feedbackEventData.submittedFeedback;
        }
        if ((i2 & 128) != 0) {
            z5 = feedbackEventData.skipped;
        }
        List list3 = list2;
        boolean z6 = z5;
        boolean z7 = z4;
        String str3 = str2;
        return feedbackEventData.copy(str, list, z2, z3, z7, str3, list3, z6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFreeFormAnswer() {
        return this.freeFormAnswer;
    }

    public final List<String> component2() {
        return this.answerIdList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsFulfilled() {
        return this.isFulfilled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getOptional() {
        return this.optional;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShowSubmitButton() {
        return this.showSubmitButton;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNext() {
        return this.next;
    }

    public final List<FeedbackComponentContent> component7() {
        return this.submittedFeedback;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getSkipped() {
        return this.skipped;
    }

    public final FeedbackEventData copy(String freeFormAnswer, List<String> answerIdList, boolean isFulfilled, boolean optional, boolean showSubmitButton, String next, List<FeedbackComponentContent> submittedFeedback, boolean skipped) {
        return new FeedbackEventData(freeFormAnswer, answerIdList, isFulfilled, optional, showSubmitButton, next, submittedFeedback, skipped);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackEventData)) {
            return false;
        }
        FeedbackEventData feedbackEventData = (FeedbackEventData) other;
        return Intrinsics.areEqual(this.freeFormAnswer, feedbackEventData.freeFormAnswer) && Intrinsics.areEqual(this.answerIdList, feedbackEventData.answerIdList) && this.isFulfilled == feedbackEventData.isFulfilled && this.optional == feedbackEventData.optional && this.showSubmitButton == feedbackEventData.showSubmitButton && Intrinsics.areEqual(this.next, feedbackEventData.next) && Intrinsics.areEqual(this.submittedFeedback, feedbackEventData.submittedFeedback) && this.skipped == feedbackEventData.skipped;
    }

    public final List<String> getAnswerIdList() {
        return this.answerIdList;
    }

    public final String getFreeFormAnswer() {
        return this.freeFormAnswer;
    }

    public final String getNext() {
        return this.next;
    }

    public final boolean getOptional() {
        return this.optional;
    }

    public final boolean getShowSubmitButton() {
        return this.showSubmitButton;
    }

    public final boolean getSkipped() {
        return this.skipped;
    }

    public final List<FeedbackComponentContent> getSubmittedFeedback() {
        return this.submittedFeedback;
    }

    public int hashCode() {
        String str = this.freeFormAnswer;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.answerIdList;
        int iM = J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m((iHashCode + (list == null ? 0 : list.hashCode())) * 31, 31, this.isFulfilled), 31, this.optional), 31, this.showSubmitButton);
        String str2 = this.next;
        int iHashCode2 = (iM + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<FeedbackComponentContent> list2 = this.submittedFeedback;
        return Boolean.hashCode(this.skipped) + ((iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31);
    }

    public final boolean isFulfilled() {
        return this.isFulfilled;
    }

    public String toString() {
        String str = this.freeFormAnswer;
        List<String> list = this.answerIdList;
        boolean z2 = this.isFulfilled;
        boolean z3 = this.optional;
        boolean z4 = this.showSubmitButton;
        String str2 = this.next;
        List<FeedbackComponentContent> list2 = this.submittedFeedback;
        boolean z5 = this.skipped;
        StringBuilder sbM = V$$ExternalSyntheticOutline0.m("FeedbackEventData(freeFormAnswer=", str, ", answerIdList=", ", isFulfilled=", list);
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z2, ", optional=", z3, ", showSubmitButton=");
        CanvasKt$$ExternalSyntheticOutline0.m(", next=", str2, ", submittedFeedback=", sbM, z4);
        sbM.append(list2);
        sbM.append(", skipped=");
        sbM.append(z5);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}

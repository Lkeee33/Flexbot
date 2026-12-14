package com.amazon.rabbit.android.communication.iris.parentlist;

import com.amazon.accesscommontypes.DeviceSetting$Builder$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.communication.iris.models.FeedbackOption;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackParentListInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003JB\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0006HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/parentlist/FeedbackParentListViewState;", "", "options", "", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackOption;", "selectedAnswerId", "", "show", "", "question", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getOptions", "()Ljava/util/List;", "getSelectedAnswerId", "()Ljava/lang/String;", "getShow", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getQuestion", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/amazon/rabbit/android/communication/iris/parentlist/FeedbackParentListViewState;", "equals", "", "other", "hashCode", "toString", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FeedbackParentListViewState {
    private final List<FeedbackOption> options;
    private final String question;
    private final String selectedAnswerId;
    private final Integer show;

    public FeedbackParentListViewState(List<FeedbackOption> options, String str, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.options = options;
        this.selectedAnswerId = str;
        this.show = num;
        this.question = str2;
    }

    public /* synthetic */ FeedbackParentListViewState(List list, String str, Integer num, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeedbackParentListViewState copy$default(FeedbackParentListViewState feedbackParentListViewState, List list, String str, Integer num, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = feedbackParentListViewState.options;
        }
        if ((i2 & 2) != 0) {
            str = feedbackParentListViewState.selectedAnswerId;
        }
        if ((i2 & 4) != 0) {
            num = feedbackParentListViewState.show;
        }
        if ((i2 & 8) != 0) {
            str2 = feedbackParentListViewState.question;
        }
        return feedbackParentListViewState.copy(list, str, num, str2);
    }

    public final List<FeedbackOption> component1() {
        return this.options;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSelectedAnswerId() {
        return this.selectedAnswerId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getShow() {
        return this.show;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getQuestion() {
        return this.question;
    }

    public final FeedbackParentListViewState copy(List<FeedbackOption> options, String selectedAnswerId, Integer show, String question) {
        Intrinsics.checkNotNullParameter(options, "options");
        return new FeedbackParentListViewState(options, selectedAnswerId, show, question);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackParentListViewState)) {
            return false;
        }
        FeedbackParentListViewState feedbackParentListViewState = (FeedbackParentListViewState) other;
        return Intrinsics.areEqual(this.options, feedbackParentListViewState.options) && Intrinsics.areEqual(this.selectedAnswerId, feedbackParentListViewState.selectedAnswerId) && Intrinsics.areEqual(this.show, feedbackParentListViewState.show) && Intrinsics.areEqual(this.question, feedbackParentListViewState.question);
    }

    public final List<FeedbackOption> getOptions() {
        return this.options;
    }

    public final String getQuestion() {
        return this.question;
    }

    public final String getSelectedAnswerId() {
        return this.selectedAnswerId;
    }

    public final Integer getShow() {
        return this.show;
    }

    public int hashCode() {
        int iHashCode = this.options.hashCode() * 31;
        String str = this.selectedAnswerId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.show;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.question;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        List<FeedbackOption> list = this.options;
        String str = this.selectedAnswerId;
        Integer num = this.show;
        String str2 = this.question;
        StringBuilder sbM = DeviceSetting$Builder$$ExternalSyntheticOutline0.m("FeedbackParentListViewState(options=", ", selectedAnswerId=", str, ", show=", list);
        sbM.append(num);
        sbM.append(", question=");
        sbM.append(str2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}

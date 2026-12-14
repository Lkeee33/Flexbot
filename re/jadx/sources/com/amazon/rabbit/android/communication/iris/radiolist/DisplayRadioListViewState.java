package com.amazon.rabbit.android.communication.iris.radiolist;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.accesscommontypes.DeviceSetting$Builder$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.communication.iris.models.FeedbackOption;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RadioListFeedbackInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0006HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/radiolist/DisplayRadioListViewState;", "", "options", "", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackOption;", "selectedOption", "", "question", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getOptions", "()Ljava/util/List;", "getSelectedOption", "()Ljava/lang/String;", "getQuestion", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DisplayRadioListViewState {
    private final List<FeedbackOption> options;
    private final String question;
    private final String selectedOption;

    public DisplayRadioListViewState(List<FeedbackOption> options, String selectedOption, String str) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(selectedOption, "selectedOption");
        this.options = options;
        this.selectedOption = selectedOption;
        this.question = str;
    }

    public /* synthetic */ DisplayRadioListViewState(List list, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, (i2 & 4) != 0 ? null : str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DisplayRadioListViewState copy$default(DisplayRadioListViewState displayRadioListViewState, List list, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = displayRadioListViewState.options;
        }
        if ((i2 & 2) != 0) {
            str = displayRadioListViewState.selectedOption;
        }
        if ((i2 & 4) != 0) {
            str2 = displayRadioListViewState.question;
        }
        return displayRadioListViewState.copy(list, str, str2);
    }

    public final List<FeedbackOption> component1() {
        return this.options;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSelectedOption() {
        return this.selectedOption;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getQuestion() {
        return this.question;
    }

    public final DisplayRadioListViewState copy(List<FeedbackOption> options, String selectedOption, String question) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(selectedOption, "selectedOption");
        return new DisplayRadioListViewState(options, selectedOption, question);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayRadioListViewState)) {
            return false;
        }
        DisplayRadioListViewState displayRadioListViewState = (DisplayRadioListViewState) other;
        return Intrinsics.areEqual(this.options, displayRadioListViewState.options) && Intrinsics.areEqual(this.selectedOption, displayRadioListViewState.selectedOption) && Intrinsics.areEqual(this.question, displayRadioListViewState.question);
    }

    public final List<FeedbackOption> getOptions() {
        return this.options;
    }

    public final String getQuestion() {
        return this.question;
    }

    public final String getSelectedOption() {
        return this.selectedOption;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.options.hashCode() * 31, 31, this.selectedOption);
        String str = this.question;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        List<FeedbackOption> list = this.options;
        String str = this.selectedOption;
        return G$$ExternalSyntheticOutline0.m(DeviceSetting$Builder$$ExternalSyntheticOutline0.m("DisplayRadioListViewState(options=", ", selectedOption=", str, ", question=", list), this.question, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

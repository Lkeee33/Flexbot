package com.amazon.rabbit.android.instacheck.bric.reasonselect;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetectEgregiousReasonSelectionInteractor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionViewState;", "", "questionText", "", "buttonText", "optionSelected", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getQuestionText", "()Ljava/lang/String;", "getButtonText", "getOptionSelected", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DetectEgregiousReasonSelectionViewState {
    private final String buttonText;
    private final boolean optionSelected;
    private final String questionText;

    public DetectEgregiousReasonSelectionViewState(String str, String str2, boolean z2) {
        this.questionText = str;
        this.buttonText = str2;
        this.optionSelected = z2;
    }

    public /* synthetic */ DetectEgregiousReasonSelectionViewState(String str, String str2, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, z2);
    }

    public static /* synthetic */ DetectEgregiousReasonSelectionViewState copy$default(DetectEgregiousReasonSelectionViewState detectEgregiousReasonSelectionViewState, String str, String str2, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = detectEgregiousReasonSelectionViewState.questionText;
        }
        if ((i2 & 2) != 0) {
            str2 = detectEgregiousReasonSelectionViewState.buttonText;
        }
        if ((i2 & 4) != 0) {
            z2 = detectEgregiousReasonSelectionViewState.optionSelected;
        }
        return detectEgregiousReasonSelectionViewState.copy(str, str2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuestionText() {
        return this.questionText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getOptionSelected() {
        return this.optionSelected;
    }

    public final DetectEgregiousReasonSelectionViewState copy(String questionText, String buttonText, boolean optionSelected) {
        return new DetectEgregiousReasonSelectionViewState(questionText, buttonText, optionSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetectEgregiousReasonSelectionViewState)) {
            return false;
        }
        DetectEgregiousReasonSelectionViewState detectEgregiousReasonSelectionViewState = (DetectEgregiousReasonSelectionViewState) other;
        return Intrinsics.areEqual(this.questionText, detectEgregiousReasonSelectionViewState.questionText) && Intrinsics.areEqual(this.buttonText, detectEgregiousReasonSelectionViewState.buttonText) && this.optionSelected == detectEgregiousReasonSelectionViewState.optionSelected;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final boolean getOptionSelected() {
        return this.optionSelected;
    }

    public final String getQuestionText() {
        return this.questionText;
    }

    public int hashCode() {
        String str = this.questionText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.buttonText;
        return Boolean.hashCode(this.optionSelected) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.questionText;
        String str2 = this.buttonText;
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("DetectEgregiousReasonSelectionViewState(questionText=", str, ", buttonText=", str2, ", optionSelected="), this.optionSelected, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

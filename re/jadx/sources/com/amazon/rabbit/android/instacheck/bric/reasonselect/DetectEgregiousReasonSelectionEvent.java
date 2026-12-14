package com.amazon.rabbit.android.instacheck.bric.reasonselect;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.selectsingleoption.SelectSingleOption;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetectEgregiousReasonSelectionInteractor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionEvent;", "", "<init>", "()V", "Init", "ReasonSelected", "ContinueButtonPressed", "Reset", "Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionEvent$ContinueButtonPressed;", "Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionEvent$Init;", "Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionEvent$ReasonSelected;", "Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionEvent$Reset;", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DetectEgregiousReasonSelectionEvent {

    /* JADX INFO: compiled from: DetectEgregiousReasonSelectionInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionEvent$ContinueButtonPressed;", "Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionEvent;", "<init>", "()V", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ContinueButtonPressed extends DetectEgregiousReasonSelectionEvent {
        public static final ContinueButtonPressed INSTANCE = new ContinueButtonPressed();

        private ContinueButtonPressed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DetectEgregiousReasonSelectionInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionEvent$Init;", "Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionEvent;", "<init>", "()V", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Init extends DetectEgregiousReasonSelectionEvent {
        public static final Init INSTANCE = new Init();

        private Init() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DetectEgregiousReasonSelectionInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionEvent$ReasonSelected;", "Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionEvent;", "reasonOption", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;", "<init>", "(Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;)V", "getReasonOption", "()Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReasonSelected extends DetectEgregiousReasonSelectionEvent {
        private final SelectSingleOption reasonOption;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReasonSelected(SelectSingleOption reasonOption) {
            super(null);
            Intrinsics.checkNotNullParameter(reasonOption, "reasonOption");
            this.reasonOption = reasonOption;
        }

        public static /* synthetic */ ReasonSelected copy$default(ReasonSelected reasonSelected, SelectSingleOption selectSingleOption, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                selectSingleOption = reasonSelected.reasonOption;
            }
            return reasonSelected.copy(selectSingleOption);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SelectSingleOption getReasonOption() {
            return this.reasonOption;
        }

        public final ReasonSelected copy(SelectSingleOption reasonOption) {
            Intrinsics.checkNotNullParameter(reasonOption, "reasonOption");
            return new ReasonSelected(reasonOption);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReasonSelected) && Intrinsics.areEqual(this.reasonOption, ((ReasonSelected) other).reasonOption);
        }

        public final SelectSingleOption getReasonOption() {
            return this.reasonOption;
        }

        public int hashCode() {
            return this.reasonOption.hashCode();
        }

        public String toString() {
            return "ReasonSelected(reasonOption=" + this.reasonOption + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: DetectEgregiousReasonSelectionInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionEvent$Reset;", "Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionEvent;", "<init>", "()V", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Reset extends DetectEgregiousReasonSelectionEvent {
        public static final Reset INSTANCE = new Reset();

        private Reset() {
            super(null);
        }
    }

    private DetectEgregiousReasonSelectionEvent() {
    }

    public /* synthetic */ DetectEgregiousReasonSelectionEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

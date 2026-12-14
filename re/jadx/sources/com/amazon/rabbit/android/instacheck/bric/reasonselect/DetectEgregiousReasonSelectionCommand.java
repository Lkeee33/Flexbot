package com.amazon.rabbit.android.instacheck.bric.reasonselect;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetectEgregiousReasonSelectionInteractor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionCommand;", "", "<init>", "()V", "SelectedReason", "Continue", "Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionCommand$Continue;", "Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionCommand$SelectedReason;", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DetectEgregiousReasonSelectionCommand {

    /* JADX INFO: compiled from: DetectEgregiousReasonSelectionInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionCommand$Continue;", "Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionCommand;", "<init>", "()V", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Continue extends DetectEgregiousReasonSelectionCommand {
        public static final Continue INSTANCE = new Continue();

        private Continue() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DetectEgregiousReasonSelectionInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionCommand$SelectedReason;", "Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionCommand;", "selectedOption", "", "<init>", "(Ljava/lang/String;)V", "getSelectedOption", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SelectedReason extends DetectEgregiousReasonSelectionCommand {
        private final String selectedOption;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectedReason(String selectedOption) {
            super(null);
            Intrinsics.checkNotNullParameter(selectedOption, "selectedOption");
            this.selectedOption = selectedOption;
        }

        public static /* synthetic */ SelectedReason copy$default(SelectedReason selectedReason, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = selectedReason.selectedOption;
            }
            return selectedReason.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSelectedOption() {
            return this.selectedOption;
        }

        public final SelectedReason copy(String selectedOption) {
            Intrinsics.checkNotNullParameter(selectedOption, "selectedOption");
            return new SelectedReason(selectedOption);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SelectedReason) && Intrinsics.areEqual(this.selectedOption, ((SelectedReason) other).selectedOption);
        }

        public final String getSelectedOption() {
            return this.selectedOption;
        }

        public int hashCode() {
            return this.selectedOption.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("SelectedReason(selectedOption=", this.selectedOption, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private DetectEgregiousReasonSelectionCommand() {
    }

    public /* synthetic */ DetectEgregiousReasonSelectionCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

package com.amazon.rabbit.android.presentation.checkin.linkedhelper.linkedcheckinworkflowmanager;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinkedCheckinWorkflowManagerInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent;", "", "<init>", "()V", "ScreenLaunched", "LaunchLinkedCheckinHelperDetailsScreen", "UnableToCheckinHelpOptionClicked", "LinkedCheckinHelperDetailsComplete", "SkipLinkedCheckinComplete", "DisplayErrorNotification", "UnableToCheckinReasonCodeSelected", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent$DisplayErrorNotification;", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent$LaunchLinkedCheckinHelperDetailsScreen;", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent$LinkedCheckinHelperDetailsComplete;", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent$ScreenLaunched;", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent$SkipLinkedCheckinComplete;", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent$UnableToCheckinHelpOptionClicked;", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent$UnableToCheckinReasonCodeSelected;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LinkedCheckinWorkflowManagerEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: LinkedCheckinWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent$DisplayErrorNotification;", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent;", "errorText", "", "<init>", "(Ljava/lang/String;)V", "getErrorText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayErrorNotification extends LinkedCheckinWorkflowManagerEvent {
        public static final int $stable = 0;
        private final String errorText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayErrorNotification(String errorText) {
            super(null);
            Intrinsics.checkNotNullParameter(errorText, "errorText");
            this.errorText = errorText;
        }

        public static /* synthetic */ DisplayErrorNotification copy$default(DisplayErrorNotification displayErrorNotification, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = displayErrorNotification.errorText;
            }
            return displayErrorNotification.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getErrorText() {
            return this.errorText;
        }

        public final DisplayErrorNotification copy(String errorText) {
            Intrinsics.checkNotNullParameter(errorText, "errorText");
            return new DisplayErrorNotification(errorText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayErrorNotification) && Intrinsics.areEqual(this.errorText, ((DisplayErrorNotification) other).errorText);
        }

        public final String getErrorText() {
            return this.errorText;
        }

        public int hashCode() {
            return this.errorText.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("DisplayErrorNotification(errorText=", this.errorText, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: LinkedCheckinWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent$LaunchLinkedCheckinHelperDetailsScreen;", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LaunchLinkedCheckinHelperDetailsScreen extends LinkedCheckinWorkflowManagerEvent {
        public static final int $stable = 0;
        public static final LaunchLinkedCheckinHelperDetailsScreen INSTANCE = new LaunchLinkedCheckinHelperDetailsScreen();

        private LaunchLinkedCheckinHelperDetailsScreen() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LinkedCheckinWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent$LinkedCheckinHelperDetailsComplete;", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LinkedCheckinHelperDetailsComplete extends LinkedCheckinWorkflowManagerEvent {
        public static final int $stable = 0;
        public static final LinkedCheckinHelperDetailsComplete INSTANCE = new LinkedCheckinHelperDetailsComplete();

        private LinkedCheckinHelperDetailsComplete() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LinkedCheckinWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent$ScreenLaunched;", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScreenLaunched extends LinkedCheckinWorkflowManagerEvent {
        public static final int $stable = 0;
        public static final ScreenLaunched INSTANCE = new ScreenLaunched();

        private ScreenLaunched() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LinkedCheckinWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent$SkipLinkedCheckinComplete;", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SkipLinkedCheckinComplete extends LinkedCheckinWorkflowManagerEvent {
        public static final int $stable = 0;
        public static final SkipLinkedCheckinComplete INSTANCE = new SkipLinkedCheckinComplete();

        private SkipLinkedCheckinComplete() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LinkedCheckinWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent$UnableToCheckinHelpOptionClicked;", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UnableToCheckinHelpOptionClicked extends LinkedCheckinWorkflowManagerEvent {
        public static final int $stable = 0;
        public static final UnableToCheckinHelpOptionClicked INSTANCE = new UnableToCheckinHelpOptionClicked();

        private UnableToCheckinHelpOptionClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LinkedCheckinWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent$UnableToCheckinReasonCodeSelected;", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedcheckinworkflowmanager/LinkedCheckinWorkflowManagerEvent;", "reasonCode", "", "<init>", "(Ljava/lang/String;)V", "getReasonCode", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UnableToCheckinReasonCodeSelected extends LinkedCheckinWorkflowManagerEvent {
        public static final int $stable = 0;
        private final String reasonCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnableToCheckinReasonCodeSelected(String reasonCode) {
            super(null);
            Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
            this.reasonCode = reasonCode;
        }

        public static /* synthetic */ UnableToCheckinReasonCodeSelected copy$default(UnableToCheckinReasonCodeSelected unableToCheckinReasonCodeSelected, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = unableToCheckinReasonCodeSelected.reasonCode;
            }
            return unableToCheckinReasonCodeSelected.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReasonCode() {
            return this.reasonCode;
        }

        public final UnableToCheckinReasonCodeSelected copy(String reasonCode) {
            Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
            return new UnableToCheckinReasonCodeSelected(reasonCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UnableToCheckinReasonCodeSelected) && Intrinsics.areEqual(this.reasonCode, ((UnableToCheckinReasonCodeSelected) other).reasonCode);
        }

        public final String getReasonCode() {
            return this.reasonCode;
        }

        public int hashCode() {
            return this.reasonCode.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("UnableToCheckinReasonCodeSelected(reasonCode=", this.reasonCode, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private LinkedCheckinWorkflowManagerEvent() {
    }

    public /* synthetic */ LinkedCheckinWorkflowManagerEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

package com.amazon.rabbit.android.presentation.checkin.linkedhelper.linkedhelperdetails;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinkedCheckinHelperDetailsInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedhelperdetails/LinkedCheckinHelperDetailsCommand;", "", "<init>", "()V", "FinishLinkedCheckinHelperDetails", "DelegateHelpOptionClicked", "ValidateLinkedHelperAlias", "StartLinkedHelperSession", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedhelperdetails/LinkedCheckinHelperDetailsCommand$DelegateHelpOptionClicked;", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedhelperdetails/LinkedCheckinHelperDetailsCommand$FinishLinkedCheckinHelperDetails;", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedhelperdetails/LinkedCheckinHelperDetailsCommand$StartLinkedHelperSession;", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedhelperdetails/LinkedCheckinHelperDetailsCommand$ValidateLinkedHelperAlias;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LinkedCheckinHelperDetailsCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: LinkedCheckinHelperDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedhelperdetails/LinkedCheckinHelperDetailsCommand$DelegateHelpOptionClicked;", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedhelperdetails/LinkedCheckinHelperDetailsCommand;", "tag", "", "<init>", "(Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DelegateHelpOptionClicked extends LinkedCheckinHelperDetailsCommand {
        public static final int $stable = 0;
        private final String tag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DelegateHelpOptionClicked(String tag) {
            super(null);
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.tag = tag;
        }

        public static /* synthetic */ DelegateHelpOptionClicked copy$default(DelegateHelpOptionClicked delegateHelpOptionClicked, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = delegateHelpOptionClicked.tag;
            }
            return delegateHelpOptionClicked.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        public final DelegateHelpOptionClicked copy(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            return new DelegateHelpOptionClicked(tag);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DelegateHelpOptionClicked) && Intrinsics.areEqual(this.tag, ((DelegateHelpOptionClicked) other).tag);
        }

        public final String getTag() {
            return this.tag;
        }

        public int hashCode() {
            return this.tag.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("DelegateHelpOptionClicked(tag=", this.tag, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: LinkedCheckinHelperDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedhelperdetails/LinkedCheckinHelperDetailsCommand$FinishLinkedCheckinHelperDetails;", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedhelperdetails/LinkedCheckinHelperDetailsCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FinishLinkedCheckinHelperDetails extends LinkedCheckinHelperDetailsCommand {
        public static final int $stable = 0;
        public static final FinishLinkedCheckinHelperDetails INSTANCE = new FinishLinkedCheckinHelperDetails();

        private FinishLinkedCheckinHelperDetails() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LinkedCheckinHelperDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedhelperdetails/LinkedCheckinHelperDetailsCommand$StartLinkedHelperSession;", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedhelperdetails/LinkedCheckinHelperDetailsCommand;", "providerId", "", "<init>", "(Ljava/lang/String;)V", "getProviderId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StartLinkedHelperSession extends LinkedCheckinHelperDetailsCommand {
        public static final int $stable = 0;
        private final String providerId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartLinkedHelperSession(String providerId) {
            super(null);
            Intrinsics.checkNotNullParameter(providerId, "providerId");
            this.providerId = providerId;
        }

        public static /* synthetic */ StartLinkedHelperSession copy$default(StartLinkedHelperSession startLinkedHelperSession, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = startLinkedHelperSession.providerId;
            }
            return startLinkedHelperSession.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProviderId() {
            return this.providerId;
        }

        public final StartLinkedHelperSession copy(String providerId) {
            Intrinsics.checkNotNullParameter(providerId, "providerId");
            return new StartLinkedHelperSession(providerId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StartLinkedHelperSession) && Intrinsics.areEqual(this.providerId, ((StartLinkedHelperSession) other).providerId);
        }

        public final String getProviderId() {
            return this.providerId;
        }

        public int hashCode() {
            return this.providerId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("StartLinkedHelperSession(providerId=", this.providerId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: LinkedCheckinHelperDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedhelperdetails/LinkedCheckinHelperDetailsCommand$ValidateLinkedHelperAlias;", "Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedhelperdetails/LinkedCheckinHelperDetailsCommand;", "helperAlias", "", "<init>", "(Ljava/lang/String;)V", "getHelperAlias", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ValidateLinkedHelperAlias extends LinkedCheckinHelperDetailsCommand {
        public static final int $stable = 0;
        private final String helperAlias;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ValidateLinkedHelperAlias(String helperAlias) {
            super(null);
            Intrinsics.checkNotNullParameter(helperAlias, "helperAlias");
            this.helperAlias = helperAlias;
        }

        public static /* synthetic */ ValidateLinkedHelperAlias copy$default(ValidateLinkedHelperAlias validateLinkedHelperAlias, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = validateLinkedHelperAlias.helperAlias;
            }
            return validateLinkedHelperAlias.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHelperAlias() {
            return this.helperAlias;
        }

        public final ValidateLinkedHelperAlias copy(String helperAlias) {
            Intrinsics.checkNotNullParameter(helperAlias, "helperAlias");
            return new ValidateLinkedHelperAlias(helperAlias);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ValidateLinkedHelperAlias) && Intrinsics.areEqual(this.helperAlias, ((ValidateLinkedHelperAlias) other).helperAlias);
        }

        public final String getHelperAlias() {
            return this.helperAlias;
        }

        public int hashCode() {
            return this.helperAlias.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ValidateLinkedHelperAlias(helperAlias=", this.helperAlias, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private LinkedCheckinHelperDetailsCommand() {
    }

    public /* synthetic */ LinkedCheckinHelperDetailsCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

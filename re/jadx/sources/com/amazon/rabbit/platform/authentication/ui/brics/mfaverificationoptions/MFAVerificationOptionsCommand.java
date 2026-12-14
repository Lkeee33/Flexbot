package com.amazon.rabbit.platform.authentication.ui.brics.mfaverificationoptions;

import androidx.autofill.HintConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MFAVerificationOptionsInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/mfaverificationoptions/MFAVerificationOptionsCommand;", "", "<init>", "()V", "ShowChallengeVerificationPage", "LoadMFAOptions", "Lcom/amazon/rabbit/platform/authentication/ui/brics/mfaverificationoptions/MFAVerificationOptionsCommand$LoadMFAOptions;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/mfaverificationoptions/MFAVerificationOptionsCommand$ShowChallengeVerificationPage;", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MFAVerificationOptionsCommand {

    /* JADX INFO: compiled from: MFAVerificationOptionsInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/mfaverificationoptions/MFAVerificationOptionsCommand$LoadMFAOptions;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/mfaverificationoptions/MFAVerificationOptionsCommand;", HintConstants.AUTOFILL_HINT_USERNAME, "", "<init>", "(Ljava/lang/String;)V", "getUsername", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LoadMFAOptions extends MFAVerificationOptionsCommand {
        private final String username;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadMFAOptions(String username) {
            super(null);
            Intrinsics.checkNotNullParameter(username, "username");
            this.username = username;
        }

        public static /* synthetic */ LoadMFAOptions copy$default(LoadMFAOptions loadMFAOptions, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = loadMFAOptions.username;
            }
            return loadMFAOptions.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUsername() {
            return this.username;
        }

        public final LoadMFAOptions copy(String username) {
            Intrinsics.checkNotNullParameter(username, "username");
            return new LoadMFAOptions(username);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadMFAOptions) && Intrinsics.areEqual(this.username, ((LoadMFAOptions) other).username);
        }

        public final String getUsername() {
            return this.username;
        }

        public int hashCode() {
            return this.username.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("LoadMFAOptions(username=", this.username, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: MFAVerificationOptionsInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/mfaverificationoptions/MFAVerificationOptionsCommand$ShowChallengeVerificationPage;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/mfaverificationoptions/MFAVerificationOptionsCommand;", "mfaType", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;", "mfaHint", "", "<init>", "(Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;Ljava/lang/String;)V", "getMfaType", "()Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;", "getMfaHint", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowChallengeVerificationPage extends MFAVerificationOptionsCommand {
        private final String mfaHint;
        private final Authenticator.MFAType mfaType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowChallengeVerificationPage(Authenticator.MFAType mfaType, String mfaHint) {
            super(null);
            Intrinsics.checkNotNullParameter(mfaType, "mfaType");
            Intrinsics.checkNotNullParameter(mfaHint, "mfaHint");
            this.mfaType = mfaType;
            this.mfaHint = mfaHint;
        }

        public static /* synthetic */ ShowChallengeVerificationPage copy$default(ShowChallengeVerificationPage showChallengeVerificationPage, Authenticator.MFAType mFAType, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                mFAType = showChallengeVerificationPage.mfaType;
            }
            if ((i2 & 2) != 0) {
                str = showChallengeVerificationPage.mfaHint;
            }
            return showChallengeVerificationPage.copy(mFAType, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Authenticator.MFAType getMfaType() {
            return this.mfaType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMfaHint() {
            return this.mfaHint;
        }

        public final ShowChallengeVerificationPage copy(Authenticator.MFAType mfaType, String mfaHint) {
            Intrinsics.checkNotNullParameter(mfaType, "mfaType");
            Intrinsics.checkNotNullParameter(mfaHint, "mfaHint");
            return new ShowChallengeVerificationPage(mfaType, mfaHint);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowChallengeVerificationPage)) {
                return false;
            }
            ShowChallengeVerificationPage showChallengeVerificationPage = (ShowChallengeVerificationPage) other;
            return this.mfaType == showChallengeVerificationPage.mfaType && Intrinsics.areEqual(this.mfaHint, showChallengeVerificationPage.mfaHint);
        }

        public final String getMfaHint() {
            return this.mfaHint;
        }

        public final Authenticator.MFAType getMfaType() {
            return this.mfaType;
        }

        public int hashCode() {
            return this.mfaHint.hashCode() + (this.mfaType.hashCode() * 31);
        }

        public String toString() {
            return "ShowChallengeVerificationPage(mfaType=" + this.mfaType + ", mfaHint=" + this.mfaHint + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private MFAVerificationOptionsCommand() {
    }

    public /* synthetic */ MFAVerificationOptionsCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

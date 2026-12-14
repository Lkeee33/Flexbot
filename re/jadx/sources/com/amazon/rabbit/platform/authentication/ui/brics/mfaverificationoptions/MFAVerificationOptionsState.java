package com.amazon.rabbit.platform.authentication.ui.brics.mfaverificationoptions;

import androidx.autofill.HintConstants;
import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MFAVerificationOptionsInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/mfaverificationoptions/MFAVerificationOptionsState;", "", HintConstants.AUTOFILL_HINT_USERNAME, "", "mfaOptions", "", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAOption;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getUsername", "()Ljava/lang/String;", "getMfaOptions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MFAVerificationOptionsState {
    private final List<Authenticator.MFAOption> mfaOptions;
    private final String username;

    public MFAVerificationOptionsState(String username, List<Authenticator.MFAOption> list) {
        Intrinsics.checkNotNullParameter(username, "username");
        this.username = username;
        this.mfaOptions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MFAVerificationOptionsState copy$default(MFAVerificationOptionsState mFAVerificationOptionsState, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mFAVerificationOptionsState.username;
        }
        if ((i2 & 2) != 0) {
            list = mFAVerificationOptionsState.mfaOptions;
        }
        return mFAVerificationOptionsState.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    public final List<Authenticator.MFAOption> component2() {
        return this.mfaOptions;
    }

    public final MFAVerificationOptionsState copy(String username, List<Authenticator.MFAOption> mfaOptions) {
        Intrinsics.checkNotNullParameter(username, "username");
        return new MFAVerificationOptionsState(username, mfaOptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MFAVerificationOptionsState)) {
            return false;
        }
        MFAVerificationOptionsState mFAVerificationOptionsState = (MFAVerificationOptionsState) other;
        return Intrinsics.areEqual(this.username, mFAVerificationOptionsState.username) && Intrinsics.areEqual(this.mfaOptions, mFAVerificationOptionsState.mfaOptions);
    }

    public final List<Authenticator.MFAOption> getMfaOptions() {
        return this.mfaOptions;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        int iHashCode = this.username.hashCode() * 31;
        List<Authenticator.MFAOption> list = this.mfaOptions;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("MFAVerificationOptionsState(username=", this.username, ", mfaOptions=", CrashDetailKeys.CLOSED_PARENTHESIS, this.mfaOptions);
    }
}

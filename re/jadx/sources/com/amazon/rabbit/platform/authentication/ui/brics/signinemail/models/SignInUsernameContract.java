package com.amazon.rabbit.platform.authentication.ui.brics.signinemail.models;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.startup.base.StartupStateMachineLaunchActivity;
import com.amazon.rabbit.platform.authentication.ui.business.authentication.RabbitAuthenticationUIStateMachineActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SignInUsernameContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/signinemail/models/SignInUsernameContract;", "", RabbitAuthenticationUIStateMachineActivity.USER_IDENTIFIER, "", StartupStateMachineLaunchActivity.CAN_AUTO_LOGIN_USING_LEGACY_FRAGMENT, "", "<init>", "(Ljava/lang/String;Z)V", "getUserIdentifier", "()Ljava/lang/String;", "getCanAutoLoginUsingLegacyFragment", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SignInUsernameContract {
    private final boolean canAutoLoginUsingLegacyFragment;
    private final String userIdentifier;

    public SignInUsernameContract(String str, boolean z2) {
        this.userIdentifier = str;
        this.canAutoLoginUsingLegacyFragment = z2;
    }

    public static /* synthetic */ SignInUsernameContract copy$default(SignInUsernameContract signInUsernameContract, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = signInUsernameContract.userIdentifier;
        }
        if ((i2 & 2) != 0) {
            z2 = signInUsernameContract.canAutoLoginUsingLegacyFragment;
        }
        return signInUsernameContract.copy(str, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserIdentifier() {
        return this.userIdentifier;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getCanAutoLoginUsingLegacyFragment() {
        return this.canAutoLoginUsingLegacyFragment;
    }

    public final SignInUsernameContract copy(String userIdentifier, boolean canAutoLoginUsingLegacyFragment) {
        return new SignInUsernameContract(userIdentifier, canAutoLoginUsingLegacyFragment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignInUsernameContract)) {
            return false;
        }
        SignInUsernameContract signInUsernameContract = (SignInUsernameContract) other;
        return Intrinsics.areEqual(this.userIdentifier, signInUsernameContract.userIdentifier) && this.canAutoLoginUsingLegacyFragment == signInUsernameContract.canAutoLoginUsingLegacyFragment;
    }

    public final boolean getCanAutoLoginUsingLegacyFragment() {
        return this.canAutoLoginUsingLegacyFragment;
    }

    public final String getUserIdentifier() {
        return this.userIdentifier;
    }

    public int hashCode() {
        String str = this.userIdentifier;
        return Boolean.hashCode(this.canAutoLoginUsingLegacyFragment) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public String toString() {
        return FloatFloatMap$$ExternalSyntheticOutline1.m("SignInUsernameContract(userIdentifier=", this.userIdentifier, ", canAutoLoginUsingLegacyFragment=", CrashDetailKeys.CLOSED_PARENTHESIS, this.canAutoLoginUsingLegacyFragment);
    }
}

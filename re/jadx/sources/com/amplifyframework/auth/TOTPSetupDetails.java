package com.amplifyframework.auth;

import a.Q$$ExternalSyntheticOutline0;
import android.net.Uri;
import androidx.autofill.HintConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TOTPSetupDetails.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003H\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/amplifyframework/auth/TOTPSetupDetails;", "", "sharedSecret", "", HintConstants.AUTOFILL_HINT_USERNAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSharedSecret", "()Ljava/lang/String;", "getUsername", "getSetupURI", "Landroid/net/Uri;", MadsConstants.JSON_APP_NAME, "accountName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TOTPSetupDetails {
    private final String sharedSecret;
    private final String username;

    public TOTPSetupDetails(String sharedSecret, String username) {
        Intrinsics.checkNotNullParameter(sharedSecret, "sharedSecret");
        Intrinsics.checkNotNullParameter(username, "username");
        this.sharedSecret = sharedSecret;
        this.username = username;
    }

    public static /* synthetic */ TOTPSetupDetails copy$default(TOTPSetupDetails tOTPSetupDetails, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = tOTPSetupDetails.sharedSecret;
        }
        if ((i2 & 2) != 0) {
            str2 = tOTPSetupDetails.username;
        }
        return tOTPSetupDetails.copy(str, str2);
    }

    public static /* synthetic */ Uri getSetupURI$default(TOTPSetupDetails tOTPSetupDetails, String str, String str2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = tOTPSetupDetails.username;
        }
        return tOTPSetupDetails.getSetupURI(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSharedSecret() {
        return this.sharedSecret;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    public final TOTPSetupDetails copy(String sharedSecret, String username) {
        Intrinsics.checkNotNullParameter(sharedSecret, "sharedSecret");
        Intrinsics.checkNotNullParameter(username, "username");
        return new TOTPSetupDetails(sharedSecret, username);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TOTPSetupDetails)) {
            return false;
        }
        TOTPSetupDetails tOTPSetupDetails = (TOTPSetupDetails) other;
        return Intrinsics.areEqual(this.sharedSecret, tOTPSetupDetails.sharedSecret) && Intrinsics.areEqual(this.username, tOTPSetupDetails.username);
    }

    public final Uri getSetupURI(String appName) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        return getSetupURI$default(this, appName, null, 2, null);
    }

    public final Uri getSetupURI(String appName, String accountName) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(accountName, "accountName");
        String str = this.sharedSecret;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("otpauth://totp/", appName, ":", accountName, "?secret=");
        sbM.append(str);
        sbM.append("&issuer=");
        sbM.append(appName);
        Uri uri = Uri.parse(sbM.toString());
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }

    public final String getSharedSecret() {
        return this.sharedSecret;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return this.username.hashCode() + (this.sharedSecret.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("TOTPSetupDetails(sharedSecret=", this.sharedSecret, ", username=", this.username, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

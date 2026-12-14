package com.amazon.identity.auth.device;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseIntArray;
import com.amazon.identity.auth.device.api.Callback;
import com.amazon.identity.auth.device.api.MAPAccountManager;
import com.amazon.identity.auth.device.api.MAPError;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SparseIntArray f1004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f1005b = 0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1004a = sparseIntArray;
        MAPAccountManager.RegistrationError registrationError = MAPAccountManager.RegistrationError.BAD_REQUEST;
        sparseIntArray.append(7, registrationError.value());
        sparseIntArray.append(8, registrationError.value());
        MAPAccountManager.RegistrationError registrationError2 = MAPAccountManager.RegistrationError.REGISTER_FAILED;
        sparseIntArray.append(4, registrationError2.value());
        sparseIntArray.append(5, MAPAccountManager.RegistrationError.PARSE_ERROR.value());
        sparseIntArray.append(3, MAPAccountManager.RegistrationError.NETWORK_FAILURE.value());
        sparseIntArray.append(1, registrationError2.value());
        sparseIntArray.append(6, MAPAccountManager.RegistrationError.UNRECOGNIZED.value());
    }

    @Deprecated
    public static Bundle a(MAPError.CommonError commonError, String str, int i2, String str2) {
        int i3 = f1004a.get(i2, Integer.MIN_VALUE);
        Integer numValueOf = i3 == Integer.MIN_VALUE ? null : Integer.valueOf(i3);
        Bundle bundle = new Bundle();
        if (numValueOf != null) {
            bundle = a((MAPError) commonError, str, numValueOf.intValue(), str2);
        }
        bundle.putInt("errorCode", i2);
        bundle.putString("errorMessage", str2);
        return bundle;
    }

    @Deprecated
    public static Bundle a(MAPError mAPError, String str, int i2, String str2) {
        Bundle bundle = new Bundle();
        bundle.putInt("com.amazon.dcp.sso.ErrorCode", i2);
        bundle.putString("com.amazon.dcp.sso.ErrorMessage", str2);
        bundle.putInt(MAPError.KEY_ERROR_CODE, mAPError.getErrorCode());
        bundle.putString(MAPError.KEY_ERROR_MESSAGE, str);
        bundle.putString(MAPError.KEY_ERROR_TYPE, mAPError.getErrorType());
        return bundle;
    }

    @Deprecated
    public static void a(Callback callback, MAPError.CommonError commonError, String str, int i2, String str2) {
        if (callback == null) {
            return;
        }
        callback.onError(a(commonError, str, i2, str2));
    }

    @Deprecated
    public static void a(Callback callback, MAPError mAPError, String str, int i2, String str2, Bundle bundle) {
        if (callback == null) {
            return;
        }
        Bundle bundleA = a(mAPError, str, i2, str2);
        if (bundle != null) {
            bundleA.putAll(bundle);
        }
        callback.onError(bundleA);
    }

    @Deprecated
    public static void a(String str, Callback callback) {
        if (callback == null) {
            return;
        }
        Bundle bundleA = a(MAPError.AccountError.ACCOUNT_ALREADY_REGISTERED, "Account has already been registered on this device", MAPAccountManager.RegistrationError.ACCOUNT_ALREADY_EXISTS.value(), "Account has already been registered on this device");
        if (!TextUtils.isEmpty(str)) {
            bundleA.putString("com.amazon.dcp.sso.property.account.acctId", str);
        }
        callback.onError(bundleA);
    }
}

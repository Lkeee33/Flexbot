package com.amazon.identity.auth.device;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.amazon.rabbit.android.react.NativeModuleInitializer$$ExternalSyntheticLambda42;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class l3 {
    public static boolean a(Context context, Bundle bundle) {
        String string = bundle.getString("central_package_name");
        if (TextUtils.equals(string, context.getPackageName())) {
            o7.b("ClientToCentralTrustLogicImpl");
            return true;
        }
        boolean z2 = bundle.getBoolean("ignore_isolation_mode");
        o7.b("ClientToCentralTrustLogicImpl", "Current package is: " + context.getPackageName() + ". Going to check central package's signature:" + string + ", since it is AOSP MAP library");
        if (new com.amazon.identity.auth.device.framework.p(context, z2).b(string, bundle)) {
            return true;
        }
        NativeModuleInitializer$$ExternalSyntheticLambda42.m("Central package signature check failed! This probably means someone is squatting or a platform bug in the signature check. The account authenticator's package name is: ", string, "ClientToCentralTrustLogicImpl");
        return false;
    }
}

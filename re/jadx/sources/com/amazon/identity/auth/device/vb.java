package com.amazon.identity.auth.device;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class vb {
    public static boolean a(Context context, String str, boolean z2, Bundle bundle) {
        boolean z3 = new com.amazon.identity.auth.device.framework.p(context, false).a(str, bundle) == 0;
        if (z2) {
            if (z3) {
                o7.b("SignatureBasedPackageTrustLogic");
                return z3;
            }
            o7.a("SignatureBasedPackageTrustLogic", "MAP doesn't trust the package. Usually it is because the app is signed with a different cert comparing to current package");
        }
        return z3;
    }
}

package com.amazon.identity.auth.device;

import android.os.Bundle;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class a {
    @Deprecated
    public static void a(x2 x2Var, int i2, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("error_code_key", i2);
        bundle.putString("error_message_key", str);
        x2Var.onError(bundle);
    }
}

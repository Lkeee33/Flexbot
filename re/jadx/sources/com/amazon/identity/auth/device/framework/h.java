package com.amazon.identity.auth.device.framework;

import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.pc;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f1729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ MAPSmsReceiver f1730c;

    /* JADX INFO: compiled from: DCP */
    public class a implements ValueCallback {
        public a() {
        }

        @Override // android.webkit.ValueCallback
        public final void onReceiveValue(Object obj) {
            h hVar = h.this;
            MAPSmsReceiver mAPSmsReceiver = hVar.f1730c;
            String str = hVar.f1728a;
            int i2 = hVar.f1729b;
            int i3 = MAPSmsReceiver.f1677g;
            mAPSmsReceiver.getClass();
            if (TextUtils.equals((String) obj, "\"function\"")) {
                pc.b(new j(mAPSmsReceiver, str));
            } else if (i2 < 3) {
                pc.a(new i(mAPSmsReceiver, str, i2));
            } else {
                o7.a("MAPSmsReceiver", "Failed submitting OTP code after retrying.");
            }
        }
    }

    public h(MAPSmsReceiver mAPSmsReceiver, String str, int i2) {
        this.f1730c = mAPSmsReceiver;
        this.f1728a = str;
        this.f1729b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1730c.f1679b.evaluateJavascript("typeof window.submitVerificationCode", new a());
    }
}

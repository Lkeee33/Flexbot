package com.amazon.identity.auth.device;

import android.webkit.JavascriptInterface;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class n7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f2125a;

    /* JADX INFO: compiled from: DCP */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            o7.b("MAPJavascriptInterface", "Javascript interface onCF() is triggered.");
            if (n7.this.f2125a == null) {
                return;
            }
            n7.this.f2125a.b();
            n7.this.f2125a.a();
        }
    }

    /* JADX INFO: compiled from: DCP */
    public interface b {
        void a();

        void b();
    }

    public n7(b bVar) {
        this.f2125a = bVar;
    }

    @JavascriptInterface
    public void onCF() {
        pc.c(new a());
    }
}

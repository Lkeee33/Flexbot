package com.amazon.identity.auth.device.framework;

import android.webkit.WebView;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ WebView f1721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f1722b;

    public e(WebView webView, String str) {
        this.f1721a = webView;
        this.f1722b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1721a.loadUrl(this.f1722b);
    }
}

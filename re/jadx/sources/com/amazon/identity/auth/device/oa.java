package com.amazon.identity.auth.device;

import com.amazon.identity.mobi.common.javascript.JavaScriptBridgeCommonV2;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class oa implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ja f2174a;

    public oa(ja jaVar) {
        this.f2174a = jaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((JavaScriptBridgeCommonV2) this.f2174a).mWebView.removeAllViews();
        ((JavaScriptBridgeCommonV2) this.f2174a).mWebView.destroy();
        ((JavaScriptBridgeCommonV2) this.f2174a).mWebView = null;
    }
}

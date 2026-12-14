package com.withpersona.sdk2.inquiry.launchers;

import androidx.browser.auth.AuthTabIntent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomTabsLauncherModule.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class AuthTabsArguments implements BrowserArguments {
    public final String host;
    public final AuthTabIntent intent;
    public final String packageName;
    public final String path;
    public final String url;

    public AuthTabsArguments(AuthTabIntent intent, String url, String host, String path, String str) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        this.intent = intent;
        this.url = url;
        this.host = host;
        this.path = path;
        this.packageName = str;
    }

    @Override // com.withpersona.sdk2.inquiry.launchers.BrowserArguments
    public final String getPackageName() {
        return this.packageName;
    }
}

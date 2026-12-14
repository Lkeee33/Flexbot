package com.withpersona.sdk2.inquiry.launchers;

import androidx.browser.customtabs.CustomTabsIntent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomTabsLauncherModule.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class CustomTabsArguments implements BrowserArguments {
    public final CustomTabsIntent intent;
    public final String packageName;
    public final String url;

    public CustomTabsArguments(CustomTabsIntent intent, String url, String str) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(url, "url");
        this.intent = intent;
        this.url = url;
        this.packageName = str;
    }

    @Override // com.withpersona.sdk2.inquiry.launchers.BrowserArguments
    public final String getPackageName() {
        return this.packageName;
    }
}

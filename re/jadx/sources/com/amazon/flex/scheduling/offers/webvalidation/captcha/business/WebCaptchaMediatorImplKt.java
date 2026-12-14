package com.amazon.flex.scheduling.offers.webvalidation.captcha.business;

import android.net.Uri;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebCaptchaMediatorImpl.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0002"}, d2 = {"sanitizeTokenFromUrl", "Landroid/net/Uri;", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WebCaptchaMediatorImplKt {
    public static final Uri sanitizeTokenFromUrl(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Uri uri2 = Uri.parse(uri.toString());
        Set<String> queryParameterNames = uri2.getQueryParameterNames();
        Uri.Builder builderClearQuery = uri2.buildUpon().clearQuery();
        Intrinsics.checkNotNull(queryParameterNames);
        for (String str : queryParameterNames) {
            builderClearQuery.appendQueryParameter(str, str.equals("sessionToken") ? "rufus" : uri.getQueryParameter(str));
        }
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }
}

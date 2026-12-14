package com.withpersona.sdk2.markwon;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes19.dex */
public class LinkResolverDef implements LinkResolver {
    private static final String DEFAULT_SCHEME = "https";

    @NonNull
    private static Uri parseLink(@NonNull String str) {
        Uri uri = Uri.parse(str);
        return TextUtils.isEmpty(uri.getScheme()) ? uri.buildUpon().scheme("https").build() : uri;
    }

    public final void resolve(@NonNull View view, @NonNull String str) {
        Uri link = parseLink(str);
        Context context = view.getContext();
        Intent intent = new Intent("android.intent.action.VIEW", link);
        intent.putExtra("com.android.browser.application_id", context.getPackageName());
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            FloatFloatMap$$ExternalSyntheticOutline0.m("Actvity was not found for the link: '", str, "'", "LinkResolverDef");
        }
    }
}

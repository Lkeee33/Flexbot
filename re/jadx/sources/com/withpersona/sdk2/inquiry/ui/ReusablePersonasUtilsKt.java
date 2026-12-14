package com.withpersona.sdk2.inquiry.ui;

import android.net.Uri;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReusablePersonasUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ReusablePersonasUtilsKt {
    public static final String createReusablePersonaUrl(String baseUrl, String oneTimeLinkCode, String componentName) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(oneTimeLinkCode, "oneTimeLinkCode");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        String string = Uri.parse(baseUrl).buildUpon().appendQueryParameter(EzetapConstants.CODE, oneTimeLinkCode).appendQueryParameter("component", componentName).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}

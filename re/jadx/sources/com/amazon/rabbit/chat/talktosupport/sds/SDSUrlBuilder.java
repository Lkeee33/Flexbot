package com.amazon.rabbit.chat.talktosupport.sds;

import android.net.Uri;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.shared.SDSIngressPoint;
import com.amazon.texmexconfig.models.Constants;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SDSUrlBuilder.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/chat/talktosupport/sds/SDSUrlBuilder;", "", "<init>", "()V", "TAG", "", "INGRESS_KEY", "LOCALE_KEY", "MARKETPLACE_KEY", "PLATFORM_KEY", "PLATFORM_VALUE", "APP_DISPLAY_THEME_KEY", "OLSEN_ID_KEY", "buildUrl", Constants.TEXMEX_ENDPOINT_KEY_PREFIX, HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "Lcom/amazon/rabbit/android/shared/SDSIngressPoint;", "marketplace", SDSUrlBuilder.APP_DISPLAY_THEME_KEY, SDSUrlBuilder.OLSEN_ID_KEY, "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SDSUrlBuilder {
    private static final String APP_DISPLAY_THEME_KEY = "appDisplayTheme";
    private static final String INGRESS_KEY = "ingress";
    public static final SDSUrlBuilder INSTANCE = new SDSUrlBuilder();
    private static final String LOCALE_KEY = "locale";
    private static final String MARKETPLACE_KEY = "marketplaceId";
    private static final String OLSEN_ID_KEY = "olsenId";
    private static final String PLATFORM_KEY = "platform";
    private static final String PLATFORM_VALUE = "Android";
    private static final String TAG = "SDSUrlBuilder";

    private SDSUrlBuilder() {
    }

    public static /* synthetic */ String buildUrl$default(SDSUrlBuilder sDSUrlBuilder, String str, SDSIngressPoint sDSIngressPoint, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        if ((i2 & 16) != 0) {
            str4 = null;
        }
        return sDSUrlBuilder.buildUrl(str, sDSIngressPoint, str2, str3, str4);
    }

    public final String buildUrl(String endpoint, SDSIngressPoint ingressPoint, String marketplace, String appDisplayTheme, String olsenId) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
        Uri.Builder builderAppendQueryParameter = Uri.parse(endpoint).buildUpon().appendQueryParameter("ingress", String.valueOf(ingressPoint.getId())).appendQueryParameter("locale", Locale.getDefault().toLanguageTag()).appendQueryParameter("platform", "Android");
        if (marketplace == null || builderAppendQueryParameter.appendQueryParameter("marketplaceId", marketplace) == null) {
            RLog.w(TAG, "[SDSUrlBuilder] Marketplace is null, marketplaceId will not be included in URL", (Throwable) null);
            Unit unit = Unit.INSTANCE;
        }
        if (appDisplayTheme != null) {
            builderAppendQueryParameter.appendQueryParameter(APP_DISPLAY_THEME_KEY, appDisplayTheme);
        }
        if (olsenId == null || olsenId.length() == 0) {
            RLog.w(TAG, "[SDSUrlBuilder] olsenId is null or empty, omitting from URL", (Throwable) null);
        } else {
            builderAppendQueryParameter.appendQueryParameter(OLSEN_ID_KEY, olsenId);
        }
        String string = builderAppendQueryParameter.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}

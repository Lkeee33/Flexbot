package com.amazon.rabbit.android.presentation.core;

import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazonaws.services.s3.internal.Constants;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebViewSchemeValidator.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/core/WebViewSchemeValidator;", "", "<init>", "()V", "BLOCKED_SCHEMES", "", "", "getBLOCKED_SCHEMES", "()Ljava/util/Set;", "isBlockedScheme", "", Constants.URL_ENCODING, "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebViewSchemeValidator {
    public static final WebViewSchemeValidator INSTANCE = new WebViewSchemeValidator();
    private static final Set<String> BLOCKED_SCHEMES = SetsKt__SetsKt.setOf((Object[]) new String[]{"javascript", "data", "blob"});
    public static final int $stable = 8;

    private WebViewSchemeValidator() {
    }

    public final Set<String> getBLOCKED_SCHEMES() {
        return BLOCKED_SCHEMES;
    }

    public final boolean isBlockedScheme(String url) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(url, "url");
        String scheme = Uri.parse(url).getScheme();
        if (scheme != null) {
            lowerCase = scheme.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        return lowerCase != null && BLOCKED_SCHEMES.contains(lowerCase);
    }
}

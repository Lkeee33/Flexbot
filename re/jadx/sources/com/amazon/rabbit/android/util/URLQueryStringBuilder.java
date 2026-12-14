package com.amazon.rabbit.android.util;

import androidx.compose.runtime.internal.StabilityInferred;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.common.escape.Escaper;
import com.google.common.net.UrlEscapers;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: URLQueryStringBuilder.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J\u0006\u0010\u000f\u001a\u00020\u000bR\u0012\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/util/URLQueryStringBuilder;", "", "<init>", "()V", "sb", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "escaper", "Lcom/google/common/escape/Escaper;", "add", "key", "", "value", "escape", "unencodedString", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class URLQueryStringBuilder {
    public static final int $stable = 8;
    private final Escaper escaper;
    private final StringBuilder sb = new StringBuilder();

    public URLQueryStringBuilder() {
        Escaper escaperUrlFormParameterEscaper = UrlEscapers.urlFormParameterEscaper();
        Intrinsics.checkNotNullExpressionValue(escaperUrlFormParameterEscaper, "urlFormParameterEscaper(...)");
        this.escaper = escaperUrlFormParameterEscaper;
    }

    private final String escape(String unencodedString) {
        String strEscape = this.escaper.escape(unencodedString);
        Intrinsics.checkNotNullExpressionValue(strEscape, "escape(...)");
        return strEscape;
    }

    public final URLQueryStringBuilder add(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.sb.length() > 0) {
            this.sb.append("&");
        }
        this.sb.append(escape(key) + "=" + escape(value));
        return this;
    }

    public final String build() {
        String string = this.sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}

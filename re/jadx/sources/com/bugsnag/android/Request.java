package com.bugsnag.android;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazonaws.services.s3.internal.Constants;
import java.io.IOException;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes27.dex */
public final class Request extends AbstractHttpEntity implements JsonStream.Streamable {

    @Nullable
    public final String httpMethod;

    @Nullable
    public final String httpVersion;
    public final LinkedHashMap params;

    @Nullable
    public String url;

    public Request(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.params = linkedHashMap;
        this.httpMethod = str2;
        this.httpVersion = str;
        if (str3 == null) {
            this.url = "";
            linkedHashMap.clear();
            return;
        }
        int iIndexOf = str3.indexOf(63);
        if (iIndexOf <= 0) {
            this.url = str3;
            return;
        }
        try {
            tryUrlWithQueryString(str3);
        } catch (RuntimeException unused) {
            this.url = str3.substring(0, iIndexOf);
        }
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public final void toStream(JsonStream jsonStream) throws IOException {
        jsonStream.beginObject();
        jsonStream.name("httpMethod");
        jsonStream.value(this.httpMethod);
        jsonStream.name("httpVersion");
        jsonStream.value(this.httpVersion);
        jsonStream.name(Constants.URL_ENCODING);
        jsonStream.value(this.url);
        jsonStream.name(ExtendedNewsfeedRow.BODY);
        jsonStream.value(this.body);
        long j2 = this.bodyLength;
        if (j2 >= 0) {
            jsonStream.name("bodyLength");
            jsonStream.value(j2);
        }
        jsonStream.name("headers");
        jsonStream.value(this.headers, true);
        jsonStream.name("params");
        jsonStream.value(this.params, true);
        jsonStream.endObject();
    }

    public final void tryUrlWithQueryString(@NonNull String str) {
        Uri uri = Uri.parse(str);
        LinkedHashMap linkedHashMap = this.params;
        linkedHashMap.clear();
        for (String str2 : uri.getQueryParameterNames()) {
            linkedHashMap.put(str2, uri.getQueryParameter(str2));
        }
        this.url = uri.buildUpon().clearQuery().build().toString();
    }
}

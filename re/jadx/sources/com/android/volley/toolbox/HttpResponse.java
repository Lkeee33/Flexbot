package com.android.volley.toolbox;

import androidx.annotation.Nullable;
import com.android.volley.Header;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes26.dex */
public final class HttpResponse {

    @Nullable
    public final InputStream mContent;
    public final int mContentLength;
    public final List<Header> mHeaders;
    public final int mStatusCode;

    public HttpResponse(int i2, List<Header> list) {
        this(i2, list, -1, null);
    }

    public HttpResponse(int i2, List<Header> list, int i3, InputStream inputStream) {
        this.mStatusCode = i2;
        this.mHeaders = list;
        this.mContentLength = i3;
        this.mContent = inputStream;
    }
}

package com.squareup.picasso;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes19.dex */
public interface Downloader {

    public static class Response {
        public final boolean cached;
        public final long contentLength;
        public final InputStream stream;

        public Response(InputStream inputStream, long j2, boolean z2) {
            if (inputStream == null) {
                throw new IllegalArgumentException("Stream may not be null.");
            }
            this.stream = inputStream;
            this.cached = z2;
            this.contentLength = j2;
        }
    }

    public static class ResponseException extends IOException {
        public final boolean localCacheOnly;
        public final int responseCode;

        public ResponseException(String str, int i2, int i3) {
            super(str);
            this.localCacheOnly = NetworkPolicy.isOfflineOnly(i2);
            this.responseCode = i3;
        }
    }

    Response load(Uri uri, int i2) throws IOException;
}

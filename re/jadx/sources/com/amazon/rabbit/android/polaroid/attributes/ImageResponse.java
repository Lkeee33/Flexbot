package com.amazon.rabbit.android.polaroid.attributes;

import java.io.InputStream;
import kotlin.Metadata;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: PhotoAttributeImageProviderImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0006\u0010\b\u001a\u00020\tJ\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/polaroid/attributes/ImageResponse;", "", "response", "Lokhttp3/Response;", "<init>", "(Lokhttp3/Response;)V", "bodyStream", "Ljava/io/InputStream;", "close", "", "RabbitAndroidPolaroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ImageResponse {
    private final Response response;

    public ImageResponse(Response response) {
        this.response = response;
    }

    public InputStream bodyStream() {
        ResponseBody responseBody;
        Response response = this.response;
        if (response == null || (responseBody = response.body) == null) {
            return null;
        }
        return responseBody.byteStream();
    }

    public final void close() {
        ResponseBody responseBody;
        Response response = this.response;
        if (response == null || (responseBody = response.body) == null) {
            return;
        }
        responseBody.close();
    }

    /* JADX INFO: renamed from: response, reason: from getter */
    public final Response getResponse() {
        return this.response;
    }
}

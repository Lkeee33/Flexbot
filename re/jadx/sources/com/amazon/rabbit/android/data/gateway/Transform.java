package com.amazon.rabbit.android.data.gateway;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.react.uimanager.ViewProps;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import kotlin.Metadata;

/* JADX INFO: compiled from: Transform.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J#\u0010\u0003\u001a\u0004\u0018\u00018\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/gateway/Transform;", ExifInterface.GPS_DIRECTION_TRUE, "", ViewProps.TRANSFORM, "connection", "Ljava/net/HttpURLConnection;", "inputStream", "Ljava/io/InputStream;", "(Ljava/net/HttpURLConnection;Ljava/io/InputStream;)Ljava/lang/Object;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Transform<T> {
    T transform(HttpURLConnection connection, InputStream inputStream) throws IOException;
}

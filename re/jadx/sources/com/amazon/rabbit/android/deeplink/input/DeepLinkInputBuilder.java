package com.amazon.rabbit.android.deeplink.input;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeepLinkInputBuilder.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J!\u0010\u0003\u001a\u00028\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0002\u0010\u0007J)\u0010\u0003\u001a\u00028\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/deeplink/input/DeepLinkInputBuilder;", ExifInterface.GPS_DIRECTION_TRUE, "", "getInput", "params", "", "", "(Ljava/util/Map;)Ljava/lang/Object;", RabbitGeoStudioLaunchContext.PARAM_PATH, "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Object;", "RabbitDeepLinking-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeepLinkInputBuilder<T> {

    /* JADX INFO: compiled from: DeepLinkInputBuilder.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <T> T getInput(DeepLinkInputBuilder<T> deepLinkInputBuilder, Map<String, String> params) {
            Intrinsics.checkNotNullParameter(params, "params");
            return (T) DeepLinkInputBuilder.super.getInput(params);
        }

        @Deprecated
        public static <T> T getInput(DeepLinkInputBuilder<T> deepLinkInputBuilder, Map<String, String> params, String path) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(path, "path");
            return (T) DeepLinkInputBuilder.super.getInput(params, path);
        }
    }

    default T getInput(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        throw new UnsupportedOperationException();
    }

    default T getInput(Map<String, String> params, String path) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(path, "path");
        return getInput(params);
    }
}

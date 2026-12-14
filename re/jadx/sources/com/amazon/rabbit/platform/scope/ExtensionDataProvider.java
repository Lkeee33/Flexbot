package com.amazon.rabbit.platform.scope;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.platform.context.ResourceProviderData;
import kotlin.Metadata;

/* JADX INFO: compiled from: Scope.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J'\u0010\u0002\u001a\u0004\u0018\u0001H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H&¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/scope/ExtensionDataProvider;", "", "provideExtensionData", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/rabbit/platform/context/ResourceProviderData;", "clz", "Ljava/lang/Class;", "(Ljava/lang/Class;)Lcom/amazon/rabbit/platform/context/ResourceProviderData;", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ExtensionDataProvider {
    <T extends ResourceProviderData> T provideExtensionData(Class<T> clz);
}

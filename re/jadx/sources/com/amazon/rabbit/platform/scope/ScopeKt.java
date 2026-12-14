package com.amazon.rabbit.platform.scope;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.platform.context.ResourceProviderData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Scope.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u0003H\u0086\b¢\u0006\u0002\u0010\u0004\u001a \u0010\u0005\u001a\u0004\u0018\u0001H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u0006H\u0086\b¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"getExtensionData", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/rabbit/platform/context/ResourceProviderData;", "Lcom/amazon/rabbit/platform/scope/Scope;", "(Lcom/amazon/rabbit/platform/scope/Scope;)Lcom/amazon/rabbit/platform/context/ResourceProviderData;", "provideExtensionData", "Lcom/amazon/rabbit/platform/scope/ExtensionDataProvider;", "(Lcom/amazon/rabbit/platform/scope/ExtensionDataProvider;)Lcom/amazon/rabbit/platform/context/ResourceProviderData;", "RabbitPlatform-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ScopeKt {
    public static final /* synthetic */ <T extends ResourceProviderData> T getExtensionData(Scope scope) {
        Intrinsics.checkNotNullParameter(scope, "<this>");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) scope.getExtensionData(ResourceProviderData.class);
    }

    public static final /* synthetic */ <T extends ResourceProviderData> T provideExtensionData(ExtensionDataProvider extensionDataProvider) {
        Intrinsics.checkNotNullParameter(extensionDataProvider, "<this>");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) extensionDataProvider.provideExtensionData(ResourceProviderData.class);
    }
}

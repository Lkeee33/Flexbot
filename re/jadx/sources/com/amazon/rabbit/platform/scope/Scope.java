package com.amazon.rabbit.platform.scope;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.platform.context.ResourceProviderData;
import kotlin.Metadata;

/* JADX INFO: compiled from: Scope.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\t\u001a\u00020\u0006H&J\b\u0010\n\u001a\u00020\u0006H&J'\u0010\u000b\u001a\u0004\u0018\u0001H\f\"\b\b\u0000\u0010\f*\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\f0\u000fH&¢\u0006\u0002\u0010\u0010R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/scope/Scope;", "", "parent", "getParent", "()Lcom/amazon/rabbit/platform/scope/Scope;", "identifier", "", "getIdentifier", "()Ljava/lang/String;", "getScopeDataPath", "getScopeAspectsDirPath", "getExtensionData", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/rabbit/platform/context/ResourceProviderData;", "clz", "Ljava/lang/Class;", "(Ljava/lang/Class;)Lcom/amazon/rabbit/platform/context/ResourceProviderData;", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Scope {
    <T extends ResourceProviderData> T getExtensionData(Class<T> clz);

    String getIdentifier();

    Scope getParent();

    String getScopeAspectsDirPath();

    String getScopeDataPath();
}

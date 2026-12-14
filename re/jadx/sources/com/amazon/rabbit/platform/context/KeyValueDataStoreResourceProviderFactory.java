package com.amazon.rabbit.platform.context;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.platform.io.PlatformEncryptionProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyValueDataStoreResourceProvider.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/platform/context/KeyValueDataStoreResourceProviderFactory;", "Lcom/amazon/rabbit/platform/context/ResourceProviderFactory;", "<init>", "()V", "encryptionProvider", "Lcom/amazon/rabbit/platform/io/PlatformEncryptionProvider;", "getEncryptionProvider$RabbitPlatformInternal_Android_release", "()Lcom/amazon/rabbit/platform/io/PlatformEncryptionProvider;", "setEncryptionProvider$RabbitPlatformInternal_Android_release", "(Lcom/amazon/rabbit/platform/io/PlatformEncryptionProvider;)V", "create", "Lcom/amazon/rabbit/platform/context/ResourceProvider;", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KeyValueDataStoreResourceProviderFactory implements ResourceProviderFactory {
    public static final int $stable = 8;

    @Inject
    public PlatformEncryptionProvider encryptionProvider;

    public KeyValueDataStoreResourceProviderFactory() {
        DaggerAndroid.inject(this);
    }

    @Override // com.amazon.rabbit.platform.context.ResourceProviderFactory
    public ResourceProvider create() {
        return new KeyValueDataStoreResourceProvider(getEncryptionProvider$RabbitPlatformInternal_Android_release());
    }

    public final PlatformEncryptionProvider getEncryptionProvider$RabbitPlatformInternal_Android_release() {
        PlatformEncryptionProvider platformEncryptionProvider = this.encryptionProvider;
        if (platformEncryptionProvider != null) {
            return platformEncryptionProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("encryptionProvider");
        return null;
    }

    public final void setEncryptionProvider$RabbitPlatformInternal_Android_release(PlatformEncryptionProvider platformEncryptionProvider) {
        Intrinsics.checkNotNullParameter(platformEncryptionProvider, "<set-?>");
        this.encryptionProvider = platformEncryptionProvider;
    }
}

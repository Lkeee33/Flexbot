package com.amazon.rabbit.platform.registry;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExtensionRegistry.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u001a\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"getExtensions", "", "Lcom/amazon/rabbit/platform/registry/Extension;", "Lcom/amazon/rabbit/platform/registry/ExtensionRegistry;", "id", "", "RabbitPlatform-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ExtensionRegistryKt {
    public static final Collection<Extension> getExtensions(ExtensionRegistry extensionRegistry, String id) {
        Intrinsics.checkNotNullParameter(extensionRegistry, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        ExtensionPoint extensionPoint = extensionRegistry.getExtensionPoint(id);
        if (extensionPoint != null) {
            return extensionPoint.getExtensions();
        }
        return null;
    }
}

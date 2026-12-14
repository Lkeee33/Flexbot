package com.amazon.rabbit.platform.registry;

import java.util.Collection;
import kotlin.Metadata;

/* JADX INFO: compiled from: ExtensionPoint.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/registry/ExtensionPoint;", "Lcom/amazon/rabbit/platform/registry/Contribution;", "getExtension", "Lcom/amazon/rabbit/platform/registry/Extension;", "id", "", "getExtensions", "", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ExtensionPoint extends Contribution {
    Extension getExtension(String id);

    Collection<Extension> getExtensions();
}

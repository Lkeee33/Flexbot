package com.amazon.rabbit.android.deeplink.impl;

import com.amazon.rabbit.android.deeplink.handler.DeepLinkHandlerRegistry;
import com.amazon.rabbit.android.deeplink.handler.HandlerRegistrar;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeepLinkHandlerRegistrar.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/deeplink/impl/DeepLinkHandlerRegistrar;", "", "registry", "Lcom/amazon/rabbit/android/deeplink/handler/DeepLinkHandlerRegistry;", "registrars", "", "Lcom/amazon/rabbit/android/deeplink/handler/HandlerRegistrar;", "<init>", "(Lcom/amazon/rabbit/android/deeplink/handler/DeepLinkHandlerRegistry;Ljava/util/List;)V", "registerHandlers", "", "RabbitDeepLinking-Android-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeepLinkHandlerRegistrar {
    private final List<HandlerRegistrar> registrars;
    private final DeepLinkHandlerRegistry registry;

    /* JADX WARN: Multi-variable type inference failed */
    public DeepLinkHandlerRegistrar(DeepLinkHandlerRegistry registry, List<? extends HandlerRegistrar> registrars) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(registrars, "registrars");
        this.registry = registry;
        this.registrars = registrars;
    }

    public final void registerHandlers() {
        Iterator<T> it = this.registrars.iterator();
        while (it.hasNext()) {
            ((HandlerRegistrar) it.next()).record(this.registry);
        }
    }
}

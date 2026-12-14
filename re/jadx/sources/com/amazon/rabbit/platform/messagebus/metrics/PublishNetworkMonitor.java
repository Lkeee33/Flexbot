package com.amazon.rabbit.platform.messagebus.metrics;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PublishNetworkMonitor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nJ\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\b\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0004\b\b\u0010\t¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/messagebus/metrics/PublishNetworkMonitor;", "", "", "isNetworkAvailable", "()Ljava/lang/Boolean;", "Lkotlin/Function1;", "", "listener", "start", "(Lkotlin/jvm/functions/Function1;)V", "Companion", "MessageBus-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PublishNetworkMonitor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: PublishNetworkMonitor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/platform/messagebus/metrics/PublishNetworkMonitor$Companion;", "", "<init>", "()V", "UNKNOWN", "Lcom/amazon/rabbit/platform/messagebus/metrics/PublishNetworkMonitor;", "getUNKNOWN", "()Lcom/amazon/rabbit/platform/messagebus/metrics/PublishNetworkMonitor;", "MessageBus-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final PublishNetworkMonitor UNKNOWN = new PublishNetworkMonitor() { // from class: com.amazon.rabbit.platform.messagebus.metrics.PublishNetworkMonitor$Companion$UNKNOWN$1
            @Override // com.amazon.rabbit.platform.messagebus.metrics.PublishNetworkMonitor
            public Boolean isNetworkAvailable() {
                return null;
            }

            @Override // com.amazon.rabbit.platform.messagebus.metrics.PublishNetworkMonitor
            public void start(Function1<? super Boolean, Unit> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }
        };

        private Companion() {
        }

        public final PublishNetworkMonitor getUNKNOWN() {
            return UNKNOWN;
        }
    }

    Boolean isNetworkAvailable();

    void start(Function1<? super Boolean, Unit> listener);
}

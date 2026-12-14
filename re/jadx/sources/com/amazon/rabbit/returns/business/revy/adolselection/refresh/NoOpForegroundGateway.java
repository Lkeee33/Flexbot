package com.amazon.rabbit.returns.business.revy.adolselection.refresh;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ForegroundGateway.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/adolselection/refresh/NoOpForegroundGateway;", "Lcom/amazon/rabbit/returns/business/revy/adolselection/refresh/ForegroundGateway;", "<init>", "()V", "register", "", "listener", "Lcom/amazon/rabbit/returns/business/revy/adolselection/refresh/ForegroundGateway$Listener;", "unregister", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NoOpForegroundGateway implements ForegroundGateway {
    public static final NoOpForegroundGateway INSTANCE = new NoOpForegroundGateway();

    private NoOpForegroundGateway() {
    }

    @Override // com.amazon.rabbit.returns.business.revy.adolselection.refresh.ForegroundGateway
    public void register(ForegroundGateway.Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.amazon.rabbit.returns.business.revy.adolselection.refresh.ForegroundGateway
    public void unregister() {
    }
}

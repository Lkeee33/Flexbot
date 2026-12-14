package com.amazon.rabbit.android.accesspoints.business.elockers.remotecheckout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: RemoteCheckoutELockerRouter.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final /* synthetic */ class RemoteCheckoutELockerRouter$detachChildRouter$1$1$1 extends FunctionReferenceImpl implements Function0<String> {
    public RemoteCheckoutELockerRouter$detachChildRouter$1$1$1(Object obj) {
        super(0, obj, Class.class, "getSimpleName", "getSimpleName()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return ((Class) this.receiver).getSimpleName();
    }
}

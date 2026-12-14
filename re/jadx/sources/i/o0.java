package i;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes19.dex */
public final class o0 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n0 f8827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f8828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8829c;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f8828b = obj;
        this.f8829c |= Integer.MIN_VALUE;
        return q0.a(null, this);
    }
}

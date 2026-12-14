package i;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes19.dex */
public final class u0 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f8837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f8839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f8840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8842f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f8843g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(v0 v0Var, Continuation continuation) {
        super(continuation);
        this.f8840d = v0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f8837a = obj;
        this.f8838b |= Integer.MIN_VALUE;
        return this.f8840d.emit(null, this);
    }
}

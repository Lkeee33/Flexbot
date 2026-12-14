package g;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: g.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3365e0 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f8533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f8535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3367f0 f8536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8538f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f8539g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3365e0(C3367f0 c3367f0, Continuation continuation) {
        super(continuation);
        this.f8536d = c3367f0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f8533a = obj;
        this.f8534b |= Integer.MIN_VALUE;
        return this.f8536d.emit(null, this);
    }
}

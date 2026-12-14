package y;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes21.dex */
public final class z extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f10715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f10717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ A f10718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f10719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f10720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f10721g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(A a2, Continuation continuation) {
        super(continuation);
        this.f10718d = a2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10715a = obj;
        this.f10716b |= Integer.MIN_VALUE;
        return this.f10718d.emit(null, this);
    }
}

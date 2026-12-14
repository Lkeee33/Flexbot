package y;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes21.dex */
public final class C extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f10639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f10641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ D f10642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f10643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f10644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f10645g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(D d2, Continuation continuation) {
        super(continuation);
        this.f10642d = d2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10639a = obj;
        this.f10640b |= Integer.MIN_VALUE;
        return this.f10642d.emit(null, this);
    }
}

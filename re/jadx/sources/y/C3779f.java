package y;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: y.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes21.dex */
public final class C3779f extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f10666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f10668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3780g f10669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f10670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f10671f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f10672g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3779f(C3780g c3780g, Continuation continuation) {
        super(continuation);
        this.f10669d = c3780g;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10666a = obj;
        this.f10667b |= Integer.MIN_VALUE;
        return this.f10669d.emit(null, this);
    }
}

package e;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes19.dex */
public final class Q1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f7956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f7958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ R1 f7959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f7960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f7961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f7962g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q1(R1 r1, Continuation continuation) {
        super(continuation);
        this.f7959d = r1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f7956a = obj;
        this.f7957b |= Integer.MIN_VALUE;
        return this.f7959d.emit(null, this);
    }
}

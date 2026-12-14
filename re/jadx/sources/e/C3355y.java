package e;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: e.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3355y extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f8282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f8284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3357z f8285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f8288g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3355y(C3357z c3357z, Continuation continuation) {
        super(continuation);
        this.f8285d = c3357z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f8282a = obj;
        this.f8283b |= Integer.MIN_VALUE;
        return this.f8285d.emit(null, this);
    }
}

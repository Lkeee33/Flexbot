package e;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: e.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3333p0 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f8199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f8201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3336q0 f8202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8204f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f8205g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3333p0(C3336q0 c3336q0, Continuation continuation) {
        super(continuation);
        this.f8202d = c3336q0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f8199a = obj;
        this.f8200b |= Integer.MIN_VALUE;
        return this.f8202d.emit(null, this);
    }
}

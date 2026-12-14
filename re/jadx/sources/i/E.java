package i;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes19.dex */
public final class E extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f8739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f8741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ F f8742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f8745g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(F f2, Continuation continuation) {
        super(continuation);
        this.f8742d = f2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f8739a = obj;
        this.f8740b |= Integer.MIN_VALUE;
        return this.f8742d.emit(null, this);
    }
}

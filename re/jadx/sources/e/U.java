package e;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes19.dex */
public final class U extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f7974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f7976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ V f7977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f7978e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f7979f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f7980g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(V v2, Continuation continuation) {
        super(continuation);
        this.f7977d = v2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f7974a = obj;
        this.f7975b |= Integer.MIN_VALUE;
        return this.f7977d.emit(null, this);
    }
}

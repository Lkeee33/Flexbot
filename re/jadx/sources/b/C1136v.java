package b;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: b.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes22.dex */
public final class C1136v extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1137w f560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f562f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f563g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1136v(C1137w c1137w, Continuation continuation) {
        super(continuation);
        this.f560d = c1137w;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f557a = obj;
        this.f558b |= Integer.MIN_VALUE;
        return this.f560d.emit(null, this);
    }
}

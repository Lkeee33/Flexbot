package y;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes21.dex */
public final class F extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f10648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f10650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ G f10651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f10652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f10653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f10654g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(G g2, Continuation continuation) {
        super(continuation);
        this.f10651d = g2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10648a = obj;
        this.f10649b |= Integer.MIN_VALUE;
        return this.f10651d.emit(null, this);
    }
}

package g;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes19.dex */
public final class d extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f8524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f8526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3364e f8527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f8530g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(C3364e c3364e, Continuation continuation) {
        super(continuation);
        this.f8527d = c3364e;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f8524a = obj;
        this.f8525b |= Integer.MIN_VALUE;
        return this.f8527d.emit(null, this);
    }
}

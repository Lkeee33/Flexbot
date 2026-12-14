package e;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes19.dex */
public final class X extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f8007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f8009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Y f8010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f8013g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(Y y2, Continuation continuation) {
        super(continuation);
        this.f8010d = y2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f8007a = obj;
        this.f8008b |= Integer.MIN_VALUE;
        return this.f8010d.emit(null, this);
    }
}

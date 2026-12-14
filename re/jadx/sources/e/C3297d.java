package e;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: e.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3297d extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f8061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f8063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3300e f8064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f8067g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3297d(C3300e c3300e, Continuation continuation) {
        super(continuation);
        this.f8064d = c3300e;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f8061a = obj;
        this.f8062b |= Integer.MIN_VALUE;
        return this.f8064d.emit(null, this);
    }
}

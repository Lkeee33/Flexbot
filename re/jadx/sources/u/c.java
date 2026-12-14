package u;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes21.dex */
public final class c extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f10536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f10537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10538d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, Continuation continuation) {
        super(continuation);
        this.f10537c = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10536b = obj;
        this.f10538d |= Integer.MIN_VALUE;
        return this.f10537c.a(null, this);
    }
}

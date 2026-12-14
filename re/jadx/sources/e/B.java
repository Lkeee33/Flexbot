package e;

import a.C0763y;
import d.C3285g;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class B implements h.b, FunctionAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f7837a = new B();

    @Override // h.b
    public final Object a(Object obj) {
        C0763y p0 = (C0763y) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new C3285g(p0.f307a, p0.f311e, p0.f308b, p0.f309c);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof h.b) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return new FunctionReferenceImpl(1, J.class, "asExternalModel", "asExternalModel(Lcom/iloq/sdk/plus/CustomerSystemEntity;)Lcom/iloq/sdk/plus/internal/data/model/CustomerSystemModel;", 1);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}

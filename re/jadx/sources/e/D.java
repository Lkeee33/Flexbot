package e;

import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import r.C3725u;

/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class D implements h.b, FunctionAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D f7864a = new D();

    @Override // h.b
    public final Object a(Object obj) {
        C3725u p0 = (C3725u) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        return J.a(p0);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof h.b) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return new FunctionReferenceImpl(1, J.class, "asIdentifiable", "asIdentifiable(Lcom/iloq/sdk/plus/internal/network/response/AssociationCsData;)Lcom/iloq/sdk/plus/internal/data/repository/utils/Identifiable;", 1);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}

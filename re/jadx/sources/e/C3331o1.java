package e;

import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e.o1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class C3331o1 implements h.b, FunctionAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3331o1 f8197a = new C3331o1();

    @Override // h.b
    public final Object a(Object obj) {
        a.G p0 = (a.G) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        return AbstractC3341s1.a(p0);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof h.b) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return new FunctionReferenceImpl(1, AbstractC3341s1.class, "asIdentifiable", "asIdentifiable(Lcom/iloq/sdk/plus/LockDataEntity;)Lcom/iloq/sdk/plus/internal/data/repository/utils/Identifiable;", 1);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}

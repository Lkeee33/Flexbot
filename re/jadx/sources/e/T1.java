package e;

import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class T1 implements h.b, FunctionAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T1 f7973a = new T1();

    @Override // h.b
    public final Object a(Object obj) {
        a.c0 p0 = (a.c0) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new d.I(p0.f247a);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof h.b) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return new FunctionReferenceImpl(1, V1.class, "asUserModel", "asUserModel(Lcom/iloq/sdk/plus/UserEntity;)Lcom/iloq/sdk/plus/internal/data/model/UserModel;", 1);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}

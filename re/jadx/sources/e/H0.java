package e;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class H0 implements h.b {
    public static f.a a(final a.D input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new f.a() { // from class: e.H0$$ExternalSyntheticLambda0
            @Override // f.a
            public final String a() {
                return H0.b(input);
            }
        };
    }

    public static final String b(a.D d2) {
        return d2.f170a;
    }

    @Override // h.b
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        return a((a.D) obj);
    }
}

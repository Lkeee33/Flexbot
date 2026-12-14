package e;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class I0 implements h.b {
    public static f.a a(final r.P input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new f.a() { // from class: e.I0$$ExternalSyntheticLambda0
            @Override // f.a
            public final String a() {
                return I0.b(input);
            }
        };
    }

    public static final String b(r.P p2) {
        return p2.f9740a;
    }

    @Override // h.b
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        return a((r.P) obj);
    }
}

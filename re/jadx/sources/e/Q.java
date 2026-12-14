package e;

import a.C0741g;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public abstract class Q {
    public static final f.a a(final C0741g c0741g) {
        return new f.a() { // from class: e.Q$$ExternalSyntheticLambda1
            @Override // f.a
            public final String a() {
                return Q.b(c0741g);
            }
        };
    }

    public static final f.a a(final r.A a2) {
        return new f.a() { // from class: e.Q$$ExternalSyntheticLambda0
            @Override // f.a
            public final String a() {
                return Q.b(a2);
            }
        };
    }

    public static final String b(C0741g c0741g) {
        return c0741g.f254a;
    }

    public static final String b(r.A a2) {
        String value = a2.f9677a;
        Intrinsics.checkNotNullParameter(value, "value");
        return value;
    }
}

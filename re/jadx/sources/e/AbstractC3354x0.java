package e;

import d.C3286h;
import d.C3287i;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: renamed from: e.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public abstract class AbstractC3354x0 {
    public static final d.m a(a.A a2) {
        i.B b2 = a2.f167b;
        String str = a2.f168c;
        String str2 = a2.f166a;
        int iOrdinal = b2.ordinal();
        if (iOrdinal == 0) {
            return new d.l(str2);
        }
        if (iOrdinal == 1) {
            return new C3286h(str2);
        }
        if (iOrdinal == 2) {
            return new d.j(str2, str);
        }
        if (iOrdinal == 3) {
            Long l2 = a2.f169d;
            return new d.k(str2, str, l2 != null ? l2.longValue() : 0L);
        }
        if (iOrdinal == 4) {
            return new C3287i(str2, str);
        }
        throw new NoWhenBranchMatchedException();
    }
}

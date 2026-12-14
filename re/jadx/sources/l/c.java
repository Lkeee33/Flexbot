package l;

import a.F;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes20.dex */
public abstract class c {
    public static final boolean a(F f2, long j2) {
        Intrinsics.checkNotNullParameter(f2, "<this>");
        int i2 = f2.f181d;
        if (i2 == 0) {
            return false;
        }
        long j3 = j2 - f2.f183f;
        return j3 < 0 || j3 > ((long) i2);
    }
}

package e;

import a.C0763y;
import kotlin.jvm.internal.Intrinsics;
import r.C3725u;

/* JADX INFO: renamed from: e.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3348v implements h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8250a;

    public C3348v(String accessTokenUserId) {
        Intrinsics.checkNotNullParameter(accessTokenUserId, "accessTokenUserId");
        this.f8250a = accessTokenUserId;
    }

    @Override // h.b
    public final Object a(Object obj) {
        C3725u input = (C3725u) obj;
        Intrinsics.checkNotNullParameter(input, "input");
        return new C0763y(input.f9882a, input.f9884c, input.f9885d, this.f8250a, input.f9883b);
    }
}

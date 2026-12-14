package e;

import kotlin.jvm.internal.Intrinsics;
import r.C3691c0;

/* JADX INFO: loaded from: classes19.dex */
public final class Y0 implements h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8019a;

    public Y0(String customerSystemId) {
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        this.f8019a = customerSystemId;
    }

    @Override // h.b
    public final Object a(Object obj) {
        C3691c0 input = (C3691c0) obj;
        Intrinsics.checkNotNullParameter(input, "input");
        return new a.G(input.f9782a, input.f9783b, this.f8019a);
    }
}

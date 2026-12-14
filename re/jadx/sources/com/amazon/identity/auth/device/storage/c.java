package com.amazon.identity.auth.device.storage;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f2453a;

    public c(String str) {
        this.f2453a = str;
    }

    @Override // com.amazon.identity.auth.device.storage.a
    public final byte[] b() {
        return BackwardsCompatiableDataStorage.f(this.f2453a);
    }
}

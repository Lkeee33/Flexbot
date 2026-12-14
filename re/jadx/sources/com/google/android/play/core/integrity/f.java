package com.google.android.play.core.integrity;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class f extends StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f3264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f3265b;

    public final h build() {
        if (this.f3265b == 1) {
            return new h(this.f3264a);
        }
        throw new IllegalStateException("Missing required properties: cloudProjectNumber");
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder
    public final f setCloudProjectNumber(long j2) {
        this.f3264a = j2;
        this.f3265b = (byte) 1;
        return this;
    }
}

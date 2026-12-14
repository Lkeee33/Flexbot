package com.google.android.play.core.integrity;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class i extends StandardIntegrityManager.StandardIntegrityTokenRequest.Builder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3267a;

    public final k build() {
        return new k(this.f3267a);
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityTokenRequest.Builder
    public final i setRequestHash(@Nullable String str) {
        this.f3267a = str;
        return this;
    }
}

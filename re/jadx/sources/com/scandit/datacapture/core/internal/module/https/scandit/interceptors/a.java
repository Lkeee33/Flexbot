package com.scandit.datacapture.core.internal.module.https.scandit.interceptors;

import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import com.scandit.datacapture.core.internal.module.https.d;
import com.scandit.datacapture.core.internal.module.https.scandit.client.l;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes19.dex */
public final class a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f6377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6378b;

    public a(boolean z2) {
        d connectivity = new d();
        Intrinsics.checkNotNullParameter(connectivity, "connectivity");
        this.f6377a = connectivity;
        this.f6378b = z2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetworkTypeInterceptor{connectivity=");
        sb.append(this.f6377a);
        sb.append(", allowCellularAccess=");
        return DefaultGainProvider$$ExternalSyntheticLambda0.m(AbstractJsonLexerKt.END_OBJ, sb, this.f6378b);
    }
}

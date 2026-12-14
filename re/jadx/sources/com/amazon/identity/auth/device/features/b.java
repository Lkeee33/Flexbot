package com.amazon.identity.auth.device.features;

import android.content.Context;
import com.amazon.identity.auth.device.r5;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class b extends r5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1595a;

    public b(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context is null");
        }
        this.f1595a = context;
    }

    @Override // com.amazon.identity.auth.device.r5
    public final boolean a(Feature feature) {
        return feature.fetchValue(this.f1595a);
    }
}

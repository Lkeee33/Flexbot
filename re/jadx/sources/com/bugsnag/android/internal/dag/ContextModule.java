package com.bugsnag.android.internal.dag;

import android.content.Context;

/* JADX INFO: compiled from: ContextModule.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class ContextModule {
    public final Context ctx;

    public ContextModule(Context context) {
        this.ctx = context.getApplicationContext() != null ? context.getApplicationContext() : context;
    }
}

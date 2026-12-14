package com.amazon.weblab.util;

import android.content.Context;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextHolder.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/weblab/util/ContextHolder;", "", "()V", "context", "Landroid/content/Context;", "getContext", "getContext$WeblabAndroidClient_release", "init", "", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ContextHolder {
    public static final ContextHolder INSTANCE = new ContextHolder();
    private static Context context;

    private ContextHolder() {
    }

    public final Context getContext$WeblabAndroidClient_release() {
        Context context2 = context;
        if (context2 != null) {
            return context2;
        }
        throw new IllegalStateException("ContextHolder not initialized. Call ContextHolder.init(context) in your Application class.");
    }

    public final void init(Context context2) {
        Intrinsics.checkNotNullParameter(context2, "context");
        Objects.toString(context2);
        context = context2;
    }
}

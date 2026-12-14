package com.scandit.datacapture.core.internal.module.device;

import android.content.Context;
import com.scandit.datacapture.barcode.batch.capture.y;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f5894b;

    public c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f5893a = context;
        this.f5894b = LazyKt.lazy(new y(this, 1));
    }
}

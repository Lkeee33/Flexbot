package com.amazon.bivis.connectivity.ditto;

import android.util.Log;
import com.amazon.rabbit.android.amxl.onroad.util.weight.WeightUnit;
import com.facebook.common.callercontext.ContextChain;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0018\u0010\u000b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0018\u0010\f\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0018\u0010\r\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0018\u0010\u000e\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/bivis/connectivity/ditto/Logger;", "", "<init>", "()V", "TAG", "", "v", "", "message", WeightUnit.TONS, "", "d", ContextChain.TAG_INFRA, "w", "e", "bivis-connectivity-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Logger {
    public static final Logger INSTANCE = new Logger();
    private static final String TAG = "Bunny:";

    private Logger() {
    }

    public final void d(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public final void d(Throwable t2, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public final void e(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Log.e(TAG, message);
    }

    public final void e(Throwable t2, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Log.e(TAG, message, t2);
    }

    public final void i(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Log.i(TAG, message);
    }

    public final void i(Throwable t2, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Log.i(TAG, message, t2);
    }

    public final void v(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public final void v(Throwable t2, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public final void w(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Log.w(TAG, message);
    }

    public final void w(Throwable t2, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Log.w(TAG, message, t2);
    }
}

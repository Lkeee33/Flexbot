package com.amazon.bivis.middleware.utils;

import android.util.Log;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import com.amazon.bivis.middleware.ble.AbstractTransmissionManager$confirmTransactionAcks$2$1$2$$ExternalSyntheticOutline0;
import com.amazon.mobile.attestation.AttestationMetricFlag;
import com.amazon.rabbit.android.amxl.onroad.util.weight.WeightUnit;
import com.facebook.common.callercontext.ContextChain;
import com.google.firebase.messaging.GmsRpc$$ExternalSyntheticLambda0;
import com.google.firebase.messaging.MessagingAnalytics$$ExternalSyntheticLambda0;
import java.lang.invoke.MethodHandles;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Log.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0086\bJ\u001b\u0010\r\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000f\u001a\u00020\u0005H\u0086\bJ\u0011\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0086\bJ\u001b\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000f\u001a\u00020\u0005H\u0086\bJ\u0011\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0086\bJ\u001b\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000f\u001a\u00020\u0005H\u0086\bJ\u0011\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0086\bJ\u001b\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000f\u001a\u00020\u0005H\u0086\bJ\u0011\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0086\bJ\u001b\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000f\u001a\u00020\u0005H\u0086\bJ\u001c\u0010\u0016\u001a\u00020\u00052\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00182\u0006\u0010\u000f\u001a\u00020\u0005H\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u00020\t8\u0000X\u0081D¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/amazon/bivis/middleware/utils/Logger;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "DEBUG", "", "getDEBUG$annotations", "getDEBUG", "()Z", "v", "", "message", WeightUnit.TONS, "", "d", ContextChain.TAG_INFRA, "w", "e", "format", AttestationMetricFlag.CALLER, "Ljava/lang/Class;", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Logger {
    private static final boolean DEBUG = false;
    public static final Logger INSTANCE = new Logger();
    private static final String TAG = "Bunny:";

    private Logger() {
    }

    public static /* synthetic */ void getDEBUG$annotations() {
    }

    public final void d(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (getDEBUG()) {
            AbstractTransmissionManager$confirmTransactionAcks$2$1$2$$ExternalSyntheticOutline0.m(this, "lookupClass(...)", message);
        }
    }

    public final void d(Throwable t2, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (getDEBUG()) {
            AbstractTransmissionManager$confirmTransactionAcks$2$1$2$$ExternalSyntheticOutline0.m(this, "lookupClass(...)", message);
        }
    }

    public final void e(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        CubicBezierEasing$$ExternalSyntheticOutline0.m("lookupClass(...)", this, message, getTAG());
    }

    public final void e(Throwable t2, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String tag = getTAG();
        Class<?> clsLookupClass = MethodHandles.lookup().lookupClass();
        Intrinsics.checkNotNullExpressionValue(clsLookupClass, "lookupClass(...)");
        Log.e(tag, format(clsLookupClass, message), t2);
    }

    public final String format(Class<?> caller, String message) {
        Intrinsics.checkNotNullParameter(caller, "caller");
        Intrinsics.checkNotNullParameter(message, "message");
        return Exif$$ExternalSyntheticOutline0.m(caller.getName(), ": ", message);
    }

    public final boolean getDEBUG() {
        return DEBUG;
    }

    public final String getTAG() {
        return TAG;
    }

    public final void i(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        MessagingAnalytics$$ExternalSyntheticLambda0.m("lookupClass(...)", this, message, getTAG());
    }

    public final void i(Throwable t2, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String tag = getTAG();
        Class<?> clsLookupClass = MethodHandles.lookup().lookupClass();
        Intrinsics.checkNotNullExpressionValue(clsLookupClass, "lookupClass(...)");
        Log.i(tag, format(clsLookupClass, message), t2);
    }

    public final void v(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (getDEBUG()) {
            AbstractTransmissionManager$confirmTransactionAcks$2$1$2$$ExternalSyntheticOutline0.m(this, "lookupClass(...)", message);
        }
    }

    public final void v(Throwable t2, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (getDEBUG()) {
            AbstractTransmissionManager$confirmTransactionAcks$2$1$2$$ExternalSyntheticOutline0.m(this, "lookupClass(...)", message);
        }
    }

    public final void w(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        GmsRpc$$ExternalSyntheticLambda0.m("lookupClass(...)", this, message, getTAG());
    }

    public final void w(Throwable t2, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String tag = getTAG();
        Class<?> clsLookupClass = MethodHandles.lookup().lookupClass();
        Intrinsics.checkNotNullExpressionValue(clsLookupClass, "lookupClass(...)");
        Log.w(tag, format(clsLookupClass, message), t2);
    }
}

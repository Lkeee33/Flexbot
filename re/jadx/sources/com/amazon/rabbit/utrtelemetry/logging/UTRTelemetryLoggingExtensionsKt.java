package com.amazon.rabbit.utrtelemetry.logging;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.RLog;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UTRTelemetryLoggingExtensions.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a9\u0010\u0002\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u0002H\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\t\u001a9\u0010\n\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u0002H\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\t\u001a9\u0010\u000b\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u0002H\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\t\u001a-\u0010\f\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u0002H\u00042\u000e\b\b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\r\u001a-\u0010\u000e\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u0002H\u00042\u000e\b\b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\r\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"TAG", "", "utrTelemetryLogInfo", "", ExifInterface.GPS_DIRECTION_TRUE, "throwable", "", "message", "Lkotlin/Function0;", "(Ljava/lang/Object;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "utrTelemetryLogWarn", "utrTelemetryLogError", "utrTelemetryLogWtf", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)V", "utrTelemetryLogDebug", "RabbitUTRTelemetry-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class UTRTelemetryLoggingExtensionsKt {
    public static final String TAG = "[Telemetry][UTR]";

    public static final /* synthetic */ <T> void utrTelemetryLogError(T t2, Throwable th, Function0<String> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        RLog.e(Object.class.getSimpleName(), "[Telemetry][UTR] " + ((Object) message.invoke()), th);
    }

    public static /* synthetic */ void utrTelemetryLogError$default(Object obj, Throwable th, Function0 message, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        RLog.e(Object.class.getSimpleName(), "[Telemetry][UTR] " + message.invoke(), th);
    }

    public static final /* synthetic */ <T> void utrTelemetryLogInfo(T t2, Throwable th, Function0<String> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        RLog.i(Object.class.getSimpleName(), "[Telemetry][UTR] " + ((Object) message.invoke()), th);
    }

    public static /* synthetic */ void utrTelemetryLogInfo$default(Object obj, Throwable th, Function0 message, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        RLog.i(Object.class.getSimpleName(), "[Telemetry][UTR] " + message.invoke(), th);
    }

    public static final /* synthetic */ <T> void utrTelemetryLogWarn(T t2, Throwable th, Function0<String> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        RLog.w(Object.class.getSimpleName(), "[Telemetry][UTR] " + ((Object) message.invoke()), th);
    }

    public static /* synthetic */ void utrTelemetryLogWarn$default(Object obj, Throwable th, Function0 message, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        RLog.w(Object.class.getSimpleName(), "[Telemetry][UTR] " + message.invoke(), th);
    }

    public static final /* synthetic */ <T> void utrTelemetryLogWtf(T t2, Function0<String> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        RLog.wtf(Object.class.getSimpleName(), "[Telemetry][UTR] " + ((Object) message.invoke()), (Throwable) null);
    }
}

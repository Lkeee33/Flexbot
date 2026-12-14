package com.amazon.rabbit.android.log;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogExtensions.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a7\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u0002H\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\b\u001a7\u0010\t\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u0002H\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\b\u001a7\u0010\n\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u0002H\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\b\u001a7\u0010\u000b\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u0002H\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\b\u001a7\u0010\f\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u0002H\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\b\u001a7\u0010\r\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u0002H\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"logVerbose", "", ExifInterface.GPS_DIRECTION_TRUE, "throwable", "", "message", "Lkotlin/Function0;", "", "(Ljava/lang/Object;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "logDebug", "logInfo", "logWarn", "logError", "logWtf", "RabbitLogging-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LogExtensionsKt {
    public static final /* synthetic */ <T> void logError(T t2, Throwable th, Function0<String> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        RLog.e(Object.class.getSimpleName(), message.invoke(), th);
    }

    public static /* synthetic */ void logError$default(Object obj, Throwable th, Function0 message, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        RLog.e(Object.class.getSimpleName(), (String) message.invoke(), th);
    }

    public static final /* synthetic */ <T> void logInfo(T t2, Throwable th, Function0<String> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        RLog.i(Object.class.getSimpleName(), message.invoke(), th);
    }

    public static /* synthetic */ void logInfo$default(Object obj, Throwable th, Function0 message, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        RLog.i(Object.class.getSimpleName(), (String) message.invoke(), th);
    }

    public static final /* synthetic */ <T> void logWarn(T t2, Throwable th, Function0<String> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        RLog.w(Object.class.getSimpleName(), message.invoke(), th);
    }

    public static /* synthetic */ void logWarn$default(Object obj, Throwable th, Function0 message, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        RLog.w(Object.class.getSimpleName(), (String) message.invoke(), th);
    }

    public static final /* synthetic */ <T> void logWtf(T t2, Throwable th, Function0<String> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        RLog.wtf(Object.class.getSimpleName(), message.invoke(), th);
    }

    public static /* synthetic */ void logWtf$default(Object obj, Throwable th, Function0 message, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        RLog.wtf(Object.class.getSimpleName(), (String) message.invoke(), th);
    }
}

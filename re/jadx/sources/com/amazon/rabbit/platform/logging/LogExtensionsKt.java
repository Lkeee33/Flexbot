package com.amazon.rabbit.platform.logging;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import aws.sdk.kotlin.services.comprehend.model.BoundingBox$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogExtensions.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a7\u0010\n\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u000b\u0018\u0001*\u0002H\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0011\u001a7\u0010\u0012\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u000b\u0018\u0001*\u0002H\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0011\u001a7\u0010\u0013\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u000b\u0018\u0001*\u0002H\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0011\u001a7\u0010\u0014\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u000b\u0018\u0001*\u0002H\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0011\u001a7\u0010\u0015\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u000b\u0018\u0001*\u0002H\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0011\u001a7\u0010\u0016\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u000b\u0018\u0001*\u0002H\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0011\"$\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0017"}, d2 = {"setLogger", "", "logger", "Lcom/amazon/rabbit/platform/logging/Logger;", "value", "platformLogger", "getPlatformLogger", "()Lcom/amazon/rabbit/platform/logging/Logger;", "setPlatformLogger", "(Lcom/amazon/rabbit/platform/logging/Logger;)V", "logVerbose", ExifInterface.GPS_DIRECTION_TRUE, "throwable", "", "message", "Lkotlin/Function0;", "", "(Ljava/lang/Object;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "logDebug", "logInfo", "logWarn", "logError", "logWtf", "RabbitPlatform-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LogExtensionsKt {
    private static Logger platformLogger = new Logger() { // from class: com.amazon.rabbit.platform.logging.LogExtensionsKt$platformLogger$1
        @Override // com.amazon.rabbit.platform.logging.Logger
        public void d(String tag, String message, Throwable throwable) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
        }

        @Override // com.amazon.rabbit.platform.logging.Logger
        public void e(String tag, String message, Throwable throwable) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            Log.e(tag, message, throwable);
        }

        @Override // com.amazon.rabbit.platform.logging.Logger
        public void i(String tag, String message, Throwable throwable) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            Log.i(tag, message, throwable);
        }

        @Override // com.amazon.rabbit.platform.logging.Logger
        public void v(String tag, String message, Throwable throwable) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
        }

        @Override // com.amazon.rabbit.platform.logging.Logger
        public void w(String tag, String message, Throwable throwable) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            Log.w(tag, message, throwable);
        }

        @Override // com.amazon.rabbit.platform.logging.Logger
        public void wtf(String tag, String message, Throwable throwable) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            Log.wtf(tag, message, throwable);
        }
    };

    public static final Logger getPlatformLogger() {
        return platformLogger;
    }

    public static final /* synthetic */ <T> void logDebug(T t2, Throwable th, Function0<String> function0) {
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.d(simpleName, function0.invoke(), th);
    }

    public static /* synthetic */ void logDebug$default(Object obj, Throwable th, Function0 function0, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.d(simpleName, (String) function0.invoke(), th);
    }

    public static final /* synthetic */ <T> void logError(T t2, Throwable th, Function0<String> function0) {
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.e(simpleName, function0.invoke(), th);
    }

    public static /* synthetic */ void logError$default(Object obj, Throwable th, Function0 function0, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.e(simpleName, (String) function0.invoke(), th);
    }

    public static final /* synthetic */ <T> void logInfo(T t2, Throwable th, Function0<String> function0) {
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.i(simpleName, function0.invoke(), th);
    }

    public static /* synthetic */ void logInfo$default(Object obj, Throwable th, Function0 function0, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.i(simpleName, (String) function0.invoke(), th);
    }

    public static final /* synthetic */ <T> void logVerbose(T t2, Throwable th, Function0<String> function0) {
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.v(simpleName, function0.invoke(), th);
    }

    public static /* synthetic */ void logVerbose$default(Object obj, Throwable th, Function0 function0, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.v(simpleName, (String) function0.invoke(), th);
    }

    public static final /* synthetic */ <T> void logWarn(T t2, Throwable th, Function0<String> function0) {
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.w(simpleName, function0.invoke(), th);
    }

    public static /* synthetic */ void logWarn$default(Object obj, Throwable th, Function0 function0, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.w(simpleName, (String) function0.invoke(), th);
    }

    public static final /* synthetic */ <T> void logWtf(T t2, Throwable th, Function0<String> function0) {
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.wtf(simpleName, function0.invoke(), th);
    }

    public static /* synthetic */ void logWtf$default(Object obj, Throwable th, Function0 function0, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.wtf(simpleName, (String) function0.invoke(), th);
    }

    public static final void setLogger(Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        platformLogger = logger;
    }

    public static final void setPlatformLogger(Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "<set-?>");
        platformLogger = logger;
    }
}

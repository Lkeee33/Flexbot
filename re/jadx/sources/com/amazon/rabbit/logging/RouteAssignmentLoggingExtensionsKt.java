package com.amazon.rabbit.logging;

import androidx.exifinterface.media.ExifInterface;
import aws.sdk.kotlin.services.comprehend.model.BoundingBox$$ExternalSyntheticOutline0;
import com.amazon.geostudiogam.model.AttributeData$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.platform.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteAssignmentLoggingExtensions.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a9\u0010\u0002\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u0002H\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\t\u001a9\u0010\n\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u0002H\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\t\u001a9\u0010\u000b\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u0002H\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\t\u001a-\u0010\f\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u0002H\u00042\u000e\b\b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\r\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"TAG", "", "routeAssignmentLogInfo", "", ExifInterface.GPS_DIRECTION_TRUE, "throwable", "", "message", "Lkotlin/Function0;", "(Ljava/lang/Object;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "routeAssignmentLogWarning", "routeAssignmentLogError", "routeAssignmentLogWtf", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)V", "RabbitRouteAssignment-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RouteAssignmentLoggingExtensionsKt {
    public static final String TAG = "[RA]";

    public static final /* synthetic */ <T> void routeAssignmentLogError(T t2, Throwable th, Function0<String> function0) {
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.e(simpleName, "[RA] " + ((Object) function0.invoke()), th);
    }

    public static /* synthetic */ void routeAssignmentLogError$default(Object obj, Throwable th, Function0 function0, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.e(simpleName, "[RA] " + function0.invoke(), th);
    }

    public static final /* synthetic */ <T> void routeAssignmentLogInfo(T t2, Throwable th, Function0<String> function0) {
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        AttributeData$$ExternalSyntheticOutline0.m("[RA] ", function0.invoke(), loggerM, simpleName, th);
    }

    public static /* synthetic */ void routeAssignmentLogInfo$default(Object obj, Throwable th, Function0 function0, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        AttributeData$$ExternalSyntheticOutline0.m("[RA] ", function0.invoke(), loggerM, simpleName, th);
    }

    public static final /* synthetic */ <T> void routeAssignmentLogWarning(T t2, Throwable th, Function0<String> function0) {
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.w(simpleName, "[RA] " + ((Object) function0.invoke()), th);
    }

    public static /* synthetic */ void routeAssignmentLogWarning$default(Object obj, Throwable th, Function0 function0, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.w(simpleName, "[RA] " + function0.invoke(), th);
    }

    public static final /* synthetic */ <T> void routeAssignmentLogWtf(T t2, Function0<String> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        RLog.wtf(Object.class.getSimpleName(), "[RA] " + ((Object) message.invoke()), (Throwable) null);
    }
}

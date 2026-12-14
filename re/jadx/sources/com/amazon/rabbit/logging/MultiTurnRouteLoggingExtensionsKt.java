package com.amazon.rabbit.logging;

import androidx.exifinterface.media.ExifInterface;
import aws.sdk.kotlin.services.comprehend.model.BoundingBox$$ExternalSyntheticOutline0;
import com.amazon.geostudiogam.model.AttributeData$$ExternalSyntheticOutline0;
import com.amazon.rabbit.platform.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MultiTurnRouteLoggingExtensions.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a9\u0010\u0002\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u0002H\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\t\u001a9\u0010\n\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u0002H\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\t\u001a9\u0010\u000b\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u0002H\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\t\u001a9\u0010\f\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u0002H\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\t\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"MULTITURN_PREFIX_TAG", "", "multiTurnLogInfo", "", ExifInterface.GPS_DIRECTION_TRUE, "throwable", "", "message", "Lkotlin/Function0;", "(Ljava/lang/Object;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "multiTurnLogDebug", "multiTurnLogWarning", "multiTurnLogError", "RabbitRouteAssignment-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MultiTurnRouteLoggingExtensionsKt {
    public static final String MULTITURN_PREFIX_TAG = "[MT]";

    public static final /* synthetic */ <T> void multiTurnLogDebug(T t2, Throwable th, Function0<String> function0) {
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        AttributeData$$ExternalSyntheticOutline0.m("[MT] ", function0.invoke(), loggerM, simpleName, th);
    }

    public static /* synthetic */ void multiTurnLogDebug$default(Object obj, Throwable th, Function0 function0, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        AttributeData$$ExternalSyntheticOutline0.m("[MT] ", function0.invoke(), loggerM, simpleName, th);
    }

    public static final /* synthetic */ <T> void multiTurnLogError(T t2, Throwable th, Function0<String> function0) {
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.e(simpleName, "[MT] " + ((Object) function0.invoke()), th);
    }

    public static /* synthetic */ void multiTurnLogError$default(Object obj, Throwable th, Function0 function0, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.e(simpleName, "[MT] " + function0.invoke(), th);
    }

    public static final /* synthetic */ <T> void multiTurnLogInfo(T t2, Throwable th, Function0<String> function0) {
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        AttributeData$$ExternalSyntheticOutline0.m("[MT] ", function0.invoke(), loggerM, simpleName, th);
    }

    public static /* synthetic */ void multiTurnLogInfo$default(Object obj, Throwable th, Function0 function0, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        AttributeData$$ExternalSyntheticOutline0.m("[MT] ", function0.invoke(), loggerM, simpleName, th);
    }

    public static final /* synthetic */ <T> void multiTurnLogWarning(T t2, Throwable th, Function0<String> function0) {
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.w(simpleName, "[MT] " + ((Object) function0.invoke()), th);
    }

    public static /* synthetic */ void multiTurnLogWarning$default(Object obj, Throwable th, Function0 function0, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.w(simpleName, "[MT] " + function0.invoke(), th);
    }
}

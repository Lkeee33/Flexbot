package com.amazon.rabbit.logging;

import androidx.exifinterface.media.ExifInterface;
import aws.sdk.kotlin.services.comprehend.model.BoundingBox$$ExternalSyntheticOutline0;
import com.amazon.geostudiogam.model.AttributeData$$ExternalSyntheticOutline0;
import com.amazon.rabbit.platform.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanAllBarcodeLoggingExtensions.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\u0002\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u0002H\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\t\u001a9\u0010\n\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u0002H\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\t\u001a9\u0010\u000b\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u0002H\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\t\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\f"}, d2 = {"SCAN_ALL_BARCODE_TAG", "", "scanAllBarcodeLogInfo", "", ExifInterface.GPS_DIRECTION_TRUE, "throwable", "", "message", "Lkotlin/Function0;", "(Ljava/lang/Object;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "scanAllBarcodeLogWarning", "scanAllBarcodeLogError", "RabbitPickupUtilities-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ScanAllBarcodeLoggingExtensionsKt {
    public static final String SCAN_ALL_BARCODE_TAG = "[ScanAllBarcode]";

    public static final /* synthetic */ <T> void scanAllBarcodeLogError(T t2, Throwable th, Function0<String> function0) {
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.e(simpleName, "[ScanAllBarcode] " + ((Object) function0.invoke()), th);
    }

    public static /* synthetic */ void scanAllBarcodeLogError$default(Object obj, Throwable th, Function0 function0, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.e(simpleName, "[ScanAllBarcode] " + function0.invoke(), th);
    }

    public static final /* synthetic */ <T> void scanAllBarcodeLogInfo(T t2, Throwable th, Function0<String> function0) {
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        AttributeData$$ExternalSyntheticOutline0.m("[ScanAllBarcode] ", function0.invoke(), loggerM, simpleName, th);
    }

    public static /* synthetic */ void scanAllBarcodeLogInfo$default(Object obj, Throwable th, Function0 function0, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        AttributeData$$ExternalSyntheticOutline0.m("[ScanAllBarcode] ", function0.invoke(), loggerM, simpleName, th);
    }

    public static final /* synthetic */ <T> void scanAllBarcodeLogWarning(T t2, Throwable th, Function0<String> function0) {
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.w(simpleName, "[ScanAllBarcode] " + ((Object) function0.invoke()), th);
    }

    public static /* synthetic */ void scanAllBarcodeLogWarning$default(Object obj, Throwable th, Function0 function0, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        Logger loggerM = BoundingBox$$ExternalSyntheticOutline0.m(function0, "message", 4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        loggerM.w(simpleName, "[ScanAllBarcode] " + function0.invoke(), th);
    }
}

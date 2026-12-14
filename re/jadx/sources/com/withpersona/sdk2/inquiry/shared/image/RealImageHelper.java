package com.withpersona.sdk2.inquiry.shared.image;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.foundation.BasicTooltipKt$$ExternalSyntheticLambda10;
import androidx.exifinterface.media.ExifInterface;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.CloseableKt;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.InterruptibleKt;

/* JADX INFO: compiled from: ImageHelper.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/image/RealImageHelper;", "Lcom/withpersona/sdk2/inquiry/shared/image/ImageHelper;", "<init>", "()V", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RealImageHelper implements ImageHelper {
    @Inject
    public RealImageHelper() {
    }

    public static Map extractExifData(File file) {
        try {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{ExifInterface.TAG_DATETIME, ExifInterface.TAG_DATETIME_DIGITIZED, ExifInterface.TAG_EXPOSURE_TIME, ExifInterface.TAG_FLASH, ExifInterface.TAG_FOCAL_LENGTH, ExifInterface.TAG_GPS_ALTITUDE, ExifInterface.TAG_GPS_ALTITUDE_REF, ExifInterface.TAG_GPS_DATESTAMP, ExifInterface.TAG_GPS_LATITUDE, ExifInterface.TAG_GPS_LATITUDE_REF, ExifInterface.TAG_GPS_LONGITUDE, ExifInterface.TAG_GPS_LONGITUDE_REF, ExifInterface.TAG_GPS_PROCESSING_METHOD, ExifInterface.TAG_GPS_TIMESTAMP, ExifInterface.TAG_MAKE, ExifInterface.TAG_MODEL, ExifInterface.TAG_ORIENTATION, ExifInterface.TAG_SUBSEC_TIME, ExifInterface.TAG_WHITE_BALANCE});
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                ExifInterface exifInterface = new ExifInterface(fileInputStream);
                List list = listListOf;
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
                for (Object obj : list) {
                    linkedHashMap.put(obj, exifInterface.getAttribute((String) obj));
                }
                CloseableKt.closeFinally(fileInputStream, null);
                return linkedHashMap;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileInputStream, th);
                    throw th2;
                }
            }
        } catch (IOException unused) {
            return MapsKt__MapsKt.emptyMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Result resizeAndCompressImageInPlace_gIAlu_s$lambda$5(RealImageHelper realImageHelper, File file) {
        Object objM21538constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            BitmapFactory.Options options = new BitmapFactory.Options();
            int iMin = 1;
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(file.getAbsolutePath(), options);
            realImageHelper.getClass();
            Map mapExtractExifData = extractExifData(file);
            String absolutePath = file.getAbsolutePath();
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            int i2 = options.outHeight;
            int i3 = options.outWidth;
            if (i2 > 2000 || i3 > 2000) {
                float f2 = i2;
                float f3 = 2000;
                iMin = Math.min(MathKt__MathJVMKt.roundToInt(f2 / f3), MathKt__MathJVMKt.roundToInt(i3 / f3));
            }
            options2.inSampleSize = iMin;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(absolutePath, options2);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            if (bitmapDecodeFile != null) {
                try {
                    bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(fileOutputStream, th);
                        throw th2;
                    }
                }
            }
            CloseableKt.closeFinally(fileOutputStream, null);
            if (bitmapDecodeFile != null) {
                bitmapDecodeFile.recycle();
            }
            writeExifData(file, mapExtractExifData);
            objM21538constructorimpl = Result.m21538constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th3));
        }
        return Result.m21537boximpl(objM21538constructorimpl);
    }

    public static void writeExifData(File file, Map map) throws Throwable {
        try {
            ExifInterface exifInterface = new ExifInterface(file.getAbsolutePath());
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (str2 != null) {
                    exifInterface.setAttribute(str, str2);
                }
            }
            exifInterface.saveAttributes();
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.withpersona.sdk2.inquiry.shared.image.ImageHelper
    /* JADX INFO: renamed from: resizeAndCompressImageInPlace-gIAlu-s */
    public final Object mo21229resizeAndCompressImageInPlacegIAlus(File file, ContinuationImpl continuationImpl) {
        RealImageHelper$resizeAndCompressImageInPlace$1 realImageHelper$resizeAndCompressImageInPlace$1;
        if (continuationImpl instanceof RealImageHelper$resizeAndCompressImageInPlace$1) {
            realImageHelper$resizeAndCompressImageInPlace$1 = (RealImageHelper$resizeAndCompressImageInPlace$1) continuationImpl;
            int i2 = realImageHelper$resizeAndCompressImageInPlace$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                realImageHelper$resizeAndCompressImageInPlace$1.label = i2 - Integer.MIN_VALUE;
            } else {
                realImageHelper$resizeAndCompressImageInPlace$1 = new RealImageHelper$resizeAndCompressImageInPlace$1(this, continuationImpl);
            }
        } else {
            realImageHelper$resizeAndCompressImageInPlace$1 = new RealImageHelper$resizeAndCompressImageInPlace$1(this, continuationImpl);
        }
        Object objRunInterruptible = realImageHelper$resizeAndCompressImageInPlace$1.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = realImageHelper$resizeAndCompressImageInPlace$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objRunInterruptible);
            CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
            BasicTooltipKt$$ExternalSyntheticLambda10 basicTooltipKt$$ExternalSyntheticLambda10 = new BasicTooltipKt$$ExternalSyntheticLambda10(6, this, file);
            realImageHelper$resizeAndCompressImageInPlace$1.L$0 = SpillingKt.nullOutSpilledVariable(file);
            realImageHelper$resizeAndCompressImageInPlace$1.label = 1;
            objRunInterruptible = InterruptibleKt.runInterruptible(coroutineDispatcher, basicTooltipKt$$ExternalSyntheticLambda10, realImageHelper$resizeAndCompressImageInPlace$1);
            if (objRunInterruptible == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRunInterruptible);
        }
        return ((Result) objRunInterruptible).value;
    }
}

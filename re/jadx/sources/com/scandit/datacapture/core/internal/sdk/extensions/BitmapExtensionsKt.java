package com.scandit.datacapture.core.internal.sdk.extensions;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import com.amazon.rabbit.android.guidance.carousel.bric.views.ViewGuidanceCarouselImageHelperKt;
import com.scandit.datacapture.core.internal.sdk.AppAndroidEnvironment;
import java.io.ByteArrayOutputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes19.dex */
public final class BitmapExtensionsKt {
    public static final Bitmap bitmapFromBase64(String str) {
        Object objM21538constructorimpl;
        Bitmap bitmapDecodeByteArray;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (StringsKt__StringsKt.isBlank(str)) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, ",", 0, false, 6, (Object) null);
            byte[] bArrDecode = Base64.decode(iIndexOf$default < 0 ? str : StringsKt__StringsKt.removeRange((CharSequence) str, 0, iIndexOf$default).toString(), 2);
            if (bArrDecode != null) {
                Intrinsics.checkNotNull(bArrDecode);
                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
            } else {
                bitmapDecodeByteArray = null;
            }
            objM21538constructorimpl = Result.m21538constructorimpl(bitmapDecodeByteArray);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
        return (Bitmap) (Result.m21544isFailureimpl(objM21538constructorimpl) ? null : objM21538constructorimpl);
    }

    public static final Bitmap bitmapFromResource(int i2) {
        AppAndroidEnvironment.INSTANCE.getClass();
        return ContextExtensionsKt.getBitmap(AppAndroidEnvironment.getApplicationContext(), i2);
    }

    @SuppressLint({"DiscouragedApi"})
    public static final Bitmap bitmapFromResourceName(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        AppAndroidEnvironment.INSTANCE.getClass();
        Context applicationContext = AppAndroidEnvironment.getApplicationContext();
        return ContextExtensionsKt.getBitmap(AppAndroidEnvironment.getApplicationContext(), applicationContext.getResources().getIdentifier(str, ViewGuidanceCarouselImageHelperKt.RESOURCE_DEF_TYPE_DRAWABLE, applicationContext.getPackageName()));
    }

    public static final String toBase64(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            CloseableKt.closeFinally(byteArrayOutputStream, null);
            String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
            return strEncodeToString;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(byteArrayOutputStream, th);
                throw th2;
            }
        }
    }

    public static final byte[] toJpeg(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            CloseableKt.closeFinally(byteArrayOutputStream, null);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            return byteArray;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(byteArrayOutputStream, th);
                throw th2;
            }
        }
    }
}

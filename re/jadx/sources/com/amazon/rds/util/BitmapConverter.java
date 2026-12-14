package com.amazon.rds.util;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.DrawableRes;
import com.facebook.common.util.UriUtil;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: BitmapConverter.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\nJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0001\u0010\u0018\u001a\u00020\u000fR\u0019\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/amazon/rds/util/BitmapConverter;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "mOverlay", "Landroid/graphics/Bitmap;", "RADIUS", "", "SCALE_FACTOR", "BITMAP_QUALITY", "", "convertImageToBase64", "bitmap", "convertBase64ToImage", "data", "encodeBitmapToByteArray", "", UriUtil.LOCAL_RESOURCE_SCHEME, "Landroid/content/res/Resources;", "resId", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BitmapConverter {
    private static final int BITMAP_QUALITY = 80;
    private static final float RADIUS = 2.0f;
    private static final float SCALE_FACTOR = 8.0f;
    private static final Bitmap mOverlay = null;
    public static final BitmapConverter INSTANCE = new BitmapConverter();
    private static final String TAG = "BitmapConverter";

    private BitmapConverter() {
    }

    public final Bitmap convertBase64ToImage(String data) {
        if (TextUtils.isEmpty(data)) {
            Log.i(TAG, "Empty or null string image data was passed, unable to convert image");
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(data, 0);
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (IllegalArgumentException e2) {
            String str = TAG;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Intrinsics.checkNotNull(data);
            String str2 = String.format("String data input conversion to bytes failed. data: %s, length: %d, cause: %s", Arrays.copyOf(new Object[]{data, Integer.valueOf(data.length()), e2.getMessage()}, 3));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            Log.e(str, str2);
            return null;
        }
    }

    public final String convertImageToBase64(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
        String strEncode = Base64.encode(byteArrayOutputStream.toByteArray());
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return strEncode;
    }

    public final byte[] encodeBitmapToByteArray(Resources res, @DrawableRes int resId) {
        Intrinsics.checkNotNullParameter(res, "res");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(res, resId);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (bitmapDecodeResource != null) {
            bitmapDecodeResource.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
            bitmapDecodeResource.recycle();
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public final String getTAG() {
        return TAG;
    }
}

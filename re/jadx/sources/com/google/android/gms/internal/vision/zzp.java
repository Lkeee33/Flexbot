package com.google.android.gms.internal.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;

/* JADX INFO: loaded from: classes10.dex */
public final class zzp {
    public static boolean zza(Context context, String str) {
        return DynamiteModule.getLocalVersion(context, str) > DynamiteModule.getRemoteVersion(context, OptionalModuleUtils.DEPRECATED_DYNAMITE_MODULE_ID);
    }

    public static Bitmap zzb(Bitmap bitmap, zzn zznVar) {
        int i2;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (zznVar.rotation != 0) {
            Matrix matrix = new Matrix();
            int i3 = zznVar.rotation;
            if (i3 == 0) {
                i2 = 0;
            } else if (i3 == 1) {
                i2 = 90;
            } else if (i3 == 2) {
                i2 = 180;
            } else {
                if (i3 != 3) {
                    throw new IllegalArgumentException("Unsupported rotation degree.");
                }
                i2 = 270;
            }
            matrix.postRotate(i2);
            bitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
        }
        int i4 = zznVar.rotation;
        if (i4 != 1 && i4 != 3) {
            return bitmap;
        }
        zznVar.width = height;
        zznVar.height = width;
        return bitmap;
    }
}

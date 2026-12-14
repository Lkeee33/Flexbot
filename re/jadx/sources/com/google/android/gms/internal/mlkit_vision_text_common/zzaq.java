package com.google.android.gms.internal.mlkit_vision_text_common;

import androidx.media3.common.util.CodecSpecificDataUtil$$ExternalSyntheticOutline1;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzaq {
    public static int zza(int i2, String str) {
        if (i2 >= 0) {
            return i2;
        }
        throw new IllegalArgumentException(CodecSpecificDataUtil$$ExternalSyntheticOutline1.m(i2, str, " cannot be negative but was: "));
    }

    public static void zzb(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
        }
        if (obj2 == null) {
            throw new NullPointerException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("null value in entry: ", obj.toString(), "=null"));
        }
    }
}

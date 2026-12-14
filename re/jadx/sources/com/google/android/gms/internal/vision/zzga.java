package com.google.android.gms.internal.vision;

import com.amazon.rabbit.android.business.localrushretail.LocalRushRetailHelper;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes10.dex */
public final class zzga {
    public static final byte[] zzxn;
    private static final ByteBuffer zzxo;
    private static final zzez zzxp;
    static final Charset UTF_8 = Charset.forName("UTF-8");
    private static final Charset ISO_8859_1 = Charset.forName("ISO-8859-1");

    static {
        byte[] bArr = new byte[0];
        zzxn = bArr;
        zzxo = ByteBuffer.wrap(bArr);
        zzxp = zzez.zzf(bArr);
    }

    public static <T> T checkNotNull(T t2) {
        t2.getClass();
        return t2;
    }

    public static int hashCode(byte[] bArr) {
        int length = bArr.length;
        int iZza = zza(length, bArr, 0, length);
        if (iZza == 0) {
            return 1;
        }
        return iZza;
    }

    public static int zza(int i2, byte[] bArr, int i3, int i4) {
        for (int i5 = i3; i5 < i3 + i4; i5++) {
            i2 = (i2 * 31) + bArr[i5];
        }
        return i2;
    }

    public static Object zza(Object obj, Object obj2) {
        zzfy.zza zzaVarZzez = ((zzhf) obj).zzez();
        zzhf zzhfVar = (zzhf) obj2;
        if (!zzaVarZzez.zzwm.getClass().isInstance(zzhfVar)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        zzaVarZzez.zza((zzfy) ((zzec) zzhfVar));
        return zzaVarZzez.zzff();
    }

    public static <T> T zza(T t2, String str) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(str);
    }

    public static boolean zzf(zzhf zzhfVar) {
        return false;
    }

    public static boolean zzi(byte[] bArr) {
        return zziw.zzi(bArr);
    }

    public static int zzj(boolean z2) {
        if (z2) {
            return LocalRushRetailHelper.INTENT_BROADCAST_REQ_CODE;
        }
        return 1237;
    }

    public static String zzj(byte[] bArr) {
        return new String(bArr, UTF_8);
    }

    public static int zzo(long j2) {
        return (int) (j2 ^ (j2 >>> 32));
    }
}

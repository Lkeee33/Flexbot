package com.google.android.gms.internal.time;

import a.G$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Formattable;
import java.util.Formatter;
import java.util.Locale;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.math3.geometry.VectorFormat;
import org.webrtc.WebrtcBuildVersion;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzer {
    static final Locale zza = Locale.ROOT;

    public static String zza(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            if (!obj.getClass().isArray()) {
                String string = obj.toString();
                return string != null ? string : zzd(obj, "toString() returned null");
            }
            if (obj instanceof int[]) {
                return Arrays.toString((int[]) obj);
            }
            if (obj instanceof long[]) {
                return Arrays.toString((long[]) obj);
            }
            if (obj instanceof byte[]) {
                return Arrays.toString((byte[]) obj);
            }
            if (obj instanceof char[]) {
                return Arrays.toString((char[]) obj);
            }
            if (obj instanceof short[]) {
                return Arrays.toString((short[]) obj);
            }
            if (obj instanceof float[]) {
                return Arrays.toString((float[]) obj);
            }
            if (obj instanceof double[]) {
                return Arrays.toString((double[]) obj);
            }
            return obj instanceof boolean[] ? Arrays.toString((boolean[]) obj) : Arrays.toString((Object[]) obj);
        } catch (RuntimeException e2) {
            return zze(obj, e2);
        }
    }

    public static void zzb(StringBuilder sb, Number number, zzek zzekVar) {
        boolean zZzk = zzekVar.zzk();
        long jLongValue = number.longValue();
        if (number instanceof Long) {
            zzf(sb, jLongValue, zZzk);
            return;
        }
        if (number instanceof Integer) {
            zzf(sb, jLongValue & 4294967295L, zZzk);
            return;
        }
        if (number instanceof Byte) {
            zzf(sb, jLongValue & 255, zZzk);
            return;
        }
        if (number instanceof Short) {
            zzf(sb, jLongValue & WebSocketProtocol.PAYLOAD_SHORT_MAX, zZzk);
        } else {
            if (!(number instanceof BigInteger)) {
                throw new IllegalStateException("unsupported number type: ".concat(String.valueOf(number.getClass())));
            }
            String string = ((BigInteger) number).toString(16);
            if (zZzk) {
                string = string.toUpperCase(zza);
            }
            sb.append(string);
        }
    }

    public static void zzc(Formattable formattable, StringBuilder sb, zzek zzekVar) {
        int i2 = zzekVar.zzc;
        int i3 = i2 & 162;
        if (i3 != 0) {
            i3 = ((i2 & 32) != 0 ? 1 : 0) | ((i2 & 128) != 0 ? 2 : 0) | ((i2 & 2) != 0 ? 4 : 0);
        }
        int length = sb.length();
        Formatter formatter = new Formatter(sb, zza);
        try {
            formattable.formatTo(formatter, i3, zzekVar.zzd, zzekVar.zze);
        } catch (RuntimeException e2) {
            sb.setLength(length);
            try {
                formatter.out().append(zze(formattable, e2));
            } catch (IOException unused) {
            }
        }
    }

    private static String zzd(Object obj, String str) {
        return G$$ExternalSyntheticOutline0.m(AudioConfigUtil$$ExternalSyntheticOutline1.m(System.identityHashCode(obj), VectorFormat.DEFAULT_PREFIX, obj.getClass().getName(), "@", ": "), str, VectorFormat.DEFAULT_SUFFIX);
    }

    private static String zze(Object obj, RuntimeException runtimeException) {
        String simpleName;
        try {
            simpleName = runtimeException.toString();
        } catch (RuntimeException e2) {
            simpleName = e2.getClass().getSimpleName();
        }
        return zzd(obj, simpleName);
    }

    private static void zzf(StringBuilder sb, long j2, boolean z2) {
        if (j2 == 0) {
            sb.append(WebrtcBuildVersion.maint_version);
            return;
        }
        String str = true != z2 ? "0123456789abcdef" : "0123456789ABCDEF";
        for (int iNumberOfLeadingZeros = (63 - Long.numberOfLeadingZeros(j2)) & (-4); iNumberOfLeadingZeros >= 0; iNumberOfLeadingZeros -= 4) {
            sb.append(str.charAt((int) ((j2 >>> iNumberOfLeadingZeros) & 15)));
        }
    }
}

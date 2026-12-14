package com.google.android.gms.internal.time;

import a.F$$ExternalSyntheticOutline2;
import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzbz {
    public static long zza(long j2, long j3) {
        long j4 = j2 + j3;
        zzd(((j2 ^ j3) < 0) | ((j2 ^ j4) >= 0), "checkedAdd", j2, j3);
        return j4;
    }

    public static long zzb(long j2, long j3) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j3) + Long.numberOfLeadingZeros(j3) + Long.numberOfLeadingZeros(~j2) + Long.numberOfLeadingZeros(j2);
        long j4 = j2 * j3;
        if (iNumberOfLeadingZeros > 65) {
            return j4;
        }
        zzd(iNumberOfLeadingZeros >= 64, "checkedMultiply", j2, j3);
        zzd((j2 >= 0) | (j3 != Long.MIN_VALUE), "checkedMultiply", j2, j3);
        zzd(j2 == 0 || j4 / j2 == j3, "checkedMultiply", j2, j3);
        return j4;
    }

    public static long zzc(long j2, long j3) {
        long j4 = j2 - j3;
        zzd(((j2 ^ j3) >= 0) | ((j2 ^ j4) >= 0), "checkedSubtract", j2, j3);
        return j4;
    }

    private static void zzd(boolean z2, String str, long j2, long j3) {
        if (!z2) {
            throw new ArithmeticException(F$$ExternalSyntheticOutline2.m(j3, ", ", CrashDetailKeys.CLOSED_PARENTHESIS, DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(j2, "overflow: ", str, "(")));
        }
    }
}

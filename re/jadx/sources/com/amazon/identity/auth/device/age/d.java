package com.amazon.identity.auth.device.age;

import androidx.annotation.NonNull;
import com.amazon.identity.auth.device.api.MAPAgeClassificationManager;
import com.amazon.identity.auth.device.o7;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class d implements Comparable<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MAPAgeClassificationManager.AgeClassification f1124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1125b;

    /* JADX INFO: compiled from: DCP */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1126a;

        static {
            int[] iArr = new int[MAPAgeClassificationManager.AgeClassification.values().length];
            f1126a = iArr;
            try {
                iArr[MAPAgeClassificationManager.AgeClassification.ADULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1126a[MAPAgeClassificationManager.AgeClassification.TEEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1126a[MAPAgeClassificationManager.AgeClassification.CHILD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private d(MAPAgeClassificationManager.AgeClassification ageClassification) {
        this.f1124a = ageClassification;
        this.f1125b = b(ageClassification);
    }

    public static d a(MAPAgeClassificationManager.AgeClassification ageClassification) {
        if (ageClassification != null) {
            return new d(ageClassification);
        }
        throw new IllegalArgumentException("AgeClassification cannot be null");
    }

    public static MAPAgeClassificationManager.AgeClassification a(@NonNull MAPAgeClassificationManager.AgeClassification ageClassification, @NonNull MAPAgeClassificationManager.AgeClassification ageClassification2) {
        MAPAgeClassificationManager.AgeClassification ageClassification3 = Integer.compare(a(ageClassification).f1125b, a(ageClassification2).f1125b) < 0 ? ageClassification : ageClassification2;
        StringBuilder sb = new StringBuilder("Try to get most restrictive age classification between: ");
        sb.append(ageClassification);
        sb.append(" and ");
        sb.append(ageClassification2);
        sb.append(", choose ");
        sb.append(ageClassification3);
        o7.b("ComparableAgeClassification");
        return ageClassification3;
    }

    private static int b(MAPAgeClassificationManager.AgeClassification ageClassification) {
        int i2 = a.f1126a[ageClassification.ordinal()];
        if (i2 == 1) {
            return 2;
        }
        if (i2 == 2) {
            return 1;
        }
        if (i2 == 3) {
            return 0;
        }
        throw new IllegalArgumentException("Unknown AgeClassification: " + ageClassification);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(d dVar) {
        return Integer.compare(this.f1125b, dVar.f1125b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f1125b != dVar.f1125b) {
            return false;
        }
        MAPAgeClassificationManager.AgeClassification ageClassification = this.f1124a;
        MAPAgeClassificationManager.AgeClassification ageClassification2 = dVar.f1124a;
        return ageClassification != null ? ageClassification.equals(ageClassification2) : ageClassification2 == null;
    }

    public final int hashCode() {
        int i2 = this.f1125b + 59;
        MAPAgeClassificationManager.AgeClassification ageClassification = this.f1124a;
        return (i2 * 59) + (ageClassification == null ? 43 : ageClassification.hashCode());
    }
}

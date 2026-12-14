package com.microblink.blinkid.core.result;

import com.microblink.blinkid.core.b;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.unsigned.UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes16.dex */
public final class DateResult<StringType> {
    public static final Companion Companion = new Companion(0);
    public final Integer day;
    public final boolean filledByDomainKnowledge;
    public final Integer month;
    public final StringType originalString;
    public final boolean successfullyParsed;
    public final Integer year;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\t\u0010\nJ \u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000bH\u0082 ¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\u0010\u0010\nJ \u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000bH\u0082 ¢\u0006\u0004\b\u0011\u0010\rJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/microblink/blinkid/core/result/DateResult$Companion;", "", "<init>", "()V", "", "nativePointer", "", "array", "", "nativeGetStringResultDateInts", "(J[I)V", "", "nativeGetStringResultDateBools", "(J[Z)V", "nativeGetOriginalStringResultPointer", "(J)J", "nativeGetSimpleStringDateInts", "nativeGetSimpleStringDateBools", "", "nativeGetOriginalString", "(J)Ljava/lang/String;", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        private final native String nativeGetOriginalString(long nativePointer);

        private final native long nativeGetOriginalStringResultPointer(long nativePointer);

        private final native void nativeGetSimpleStringDateBools(long nativePointer, boolean[] array);

        private final native void nativeGetSimpleStringDateInts(long nativePointer, int[] array);

        private final native void nativeGetStringResultDateBools(long nativePointer, boolean[] array);

        private final native void nativeGetStringResultDateInts(long nativePointer, int[] array);

        public static Integer nullableInt(int i2) {
            if (i2 == 0) {
                return null;
            }
            return Integer.valueOf(i2);
        }

        public final DateResult<StringResult> fromDateResultPointer$blinkid_core_distribute(long j2) {
            if (j2 == 0) {
                return null;
            }
            int[] iArr = new int[3];
            nativeGetStringResultDateInts(j2, iArr);
            boolean[] zArr = new boolean[2];
            nativeGetStringResultDateBools(j2, zArr);
            return new DateResult<>(nullableInt(iArr[0]), nullableInt(iArr[1]), nullableInt(iArr[2]), StringResult.Companion.fromStringResultPointer$blinkid_core_distribute(nativeGetOriginalStringResultPointer(j2)), zArr[0], zArr[1]);
        }

        public final DateResult<String> fromSimpleStringDateResultPointer$blinkid_core_distribute(long j2) {
            int[] iArr = new int[3];
            nativeGetSimpleStringDateInts(j2, iArr);
            boolean[] zArr = new boolean[2];
            nativeGetSimpleStringDateBools(j2, zArr);
            return new DateResult<>(nullableInt(iArr[0]), nullableInt(iArr[1]), nullableInt(iArr[2]), nativeGetOriginalString(j2), zArr[0], zArr[1]);
        }
    }

    public DateResult(Integer num, Integer num2, Integer num3, StringType stringtype, boolean z2, boolean z3) {
        this.day = num;
        this.month = num2;
        this.year = num3;
        this.originalString = stringtype;
        this.filledByDomainKnowledge = z2;
        this.successfullyParsed = z3;
    }

    public static DateResult copy$default(DateResult dateResult, Integer num, Integer num2, Integer num3, Object obj, boolean z2, boolean z3, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            num = dateResult.day;
        }
        if ((i2 & 2) != 0) {
            num2 = dateResult.month;
        }
        if ((i2 & 4) != 0) {
            num3 = dateResult.year;
        }
        if ((i2 & 8) != 0) {
            obj = dateResult.originalString;
        }
        if ((i2 & 16) != 0) {
            z2 = dateResult.filledByDomainKnowledge;
        }
        if ((i2 & 32) != 0) {
            z3 = dateResult.successfullyParsed;
        }
        boolean z4 = z3;
        dateResult.getClass();
        boolean z5 = z2;
        Integer num4 = num3;
        return new DateResult(num, num2, num4, obj, z5, z4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DateResult)) {
            return false;
        }
        DateResult dateResult = (DateResult) obj;
        return Intrinsics.areEqual(this.day, dateResult.day) && Intrinsics.areEqual(this.month, dateResult.month) && Intrinsics.areEqual(this.year, dateResult.year) && Intrinsics.areEqual(this.originalString, dateResult.originalString) && this.filledByDomainKnowledge == dateResult.filledByDomainKnowledge && this.successfullyParsed == dateResult.successfullyParsed;
    }

    public final int hashCode() {
        Integer num = this.day;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.month;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.year;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        StringType stringtype = this.originalString;
        return Boolean.hashCode(this.successfullyParsed) + b.a(this.filledByDomainKnowledge, (iHashCode3 + (stringtype != null ? stringtype.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        return UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline2.m(new Object[]{this.day, this.month, this.year}, 3, Locale.US, "%02d.%02d.%d.", "format(...)");
    }
}

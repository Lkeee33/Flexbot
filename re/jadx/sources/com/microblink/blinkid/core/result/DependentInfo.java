package com.microblink.blinkid.core.result;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class DependentInfo {
    public static final Companion Companion = new Companion(0);
    public final DateResult<StringResult> dateOfBirth;
    public final StringResult documentNumber;
    public final StringResult fullName;
    public final StringResult sex;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\b\u0010\u0007J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\t\u0010\u0007J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\n\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/microblink/blinkid/core/result/DependentInfo$Companion;", "", "<init>", "()V", "", "nativePointer", "nativeGetDateOfBirth", "(J)J", "nativeGetSex", "nativeGetDocumentNumber", "nativeGetFullName", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        private final native long nativeGetDateOfBirth(long nativePointer);

        private final native long nativeGetDocumentNumber(long nativePointer);

        private final native long nativeGetFullName(long nativePointer);

        private final native long nativeGetSex(long nativePointer);

        public final DependentInfo fromDependentInfoPointer$blinkid_core_distribute(long j2) {
            DateResult<StringResult> dateResultFromDateResultPointer$blinkid_core_distribute = DateResult.Companion.fromDateResultPointer$blinkid_core_distribute(nativeGetDateOfBirth(j2));
            StringResult.Companion companion = StringResult.Companion;
            return new DependentInfo(dateResultFromDateResultPointer$blinkid_core_distribute, companion.fromStringResultPointer$blinkid_core_distribute(nativeGetSex(j2)), companion.fromStringResultPointer$blinkid_core_distribute(nativeGetDocumentNumber(j2)), companion.fromStringResultPointer$blinkid_core_distribute(nativeGetFullName(j2)));
        }
    }

    public DependentInfo(DateResult<StringResult> dateResult, StringResult stringResult, StringResult stringResult2, StringResult stringResult3) {
        this.dateOfBirth = dateResult;
        this.sex = stringResult;
        this.documentNumber = stringResult2;
        this.fullName = stringResult3;
    }

    public static DependentInfo copy$default(DependentInfo dependentInfo, DateResult dateResult, StringResult stringResult, StringResult stringResult2, StringResult stringResult3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dateResult = dependentInfo.dateOfBirth;
        }
        if ((i2 & 2) != 0) {
            stringResult = dependentInfo.sex;
        }
        if ((i2 & 4) != 0) {
            stringResult2 = dependentInfo.documentNumber;
        }
        if ((i2 & 8) != 0) {
            stringResult3 = dependentInfo.fullName;
        }
        dependentInfo.getClass();
        return new DependentInfo(dateResult, stringResult, stringResult2, stringResult3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DependentInfo)) {
            return false;
        }
        DependentInfo dependentInfo = (DependentInfo) obj;
        return Intrinsics.areEqual(this.dateOfBirth, dependentInfo.dateOfBirth) && Intrinsics.areEqual(this.sex, dependentInfo.sex) && Intrinsics.areEqual(this.documentNumber, dependentInfo.documentNumber) && Intrinsics.areEqual(this.fullName, dependentInfo.fullName);
    }

    public final int hashCode() {
        DateResult<StringResult> dateResult = this.dateOfBirth;
        int iHashCode = (dateResult == null ? 0 : dateResult.hashCode()) * 31;
        StringResult stringResult = this.sex;
        int iHashCode2 = (iHashCode + (stringResult == null ? 0 : stringResult.hashCode())) * 31;
        StringResult stringResult2 = this.documentNumber;
        int iHashCode3 = (iHashCode2 + (stringResult2 == null ? 0 : stringResult2.hashCode())) * 31;
        StringResult stringResult3 = this.fullName;
        return iHashCode3 + (stringResult3 != null ? stringResult3.hashCode() : 0);
    }

    public final String toString() {
        return "DependentInfo(dateOfBirth=" + this.dateOfBirth + ", sex=" + this.sex + ", documentNumber=" + this.documentNumber + ", fullName=" + this.fullName + ')';
    }
}

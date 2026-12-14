package com.amazon.bivisandroidkeyattestationsource;

import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes23.dex */
final class AutoValue_AttestationApplicationId_AttestationPackageInfo extends AttestationApplicationId.AttestationPackageInfo {
    private final String packageName;
    private final long version;

    public static final class Builder extends AttestationApplicationId.AttestationPackageInfo.Builder {
        private String packageName;
        private byte set$0;
        private long version;

        @Override // com.amazon.bivisandroidkeyattestationsource.AttestationApplicationId.AttestationPackageInfo.Builder
        public AttestationApplicationId.AttestationPackageInfo build() {
            String str;
            if (this.set$0 == 1 && (str = this.packageName) != null) {
                return new AutoValue_AttestationApplicationId_AttestationPackageInfo(str, this.version, 0);
            }
            StringBuilder sb = new StringBuilder();
            if (this.packageName == null) {
                sb.append(" packageName");
            }
            if ((this.set$0 & 1) == 0) {
                sb.append(" version");
            }
            throw new IllegalStateException("Missing required properties:".concat(String.valueOf(sb)));
        }

        @Override // com.amazon.bivisandroidkeyattestationsource.AttestationApplicationId.AttestationPackageInfo.Builder
        public AttestationApplicationId.AttestationPackageInfo.Builder setPackageName(String str) {
            if (str == null) {
                throw new NullPointerException("Null packageName");
            }
            this.packageName = str;
            return this;
        }

        @Override // com.amazon.bivisandroidkeyattestationsource.AttestationApplicationId.AttestationPackageInfo.Builder
        public AttestationApplicationId.AttestationPackageInfo.Builder setVersion(long j2) {
            this.version = j2;
            this.set$0 = (byte) (this.set$0 | 1);
            return this;
        }
    }

    private AutoValue_AttestationApplicationId_AttestationPackageInfo(String str, long j2) {
        this.packageName = str;
        this.version = j2;
    }

    public /* synthetic */ AutoValue_AttestationApplicationId_AttestationPackageInfo(String str, long j2, int i2) {
        this(str, j2);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AttestationApplicationId.AttestationPackageInfo) {
            AttestationApplicationId.AttestationPackageInfo attestationPackageInfo = (AttestationApplicationId.AttestationPackageInfo) obj;
            if (this.packageName.equals(attestationPackageInfo.packageName()) && this.version == attestationPackageInfo.version()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.packageName.hashCode() ^ 1000003) * 1000003;
        long j2 = this.version;
        return ((int) (j2 ^ (j2 >>> 32))) ^ iHashCode;
    }

    @Override // com.amazon.bivisandroidkeyattestationsource.AttestationApplicationId.AttestationPackageInfo
    public String packageName() {
        return this.packageName;
    }

    public String toString() {
        StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(this.version, "AttestationPackageInfo{packageName=", this.packageName, ", version=");
        sbM.append(VectorFormat.DEFAULT_SUFFIX);
        return sbM.toString();
    }

    @Override // com.amazon.bivisandroidkeyattestationsource.AttestationApplicationId.AttestationPackageInfo
    public long version() {
        return this.version;
    }
}

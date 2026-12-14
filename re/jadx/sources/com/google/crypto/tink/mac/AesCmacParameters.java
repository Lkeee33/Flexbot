package com.google.crypto.tink.mac;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
public final class AesCmacParameters extends MacParameters {
    public final int keySizeBytes;
    public final int tagSizeBytes;
    public final Variant variant;

    public static final class Builder {
        public Integer keySizeBytes;
        public Integer tagSizeBytes;
        public Variant variant;

        private Builder() {
            this.keySizeBytes = null;
            this.tagSizeBytes = null;
            this.variant = Variant.NO_PREFIX;
        }

        public /* synthetic */ Builder(int i2) {
            this();
        }

        public final AesCmacParameters build() throws GeneralSecurityException {
            Integer num = this.keySizeBytes;
            if (num == null) {
                throw new GeneralSecurityException("key size not set");
            }
            if (this.tagSizeBytes == null) {
                throw new GeneralSecurityException("tag size not set");
            }
            if (this.variant != null) {
                return new AesCmacParameters(num.intValue(), this.tagSizeBytes.intValue(), this.variant);
            }
            throw new GeneralSecurityException("variant not set");
        }

        public final void setKeySizeBytes(int i2) throws GeneralSecurityException {
            if (i2 != 16 && i2 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i2 * 8)));
            }
            this.keySizeBytes = Integer.valueOf(i2);
        }

        public final void setTagSizeBytes(int i2) throws GeneralSecurityException {
            if (i2 < 10 || 16 < i2) {
                throw new GeneralSecurityException(j$a$$ExternalSyntheticOutline1.m(i2, "Invalid tag size for AesCmacParameters: "));
            }
            this.tagSizeBytes = Integer.valueOf(i2);
        }
    }

    public static final class Variant {
        public final String name;
        public static final Variant TINK = new Variant("TINK");
        public static final Variant CRUNCHY = new Variant("CRUNCHY");
        public static final Variant LEGACY = new Variant("LEGACY");
        public static final Variant NO_PREFIX = new Variant("NO_PREFIX");

        public Variant(String str) {
            this.name = str;
        }

        public final String toString() {
            return this.name;
        }
    }

    public AesCmacParameters(int i2, int i3, Variant variant) {
        this.keySizeBytes = i2;
        this.tagSizeBytes = i3;
        this.variant = variant;
    }

    public static Builder builder() {
        return new Builder(0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AesCmacParameters)) {
            return false;
        }
        AesCmacParameters aesCmacParameters = (AesCmacParameters) obj;
        return aesCmacParameters.keySizeBytes == this.keySizeBytes && aesCmacParameters.getTotalTagSizeBytes() == getTotalTagSizeBytes() && aesCmacParameters.variant == this.variant;
    }

    public final int getTotalTagSizeBytes() {
        Variant variant = Variant.NO_PREFIX;
        int i2 = this.tagSizeBytes;
        Variant variant2 = this.variant;
        if (variant2 == variant) {
            return i2;
        }
        if (variant2 != Variant.TINK && variant2 != Variant.CRUNCHY && variant2 != Variant.LEGACY) {
            throw new IllegalStateException("Unknown variant");
        }
        return i2 + 5;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.keySizeBytes), Integer.valueOf(this.tagSizeBytes), this.variant);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AES-CMAC Parameters (variant: ");
        sb.append(this.variant);
        sb.append(", ");
        sb.append(this.tagSizeBytes);
        sb.append("-byte tags, and ");
        return ExifInterface$$ExternalSyntheticOutline0.m("-byte key)", this.keySizeBytes, sb);
    }
}

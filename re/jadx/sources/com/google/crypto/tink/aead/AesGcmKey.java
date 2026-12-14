package com.google.crypto.tink.aead;

import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes12.dex */
public final class AesGcmKey extends AeadKey {
    public final Integer idRequirement;
    public final SecretBytes keyBytes;
    public final AesGcmParameters parameters;

    public static class Builder {
        public Integer idRequirement;
        public SecretBytes keyBytes;
        public AesGcmParameters parameters;

        private Builder() {
            this.parameters = null;
            this.keyBytes = null;
            this.idRequirement = null;
        }

        public /* synthetic */ Builder(int i2) {
            this();
        }

        public final AesGcmKey build() throws GeneralSecurityException {
            SecretBytes secretBytes;
            AesGcmParameters aesGcmParameters = this.parameters;
            if (aesGcmParameters == null || (secretBytes = this.keyBytes) == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (aesGcmParameters.keySizeBytes != secretBytes.bytes.data.length) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            AesGcmParameters.Variant variant = aesGcmParameters.variant;
            AesGcmParameters.Variant variant2 = AesGcmParameters.Variant.NO_PREFIX;
            if (variant != variant2 && this.idRequirement == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (variant == variant2 && this.idRequirement != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            if (variant == variant2) {
                Bytes.copyFrom(new byte[0]);
            } else if (variant == AesGcmParameters.Variant.CRUNCHY) {
                Bytes.copyFrom(ByteBuffer.allocate(5).put((byte) 0).putInt(this.idRequirement.intValue()).array());
            } else {
                if (variant != AesGcmParameters.Variant.TINK) {
                    throw new IllegalStateException("Unknown AesGcmParameters.Variant: " + this.parameters.variant);
                }
                Bytes.copyFrom(ByteBuffer.allocate(5).put((byte) 1).putInt(this.idRequirement.intValue()).array());
            }
            return new AesGcmKey(this.parameters, this.keyBytes, this.idRequirement);
        }
    }

    public AesGcmKey(AesGcmParameters aesGcmParameters, SecretBytes secretBytes, Integer num) {
        this.parameters = aesGcmParameters;
        this.keyBytes = secretBytes;
        this.idRequirement = num;
    }

    public static Builder builder() {
        return new Builder(0);
    }

    @Override // com.google.crypto.tink.Key
    public final Integer getIdRequirementOrNull() {
        return this.idRequirement;
    }
}

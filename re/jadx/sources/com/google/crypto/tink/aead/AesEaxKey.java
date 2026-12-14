package com.google.crypto.tink.aead;

import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes12.dex */
public final class AesEaxKey extends AeadKey {
    public final Integer idRequirement;
    public final SecretBytes keyBytes;
    public final AesEaxParameters parameters;

    public static class Builder {
        public Integer idRequirement;
        public SecretBytes keyBytes;
        public AesEaxParameters parameters;

        private Builder() {
            this.parameters = null;
            this.keyBytes = null;
            this.idRequirement = null;
        }

        public /* synthetic */ Builder(int i2) {
            this();
        }

        public final AesEaxKey build() throws GeneralSecurityException {
            SecretBytes secretBytes;
            AesEaxParameters aesEaxParameters = this.parameters;
            if (aesEaxParameters == null || (secretBytes = this.keyBytes) == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (aesEaxParameters.keySizeBytes != secretBytes.bytes.data.length) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            AesEaxParameters.Variant variant = aesEaxParameters.variant;
            AesEaxParameters.Variant variant2 = AesEaxParameters.Variant.NO_PREFIX;
            if (variant != variant2 && this.idRequirement == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (variant == variant2 && this.idRequirement != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            if (variant == variant2) {
                Bytes.copyFrom(new byte[0]);
            } else if (variant == AesEaxParameters.Variant.CRUNCHY) {
                Bytes.copyFrom(ByteBuffer.allocate(5).put((byte) 0).putInt(this.idRequirement.intValue()).array());
            } else {
                if (variant != AesEaxParameters.Variant.TINK) {
                    throw new IllegalStateException("Unknown AesEaxParameters.Variant: " + this.parameters.variant);
                }
                Bytes.copyFrom(ByteBuffer.allocate(5).put((byte) 1).putInt(this.idRequirement.intValue()).array());
            }
            return new AesEaxKey(this.parameters, this.keyBytes, this.idRequirement);
        }
    }

    public AesEaxKey(AesEaxParameters aesEaxParameters, SecretBytes secretBytes, Integer num) {
        this.parameters = aesEaxParameters;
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

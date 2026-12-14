package com.google.crypto.tink.mac;

import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes12.dex */
public final class AesCmacKey extends MacKey {
    public final SecretBytes aesKeyBytes;
    public final Integer idRequirement;
    public final Bytes outputPrefix;
    public final AesCmacParameters parameters;

    public static class Builder {
        public SecretBytes aesKeyBytes;
        public Integer idRequirement;
        public AesCmacParameters parameters;

        private Builder() {
            this.parameters = null;
            this.aesKeyBytes = null;
            this.idRequirement = null;
        }

        public /* synthetic */ Builder(int i2) {
            this();
        }

        public final AesCmacKey build() throws GeneralSecurityException {
            SecretBytes secretBytes;
            Bytes bytesCopyFrom;
            AesCmacParameters aesCmacParameters = this.parameters;
            if (aesCmacParameters == null || (secretBytes = this.aesKeyBytes) == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (aesCmacParameters.keySizeBytes != secretBytes.bytes.data.length) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            AesCmacParameters.Variant variant = aesCmacParameters.variant;
            AesCmacParameters.Variant variant2 = AesCmacParameters.Variant.NO_PREFIX;
            if (variant != variant2 && this.idRequirement == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (variant == variant2 && this.idRequirement != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            if (variant == variant2) {
                bytesCopyFrom = Bytes.copyFrom(new byte[0]);
            } else if (variant == AesCmacParameters.Variant.LEGACY || variant == AesCmacParameters.Variant.CRUNCHY) {
                bytesCopyFrom = Bytes.copyFrom(ByteBuffer.allocate(5).put((byte) 0).putInt(this.idRequirement.intValue()).array());
            } else {
                if (variant != AesCmacParameters.Variant.TINK) {
                    throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: " + this.parameters.variant);
                }
                bytesCopyFrom = Bytes.copyFrom(ByteBuffer.allocate(5).put((byte) 1).putInt(this.idRequirement.intValue()).array());
            }
            return new AesCmacKey(this.parameters, this.aesKeyBytes, bytesCopyFrom, this.idRequirement);
        }
    }

    public AesCmacKey(AesCmacParameters aesCmacParameters, SecretBytes secretBytes, Bytes bytes, Integer num) {
        this.parameters = aesCmacParameters;
        this.aesKeyBytes = secretBytes;
        this.outputPrefix = bytes;
        this.idRequirement = num;
    }

    public static Builder builder() {
        return new Builder(0);
    }

    @Override // com.google.crypto.tink.Key
    public final Integer getIdRequirementOrNull() {
        return this.idRequirement;
    }

    @Override // com.google.crypto.tink.mac.MacKey
    public final Bytes getOutputPrefix() {
        return this.outputPrefix;
    }

    @Override // com.google.crypto.tink.mac.MacKey
    public final MacParameters getParameters() {
        return this.parameters;
    }
}

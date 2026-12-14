package com.google.crypto.tink.mac;

import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes12.dex */
public final class HmacKey extends MacKey {
    public final Integer idRequirement;
    public final SecretBytes keyBytes;
    public final Bytes outputPrefix;
    public final HmacParameters parameters;

    public static class Builder {
        public Integer idRequirement;
        public SecretBytes keyBytes;
        public HmacParameters parameters;

        private Builder() {
            this.parameters = null;
            this.keyBytes = null;
            this.idRequirement = null;
        }

        public /* synthetic */ Builder(int i2) {
            this();
        }

        public final HmacKey build() throws GeneralSecurityException {
            SecretBytes secretBytes;
            Bytes bytesCopyFrom;
            HmacParameters hmacParameters = this.parameters;
            if (hmacParameters == null || (secretBytes = this.keyBytes) == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (hmacParameters.keySizeBytes != secretBytes.bytes.data.length) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            HmacParameters.Variant variant = hmacParameters.variant;
            HmacParameters.Variant variant2 = HmacParameters.Variant.NO_PREFIX;
            if (variant != variant2 && this.idRequirement == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (variant == variant2 && this.idRequirement != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            if (variant == variant2) {
                bytesCopyFrom = Bytes.copyFrom(new byte[0]);
            } else if (variant == HmacParameters.Variant.LEGACY || variant == HmacParameters.Variant.CRUNCHY) {
                bytesCopyFrom = Bytes.copyFrom(ByteBuffer.allocate(5).put((byte) 0).putInt(this.idRequirement.intValue()).array());
            } else {
                if (variant != HmacParameters.Variant.TINK) {
                    throw new IllegalStateException("Unknown HmacParameters.Variant: " + this.parameters.variant);
                }
                bytesCopyFrom = Bytes.copyFrom(ByteBuffer.allocate(5).put((byte) 1).putInt(this.idRequirement.intValue()).array());
            }
            return new HmacKey(this.parameters, this.keyBytes, bytesCopyFrom, this.idRequirement);
        }
    }

    public HmacKey(HmacParameters hmacParameters, SecretBytes secretBytes, Bytes bytes, Integer num) {
        this.parameters = hmacParameters;
        this.keyBytes = secretBytes;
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

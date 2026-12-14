package com.amazon.bivisandroidkeyattestationsource;

import com.google.protobuf.ByteString;
import java.util.Optional;
import org.bouncycastle.asn1.ASN1Boolean;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Enumerated;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;

/* JADX INFO: loaded from: classes23.dex */
public abstract class RootOfTrust {

    /* JADX INFO: renamed from: com.amazon.bivisandroidkeyattestationsource.RootOfTrust$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$bivisandroidkeyattestationsource$RootOfTrust$VerifiedBootState;

        static {
            int[] iArr = new int[VerifiedBootState.values().length];
            $SwitchMap$com$amazon$bivisandroidkeyattestationsource$RootOfTrust$VerifiedBootState = iArr;
            try {
                iArr[VerifiedBootState.VERIFIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$bivisandroidkeyattestationsource$RootOfTrust$VerifiedBootState[VerifiedBootState.SELF_SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazon$bivisandroidkeyattestationsource$RootOfTrust$VerifiedBootState[VerifiedBootState.UNVERIFIED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$amazon$bivisandroidkeyattestationsource$RootOfTrust$VerifiedBootState[VerifiedBootState.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static abstract class Builder {
        public abstract RootOfTrust build();

        public abstract Builder setDeviceLocked(boolean z2);

        public abstract Builder setVerifiedBootHash(ByteString byteString);

        public final Builder setVerifiedBootHash(byte[] bArr) {
            setVerifiedBootHash(ByteString.copyFrom(bArr));
            return this;
        }

        public abstract Builder setVerifiedBootKey(ByteString byteString);

        public final Builder setVerifiedBootKey(byte[] bArr) {
            return setVerifiedBootKey(ByteString.copyFrom(bArr));
        }

        public abstract Builder setVerifiedBootState(VerifiedBootState verifiedBootState);
    }

    public enum VerifiedBootState {
        VERIFIED,
        SELF_SIGNED,
        UNVERIFIED,
        FAILED
    }

    public static Builder builder() {
        AutoValue_RootOfTrust.Builder builder = new AutoValue_RootOfTrust.Builder();
        ByteString byteString = ByteString.EMPTY;
        return builder.setVerifiedBootKey(byteString).setVerifiedBootHash(byteString);
    }

    public static RootOfTrust createRootOfTrust(ASN1Sequence aSN1Sequence, int i2) {
        Builder builder = builder();
        builder.setVerifiedBootKey(ASN1OctetString.getInstance(aSN1Sequence.getObjectAt(0)).getOctets());
        builder.setDeviceLocked(ASN1Parsing.getBooleanFromAsn1(aSN1Sequence.getObjectAt(1)));
        builder.setVerifiedBootState(verifiedBootStateToEnum(ASN1Parsing.getIntegerFromAsn1(aSN1Sequence.getObjectAt(2))));
        if (i2 >= 3) {
            builder.setVerifiedBootHash(ASN1OctetString.getInstance(aSN1Sequence.getObjectAt(3)).getOctets());
        }
        return builder.build();
    }

    private static VerifiedBootState verifiedBootStateToEnum(int i2) {
        if (i2 == 0) {
            return VerifiedBootState.VERIFIED;
        }
        if (i2 == 1) {
            return VerifiedBootState.SELF_SIGNED;
        }
        if (i2 == 2) {
            return VerifiedBootState.UNVERIFIED;
        }
        if (i2 == 3) {
            return VerifiedBootState.FAILED;
        }
        throw new IllegalArgumentException("Invalid verified boot state.");
    }

    private static int verifiedBootStateToInt(VerifiedBootState verifiedBootState) {
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$bivisandroidkeyattestationsource$RootOfTrust$VerifiedBootState[verifiedBootState.ordinal()];
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        if (i2 == 3) {
            return 2;
        }
        if (i2 == 4) {
            return 3;
        }
        throw new IllegalArgumentException("Invalid verified boot state.");
    }

    public abstract boolean deviceLocked();

    public ASN1Sequence toAsn1Sequence() {
        ASN1Encodable[] aSN1EncodableArr;
        ByteString byteStringOrElse = verifiedBootHash().orElse(null);
        if (byteStringOrElse != null) {
            aSN1EncodableArr = new ASN1Encodable[4];
            aSN1EncodableArr[3] = new DEROctetString(byteStringOrElse.toByteArray());
        } else {
            aSN1EncodableArr = new ASN1Encodable[3];
        }
        aSN1EncodableArr[0] = new DEROctetString(verifiedBootKey().toByteArray());
        aSN1EncodableArr[1] = ASN1Boolean.getInstance(deviceLocked());
        aSN1EncodableArr[2] = new ASN1Enumerated(verifiedBootStateToInt(verifiedBootState()));
        return new DERSequence(aSN1EncodableArr);
    }

    public abstract Optional<ByteString> verifiedBootHash();

    public abstract ByteString verifiedBootKey();

    public abstract VerifiedBootState verifiedBootState();
}

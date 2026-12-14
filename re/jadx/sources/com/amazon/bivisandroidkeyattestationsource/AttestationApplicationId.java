package com.amazon.bivisandroidkeyattestationsource;

import com.google.common.collect.ImmutableSet;
import com.google.protobuf.ByteString;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.Spliterators;
import java.util.function.Consumer;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERSet;

/* JADX INFO: loaded from: classes23.dex */
public abstract class AttestationApplicationId {

    public static abstract class AttestationPackageInfo {

        public static abstract class Builder {
            public abstract AttestationPackageInfo build();

            public abstract Builder setPackageName(String str);

            public abstract Builder setVersion(long j2);
        }

        /* JADX INFO: renamed from: -$$Nest$smcreate, reason: not valid java name */
        public static /* bridge */ /* synthetic */ AttestationPackageInfo m10749$$Nest$smcreate(ASN1Sequence aSN1Sequence) {
            return create(aSN1Sequence);
        }

        public static Builder builder() {
            return new AutoValue_AttestationApplicationId_AttestationPackageInfo.Builder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static AttestationPackageInfo create(ASN1Sequence aSN1Sequence) {
            String str = new String(((ASN1OctetString) aSN1Sequence.getObjectAt(0)).getOctets(), StandardCharsets.UTF_8);
            return builder().setPackageName(str).setVersion(((ASN1Integer) aSN1Sequence.getObjectAt(1)).getValue().longValue()).build();
        }

        public abstract String packageName();

        public ASN1Sequence toAsn1Sequence() {
            return new DERSequence(new ASN1Encodable[]{new DEROctetString(packageName().getBytes(StandardCharsets.UTF_8)), new ASN1Integer(version())});
        }

        public abstract long version();
    }

    public static abstract class Builder {
        public final Builder addPackageInfo(AttestationPackageInfo attestationPackageInfo) {
            packageInfosBuilder().add(attestationPackageInfo);
            return this;
        }

        public final Builder addSignatureDigest(ByteString byteString) {
            signatureDigestsBuilder().add(byteString);
            return this;
        }

        public final Builder addSignatureDigest(byte[] bArr) {
            return addSignatureDigest(ByteString.copyFrom(bArr));
        }

        public abstract AttestationApplicationId build();

        public abstract ImmutableSet.Builder<AttestationPackageInfo> packageInfosBuilder();

        public abstract Builder setPackageInfos(Set<AttestationPackageInfo> set);

        public abstract Builder setSignatureDigests(Set<ByteString> set);

        public abstract ImmutableSet.Builder<ByteString> signatureDigestsBuilder();
    }

    public static Builder builder() {
        return new AutoValue_AttestationApplicationId.Builder();
    }

    public static AttestationApplicationId createAttestationApplicationId(byte[] bArr) {
        final Builder builder = builder();
        ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(bArr);
        Stream map = stream(((ASN1Set) aSN1Sequence.getObjectAt(0)).iterator()).map(new AttestationApplicationId$$ExternalSyntheticLambda0()).map(new AttestationApplicationId$$ExternalSyntheticLambda1());
        Objects.requireNonNull(builder);
        map.forEach(new Consumer() { // from class: com.amazon.bivisandroidkeyattestationsource.AttestationApplicationId$$ExternalSyntheticLambda2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                builder.addPackageInfo((AttestationApplicationId.AttestationPackageInfo) obj);
            }
        });
        stream(((ASN1Set) aSN1Sequence.getObjectAt(1)).iterator()).map(new AttestationApplicationId$$ExternalSyntheticLambda3()).map(new AttestationApplicationId$$ExternalSyntheticLambda4()).map(new AttestationApplicationId$$ExternalSyntheticLambda5()).forEach(new Consumer() { // from class: com.amazon.bivisandroidkeyattestationsource.AttestationApplicationId$$ExternalSyntheticLambda6
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                builder.addSignatureDigest((ByteString) obj);
            }
        });
        return builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ASN1Sequence[] lambda$getEncoded$1(int i2) {
        return new ASN1Sequence[i2];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DEROctetString[] lambda$getEncoded$2(int i2) {
        return new DEROctetString[i2];
    }

    public static <T> Stream<T> stream(Iterator<T> it) {
        return StreamSupport.stream(Spliterators.spliteratorUnknownSize(it, 0), false);
    }

    public byte[] getEncoded() {
        try {
            return new DERSequence(new ASN1Encodable[]{new DERSet((ASN1Encodable[]) packageInfos().stream().map(new AttestationApplicationId$$ExternalSyntheticLambda7()).toArray(new AttestationApplicationId$$ExternalSyntheticLambda8())), new DERSet((ASN1Encodable[]) signatureDigests().stream().map(new AttestationApplicationId$$ExternalSyntheticLambda9()).map(new AttestationApplicationId$$ExternalSyntheticLambda10()).toArray(new AttestationApplicationId$$ExternalSyntheticLambda11()))}).getEncoded();
        } catch (IOException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public abstract ImmutableSet<AttestationPackageInfo> packageInfos();

    public abstract ImmutableSet<ByteString> signatureDigests();
}

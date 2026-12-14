package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.cmp.CRLStatus$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes20.dex */
public class DSAParameter extends ASN1Object {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ASN1Integer f9068g;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ASN1Integer f9069p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ASN1Integer f9070q;

    public DSAParameter(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f9069p = new ASN1Integer(bigInteger);
        this.f9070q = new ASN1Integer(bigInteger2);
        this.f9068g = new ASN1Integer(bigInteger3);
    }

    private DSAParameter(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence.size() != 3) {
            throw new IllegalArgumentException(CRLStatus$$ExternalSyntheticOutline0.m(aSN1Sequence, new StringBuilder("Bad sequence size: ")));
        }
        Enumeration objects = aSN1Sequence.getObjects();
        this.f9069p = ASN1Integer.getInstance(objects.nextElement());
        this.f9070q = ASN1Integer.getInstance(objects.nextElement());
        this.f9068g = ASN1Integer.getInstance(objects.nextElement());
    }

    public static DSAParameter getInstance(Object obj) {
        if (obj instanceof DSAParameter) {
            return (DSAParameter) obj;
        }
        if (obj != null) {
            return new DSAParameter(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public static DSAParameter getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z2) {
        return getInstance(ASN1Sequence.getInstance(aSN1TaggedObject, z2));
    }

    public BigInteger getG() {
        return this.f9068g.getPositiveValue();
    }

    public BigInteger getP() {
        return this.f9069p.getPositiveValue();
    }

    public BigInteger getQ() {
        return this.f9070q.getPositiveValue();
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(3);
        aSN1EncodableVector.add(this.f9069p);
        aSN1EncodableVector.add(this.f9070q);
        aSN1EncodableVector.add(this.f9068g);
        return new DERSequence(aSN1EncodableVector);
    }
}

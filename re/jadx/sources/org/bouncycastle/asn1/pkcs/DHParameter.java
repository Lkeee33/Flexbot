package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;

/* JADX INFO: loaded from: classes20.dex */
public class DHParameter extends ASN1Object {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ASN1Integer f9054g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    ASN1Integer f9055l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ASN1Integer f9056p;

    public DHParameter(BigInteger bigInteger, BigInteger bigInteger2, int i2) {
        this.f9056p = new ASN1Integer(bigInteger);
        this.f9054g = new ASN1Integer(bigInteger2);
        this.f9055l = i2 != 0 ? new ASN1Integer(i2) : null;
    }

    private DHParameter(ASN1Sequence aSN1Sequence) {
        Enumeration objects = aSN1Sequence.getObjects();
        this.f9056p = ASN1Integer.getInstance(objects.nextElement());
        this.f9054g = ASN1Integer.getInstance(objects.nextElement());
        this.f9055l = objects.hasMoreElements() ? (ASN1Integer) objects.nextElement() : null;
    }

    public static DHParameter getInstance(Object obj) {
        if (obj instanceof DHParameter) {
            return (DHParameter) obj;
        }
        if (obj != null) {
            return new DHParameter(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public BigInteger getG() {
        return this.f9054g.getPositiveValue();
    }

    public BigInteger getL() {
        ASN1Integer aSN1Integer = this.f9055l;
        if (aSN1Integer == null) {
            return null;
        }
        return aSN1Integer.getPositiveValue();
    }

    public BigInteger getP() {
        return this.f9056p.getPositiveValue();
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(3);
        aSN1EncodableVector.add(this.f9056p);
        aSN1EncodableVector.add(this.f9054g);
        if (getL() != null) {
            aSN1EncodableVector.add(this.f9055l);
        }
        return new DERSequence(aSN1EncodableVector);
    }
}

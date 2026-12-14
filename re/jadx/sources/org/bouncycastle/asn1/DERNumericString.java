package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes20.dex */
public class DERNumericString extends ASN1NumericString {
    public DERNumericString(String str) {
        this(str, false);
    }

    public DERNumericString(String str, boolean z2) {
        super(str, z2);
    }

    public DERNumericString(byte[] bArr, boolean z2) {
        super(bArr, z2);
    }
}

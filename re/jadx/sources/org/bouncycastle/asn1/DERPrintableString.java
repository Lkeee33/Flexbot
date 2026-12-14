package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes20.dex */
public class DERPrintableString extends ASN1PrintableString {
    public DERPrintableString(String str) {
        this(str, false);
    }

    public DERPrintableString(String str, boolean z2) {
        super(str, z2);
    }

    public DERPrintableString(byte[] bArr, boolean z2) {
        super(bArr, z2);
    }
}

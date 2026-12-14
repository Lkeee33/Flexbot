package org.ejbca.cvc;

import defpackage.MetricSchema$$ExternalSyntheticOutline2;

/* JADX INFO: loaded from: classes21.dex */
public abstract class ReferenceField extends AbstractDataField {
    private static final long serialVersionUID = 1;
    public final String country;
    public final String mnemonic;
    public final String sequence;

    public ReferenceField(CVCTagEnum cVCTagEnum, String str, String str2, String str3) {
        char cCharAt;
        super(cVCTagEnum);
        this.country = null;
        this.mnemonic = null;
        this.sequence = null;
        if (str.length() != 2) {
            throw new IllegalArgumentException("Country code length must be 2, was " + str.length());
        }
        char cCharAt2 = str.charAt(0);
        if (cCharAt2 < 'A' || cCharAt2 > 'Z' || (cCharAt = str.charAt(1)) < 'A' || cCharAt > 'Z') {
            throw new IllegalArgumentException("Unknown country code: ".concat(str));
        }
        if (str2.length() == 0) {
            throw new IllegalArgumentException("Holder mnemonic too short, must have at least one character");
        }
        if (str2.length() > 9) {
            throw new IllegalArgumentException("Holder mnemonic too long, max=9, was " + str2.length());
        }
        if (str3.length() != 5) {
            throw new IllegalArgumentException("Sequence number must have length 5, was " + str3.length());
        }
        for (int i2 = 0; i2 < str3.length(); i2++) {
            if (!Character.isLetterOrDigit(str3.charAt(i2))) {
                throw new IllegalArgumentException("Sequence number can only contain alphanumerics: ".concat(str3));
            }
        }
        this.country = str;
        this.mnemonic = str2;
        this.sequence = str3;
    }

    public ReferenceField(CVCTagEnum cVCTagEnum, byte[] bArr) {
        super(cVCTagEnum);
        this.country = null;
        this.mnemonic = null;
        this.sequence = null;
        String str = new String(bArr);
        this.country = str.substring(0, 2);
        this.mnemonic = MetricSchema$$ExternalSyntheticOutline2.m(5, 2, str);
        this.sequence = str.substring(str.length() - 5);
    }

    @Override // org.ejbca.cvc.AbstractDataField
    public final byte[] getEncoded() {
        return (this.country + this.mnemonic + this.sequence).getBytes();
    }

    @Override // org.ejbca.cvc.AbstractDataField
    public final String valueAsText() {
        return this.country + "/" + this.mnemonic + "/" + this.sequence;
    }
}

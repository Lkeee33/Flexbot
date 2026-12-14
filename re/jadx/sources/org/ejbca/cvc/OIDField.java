package org.ejbca.cvc;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;

/* JADX INFO: loaded from: classes21.dex */
public class OIDField extends AbstractDataField {
    private static final long serialVersionUID = 5212215839749666908L;
    public String id;

    public OIDField() {
        super(CVCTagEnum.OID);
    }

    public OIDField(String str) {
        this();
        this.id = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof OIDField) {
            return this.id.equals(((OIDField) obj).id);
        }
        return false;
    }

    @Override // org.ejbca.cvc.AbstractDataField
    public final byte[] getEncoded() {
        try {
            byte[] encoded = new ASN1ObjectIdentifier(this.id).getEncoded();
            int length = encoded.length - 2;
            byte[] bArr = new byte[length];
            System.arraycopy(encoded, 2, bArr, 0, length);
            return bArr;
        } catch (IOException e2) {
            throw new RuntimeException(e2.getMessage());
        }
    }

    public final String toString() {
        return this.id;
    }

    @Override // org.ejbca.cvc.AbstractDataField
    public final String valueAsText() {
        return this.id;
    }
}

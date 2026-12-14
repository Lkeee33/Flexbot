package org.ejbca.cvc;

import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes21.dex */
public abstract class AbstractDataField extends CVCObject {
    private static final long serialVersionUID = 1;

    @Override // org.ejbca.cvc.CVCObject
    public final int encode(DataOutputStream dataOutputStream) throws IOException {
        int size = dataOutputStream.size();
        dataOutputStream.write(CVCObject.toByteArray(Integer.valueOf(this.tag.getValue())));
        byte[] encoded = getEncoded();
        dataOutputStream.write(CVCObject.encodeLength(encoded.length));
        dataOutputStream.write(encoded);
        return dataOutputStream.size() - size;
    }

    @Override // org.ejbca.cvc.CVCObject
    public final String getAsText(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(super.getAsText(str));
        stringBuffer.append(valueAsText());
        return stringBuffer.toString();
    }

    public abstract byte[] getEncoded();

    public abstract String valueAsText();
}

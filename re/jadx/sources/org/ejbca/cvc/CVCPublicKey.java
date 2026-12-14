package org.ejbca.cvc;

import java.io.IOException;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes21.dex */
public abstract class CVCPublicKey extends AbstractSequence implements PublicKey {
    private static final long serialVersionUID = 5330644668163139836L;

    public CVCPublicKey() {
        super(CVCTagEnum.PUBLIC_KEY);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return getDEREncoded();
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }
}

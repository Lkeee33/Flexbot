package org.bouncycastle.pqc.crypto.falcon;

import org.bouncycastle.crypto.params.AsymmetricKeyParameter;

/* JADX INFO: loaded from: classes21.dex */
public class FalconKeyParameters extends AsymmetricKeyParameter {
    private final FalconParameters params;

    public FalconKeyParameters(boolean z2, FalconParameters falconParameters) {
        super(z2);
        this.params = falconParameters;
    }

    public FalconParameters getParameters() {
        return this.params;
    }
}

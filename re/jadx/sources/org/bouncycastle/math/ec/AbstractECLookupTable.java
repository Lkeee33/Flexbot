package org.bouncycastle.math.ec;

/* JADX INFO: loaded from: classes21.dex */
public abstract class AbstractECLookupTable implements ECLookupTable {
    @Override // org.bouncycastle.math.ec.ECLookupTable
    public ECPoint lookupVar(int i2) {
        return lookup(i2);
    }
}

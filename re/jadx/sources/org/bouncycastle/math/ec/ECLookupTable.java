package org.bouncycastle.math.ec;

/* JADX INFO: loaded from: classes21.dex */
public interface ECLookupTable {
    int getSize();

    ECPoint lookup(int i2);

    ECPoint lookupVar(int i2);
}

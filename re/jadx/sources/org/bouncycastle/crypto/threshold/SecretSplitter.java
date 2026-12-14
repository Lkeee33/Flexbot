package org.bouncycastle.crypto.threshold;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public interface SecretSplitter {
    SplitSecret resplit(byte[] bArr, int i2, int i3);

    SplitSecret split(int i2, int i3);

    SplitSecret splitAround(SecretShare secretShare, int i2, int i3) throws IOException;
}

package org.bouncycastle.pqc.crypto.slhdsa;

/* JADX INFO: loaded from: classes21.dex */
class NodeEntry {
    final int nodeHeight;
    final byte[] nodeValue;

    public NodeEntry(byte[] bArr, int i2) {
        this.nodeValue = bArr;
        this.nodeHeight = i2;
    }
}

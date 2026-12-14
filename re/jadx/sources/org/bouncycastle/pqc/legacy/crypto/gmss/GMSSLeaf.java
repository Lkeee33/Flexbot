package org.bouncycastle.pqc.legacy.crypto.gmss;

import a.C0742g$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.pqc.legacy.crypto.gmss.util.GMSSRandom;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.encoders.Hex;

/* JADX INFO: loaded from: classes21.dex */
public class GMSSLeaf {
    private byte[] concHashs;
    private GMSSRandom gmssRandom;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f9549i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9550j;
    private int keysize;
    private byte[] leaf;
    private int mdsize;
    private Digest messDigestOTS;
    byte[] privateKeyOTS;
    private byte[] seed;
    private int steps;
    private int two_power_w;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f9551w;

    public GMSSLeaf(Digest digest, int i2, int i3) {
        this.f9551w = i2;
        this.messDigestOTS = digest;
        this.gmssRandom = new GMSSRandom(digest);
        int digestSize = this.messDigestOTS.getDigestSize();
        this.mdsize = digestSize;
        double d2 = i2;
        int iCeil = (int) Math.ceil(((double) (digestSize << 3)) / d2);
        int iCeil2 = iCeil + ((int) Math.ceil(((double) getLog((iCeil << i2) + 1)) / d2));
        this.keysize = iCeil2;
        int i4 = 1 << i2;
        this.two_power_w = i4;
        this.steps = (int) Math.ceil(((double) ((((i4 - 1) * iCeil2) + 1) + iCeil2)) / ((double) i3));
        int i5 = this.mdsize;
        this.seed = new byte[i5];
        this.leaf = new byte[i5];
        this.privateKeyOTS = new byte[i5];
        this.concHashs = new byte[i5 * this.keysize];
    }

    public GMSSLeaf(Digest digest, int i2, int i3, byte[] bArr) {
        this.f9551w = i2;
        this.messDigestOTS = digest;
        this.gmssRandom = new GMSSRandom(digest);
        int digestSize = this.messDigestOTS.getDigestSize();
        this.mdsize = digestSize;
        double d2 = i2;
        int iCeil = (int) Math.ceil(((double) (digestSize << 3)) / d2);
        int iCeil2 = iCeil + ((int) Math.ceil(((double) getLog((iCeil << i2) + 1)) / d2));
        this.keysize = iCeil2;
        int i4 = 1 << i2;
        this.two_power_w = i4;
        this.steps = (int) Math.ceil(((double) ((((i4 - 1) * iCeil2) + 1) + iCeil2)) / ((double) i3));
        int i5 = this.mdsize;
        this.seed = new byte[i5];
        this.leaf = new byte[i5];
        this.privateKeyOTS = new byte[i5];
        this.concHashs = new byte[i5 * this.keysize];
        initLeafCalc(bArr);
    }

    public GMSSLeaf(Digest digest, byte[][] bArr, int[] iArr) {
        this.f9549i = iArr[0];
        this.f9550j = iArr[1];
        this.steps = iArr[2];
        this.f9551w = iArr[3];
        this.messDigestOTS = digest;
        this.gmssRandom = new GMSSRandom(digest);
        int digestSize = this.messDigestOTS.getDigestSize();
        this.mdsize = digestSize;
        int iCeil = (int) Math.ceil(((double) (digestSize << 3)) / ((double) this.f9551w));
        this.keysize = iCeil + ((int) Math.ceil(((double) getLog((iCeil << this.f9551w) + 1)) / ((double) this.f9551w)));
        this.two_power_w = 1 << this.f9551w;
        this.privateKeyOTS = bArr[0];
        this.seed = bArr[1];
        this.concHashs = bArr[2];
        this.leaf = bArr[3];
    }

    private GMSSLeaf(GMSSLeaf gMSSLeaf) {
        this.messDigestOTS = gMSSLeaf.messDigestOTS;
        this.mdsize = gMSSLeaf.mdsize;
        this.keysize = gMSSLeaf.keysize;
        this.gmssRandom = gMSSLeaf.gmssRandom;
        this.leaf = Arrays.clone(gMSSLeaf.leaf);
        this.concHashs = Arrays.clone(gMSSLeaf.concHashs);
        this.f9549i = gMSSLeaf.f9549i;
        this.f9550j = gMSSLeaf.f9550j;
        this.two_power_w = gMSSLeaf.two_power_w;
        this.f9551w = gMSSLeaf.f9551w;
        this.steps = gMSSLeaf.steps;
        this.seed = Arrays.clone(gMSSLeaf.seed);
        this.privateKeyOTS = Arrays.clone(gMSSLeaf.privateKeyOTS);
    }

    private int getLog(int i2) {
        int i3 = 1;
        int i4 = 2;
        while (i4 < i2) {
            i4 <<= 1;
            i3++;
        }
        return i3;
    }

    private void updateLeafCalc() {
        byte[] bArr = new byte[this.messDigestOTS.getDigestSize()];
        for (int i2 = 0; i2 < this.steps + 10000; i2++) {
            int i3 = this.f9549i;
            if (i3 == this.keysize && this.f9550j == this.two_power_w - 1) {
                Digest digest = this.messDigestOTS;
                byte[] bArr2 = this.concHashs;
                digest.update(bArr2, 0, bArr2.length);
                byte[] bArr3 = new byte[this.messDigestOTS.getDigestSize()];
                this.leaf = bArr3;
                this.messDigestOTS.doFinal(bArr3, 0);
                return;
            }
            if (i3 == 0 || this.f9550j == this.two_power_w - 1) {
                this.f9549i = i3 + 1;
                this.f9550j = 0;
                this.privateKeyOTS = this.gmssRandom.nextSeed(this.seed);
            } else {
                Digest digest2 = this.messDigestOTS;
                byte[] bArr4 = this.privateKeyOTS;
                digest2.update(bArr4, 0, bArr4.length);
                this.privateKeyOTS = bArr;
                this.messDigestOTS.doFinal(bArr, 0);
                int i4 = this.f9550j + 1;
                this.f9550j = i4;
                if (i4 == this.two_power_w - 1) {
                    byte[] bArr5 = this.privateKeyOTS;
                    byte[] bArr6 = this.concHashs;
                    int i5 = this.mdsize;
                    System.arraycopy(bArr5, 0, bArr6, (this.f9549i - 1) * i5, i5);
                }
            }
        }
        throw new IllegalStateException("unable to updateLeaf in steps: " + this.steps + " " + this.f9549i + " " + this.f9550j);
    }

    public byte[] getLeaf() {
        return Arrays.clone(this.leaf);
    }

    public byte[][] getStatByte() {
        return new byte[][]{this.privateKeyOTS, this.seed, this.concHashs, this.leaf};
    }

    public int[] getStatInt() {
        return new int[]{this.f9549i, this.f9550j, this.steps, this.f9551w};
    }

    public void initLeafCalc(byte[] bArr) {
        this.f9549i = 0;
        this.f9550j = 0;
        byte[] bArr2 = new byte[this.mdsize];
        System.arraycopy(bArr, 0, bArr2, 0, this.seed.length);
        this.seed = this.gmssRandom.nextSeed(bArr2);
    }

    public GMSSLeaf nextLeaf() {
        GMSSLeaf gMSSLeaf = new GMSSLeaf(this);
        gMSSLeaf.updateLeafCalc();
        return gMSSLeaf;
    }

    public String toString() {
        String strM = "";
        for (int i2 = 0; i2 < 4; i2++) {
            strM = ExifInterface$$ExternalSyntheticOutline0.m(" ", getStatInt()[i2], Recorder$RecordingRecord$$ExternalSyntheticOutline0.m(strM));
        }
        StringBuilder sbM = C0742g$$ExternalSyntheticOutline0.m(strM, " ");
        sbM.append(this.mdsize);
        sbM.append(" ");
        sbM.append(this.keysize);
        sbM.append(" ");
        String strM2 = ExifInterface$$ExternalSyntheticOutline0.m(" ", this.two_power_w, sbM);
        byte[][] statByte = getStatByte();
        for (int i3 = 0; i3 < 4; i3++) {
            strM2 = statByte[i3] != null ? G$$ExternalSyntheticOutline0.m(Recorder$RecordingRecord$$ExternalSyntheticOutline0.m(strM2), new String(Hex.encode(statByte[i3])), " ") : JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM2, "null ");
        }
        return strM2;
    }
}

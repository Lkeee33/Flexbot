package org.bouncycastle.pqc.crypto.sphincs;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes21.dex */
class Tree {

    public static class leafaddr {
        int level;
        long subleaf;
        long subtree;

        public leafaddr() {
        }

        public leafaddr(leafaddr leafaddrVar) {
            this.level = leafaddrVar.level;
            this.subtree = leafaddrVar.subtree;
            this.subleaf = leafaddrVar.subleaf;
        }
    }

    public static void gen_leaf_wots(HashFunctions hashFunctions, byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3, leafaddr leafaddrVar) {
        byte[] bArr4 = new byte[32];
        byte[] bArr5 = new byte[2144];
        Wots wots = new Wots();
        Seed.get_seed(hashFunctions, bArr4, 0, bArr3, leafaddrVar);
        wots.wots_pkgen(hashFunctions, bArr5, 0, bArr4, 0, bArr2, i3);
        l_tree(hashFunctions, bArr, i2, bArr5, 0, bArr2, i3);
    }

    public static void l_tree(HashFunctions hashFunctions, byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3, int i4) {
        int i5;
        int i6 = 67;
        for (int i7 = 0; i7 < 7; i7++) {
            int i8 = 0;
            while (true) {
                i5 = i6 >>> 1;
                if (i8 >= i5) {
                    break;
                }
                hashFunctions.hash_2n_n_mask(bArr2, (i8 * 32) + i3, bArr2, (i8 * 64) + i3, bArr3, (i7 * 64) + i4);
                i8++;
            }
            if ((i6 & 1) != 0) {
                System.arraycopy(bArr2, Util$$ExternalSyntheticOutline0.m(i6, 1, 32, i3), bArr2, (i5 * 32) + i3, 32);
                i5++;
            }
            i6 = i5;
        }
        System.arraycopy(bArr2, i3, bArr, i2, 32);
    }

    public static void treehash(HashFunctions hashFunctions, byte[] bArr, int i2, int i3, byte[] bArr2, leafaddr leafaddrVar, byte[] bArr3, int i4) {
        leafaddr leafaddrVar2 = new leafaddr(leafaddrVar);
        int i5 = i3 + 1;
        byte[] bArr4 = new byte[i5 * 32];
        int[] iArr = new int[i5];
        int i6 = (int) (leafaddrVar2.subleaf + ((long) (1 << i3)));
        int i7 = 0;
        while (leafaddrVar2.subleaf < i6) {
            gen_leaf_wots(hashFunctions, bArr4, i7 * 32, bArr3, i4, bArr2, leafaddrVar2);
            iArr[i7] = 0;
            int i8 = i7 + 1;
            while (i8 > 1) {
                int i9 = iArr[i8 - 1];
                int i10 = i8 - 2;
                if (i9 != iArr[i10]) {
                    break;
                }
                int i11 = i10 * 32;
                hashFunctions.hash_2n_n_mask(bArr4, i11, bArr4, i11, bArr3, i4 + ((i9 + 7) * 64));
                iArr[i10] = iArr[i10] + 1;
                i8--;
                i6 = i6;
            }
            leafaddrVar2.subleaf++;
            i7 = i8;
            i6 = i6;
        }
        for (int i12 = 0; i12 < 32; i12++) {
            bArr[i2 + i12] = bArr4[i12];
        }
    }
}

package com.google.zxing.oned.rss.expanded;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.google.zxing.common.BitArray;
import com.google.zxing.oned.rss.DataCharacter;
import java.util.List;

/* JADX INFO: loaded from: classes15.dex */
public final class BitArrayBuilder {
    private BitArrayBuilder() {
    }

    public static BitArray buildBitArray(List<ExpandedPair> list) {
        int size = list.size() * 2;
        int i2 = size - 1;
        if (((ExpandedPair) CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, list)).rightChar == null) {
            i2 = size - 2;
        }
        BitArray bitArray = new BitArray(i2 * 12);
        int i3 = 0;
        int i4 = list.get(0).rightChar.value;
        for (int i5 = 11; i5 >= 0; i5--) {
            if (((1 << i5) & i4) != 0) {
                bitArray.set(i3);
            }
            i3++;
        }
        for (int i6 = 1; i6 < list.size(); i6++) {
            ExpandedPair expandedPair = list.get(i6);
            int i7 = expandedPair.leftChar.value;
            for (int i8 = 11; i8 >= 0; i8--) {
                if (((1 << i8) & i7) != 0) {
                    bitArray.set(i3);
                }
                i3++;
            }
            DataCharacter dataCharacter = expandedPair.rightChar;
            if (dataCharacter != null) {
                int i9 = dataCharacter.value;
                for (int i10 = 11; i10 >= 0; i10--) {
                    if (((1 << i10) & i9) != 0) {
                        bitArray.set(i3);
                    }
                    i3++;
                }
            }
        }
        return bitArray;
    }
}

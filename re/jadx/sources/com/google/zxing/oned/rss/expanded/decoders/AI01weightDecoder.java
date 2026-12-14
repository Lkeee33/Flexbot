package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: loaded from: classes15.dex */
public abstract class AI01weightDecoder extends AI01decoder {
    public abstract void addWeightCode(int i2, StringBuilder sb);

    public abstract int checkWeight(int i2);

    public final void encodeCompressedWeight(StringBuilder sb, int i2, int i3) {
        int iExtractNumericValueFromBitArray = GeneralAppIdDecoder.extractNumericValueFromBitArray(this.generalDecoder.information, i2, i3);
        addWeightCode(iExtractNumericValueFromBitArray, sb);
        int iCheckWeight = checkWeight(iExtractNumericValueFromBitArray);
        int i4 = 100000;
        for (int i5 = 0; i5 < 5; i5++) {
            if (iCheckWeight / i4 == 0) {
                sb.append('0');
            }
            i4 /= 10;
        }
        sb.append(iCheckWeight);
    }
}

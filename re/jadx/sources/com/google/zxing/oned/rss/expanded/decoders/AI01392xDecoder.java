package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;

/* JADX INFO: loaded from: classes15.dex */
public final class AI01392xDecoder extends AI01decoder {
    private static final int HEADER_SIZE = 8;
    private static final int LAST_DIGIT_SIZE = 2;

    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractExpandedDecoder
    public final String parseInformation() throws NotFoundException, FormatException {
        if (this.information.size < 48) {
            throw NotFoundException.getNotFoundInstance();
        }
        StringBuilder sb = new StringBuilder();
        encodeCompressedGtin(8, sb);
        GeneralAppIdDecoder generalAppIdDecoder = this.generalDecoder;
        int iExtractNumericValueFromBitArray = GeneralAppIdDecoder.extractNumericValueFromBitArray(generalAppIdDecoder.information, 48, 2);
        sb.append("(392");
        sb.append(iExtractNumericValueFromBitArray);
        sb.append(')');
        sb.append(generalAppIdDecoder.decodeGeneralPurposeField(50, null).newString);
        return sb.toString();
    }
}

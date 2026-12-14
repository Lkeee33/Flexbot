package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

/* JADX INFO: loaded from: classes15.dex */
public abstract class AbstractExpandedDecoder {
    public final GeneralAppIdDecoder generalDecoder;
    public final BitArray information;

    public AbstractExpandedDecoder(BitArray bitArray) {
        this.information = bitArray;
        this.generalDecoder = new GeneralAppIdDecoder(bitArray);
    }

    public static AbstractExpandedDecoder createDecoder(BitArray bitArray) {
        if (bitArray.get(1)) {
            return new AI01AndOtherAIs(bitArray);
        }
        if (!bitArray.get(2)) {
            return new AnyAIDecoder(bitArray);
        }
        int iExtractNumericValueFromBitArray = GeneralAppIdDecoder.extractNumericValueFromBitArray(bitArray, 1, 4);
        if (iExtractNumericValueFromBitArray == 4) {
            return new AI013103decoder(bitArray);
        }
        if (iExtractNumericValueFromBitArray == 5) {
            return new AI01320xDecoder(bitArray);
        }
        int iExtractNumericValueFromBitArray2 = GeneralAppIdDecoder.extractNumericValueFromBitArray(bitArray, 1, 5);
        if (iExtractNumericValueFromBitArray2 == 12) {
            return new AI01392xDecoder(bitArray);
        }
        if (iExtractNumericValueFromBitArray2 == 13) {
            return new AI01393xDecoder(bitArray);
        }
        switch (GeneralAppIdDecoder.extractNumericValueFromBitArray(bitArray, 1, 7)) {
            case 56:
                return new AI013x0x1xDecoder("310", bitArray, "11");
            case 57:
                return new AI013x0x1xDecoder("320", bitArray, "11");
            case 58:
                return new AI013x0x1xDecoder("310", bitArray, "13");
            case 59:
                return new AI013x0x1xDecoder("320", bitArray, "13");
            case 60:
                return new AI013x0x1xDecoder("310", bitArray, "15");
            case 61:
                return new AI013x0x1xDecoder("320", bitArray, "15");
            case 62:
                return new AI013x0x1xDecoder("310", bitArray, "17");
            case 63:
                return new AI013x0x1xDecoder("320", bitArray, "17");
            default:
                throw new IllegalStateException("unknown decoder: " + bitArray);
        }
    }

    public abstract String parseInformation() throws NotFoundException, FormatException;
}

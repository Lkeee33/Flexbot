package com.google.zxing.oned.rss.expanded.decoders;

import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;

/* JADX INFO: loaded from: classes15.dex */
public final class AI01AndOtherAIs extends AI01decoder {
    private static final int HEADER_SIZE = 4;

    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractExpandedDecoder
    public final String parseInformation() throws NotFoundException, FormatException {
        StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m("(01)");
        int length = sbM.length();
        GeneralAppIdDecoder generalAppIdDecoder = this.generalDecoder;
        sbM.append(GeneralAppIdDecoder.extractNumericValueFromBitArray(generalAppIdDecoder.information, 4, 4));
        encodeCompressedGtinWithoutAI(sbM, 8, length);
        return generalAppIdDecoder.decodeAllCodes(48, sbM);
    }
}

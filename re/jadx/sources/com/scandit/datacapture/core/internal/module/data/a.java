package com.scandit.datacapture.core.internal.module.data;

import com.scandit.datacapture.core.common.buffer.EncodingRange;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class a extends NativeDataDecoding {
    @Override // com.scandit.datacapture.core.internal.module.data.NativeDataDecoding
    public final String decode(byte[] rawData, ArrayList dataEncoding) {
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        Intrinsics.checkNotNullParameter(dataEncoding, "dataEncoding");
        if (rawData.length != 0 && dataEncoding.isEmpty()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        CharBuffer charBufferAllocate = CharBuffer.allocate(rawData.length * 4);
        Iterator it = dataEncoding.iterator();
        while (it.hasNext()) {
            EncodingRange encodingRange = (EncodingRange) it.next();
            try {
                Charset.forName(encodingRange.getIanaName()).newDecoder().decode(ByteBuffer.wrap(rawData, encodingRange.getStartIndex(), encodingRange.getEndIndex() - encodingRange.getStartIndex()), charBufferAllocate, true);
            } catch (Exception unused) {
                return null;
            }
        }
        if (charBufferAllocate.position() == 0 && rawData.length != 0) {
            return null;
        }
        char[] cArrArray = charBufferAllocate.array();
        Intrinsics.checkNotNullExpressionValue(cArrArray, "array(...)");
        return new String(cArrArray, 0, charBufferAllocate.position());
    }
}

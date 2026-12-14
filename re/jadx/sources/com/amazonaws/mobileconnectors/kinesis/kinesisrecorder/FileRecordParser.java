package com.amazonaws.mobileconnectors.kinesis.kinesisrecorder;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazonaws.util.Base64;

/* JADX INFO: loaded from: classes18.dex */
class FileRecordParser {
    private static final String DELIMITER = ",";
    byte[] bytes;
    String streamName;

    public static String asString(String str, byte[] bArr) {
        StringBuilder sbM = C0742g$$ExternalSyntheticOutline0.m(str, ",");
        sbM.append(Base64.encodeAsString(bArr));
        return sbM.toString();
    }

    public void parse(String str) {
        String[] strArrSplit = str.split(",", 2);
        if (strArrSplit.length < 2) {
            throw new IllegalArgumentException("Invalid line: ".concat(str));
        }
        this.streamName = strArrSplit[0];
        this.bytes = Base64.decode(strArrSplit[1]);
    }

    public String toString() {
        return asString(this.streamName, this.bytes);
    }
}

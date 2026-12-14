package qrcode.internals;

import kotlin.jvm.internal.Intrinsics;
import qrcode.raw.QRCodeDataType;

/* JADX INFO: compiled from: QRData.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class QRNumber extends QRData {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QRNumber(String data) {
        super(QRCodeDataType.NUMBERS, data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // qrcode.internals.QRData
    public final int length() {
        return this.data.length();
    }

    @Override // qrcode.internals.QRData
    public final void write(BitBuffer buffer) {
        int i2;
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        String str = this.data;
        int length = str.length();
        int i3 = 0;
        while (true) {
            i2 = i3 + 2;
            if (i2 >= length) {
                break;
            }
            int i4 = i3 + 3;
            String strSubstring = str.substring(i3, i4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            buffer.put(Integer.parseInt(strSubstring), 10);
            i3 = i4;
        }
        if (i3 < length) {
            int i5 = length - i3;
            if (i5 == 1) {
                String strSubstring2 = str.substring(i3, i3 + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                buffer.put(Integer.parseInt(strSubstring2), 4);
            } else if (i5 == 2) {
                String strSubstring3 = str.substring(i3, i2);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                buffer.put(Integer.parseInt(strSubstring3), 7);
            }
        }
    }
}

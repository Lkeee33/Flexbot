package qrcode.internals;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import qrcode.raw.QRCodeDataType;

/* JADX INFO: compiled from: QRData.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class QR8BitByte extends QRData {
    public final byte[] dataBytes;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QR8BitByte(String data) {
        super(QRCodeDataType.DEFAULT, data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.dataBytes = StringsKt__StringsJVMKt.encodeToByteArray(data);
    }

    @Override // qrcode.internals.QRData
    public final int length() {
        return this.dataBytes.length;
    }

    @Override // qrcode.internals.QRData
    public final void write(BitBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        for (byte b2 : this.dataBytes) {
            buffer.put(b2, 8);
        }
    }
}

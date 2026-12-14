package com.amazon.bivis.middleware.messaging;

import com.amazon.bivis.middleware.ProtocolException;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: BinaryMessage.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a\f\u0010\u0002\u001a\u00020\u0003*\u00020\u0004H\u0002\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0003H\u0002\u001a\f\u0010\b\u001a\u00020\t*\u00020\u0004H\u0002\u001a\u0014\u0010\n\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\u000b\u001a\u00020\tH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"MAX_MESSAGE_LENGTH", "", "readString", "", "Ljava/nio/ByteBuffer;", "writeString", "", "string", "readBinary", "", "writeBinary", "data", "BivisAndroidMiddleware_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class BinaryMessageKt {
    private static final int MAX_MESSAGE_LENGTH = 16777216;

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] readBinary(ByteBuffer byteBuffer) throws ProtocolException {
        int i2 = byteBuffer.getInt();
        if (i2 > 16777216) {
            throw new ProtocolException("Invalid protocol: binary is too long", null, 2, null);
        }
        byte[] bArr = new byte[i2];
        byteBuffer.get(bArr, 0, i2);
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String readString(ByteBuffer byteBuffer) throws ProtocolException {
        int i2 = byteBuffer.getInt();
        if (i2 > 16777216) {
            throw new ProtocolException("Invalid protocol: string is too long", null, 2, null);
        }
        byte[] bArr = new byte[i2];
        byteBuffer.get(bArr, 0, i2);
        return new String(bArr, Charsets.UTF_8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void writeBinary(ByteBuffer byteBuffer, byte[] bArr) throws ProtocolException {
        if (bArr.length > 16777216) {
            throw new ProtocolException("Invalid protocol: binary is too long", null, 2, null);
        }
        byteBuffer.putInt(bArr.length);
        byteBuffer.put(bArr, 0, bArr.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void writeString(ByteBuffer byteBuffer, String str) throws ProtocolException {
        if (str.length() > 16777216) {
            throw new ProtocolException("Invalid protocol: string is too long", null, 2, null);
        }
        byteBuffer.putInt(str.length());
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byteBuffer.put(bytes, 0, str.length());
    }
}

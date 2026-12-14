package com.amazon.bivis.middleware.messaging;

import com.amazon.bivis.middleware.ProtocolException;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: BinaryMessage.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0019\u001a\u00020\u0017R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/amazon/bivis/middleware/messaging/BinaryMessage;", "", "type", "", "payload", "", "<init>", "(Ljava/lang/String;[B)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getPayload", "()[B", "setPayload", "([B)V", MetricsConfigurationConstants.SIZE_KEY, "", "getSize", "()I", "write", "", "buf", "Ljava/nio/ByteBuffer;", "read", "asByteBuffer", "Companion", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BinaryMessage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private byte[] payload;
    private String type;

    /* JADX INFO: compiled from: BinaryMessage.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/bivis/middleware/messaging/BinaryMessage$Companion;", "", "<init>", "()V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BinaryMessage() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public BinaryMessage(String type, byte[] payload) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.type = type;
        this.payload = payload;
    }

    public /* synthetic */ BinaryMessage(String str, byte[] bArr, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? new byte[0] : bArr);
    }

    public final ByteBuffer asByteBuffer() throws ProtocolException {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[getSize()]);
        Intrinsics.checkNotNull(byteBufferWrap);
        write(byteBufferWrap);
        byteBufferWrap.flip();
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "also(...)");
        return byteBufferWrap;
    }

    public final byte[] getPayload() {
        return this.payload;
    }

    public final int getSize() {
        byte[] bytes = this.type.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes.length + 8 + this.payload.length;
    }

    public final String getType() {
        return this.type;
    }

    public final void read(ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        this.type = BinaryMessageKt.readString(buf);
        this.payload = BinaryMessageKt.readBinary(buf);
    }

    public final void setPayload(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<set-?>");
        this.payload = bArr;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public final void write(ByteBuffer buf) throws ProtocolException {
        Intrinsics.checkNotNullParameter(buf, "buf");
        BinaryMessageKt.writeString(buf, this.type);
        BinaryMessageKt.writeBinary(buf, this.payload);
    }
}

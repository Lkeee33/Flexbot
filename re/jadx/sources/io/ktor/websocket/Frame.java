package io.ktor.websocket;

import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import io.ktor.utils.io.charsets.CharsetJVMKt;
import io.ktor.utils.io.core.BytePacketBuilder;
import io.ktor.utils.io.core.ByteReadPacket;
import io.ktor.utils.io.core.OutputPrimitivesKt;
import io.ktor.utils.io.core.StringsKt;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: compiled from: Frame.kt */
/* JADX INFO: loaded from: classes19.dex */
public abstract class Frame {
    public static final Companion Companion = new Companion(0);
    private static final byte[] Empty = new byte[0];
    public final byte[] data;
    public final DisposableHandle disposableHandle;
    public final FrameType frameType;

    /* JADX INFO: compiled from: Frame.kt */
    public static final class Binary extends Frame {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Binary(byte[] data) {
            super(FrameType.BINARY, data, NonDisposableHandle.INSTANCE);
            Intrinsics.checkNotNullParameter(data, "data");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Binary(byte[] data, int i2) {
            this(data);
            Intrinsics.checkNotNullParameter(data, "data");
        }
    }

    /* JADX INFO: compiled from: Frame.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/websocket/Frame$Close;", "Lio/ktor/websocket/Frame;", "<init>", "()V", "ktor-websockets"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Close extends Frame {
        public Close() {
            this(Frame.Empty);
        }

        public Close(CloseReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(0);
            try {
                OutputPrimitivesKt.writeShort(bytePacketBuilder, reason.code);
                StringsKt.writeText$default(bytePacketBuilder, reason.message, 0, 0, (Charset) null, 14, (Object) null);
                ByteReadPacket packet = bytePacketBuilder.build();
                Intrinsics.checkNotNullParameter(packet, "packet");
                this(StringsKt.readBytes$default(packet, 0, 1, null));
            } catch (Throwable th) {
                bytePacketBuilder.close();
                throw th;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Close(byte[] data) {
            super(FrameType.CLOSE, data, NonDisposableHandle.INSTANCE);
            Intrinsics.checkNotNullParameter(data, "data");
        }
    }

    /* JADX INFO: compiled from: Frame.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/ktor/websocket/Frame$Companion;", "", "<init>", "()V", "", "Empty", "[B", "ktor-websockets"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: Frame.kt */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[FrameType.values().length];
                try {
                    iArr[FrameType.BINARY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FrameType.TEXT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[FrameType.CLOSE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[FrameType.PING.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[FrameType.PONG.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static Frame byType(FrameType frameType, byte[] data) {
            Intrinsics.checkNotNullParameter(frameType, "frameType");
            Intrinsics.checkNotNullParameter(data, "data");
            int i2 = WhenMappings.$EnumSwitchMapping$0[frameType.ordinal()];
            if (i2 == 1) {
                return new Binary(data);
            }
            if (i2 == 2) {
                return new Text(data);
            }
            if (i2 == 3) {
                return new Close(data);
            }
            if (i2 == 4) {
                return new Ping(data);
            }
            if (i2 == 5) {
                return new Pong(data, NonDisposableHandle.INSTANCE);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: Frame.kt */
    public static final class Ping extends Frame {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ping(byte[] data) {
            super(FrameType.PING, data, NonDisposableHandle.INSTANCE);
            Intrinsics.checkNotNullParameter(data, "data");
        }
    }

    /* JADX INFO: compiled from: Frame.kt */
    public static final class Pong extends Frame {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Pong(byte[] data, DisposableHandle disposableHandle) {
            super(FrameType.PONG, data, disposableHandle);
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(disposableHandle, "disposableHandle");
        }
    }

    /* JADX INFO: compiled from: Frame.kt */
    public static final class Text extends Frame {
        /* JADX WARN: Illegal instructions before constructor call */
        public Text(String text) {
            byte[] bArrEncodeToByteArray;
            Intrinsics.checkNotNullParameter(text, "text");
            Charset charset = Charsets.UTF_8;
            if (Intrinsics.areEqual(charset, charset)) {
                bArrEncodeToByteArray = StringsKt__StringsJVMKt.encodeToByteArray(text);
            } else {
                CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
                Intrinsics.checkNotNullExpressionValue(charsetEncoderNewEncoder, "charset.newEncoder()");
                bArrEncodeToByteArray = CharsetJVMKt.encodeToByteArray(charsetEncoderNewEncoder, text, 0, text.length());
            }
            this(bArrEncodeToByteArray, 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Text(byte[] data) {
            super(FrameType.TEXT, data, NonDisposableHandle.INSTANCE);
            Intrinsics.checkNotNullParameter(data, "data");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Text(byte[] data, int i2) {
            this(data);
            Intrinsics.checkNotNullParameter(data, "data");
        }
    }

    public Frame(FrameType frameType, byte[] bArr, DisposableHandle disposableHandle) {
        this.frameType = frameType;
        this.data = bArr;
        this.disposableHandle = disposableHandle;
        Intrinsics.checkNotNullExpressionValue(ByteBuffer.wrap(bArr), "wrap(data)");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Frame ");
        sb.append(this.frameType);
        sb.append(" (fin=true, buffer len = ");
        return SieveCache$$ExternalSyntheticOutline0.m(sb, this.data.length, ')');
    }
}

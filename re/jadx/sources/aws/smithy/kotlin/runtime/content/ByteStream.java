package aws.smithy.kotlin.runtime.content;

import aws.smithy.kotlin.runtime.io.SdkByteReadChannel;
import aws.smithy.kotlin.runtime.io.SdkSource;
import kotlin.Metadata;

/* JADX INFO: compiled from: ByteStream.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0004\u0005\u0006\u0007\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\b\t\n¨\u0006\u000b"}, d2 = {"Laws/smithy/kotlin/runtime/content/ByteStream;", "", "<init>", "()V", "Companion", "Buffer", "ChannelStream", "SourceStream", "Laws/smithy/kotlin/runtime/content/ByteStream$Buffer;", "Laws/smithy/kotlin/runtime/content/ByteStream$ChannelStream;", "Laws/smithy/kotlin/runtime/content/ByteStream$SourceStream;", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ByteStream {
    public final boolean isOneShot;

    /* JADX INFO: compiled from: ByteStream.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/content/ByteStream$Buffer;", "Laws/smithy/kotlin/runtime/content/ByteStream;", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Buffer extends ByteStream {
        public Buffer() {
            super(0);
        }

        public abstract byte[] bytes();
    }

    /* JADX INFO: compiled from: ByteStream.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/content/ByteStream$ChannelStream;", "Laws/smithy/kotlin/runtime/content/ByteStream;", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ChannelStream extends ByteStream {
        public ChannelStream() {
            super(0);
        }

        public abstract SdkByteReadChannel readFrom();
    }

    /* JADX INFO: compiled from: ByteStream.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/content/ByteStream$SourceStream;", "Laws/smithy/kotlin/runtime/content/ByteStream;", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class SourceStream extends ByteStream {
        public SourceStream() {
            super(0);
        }

        public abstract SdkSource readFrom();
    }

    private ByteStream() {
        this.isOneShot = true;
    }

    public /* synthetic */ ByteStream(int i2) {
        this();
    }

    public Long getContentLength() {
        return null;
    }

    /* JADX INFO: renamed from: isOneShot, reason: from getter */
    public boolean getIsOneShot() {
        return this.isOneShot;
    }
}

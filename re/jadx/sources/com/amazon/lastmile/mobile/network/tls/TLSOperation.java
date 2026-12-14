package com.amazon.lastmile.mobile.network.tls;

import com.amazon.lastmile.mobile.logging.Logger;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import java.nio.ByteBuffer;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TLSOperation.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0000\u0018\u00002\u00020\u0001B[\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010*\u001a\u00020\u0007H\u0080@¢\u0006\u0004\b+\u0010,R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\f\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\u0011\u001a\u00020\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/amazon/lastmile/mobile/network/tls/TLSOperation;", "", "logger", "Lcom/amazon/lastmile/mobile/logging/Logger;", "engine", "Ljavax/net/ssl/SSLEngine;", "unwrap", "", "writeBuffer", "Ljava/nio/ByteBuffer;", "writeChannel", "Lio/ktor/utils/io/ByteWriteChannel;", "readBuffer", "readChannel", "Lio/ktor/utils/io/ByteReadChannel;", "result", "Ljavax/net/ssl/SSLEngineResult;", "needsRead", "<init>", "(Lcom/amazon/lastmile/mobile/logging/Logger;Ljavax/net/ssl/SSLEngine;ZLjava/nio/ByteBuffer;Lio/ktor/utils/io/ByteWriteChannel;Ljava/nio/ByteBuffer;Lio/ktor/utils/io/ByteReadChannel;Ljavax/net/ssl/SSLEngineResult;Z)V", "getWriteBuffer$public_release", "()Ljava/nio/ByteBuffer;", "setWriteBuffer$public_release", "(Ljava/nio/ByteBuffer;)V", "getWriteChannel$public_release", "()Lio/ktor/utils/io/ByteWriteChannel;", "setWriteChannel$public_release", "(Lio/ktor/utils/io/ByteWriteChannel;)V", "getReadBuffer$public_release", "setReadBuffer$public_release", "getReadChannel$public_release", "()Lio/ktor/utils/io/ByteReadChannel;", "setReadChannel$public_release", "(Lio/ktor/utils/io/ByteReadChannel;)V", "getResult$public_release", "()Ljavax/net/ssl/SSLEngineResult;", "setResult$public_release", "(Ljavax/net/ssl/SSLEngineResult;)V", "getNeedsRead$public_release", "()Z", "setNeedsRead$public_release", "(Z)V", "advance", "advance$public_release", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TLSOperation {
    private final SSLEngine engine;
    private final Logger logger;
    private boolean needsRead;
    private ByteBuffer readBuffer;
    private ByteReadChannel readChannel;
    private SSLEngineResult result;
    private final boolean unwrap;
    private ByteBuffer writeBuffer;
    private ByteWriteChannel writeChannel;

    /* JADX INFO: compiled from: TLSOperation.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SSLEngineResult.Status.values().length];
            try {
                iArr[SSLEngineResult.Status.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SSLEngineResult.Status.BUFFER_OVERFLOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SSLEngineResult.Status.BUFFER_UNDERFLOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SSLEngineResult.Status.CLOSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TLSOperation(Logger logger, SSLEngine engine, boolean z2, ByteBuffer writeBuffer, ByteWriteChannel byteWriteChannel, ByteBuffer readBuffer, ByteReadChannel byteReadChannel, SSLEngineResult sSLEngineResult, boolean z3) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(writeBuffer, "writeBuffer");
        Intrinsics.checkNotNullParameter(readBuffer, "readBuffer");
        this.logger = logger;
        this.engine = engine;
        this.unwrap = z2;
        this.writeBuffer = writeBuffer;
        this.writeChannel = byteWriteChannel;
        this.readBuffer = readBuffer;
        this.readChannel = byteReadChannel;
        this.result = sSLEngineResult;
        this.needsRead = z3;
    }

    public /* synthetic */ TLSOperation(Logger logger, SSLEngine sSLEngine, boolean z2, ByteBuffer byteBuffer, ByteWriteChannel byteWriteChannel, ByteBuffer byteBuffer2, ByteReadChannel byteReadChannel, SSLEngineResult sSLEngineResult, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(logger, sSLEngine, z2, byteBuffer, byteWriteChannel, byteBuffer2, byteReadChannel, (i2 & 128) != 0 ? null : sSLEngineResult, (i2 & 256) != 0 ? true : z3);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:63:0x0102  */
    /* JADX WARN: Code duplicated, block: B:66:0x0109  */
    /* JADX WARN: Code duplicated, block: B:67:0x010f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0119  */
    /* JADX WARN: Code duplicated, block: B:72:0x0121  */
    /* JADX WARN: Code duplicated, block: B:74:0x0125  */
    /* JADX WARN: Code duplicated, block: B:76:0x0137  */
    /* JADX WARN: Code duplicated, block: B:78:0x015d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x0165  */
    /* JADX WARN: Code duplicated, block: B:82:0x016b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0176  */
    /* JADX WARN: Code duplicated, block: B:85:0x0187  */
    /* JADX WARN: Code duplicated, block: B:87:0x0190  */
    /* JADX WARN: Code duplicated, block: B:92:0x019f  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a6  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        if (r9 == r1) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00fa, code lost:
    
        if (r9.writeFully(r2, r0) == r1) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0198, code lost:
    
        if (r9.writeFully(r2, r0) == r1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object advance$public_release(kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) throws javax.net.ssl.SSLException {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazon.lastmile.mobile.network.tls.TLSOperation.advance$public_release(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: getNeedsRead$public_release, reason: from getter */
    public final boolean getNeedsRead() {
        return this.needsRead;
    }

    /* JADX INFO: renamed from: getReadBuffer$public_release, reason: from getter */
    public final ByteBuffer getReadBuffer() {
        return this.readBuffer;
    }

    /* JADX INFO: renamed from: getReadChannel$public_release, reason: from getter */
    public final ByteReadChannel getReadChannel() {
        return this.readChannel;
    }

    /* JADX INFO: renamed from: getResult$public_release, reason: from getter */
    public final SSLEngineResult getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: getWriteBuffer$public_release, reason: from getter */
    public final ByteBuffer getWriteBuffer() {
        return this.writeBuffer;
    }

    /* JADX INFO: renamed from: getWriteChannel$public_release, reason: from getter */
    public final ByteWriteChannel getWriteChannel() {
        return this.writeChannel;
    }

    public final void setNeedsRead$public_release(boolean z2) {
        this.needsRead = z2;
    }

    public final void setReadBuffer$public_release(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<set-?>");
        this.readBuffer = byteBuffer;
    }

    public final void setReadChannel$public_release(ByteReadChannel byteReadChannel) {
        this.readChannel = byteReadChannel;
    }

    public final void setResult$public_release(SSLEngineResult sSLEngineResult) {
        this.result = sSLEngineResult;
    }

    public final void setWriteBuffer$public_release(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<set-?>");
        this.writeBuffer = byteBuffer;
    }

    public final void setWriteChannel$public_release(ByteWriteChannel byteWriteChannel) {
        this.writeChannel = byteWriteChannel;
    }
}

package aws.smithy.kotlin.runtime.http;

import aws.smithy.kotlin.runtime.http.content.ByteArrayContent;
import aws.smithy.kotlin.runtime.io.SdkByteReadChannel;
import aws.smithy.kotlin.runtime.io.SdkSource;
import com.facebook.common.util.UriUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpBody.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0005\u0005\u0006\u0007\b\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\t\n\u000b\f¨\u0006\r"}, d2 = {"Laws/smithy/kotlin/runtime/http/HttpBody;", "", "<init>", "()V", "Companion", "Empty", "Bytes", "SourceContent", "ChannelContent", "Laws/smithy/kotlin/runtime/http/HttpBody$Bytes;", "Laws/smithy/kotlin/runtime/http/HttpBody$ChannelContent;", "Laws/smithy/kotlin/runtime/http/HttpBody$Empty;", "Laws/smithy/kotlin/runtime/http/HttpBody$SourceContent;", UriUtil.HTTP_SCHEME}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class HttpBody {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public final boolean isOneShot;

    /* JADX INFO: compiled from: HttpBody.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/http/HttpBody$Bytes;", "Laws/smithy/kotlin/runtime/http/HttpBody;", "<init>", "()V", UriUtil.HTTP_SCHEME}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Bytes extends HttpBody {
        public Bytes() {
            super(0);
        }

        public abstract byte[] bytes();

        @Override // aws.smithy.kotlin.runtime.http.HttpBody
        /* JADX INFO: renamed from: isOneShot */
        public final boolean getIsOneShot() {
            return false;
        }
    }

    /* JADX INFO: compiled from: HttpBody.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/http/HttpBody$ChannelContent;", "Laws/smithy/kotlin/runtime/http/HttpBody;", "<init>", "()V", UriUtil.HTTP_SCHEME}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ChannelContent extends HttpBody {
        public ChannelContent() {
            super(0);
        }

        public abstract SdkByteReadChannel readFrom();
    }

    /* JADX INFO: compiled from: HttpBody.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/http/HttpBody$Companion;", "", "<init>", "()V", UriUtil.HTTP_SCHEME}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static ByteArrayContent fromBytes(byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            return new ByteArrayContent(bytes);
        }
    }

    /* JADX INFO: compiled from: HttpBody.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Laws/smithy/kotlin/runtime/http/HttpBody$Empty;", "Laws/smithy/kotlin/runtime/http/HttpBody;", "<init>", "()V", "", "isOneShot", "Z", "()Z", "", "contentLength", "J", "getContentLength", "()Ljava/lang/Long;", UriUtil.HTTP_SCHEME}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Empty extends HttpBody {
        public static final Empty INSTANCE = new Empty();
        private static final long contentLength = 0;
        private static final boolean isOneShot = false;

        private Empty() {
            super(0);
        }

        @Override // aws.smithy.kotlin.runtime.http.HttpBody
        public final boolean equals(Object obj) {
            if (!(obj instanceof HttpBody)) {
                return false;
            }
            Long contentLength2 = ((HttpBody) obj).getContentLength();
            return contentLength2 != null && contentLength2.longValue() == contentLength;
        }

        @Override // aws.smithy.kotlin.runtime.http.HttpBody
        public final Long getContentLength() {
            return Long.valueOf(contentLength);
        }

        @Override // aws.smithy.kotlin.runtime.http.HttpBody
        /* JADX INFO: renamed from: isOneShot */
        public final boolean getIsOneShot() {
            return isOneShot;
        }
    }

    /* JADX INFO: compiled from: HttpBody.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/http/HttpBody$SourceContent;", "Laws/smithy/kotlin/runtime/http/HttpBody;", "<init>", "()V", UriUtil.HTTP_SCHEME}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class SourceContent extends HttpBody {
        public SourceContent() {
            super(0);
        }

        public abstract SdkSource readFrom();
    }

    private HttpBody() {
        this.isOneShot = true;
    }

    public /* synthetic */ HttpBody(int i2) {
        this();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof HttpBody)) {
            return false;
        }
        HttpBody httpBody = (HttpBody) obj;
        return Intrinsics.areEqual(httpBody.getContentLength(), getContentLength()) && httpBody.getIsOneShot() == getIsOneShot() && httpBody.isDuplex() == isDuplex();
    }

    public Long getContentLength() {
        return null;
    }

    public boolean isDuplex() {
        return false;
    }

    /* JADX INFO: renamed from: isOneShot, reason: from getter */
    public boolean getIsOneShot() {
        return this.isOneShot;
    }
}

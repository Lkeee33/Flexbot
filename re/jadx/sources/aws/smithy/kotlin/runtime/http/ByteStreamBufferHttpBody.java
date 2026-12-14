package aws.smithy.kotlin.runtime.http;

import aws.smithy.kotlin.runtime.content.ByteStream;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpBody.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ByteStreamBufferHttpBody extends HttpBody.Bytes implements ByteStreamHttpBody {
    public final Long contentLength;
    public final ByteStream.Buffer stream;

    public ByteStreamBufferHttpBody(ByteStream.Buffer stream) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        this.stream = stream;
        this.contentLength = stream.getContentLength();
    }

    @Override // aws.smithy.kotlin.runtime.http.HttpBody.Bytes
    public final byte[] bytes() {
        return this.stream.bytes();
    }

    @Override // aws.smithy.kotlin.runtime.http.HttpBody
    public final Long getContentLength() {
        return this.contentLength;
    }

    @Override // aws.smithy.kotlin.runtime.http.ByteStreamHttpBody
    public final ByteStream getStream() {
        return this.stream;
    }
}

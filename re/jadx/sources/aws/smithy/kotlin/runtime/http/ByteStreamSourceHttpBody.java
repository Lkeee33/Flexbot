package aws.smithy.kotlin.runtime.http;

import aws.smithy.kotlin.runtime.content.ByteStream;
import aws.smithy.kotlin.runtime.io.SdkSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpBody.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ByteStreamSourceHttpBody extends HttpBody.SourceContent implements ByteStreamHttpBody {
    public final Long contentLength;
    public final boolean isOneShot;
    public final ByteStream.SourceStream stream;

    public ByteStreamSourceHttpBody(ByteStream.SourceStream stream) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        this.stream = stream;
        this.contentLength = stream.getContentLength();
        this.isOneShot = stream.getIsOneShot();
    }

    @Override // aws.smithy.kotlin.runtime.http.HttpBody
    public final Long getContentLength() {
        return this.contentLength;
    }

    @Override // aws.smithy.kotlin.runtime.http.ByteStreamHttpBody
    public final ByteStream getStream() {
        return this.stream;
    }

    @Override // aws.smithy.kotlin.runtime.http.HttpBody
    /* JADX INFO: renamed from: isOneShot */
    public final boolean getIsOneShot() {
        return this.isOneShot;
    }

    @Override // aws.smithy.kotlin.runtime.http.HttpBody.SourceContent
    public final SdkSource readFrom() {
        return this.stream.readFrom();
    }
}

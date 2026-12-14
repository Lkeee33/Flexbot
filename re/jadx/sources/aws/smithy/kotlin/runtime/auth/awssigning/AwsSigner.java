package aws.smithy.kotlin.runtime.auth.awssigning;

import aws.smithy.kotlin.runtime.auth.awssigning.internal.AwsChunkedReader;
import aws.smithy.kotlin.runtime.http.Headers;
import aws.smithy.kotlin.runtime.http.request.HttpRequest;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: AwsSigner.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Laws/smithy/kotlin/runtime/auth/awssigning/AwsSigner;", "", "aws-signing-common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AwsSigner {
    Object sign(HttpRequest httpRequest, AwsSigningConfig awsSigningConfig, ContinuationImpl continuationImpl);

    AwsSigningResult signChunk(byte[] bArr, byte[] bArr2, AwsSigningConfig awsSigningConfig, AwsChunkedReader.C11011 c11011);

    AwsSigningResult signChunkTrailer(Headers headers, byte[] bArr, AwsSigningConfig awsSigningConfig, AwsChunkedReader.C11021 c11021);
}

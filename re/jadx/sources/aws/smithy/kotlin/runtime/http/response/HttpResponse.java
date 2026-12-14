package aws.smithy.kotlin.runtime.http.response;

import aws.smithy.kotlin.runtime.ProtocolResponse;
import aws.smithy.kotlin.runtime.http.Headers;
import aws.smithy.kotlin.runtime.http.HttpBody;
import aws.smithy.kotlin.runtime.http.HttpStatusCode;

/* JADX INFO: compiled from: HttpResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface HttpResponse extends ProtocolResponse {
    HttpBody getBody();

    Headers getHeaders();

    HttpStatusCode getStatus();
}

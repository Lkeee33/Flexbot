package aws.smithy.kotlin.runtime.http.request;

import aws.smithy.kotlin.runtime.http.Headers;
import aws.smithy.kotlin.runtime.http.HttpBody;
import aws.smithy.kotlin.runtime.http.HttpMethod;
import aws.smithy.kotlin.runtime.net.url.Url;
import com.facebook.common.util.UriUtil;
import kotlin.Metadata;

/* JADX INFO: compiled from: HttpRequest.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface HttpRequest {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: HttpRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/http/request/HttpRequest$Companion;", "", "<init>", "()V", UriUtil.HTTP_SCHEME}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }

    HttpBody getBody();

    Headers getHeaders();

    HttpMethod getMethod();

    Url getUrl();
}

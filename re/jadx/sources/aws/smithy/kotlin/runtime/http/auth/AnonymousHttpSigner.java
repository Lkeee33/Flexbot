package aws.smithy.kotlin.runtime.http.auth;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: AnonymousAuthScheme.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/http/auth/AnonymousHttpSigner;", "Laws/smithy/kotlin/runtime/http/auth/HttpSigner;", "<init>", "()V", "http-auth"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AnonymousHttpSigner implements HttpSigner {
    public static final AnonymousHttpSigner INSTANCE = new AnonymousHttpSigner();

    private AnonymousHttpSigner() {
    }

    @Override // aws.smithy.kotlin.runtime.http.auth.HttpSigner
    public final Object sign(SignHttpRequest signHttpRequest, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }
}

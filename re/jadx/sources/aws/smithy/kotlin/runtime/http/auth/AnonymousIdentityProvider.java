package aws.smithy.kotlin.runtime.http.auth;

import aws.smithy.kotlin.runtime.collections.Attributes;
import aws.smithy.kotlin.runtime.identity.Identity;
import aws.smithy.kotlin.runtime.identity.IdentityProvider;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: AnonymousAuthScheme.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/http/auth/AnonymousIdentityProvider;", "Laws/smithy/kotlin/runtime/identity/IdentityProvider;", "<init>", "()V", "http-auth"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AnonymousIdentityProvider implements IdentityProvider {
    public static final AnonymousIdentityProvider INSTANCE = new AnonymousIdentityProvider();

    private AnonymousIdentityProvider() {
    }

    @Override // aws.smithy.kotlin.runtime.identity.IdentityProvider
    public final Object resolve(Attributes attributes, Continuation<? super Identity> continuation) {
        return AnonymousIdentity.INSTANCE;
    }
}

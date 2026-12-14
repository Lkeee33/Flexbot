package aws.smithy.kotlin.runtime.identity;

import aws.smithy.kotlin.runtime.collections.Attributes;
import aws.smithy.kotlin.runtime.collections.AttributesKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IdentityProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface IdentityProvider {
    static /* synthetic */ Object resolve$default(IdentityProvider identityProvider, Attributes attributes, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resolve");
        }
        if ((i2 & 1) != 0) {
            attributes = AttributesKt.emptyAttributes();
        }
        return identityProvider.resolve(attributes, continuation);
    }

    Object resolve(Attributes attributes, Continuation<? super Identity> continuation);
}

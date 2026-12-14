package aws.smithy.kotlin.runtime.http.auth;

import aws.smithy.kotlin.runtime.collections.Attributes;
import aws.smithy.kotlin.runtime.collections.AttributesKt;
import aws.smithy.kotlin.runtime.identity.Identity;
import aws.smithy.kotlin.runtime.time.Instant;
import com.amazon.rabbit.platform.MessageBusConstant;
import kotlin.Metadata;

/* JADX INFO: compiled from: AnonymousAuthScheme.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Laws/smithy/kotlin/runtime/http/auth/AnonymousIdentity;", "Laws/smithy/kotlin/runtime/identity/Identity;", "<init>", "()V", "Laws/smithy/kotlin/runtime/time/Instant;", "expiration", "Laws/smithy/kotlin/runtime/time/Instant;", "getExpiration", "()Laws/smithy/kotlin/runtime/time/Instant;", "Laws/smithy/kotlin/runtime/collections/Attributes;", MessageBusConstant.ATTRIBUTES, "Laws/smithy/kotlin/runtime/collections/Attributes;", "getAttributes", "()Laws/smithy/kotlin/runtime/collections/Attributes;", "http-auth"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AnonymousIdentity implements Identity {
    public static final AnonymousIdentity INSTANCE = new AnonymousIdentity();
    private static final Attributes attributes = AttributesKt.emptyAttributes();
    private static final Instant expiration = null;

    private AnonymousIdentity() {
    }

    @Override // aws.smithy.kotlin.runtime.identity.Identity
    public final Attributes getAttributes() {
        return attributes;
    }
}

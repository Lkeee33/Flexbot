package aws.smithy.kotlin.runtime.identity;

import aws.smithy.kotlin.runtime.collections.Attributes;
import aws.smithy.kotlin.runtime.time.Instant;

/* JADX INFO: compiled from: Identity.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface Identity {
    Attributes getAttributes();

    Instant getExpiration();
}

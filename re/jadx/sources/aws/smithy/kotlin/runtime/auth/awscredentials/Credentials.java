package aws.smithy.kotlin.runtime.auth.awscredentials;

import aws.smithy.kotlin.runtime.collections.Attributes;
import aws.smithy.kotlin.runtime.collections.AttributesKt;
import aws.smithy.kotlin.runtime.collections.MutableAttributes;
import aws.smithy.kotlin.runtime.identity.Identity;
import aws.smithy.kotlin.runtime.identity.IdentityAttributes;
import aws.smithy.kotlin.runtime.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Credentials.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface Credentials extends Identity {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Credentials.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/auth/awscredentials/Credentials$Companion;", "", "<init>", "()V", "aws-credentials"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:12:0x002e  */
        /* JADX WARN: Code duplicated, block: B:15:0x0040 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x0042  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v0, types: [aws.smithy.kotlin.runtime.collections.Attributes] */
        /* JADX WARN: Type inference failed for: r11v1, types: [aws.smithy.kotlin.runtime.collections.Attributes] */
        /* JADX WARN: Type inference failed for: r11v2 */
        /* JADX WARN: Type inference failed for: r11v4, types: [aws.smithy.kotlin.runtime.collections.MutableAttributes] */
        /* JADX WARN: Type inference failed for: r11v6 */
        /* JADX WARN: Type inference failed for: r11v7 */
        /* JADX WARN: Type inference failed for: r5v0, types: [aws.smithy.kotlin.runtime.collections.Attributes] */
        public static CredentialsImpl invoke(String accessKeyId, String secretAccessKey, String str, Instant instant, String str2, Attributes attributes) {
            String str3;
            Intrinsics.checkNotNullParameter(accessKeyId, "accessKeyId");
            Intrinsics.checkNotNullParameter(secretAccessKey, "secretAccessKey");
            if (str2 != null) {
                if (attributes != 0) {
                    IdentityAttributes.INSTANCE.getClass();
                    str3 = (String) attributes.getOrNull(IdentityAttributes.getProviderName());
                } else {
                    str3 = null;
                }
                if (!Intrinsics.areEqual(str3, str2)) {
                    if (attributes != 0) {
                        MutableAttributes mutableAttributes = AttributesKt.toMutableAttributes(attributes);
                        attributes = mutableAttributes;
                        if (mutableAttributes == null) {
                            attributes = AttributesKt.mutableAttributes();
                        }
                    } else {
                        attributes = AttributesKt.mutableAttributes();
                    }
                    IdentityAttributes.INSTANCE.getClass();
                    AttributesKt.setIfValueNotNull(attributes, IdentityAttributes.getProviderName(), str2);
                } else if (attributes == 0) {
                    attributes = AttributesKt.emptyAttributes();
                }
            } else if (attributes == 0) {
                attributes = AttributesKt.emptyAttributes();
            }
            return new CredentialsImpl(accessKeyId, secretAccessKey, str, instant, attributes);
        }

        public static /* synthetic */ Credentials invoke$default(Companion companion, String str, String str2, String str3, Instant instant, String str4, Attributes attributes, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                str3 = null;
            }
            if ((i2 & 8) != 0) {
                instant = null;
            }
            if ((i2 & 16) != 0) {
                str4 = null;
            }
            if ((i2 & 32) != 0) {
                attributes = null;
            }
            companion.getClass();
            return invoke(str, str2, str3, instant, str4, attributes);
        }
    }

    static /* synthetic */ String access$getSessionToken$jd(Credentials credentials) {
        credentials.getClass();
        return null;
    }

    String getAccessKeyId();

    default String getProviderName() {
        Attributes attributes = getAttributes();
        IdentityAttributes.INSTANCE.getClass();
        return (String) attributes.getOrNull(IdentityAttributes.getProviderName());
    }

    String getSecretAccessKey();

    default String getSessionToken() {
        return null;
    }
}

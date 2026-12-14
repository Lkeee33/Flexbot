package aws.smithy.kotlin.runtime.auth;

import aws.smithy.kotlin.runtime.collections.Attributes;
import aws.smithy.kotlin.runtime.collections.AttributesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthOption.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AuthOptionKt {
    /* JADX INFO: renamed from: AuthOption-Jh0Pmzk, reason: not valid java name */
    public static final AuthOption m10436AuthOptionJh0Pmzk(String id, Attributes attributes) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        return new AuthOptionImpl(id, attributes);
    }

    /* JADX INFO: renamed from: AuthOption-Jh0Pmzk$default, reason: not valid java name */
    public static /* synthetic */ AuthOption m10437AuthOptionJh0Pmzk$default(String str, Attributes attributes, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            attributes = AttributesKt.emptyAttributes();
        }
        return m10436AuthOptionJh0Pmzk(str, attributes);
    }
}

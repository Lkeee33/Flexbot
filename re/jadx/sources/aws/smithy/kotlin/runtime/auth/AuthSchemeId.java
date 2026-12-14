package aws.smithy.kotlin.runtime.auth;

import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda3;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthSchemeId.kt */
/* JADX INFO: loaded from: classes22.dex */
@JvmInline
public final class AuthSchemeId {
    public final String id;
    public static final Companion Companion = new Companion(0);
    private static final String Anonymous = m10439constructorimpl("smithy.api#noAuth");
    private static final String HttpBasic = m10439constructorimpl("smithy.api#httpBasicAuth");
    private static final String HttpDigest = m10439constructorimpl("smithy.api#httpDigestAuth");
    private static final String HttpBearer = m10439constructorimpl("smithy.api#httpBearerAuth");
    private static final String HttpApiKey = m10439constructorimpl("smithy.api#httpApiKeyAuth");
    private static final String AwsSigV4 = m10439constructorimpl("aws.auth#sigv4");
    private static final String AwsSigV4Asymmetric = m10439constructorimpl("aws.auth#sigv4a");

    /* JADX INFO: compiled from: AuthSchemeId.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/auth/AuthSchemeId$Companion;", "", "<init>", "()V", "identity-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public /* synthetic */ AuthSchemeId(String str) {
        this.id = str;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ AuthSchemeId m10438boximpl(String str) {
        return new AuthSchemeId(str);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static String m10439constructorimpl(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return id;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m10440equalsimpl(String str, Object obj) {
        return (obj instanceof AuthSchemeId) && Intrinsics.areEqual(str, ((AuthSchemeId) obj).id);
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m10441equalsimpl0(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m10442hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m10443toStringimpl(String str) {
        return MinervaWrapper$$ExternalSyntheticLambda3.m("AuthSchemeId(id=", str, ')');
    }

    public final boolean equals(Object obj) {
        return m10440equalsimpl(this.id, obj);
    }

    public final int hashCode() {
        return m10442hashCodeimpl(this.id);
    }

    public final String toString() {
        return m10443toStringimpl(this.id);
    }
}

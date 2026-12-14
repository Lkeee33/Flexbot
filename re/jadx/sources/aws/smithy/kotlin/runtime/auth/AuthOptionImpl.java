package aws.smithy.kotlin.runtime.auth;

import aws.smithy.kotlin.runtime.collections.Attributes;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthOption.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AuthOptionImpl implements AuthOption {
    public final Attributes attributes;
    public final String schemeId;

    public AuthOptionImpl(String schemeId, Attributes attributes) {
        Intrinsics.checkNotNullParameter(schemeId, "schemeId");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.schemeId = schemeId;
        this.attributes = attributes;
    }

    /* JADX INFO: renamed from: copy-Jh0Pmzk$default, reason: not valid java name */
    public static AuthOptionImpl m10435copyJh0Pmzk$default(AuthOptionImpl authOptionImpl, String schemeId, Attributes attributes, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            schemeId = authOptionImpl.schemeId;
        }
        if ((i2 & 2) != 0) {
            attributes = authOptionImpl.attributes;
        }
        authOptionImpl.getClass();
        Intrinsics.checkNotNullParameter(schemeId, "schemeId");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        return new AuthOptionImpl(schemeId, attributes);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthOptionImpl)) {
            return false;
        }
        AuthOptionImpl authOptionImpl = (AuthOptionImpl) obj;
        return AuthSchemeId.m10441equalsimpl0(this.schemeId, authOptionImpl.schemeId) && Intrinsics.areEqual(this.attributes, authOptionImpl.attributes);
    }

    @Override // aws.smithy.kotlin.runtime.auth.AuthOption
    public final Attributes getAttributes() {
        return this.attributes;
    }

    @Override // aws.smithy.kotlin.runtime.auth.AuthOption
    /* JADX INFO: renamed from: getSchemeId-DepwgT4 */
    public final String mo10434getSchemeIdDepwgT4() {
        return this.schemeId;
    }

    public final int hashCode() {
        return this.attributes.hashCode() + (AuthSchemeId.m10442hashCodeimpl(this.schemeId) * 31);
    }

    public final String toString() {
        return "AuthOptionImpl(schemeId=" + ((Object) AuthSchemeId.m10443toStringimpl(this.schemeId)) + ", attributes=" + this.attributes + ')';
    }
}

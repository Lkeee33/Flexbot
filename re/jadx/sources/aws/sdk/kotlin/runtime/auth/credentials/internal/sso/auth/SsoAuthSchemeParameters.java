package aws.sdk.kotlin.runtime.auth.credentials.internal.sso.auth;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt$$ExternalSyntheticLambda1;

/* JADX INFO: compiled from: SsoAuthSchemeParameters.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class SsoAuthSchemeParameters {
    public static final Companion Companion = new Companion(0);
    public final String operationName;

    /* JADX INFO: compiled from: SsoAuthSchemeParameters.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sso/auth/SsoAuthSchemeParameters$Builder;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String operationName;
    }

    /* JADX INFO: compiled from: SsoAuthSchemeParameters.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sso/auth/SsoAuthSchemeParameters$Companion;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public SsoAuthSchemeParameters(Builder builder) {
        String str = builder.operationName;
        if (str == null) {
            throw new IllegalArgumentException("operationName is a required auth scheme parameter");
        }
        this.operationName = str;
    }

    public static SsoAuthSchemeParameters copy$aws_config$default(SsoAuthSchemeParameters ssoAuthSchemeParameters, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new StringsKt___StringsKt$$ExternalSyntheticLambda1(2);
        }
        ssoAuthSchemeParameters.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder();
        builder.operationName = ssoAuthSchemeParameters.operationName;
        block.invoke(builder);
        return new SsoAuthSchemeParameters(builder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit copy$lambda$3(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        return Unit.INSTANCE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SsoAuthSchemeParameters) {
            return Intrinsics.areEqual(this.operationName, ((SsoAuthSchemeParameters) obj).operationName);
        }
        return false;
    }

    public final int hashCode() {
        String str = this.operationName;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SsoAuthSchemeParameters(");
        sb.append("operationName=" + this.operationName + ')');
        return sb.toString();
    }
}

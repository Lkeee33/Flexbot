package aws.sdk.kotlin.services.comprehend.auth;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt__MigrationKt$$ExternalSyntheticLambda1;

/* JADX INFO: compiled from: ComprehendAuthSchemeParameters.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ComprehendAuthSchemeParameters {
    public static final Companion Companion = new Companion(0);
    public final String operationName;

    /* JADX INFO: compiled from: ComprehendAuthSchemeParameters.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/auth/ComprehendAuthSchemeParameters$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String operationName;
    }

    /* JADX INFO: compiled from: ComprehendAuthSchemeParameters.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/auth/ComprehendAuthSchemeParameters$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ComprehendAuthSchemeParameters(Builder builder) {
        String str = builder.operationName;
        if (str == null) {
            throw new IllegalArgumentException("operationName is a required auth scheme parameter");
        }
        this.operationName = str;
    }

    public static ComprehendAuthSchemeParameters copy$default(ComprehendAuthSchemeParameters comprehendAuthSchemeParameters, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new FlowKt__MigrationKt$$ExternalSyntheticLambda1(1);
        }
        comprehendAuthSchemeParameters.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder();
        builder.operationName = comprehendAuthSchemeParameters.operationName;
        block.invoke(builder);
        return new ComprehendAuthSchemeParameters(builder);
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
        if (obj instanceof ComprehendAuthSchemeParameters) {
            return Intrinsics.areEqual(this.operationName, ((ComprehendAuthSchemeParameters) obj).operationName);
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
        StringBuilder sb = new StringBuilder("ComprehendAuthSchemeParameters(");
        sb.append("operationName=" + this.operationName + ')');
        return sb.toString();
    }
}

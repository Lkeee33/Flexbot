package aws.sdk.kotlin.services.translate.auth;

import k.Y$$ExternalSyntheticLambda27;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TranslateAuthSchemeParameters.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class TranslateAuthSchemeParameters {
    public static final Companion Companion = new Companion(0);
    public final String operationName;

    /* JADX INFO: compiled from: TranslateAuthSchemeParameters.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/auth/TranslateAuthSchemeParameters$Builder;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String operationName;
    }

    /* JADX INFO: compiled from: TranslateAuthSchemeParameters.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/auth/TranslateAuthSchemeParameters$Companion;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public TranslateAuthSchemeParameters(Builder builder) {
        String str = builder.operationName;
        if (str == null) {
            throw new IllegalArgumentException("operationName is a required auth scheme parameter");
        }
        this.operationName = str;
    }

    public static TranslateAuthSchemeParameters copy$default(TranslateAuthSchemeParameters translateAuthSchemeParameters, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Y$$ExternalSyntheticLambda27(4);
        }
        translateAuthSchemeParameters.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder();
        builder.operationName = translateAuthSchemeParameters.operationName;
        block.invoke(builder);
        return new TranslateAuthSchemeParameters(builder);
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
        if (obj instanceof TranslateAuthSchemeParameters) {
            return Intrinsics.areEqual(this.operationName, ((TranslateAuthSchemeParameters) obj).operationName);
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
        StringBuilder sb = new StringBuilder("TranslateAuthSchemeParameters(");
        sb.append("operationName=" + this.operationName + ')');
        return sb.toString();
    }
}

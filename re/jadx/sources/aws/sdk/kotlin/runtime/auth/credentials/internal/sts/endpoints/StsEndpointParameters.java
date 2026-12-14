package aws.sdk.kotlin.runtime.auth.credentials.internal.sts.endpoints;

import androidx.compose.material.FloatingActionButtonKt$$ExternalSyntheticLambda1;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: StsEndpointParameters.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class StsEndpointParameters {
    public static final Companion Companion = new Companion(0);
    public final String endpoint;
    public final String region;
    public final Boolean useDualStack;
    public final Boolean useFips;

    /* JADX INFO: compiled from: StsEndpointParameters.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sts/endpoints/StsEndpointParameters$Builder;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String endpoint;
        public String region;
        public Boolean useDualStack;
        public Boolean useFips;

        public Builder() {
            Boolean bool = Boolean.FALSE;
            this.useDualStack = bool;
            this.useFips = bool;
        }
    }

    /* JADX INFO: compiled from: StsEndpointParameters.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sts/endpoints/StsEndpointParameters$Companion;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public StsEndpointParameters(Builder builder) {
        this.endpoint = builder.endpoint;
        this.region = builder.region;
        this.useDualStack = builder.useDualStack;
        this.useFips = builder.useFips;
    }

    public static StsEndpointParameters copy$default(StsEndpointParameters stsEndpointParameters, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new FloatingActionButtonKt$$ExternalSyntheticLambda1(2);
        }
        stsEndpointParameters.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder();
        builder.endpoint = stsEndpointParameters.endpoint;
        builder.region = stsEndpointParameters.region;
        builder.useDualStack = stsEndpointParameters.useDualStack;
        builder.useFips = stsEndpointParameters.useFips;
        block.invoke(builder);
        return new StsEndpointParameters(builder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit copy$lambda$4(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        return Unit.INSTANCE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StsEndpointParameters)) {
            return false;
        }
        StsEndpointParameters stsEndpointParameters = (StsEndpointParameters) obj;
        if (!Intrinsics.areEqual(this.endpoint, stsEndpointParameters.endpoint) || !Intrinsics.areEqual(this.region, stsEndpointParameters.region) || !Intrinsics.areEqual(this.useDualStack, stsEndpointParameters.useDualStack) || !Intrinsics.areEqual(this.useFips, stsEndpointParameters.useFips)) {
            return false;
        }
        Boolean bool = Boolean.FALSE;
        return Intrinsics.areEqual(bool, bool);
    }

    public final int hashCode() {
        String str = this.endpoint;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.region;
        return Boolean.FALSE.hashCode() + ((this.useFips.hashCode() + ((this.useDualStack.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StsEndpointParameters(");
        StringBuilder sbM = Util$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("endpoint="), this.endpoint, AbstractJsonLexerKt.COMMA, sb, "region="), this.region, AbstractJsonLexerKt.COMMA, sb, "useDualStack=");
        sbM.append(this.useDualStack);
        sbM.append(AbstractJsonLexerKt.COMMA);
        sb.append(sbM.toString());
        sb.append("useFips=" + this.useFips + AbstractJsonLexerKt.COMMA);
        sb.append("useGlobalEndpoint=" + Boolean.FALSE + ')');
        return sb.toString();
    }
}

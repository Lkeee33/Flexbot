package aws.sdk.kotlin.services.comprehend.endpoints;

import androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda17;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ComprehendEndpointParameters.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ComprehendEndpointParameters {
    public static final Companion Companion = new Companion(0);
    public final String endpoint;
    public final String region;
    public final Boolean useDualStack;
    public final Boolean useFips;

    /* JADX INFO: compiled from: ComprehendEndpointParameters.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/endpoints/ComprehendEndpointParameters$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    /* JADX INFO: compiled from: ComprehendEndpointParameters.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/endpoints/ComprehendEndpointParameters$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ComprehendEndpointParameters(Builder builder) {
        this.endpoint = builder.endpoint;
        this.region = builder.region;
        this.useDualStack = builder.useDualStack;
        this.useFips = builder.useFips;
    }

    public static ComprehendEndpointParameters copy$default(ComprehendEndpointParameters comprehendEndpointParameters, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new SaversKt$$ExternalSyntheticLambda17(1);
        }
        comprehendEndpointParameters.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder();
        builder.endpoint = comprehendEndpointParameters.endpoint;
        builder.region = comprehendEndpointParameters.region;
        builder.useDualStack = comprehendEndpointParameters.useDualStack;
        builder.useFips = comprehendEndpointParameters.useFips;
        block.invoke(builder);
        return new ComprehendEndpointParameters(builder);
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
        if (!(obj instanceof ComprehendEndpointParameters)) {
            return false;
        }
        ComprehendEndpointParameters comprehendEndpointParameters = (ComprehendEndpointParameters) obj;
        return Intrinsics.areEqual(this.endpoint, comprehendEndpointParameters.endpoint) && Intrinsics.areEqual(this.region, comprehendEndpointParameters.region) && Intrinsics.areEqual(this.useDualStack, comprehendEndpointParameters.useDualStack) && Intrinsics.areEqual(this.useFips, comprehendEndpointParameters.useFips);
    }

    public final int hashCode() {
        String str = this.endpoint;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.region;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Boolean bool = this.useDualStack;
        int iHashCode3 = (iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.useFips;
        return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ComprehendEndpointParameters(");
        StringBuilder sbM = Util$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("endpoint="), this.endpoint, AbstractJsonLexerKt.COMMA, sb, "region="), this.region, AbstractJsonLexerKt.COMMA, sb, "useDualStack=");
        sbM.append(this.useDualStack);
        sbM.append(AbstractJsonLexerKt.COMMA);
        sb.append(sbM.toString());
        sb.append("useFips=" + this.useFips + ')');
        return sb.toString();
    }
}

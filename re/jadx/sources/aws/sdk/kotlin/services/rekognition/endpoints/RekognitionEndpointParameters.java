package aws.sdk.kotlin.services.rekognition.endpoints;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import k.Y$$ExternalSyntheticLambda19;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: RekognitionEndpointParameters.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class RekognitionEndpointParameters {
    public static final Companion Companion = new Companion(0);
    public final String endpoint;
    public final String region;
    public final Boolean useDualStack;
    public final Boolean useFips;

    /* JADX INFO: compiled from: RekognitionEndpointParameters.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/endpoints/RekognitionEndpointParameters$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    /* JADX INFO: compiled from: RekognitionEndpointParameters.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/endpoints/RekognitionEndpointParameters$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public RekognitionEndpointParameters(Builder builder) {
        this.endpoint = builder.endpoint;
        this.region = builder.region;
        this.useDualStack = builder.useDualStack;
        this.useFips = builder.useFips;
    }

    public static RekognitionEndpointParameters copy$default(RekognitionEndpointParameters rekognitionEndpointParameters, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Y$$ExternalSyntheticLambda19(1);
        }
        rekognitionEndpointParameters.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder();
        builder.endpoint = rekognitionEndpointParameters.endpoint;
        builder.region = rekognitionEndpointParameters.region;
        builder.useDualStack = rekognitionEndpointParameters.useDualStack;
        builder.useFips = rekognitionEndpointParameters.useFips;
        block.invoke(builder);
        return new RekognitionEndpointParameters(builder);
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
        if (!(obj instanceof RekognitionEndpointParameters)) {
            return false;
        }
        RekognitionEndpointParameters rekognitionEndpointParameters = (RekognitionEndpointParameters) obj;
        return Intrinsics.areEqual(this.endpoint, rekognitionEndpointParameters.endpoint) && Intrinsics.areEqual(this.region, rekognitionEndpointParameters.region) && Intrinsics.areEqual(this.useDualStack, rekognitionEndpointParameters.useDualStack) && Intrinsics.areEqual(this.useFips, rekognitionEndpointParameters.useFips);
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
        StringBuilder sb = new StringBuilder("RekognitionEndpointParameters(");
        StringBuilder sbM = Util$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("endpoint="), this.endpoint, AbstractJsonLexerKt.COMMA, sb, "region="), this.region, AbstractJsonLexerKt.COMMA, sb, "useDualStack=");
        sbM.append(this.useDualStack);
        sbM.append(AbstractJsonLexerKt.COMMA);
        sb.append(sbM.toString());
        sb.append("useFips=" + this.useFips + ')');
        return sb.toString();
    }
}

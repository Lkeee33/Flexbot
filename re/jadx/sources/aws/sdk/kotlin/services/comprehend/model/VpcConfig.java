package aws.sdk.kotlin.services.comprehend.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: VpcConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class VpcConfig {
    public static final Companion Companion = new Companion(0);
    public final List<String> securityGroupIds;
    public final List<String> subnets;

    /* JADX INFO: compiled from: VpcConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/VpcConfig$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public List<String> securityGroupIds;
        public List<String> subnets;
    }

    /* JADX INFO: compiled from: VpcConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/VpcConfig$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public VpcConfig(Builder builder) {
        List<String> list = builder.securityGroupIds;
        if (list == null) {
            throw new IllegalArgumentException("A non-null value must be provided for securityGroupIds");
        }
        this.securityGroupIds = list;
        List<String> list2 = builder.subnets;
        if (list2 == null) {
            throw new IllegalArgumentException("A non-null value must be provided for subnets");
        }
        this.subnets = list2;
    }

    public static VpcConfig copy$default(VpcConfig x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.VpcConfig$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(VpcConfig.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.securityGroupIds = x2.securityGroupIds;
        builder.subnets = x2.subnets;
        block.invoke(builder);
        return new VpcConfig(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || VpcConfig.class != obj.getClass()) {
            return false;
        }
        VpcConfig vpcConfig = (VpcConfig) obj;
        return Intrinsics.areEqual(this.securityGroupIds, vpcConfig.securityGroupIds) && Intrinsics.areEqual(this.subnets, vpcConfig.subnets);
    }

    public final int hashCode() {
        return this.subnets.hashCode() + (this.securityGroupIds.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VpcConfig(");
        sb.append("securityGroupIds=" + this.securityGroupIds + AbstractJsonLexerKt.COMMA);
        StringBuilder sb2 = new StringBuilder("subnets=");
        sb2.append(this.subnets);
        sb.append(sb2.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

package aws.sdk.kotlin.runtime.auth.credentials.internal.sts.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PolicyDescriptorType.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class PolicyDescriptorType {
    public static final Companion Companion = new Companion(0);
    public final String arn;

    /* JADX INFO: compiled from: PolicyDescriptorType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sts/model/PolicyDescriptorType$Builder;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String arn;
    }

    /* JADX INFO: compiled from: PolicyDescriptorType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sts/model/PolicyDescriptorType$Companion;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public PolicyDescriptorType(Builder builder) {
        this.arn = builder.arn;
    }

    public static PolicyDescriptorType copy$default(PolicyDescriptorType x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.runtime.auth.credentials.internal.sts.model.PolicyDescriptorType$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(PolicyDescriptorType.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.arn = x2.arn;
        block.invoke(builder);
        return new PolicyDescriptorType(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && PolicyDescriptorType.class == obj.getClass() && Intrinsics.areEqual(this.arn, ((PolicyDescriptorType) obj).arn);
    }

    public final int hashCode() {
        String str = this.arn;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return SVGParser$$ExternalSyntheticOutline0.m(new StringBuilder("arn="), this.arn, new StringBuilder("PolicyDescriptorType("), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

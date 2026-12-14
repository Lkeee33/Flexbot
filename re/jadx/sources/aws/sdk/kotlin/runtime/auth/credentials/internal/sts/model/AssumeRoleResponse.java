package aws.sdk.kotlin.runtime.auth.credentials.internal.sts.model;

import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: AssumeRoleResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AssumeRoleResponse {
    public static final Companion Companion = new Companion(0);
    public final AssumedRoleUser assumedRoleUser;
    public final Credentials credentials;
    public final Integer packedPolicySize;
    public final String sourceIdentity;

    /* JADX INFO: compiled from: AssumeRoleResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sts/model/AssumeRoleResponse$Builder;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public AssumedRoleUser assumedRoleUser;
        public Credentials credentials;
        public Integer packedPolicySize;
        public String sourceIdentity;
    }

    /* JADX INFO: compiled from: AssumeRoleResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sts/model/AssumeRoleResponse$Companion;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public AssumeRoleResponse(Builder builder) {
        this.assumedRoleUser = builder.assumedRoleUser;
        this.credentials = builder.credentials;
        this.packedPolicySize = builder.packedPolicySize;
        this.sourceIdentity = builder.sourceIdentity;
    }

    public static AssumeRoleResponse copy$default(AssumeRoleResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.runtime.auth.credentials.internal.sts.model.AssumeRoleResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(AssumeRoleResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.assumedRoleUser = x2.assumedRoleUser;
        builder.credentials = x2.credentials;
        builder.packedPolicySize = x2.packedPolicySize;
        builder.sourceIdentity = x2.sourceIdentity;
        block.invoke(builder);
        return new AssumeRoleResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AssumeRoleResponse.class != obj.getClass()) {
            return false;
        }
        AssumeRoleResponse assumeRoleResponse = (AssumeRoleResponse) obj;
        return Intrinsics.areEqual(this.assumedRoleUser, assumeRoleResponse.assumedRoleUser) && Intrinsics.areEqual(this.credentials, assumeRoleResponse.credentials) && Intrinsics.areEqual(this.packedPolicySize, assumeRoleResponse.packedPolicySize) && Intrinsics.areEqual(this.sourceIdentity, assumeRoleResponse.sourceIdentity);
    }

    public final int hashCode() {
        AssumedRoleUser assumedRoleUser = this.assumedRoleUser;
        int iHashCode = (assumedRoleUser != null ? assumedRoleUser.hashCode() : 0) * 31;
        Credentials credentials = this.credentials;
        int iHashCode2 = (iHashCode + (credentials != null ? credentials.hashCode() : 0)) * 31;
        Integer num = this.packedPolicySize;
        int iIntValue = (iHashCode2 + (num != null ? num.intValue() : 0)) * 31;
        String str = this.sourceIdentity;
        return iIntValue + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AssumeRoleResponse(");
        sb.append("assumedRoleUser=" + this.assumedRoleUser + AbstractJsonLexerKt.COMMA);
        sb.append("credentials=" + this.credentials + AbstractJsonLexerKt.COMMA);
        return SVGParser$$ExternalSyntheticOutline0.m(MotionLayout$$ExternalSyntheticOutline0.m(new StringBuilder("packedPolicySize="), this.packedPolicySize, AbstractJsonLexerKt.COMMA, sb, "sourceIdentity="), this.sourceIdentity, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

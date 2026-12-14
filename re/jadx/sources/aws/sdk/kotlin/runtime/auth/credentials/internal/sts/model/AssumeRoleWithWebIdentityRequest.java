package aws.sdk.kotlin.runtime.auth.credentials.internal.sts.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: AssumeRoleWithWebIdentityRequest.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AssumeRoleWithWebIdentityRequest {
    public static final Companion Companion = new Companion(0);
    public final Integer durationSeconds;
    public final List<PolicyDescriptorType> policyArns;
    public final String roleArn;
    public final String roleSessionName;
    public final String webIdentityToken;

    /* JADX INFO: compiled from: AssumeRoleWithWebIdentityRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sts/model/AssumeRoleWithWebIdentityRequest$Builder;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Integer durationSeconds;
        public List<PolicyDescriptorType> policyArns;
        public String roleArn;
        public String roleSessionName;
        public String webIdentityToken;
    }

    /* JADX INFO: compiled from: AssumeRoleWithWebIdentityRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sts/model/AssumeRoleWithWebIdentityRequest$Companion;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public AssumeRoleWithWebIdentityRequest(Builder builder) {
        this.durationSeconds = builder.durationSeconds;
        this.policyArns = builder.policyArns;
        this.roleArn = builder.roleArn;
        this.roleSessionName = builder.roleSessionName;
        this.webIdentityToken = builder.webIdentityToken;
    }

    public static AssumeRoleWithWebIdentityRequest copy$default(AssumeRoleWithWebIdentityRequest x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.runtime.auth.credentials.internal.sts.model.AssumeRoleWithWebIdentityRequest$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(AssumeRoleWithWebIdentityRequest.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.durationSeconds = x2.durationSeconds;
        builder.policyArns = x2.policyArns;
        builder.roleArn = x2.roleArn;
        builder.roleSessionName = x2.roleSessionName;
        builder.webIdentityToken = x2.webIdentityToken;
        block.invoke(builder);
        return new AssumeRoleWithWebIdentityRequest(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AssumeRoleWithWebIdentityRequest.class != obj.getClass()) {
            return false;
        }
        AssumeRoleWithWebIdentityRequest assumeRoleWithWebIdentityRequest = (AssumeRoleWithWebIdentityRequest) obj;
        return Intrinsics.areEqual(this.durationSeconds, assumeRoleWithWebIdentityRequest.durationSeconds) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.policyArns, assumeRoleWithWebIdentityRequest.policyArns) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.roleArn, assumeRoleWithWebIdentityRequest.roleArn) && Intrinsics.areEqual(this.roleSessionName, assumeRoleWithWebIdentityRequest.roleSessionName) && Intrinsics.areEqual(this.webIdentityToken, assumeRoleWithWebIdentityRequest.webIdentityToken);
    }

    public final int hashCode() {
        Integer num = this.durationSeconds;
        int iIntValue = (num != null ? num.intValue() : 0) * 961;
        List<PolicyDescriptorType> list = this.policyArns;
        int iHashCode = (iIntValue + (list != null ? list.hashCode() : 0)) * 961;
        String str = this.roleArn;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.roleSessionName;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.webIdentityToken;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AssumeRoleWithWebIdentityRequest(");
        sb.append("durationSeconds=" + this.durationSeconds + AbstractJsonLexerKt.COMMA);
        sb.append("policy=null,");
        sb.append("policyArns=" + this.policyArns + AbstractJsonLexerKt.COMMA);
        sb.append("providerId=null,");
        StringBuilder sbM = Util$$ExternalSyntheticOutline0.m(new StringBuilder("roleArn="), this.roleArn, AbstractJsonLexerKt.COMMA, sb, "roleSessionName=");
        sbM.append(this.roleSessionName);
        sbM.append(AbstractJsonLexerKt.COMMA);
        sb.append(sbM.toString());
        sb.append("webIdentityToken=*** Sensitive Data Redacted ***)");
        return sb.toString();
    }
}

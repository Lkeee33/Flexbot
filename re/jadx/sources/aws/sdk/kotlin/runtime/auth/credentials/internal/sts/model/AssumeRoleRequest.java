package aws.sdk.kotlin.runtime.auth.credentials.internal.sts.model;

import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: AssumeRoleRequest.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AssumeRoleRequest {
    public static final Companion Companion = new Companion(0);
    public final Integer durationSeconds;
    public final String externalId;
    public final ArrayList policyArns;
    public final String roleArn;
    public final String roleSessionName;
    public final ArrayList tags;

    /* JADX INFO: compiled from: AssumeRoleRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sts/model/AssumeRoleRequest$Builder;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Integer durationSeconds;
        public String externalId;
        public ArrayList policyArns;
        public String roleArn;
        public String roleSessionName;
        public ArrayList tags;
    }

    /* JADX INFO: compiled from: AssumeRoleRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sts/model/AssumeRoleRequest$Companion;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public AssumeRoleRequest(Builder builder) {
        this.durationSeconds = builder.durationSeconds;
        this.externalId = builder.externalId;
        this.policyArns = builder.policyArns;
        this.roleArn = builder.roleArn;
        this.roleSessionName = builder.roleSessionName;
        this.tags = builder.tags;
    }

    public static AssumeRoleRequest copy$default(AssumeRoleRequest x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.runtime.auth.credentials.internal.sts.model.AssumeRoleRequest$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(AssumeRoleRequest.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.durationSeconds = x2.durationSeconds;
        builder.externalId = x2.externalId;
        builder.policyArns = x2.policyArns;
        builder.roleArn = x2.roleArn;
        builder.roleSessionName = x2.roleSessionName;
        builder.tags = x2.tags;
        block.invoke(builder);
        return new AssumeRoleRequest(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AssumeRoleRequest.class != obj.getClass()) {
            return false;
        }
        AssumeRoleRequest assumeRoleRequest = (AssumeRoleRequest) obj;
        return Intrinsics.areEqual(this.durationSeconds, assumeRoleRequest.durationSeconds) && Intrinsics.areEqual(this.externalId, assumeRoleRequest.externalId) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.policyArns, assumeRoleRequest.policyArns) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.roleArn, assumeRoleRequest.roleArn) && Intrinsics.areEqual(this.roleSessionName, assumeRoleRequest.roleSessionName) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.tags, assumeRoleRequest.tags) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        Integer num = this.durationSeconds;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        String str = this.externalId;
        int iHashCode = (iIntValue + (str != null ? str.hashCode() : 0)) * 961;
        ArrayList arrayList = this.policyArns;
        int iHashCode2 = (iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 961;
        String str2 = this.roleArn;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.roleSessionName;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 29791;
        ArrayList arrayList2 = this.tags;
        return (iHashCode4 + (arrayList2 != null ? arrayList2.hashCode() : 0)) * 961;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AssumeRoleRequest(");
        StringBuilder sbM = MotionLayout$$ExternalSyntheticOutline0.m(new StringBuilder("durationSeconds="), this.durationSeconds, AbstractJsonLexerKt.COMMA, sb, "externalId=");
        sbM.append(this.externalId);
        sbM.append(AbstractJsonLexerKt.COMMA);
        sb.append(sbM.toString());
        sb.append("policy=null,");
        sb.append("policyArns=" + this.policyArns + AbstractJsonLexerKt.COMMA);
        sb.append("providedContexts=null,");
        StringBuilder sbM2 = Util$$ExternalSyntheticOutline0.m(new StringBuilder("roleArn="), this.roleArn, AbstractJsonLexerKt.COMMA, sb, "roleSessionName=");
        sbM2.append(this.roleSessionName);
        sbM2.append(AbstractJsonLexerKt.COMMA);
        sb.append(sbM2.toString());
        sb.append("serialNumber=null,sourceIdentity=null,");
        sb.append("tags=" + this.tags + AbstractJsonLexerKt.COMMA);
        sb.append("tokenCode=null,transitiveTagKeys=null)");
        return sb.toString();
    }
}

package aws.sdk.kotlin.runtime.auth.credentials.internal.sso.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetRoleCredentialsResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class GetRoleCredentialsResponse {
    public static final Companion Companion = new Companion(0);
    public final RoleCredentials roleCredentials;

    /* JADX INFO: compiled from: GetRoleCredentialsResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sso/model/GetRoleCredentialsResponse$Builder;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public RoleCredentials roleCredentials;
    }

    /* JADX INFO: compiled from: GetRoleCredentialsResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sso/model/GetRoleCredentialsResponse$Companion;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public GetRoleCredentialsResponse(Builder builder) {
        this.roleCredentials = builder.roleCredentials;
    }

    public static GetRoleCredentialsResponse copy$default(GetRoleCredentialsResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.runtime.auth.credentials.internal.sso.model.GetRoleCredentialsResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(GetRoleCredentialsResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.roleCredentials = x2.roleCredentials;
        block.invoke(builder);
        return new GetRoleCredentialsResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && GetRoleCredentialsResponse.class == obj.getClass() && Intrinsics.areEqual(this.roleCredentials, ((GetRoleCredentialsResponse) obj).roleCredentials);
    }

    public final int hashCode() {
        RoleCredentials roleCredentials = this.roleCredentials;
        if (roleCredentials != null) {
            return roleCredentials.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GetRoleCredentialsResponse(");
        sb.append("roleCredentials=" + this.roleCredentials);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

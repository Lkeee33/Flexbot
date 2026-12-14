package aws.sdk.kotlin.runtime.auth.credentials.internal.sso.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: GetRoleCredentialsRequest.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class GetRoleCredentialsRequest {
    public static final Companion Companion = new Companion(0);
    public final String accessToken;
    public final String accountId;
    public final String roleName;

    /* JADX INFO: compiled from: GetRoleCredentialsRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sso/model/GetRoleCredentialsRequest$Builder;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String accessToken;
        public String accountId;
        public String roleName;
    }

    /* JADX INFO: compiled from: GetRoleCredentialsRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sso/model/GetRoleCredentialsRequest$Companion;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public GetRoleCredentialsRequest(Builder builder) {
        this.accessToken = builder.accessToken;
        this.accountId = builder.accountId;
        this.roleName = builder.roleName;
    }

    public static GetRoleCredentialsRequest copy$default(GetRoleCredentialsRequest x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.runtime.auth.credentials.internal.sso.model.GetRoleCredentialsRequest$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(GetRoleCredentialsRequest.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.accessToken = x2.accessToken;
        builder.accountId = x2.accountId;
        builder.roleName = x2.roleName;
        block.invoke(builder);
        return new GetRoleCredentialsRequest(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || GetRoleCredentialsRequest.class != obj.getClass()) {
            return false;
        }
        GetRoleCredentialsRequest getRoleCredentialsRequest = (GetRoleCredentialsRequest) obj;
        return Intrinsics.areEqual(this.accessToken, getRoleCredentialsRequest.accessToken) && Intrinsics.areEqual(this.accountId, getRoleCredentialsRequest.accountId) && Intrinsics.areEqual(this.roleName, getRoleCredentialsRequest.roleName);
    }

    public final int hashCode() {
        String str = this.accessToken;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.accountId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.roleName;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GetRoleCredentialsRequest(accessToken=*** Sensitive Data Redacted ***,");
        return SVGParser$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("accountId="), this.accountId, AbstractJsonLexerKt.COMMA, sb, "roleName="), this.roleName, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

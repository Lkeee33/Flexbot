package aws.sdk.kotlin.runtime.auth.credentials.internal.ssooidc.model;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: CreateTokenRequest.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class CreateTokenRequest {
    public static final Companion Companion = new Companion(0);
    public final String clientId;
    public final String clientSecret;
    public final String grantType;
    public final String refreshToken;

    /* JADX INFO: compiled from: CreateTokenRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/ssooidc/model/CreateTokenRequest$Builder;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String clientId;
        public String clientSecret;
        public String grantType;
        public String refreshToken;
    }

    /* JADX INFO: compiled from: CreateTokenRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/ssooidc/model/CreateTokenRequest$Companion;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public CreateTokenRequest(Builder builder) {
        this.clientId = builder.clientId;
        this.clientSecret = builder.clientSecret;
        this.grantType = builder.grantType;
        this.refreshToken = builder.refreshToken;
    }

    public static CreateTokenRequest copy$default(CreateTokenRequest x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.runtime.auth.credentials.internal.ssooidc.model.CreateTokenRequest$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(CreateTokenRequest.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.clientId = x2.clientId;
        builder.clientSecret = x2.clientSecret;
        builder.grantType = x2.grantType;
        builder.refreshToken = x2.refreshToken;
        block.invoke(builder);
        return new CreateTokenRequest(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CreateTokenRequest.class != obj.getClass()) {
            return false;
        }
        CreateTokenRequest createTokenRequest = (CreateTokenRequest) obj;
        return Intrinsics.areEqual(this.clientId, createTokenRequest.clientId) && Intrinsics.areEqual(this.clientSecret, createTokenRequest.clientSecret) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.grantType, createTokenRequest.grantType) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.refreshToken, createTokenRequest.refreshToken) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        String str = this.clientId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.clientSecret;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 923521;
        String str3 = this.grantType;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 961;
        String str4 = this.refreshToken;
        return (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreateTokenRequest(");
        sb.append("clientId=" + this.clientId + AbstractJsonLexerKt.COMMA);
        sb.append("clientSecret=*** Sensitive Data Redacted ***,code=null,codeVerifier=*** Sensitive Data Redacted ***,deviceCode=null,");
        sb.append("grantType=" + this.grantType + AbstractJsonLexerKt.COMMA);
        sb.append("redirectUri=null,refreshToken=*** Sensitive Data Redacted ***,scope=null)");
        return sb.toString();
    }
}

package aws.sdk.kotlin.runtime.auth.credentials.internal.ssooidc.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: CreateTokenResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class CreateTokenResponse {
    public static final Companion Companion = new Companion(0);
    public final String accessToken;
    public final int expiresIn;
    public final String idToken;
    public final String refreshToken;
    public final String tokenType;

    /* JADX INFO: compiled from: CreateTokenResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/ssooidc/model/CreateTokenResponse$Builder;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String accessToken;
        public int expiresIn;
        public String idToken;
        public String refreshToken;
        public String tokenType;
    }

    /* JADX INFO: compiled from: CreateTokenResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/ssooidc/model/CreateTokenResponse$Companion;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public CreateTokenResponse(Builder builder) {
        this.accessToken = builder.accessToken;
        this.expiresIn = builder.expiresIn;
        this.idToken = builder.idToken;
        this.refreshToken = builder.refreshToken;
        this.tokenType = builder.tokenType;
    }

    public static CreateTokenResponse copy$default(CreateTokenResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.runtime.auth.credentials.internal.ssooidc.model.CreateTokenResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(CreateTokenResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.accessToken = x2.accessToken;
        builder.expiresIn = x2.expiresIn;
        builder.idToken = x2.idToken;
        builder.refreshToken = x2.refreshToken;
        builder.tokenType = x2.tokenType;
        block.invoke(builder);
        return new CreateTokenResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CreateTokenResponse.class != obj.getClass()) {
            return false;
        }
        CreateTokenResponse createTokenResponse = (CreateTokenResponse) obj;
        return Intrinsics.areEqual(this.accessToken, createTokenResponse.accessToken) && this.expiresIn == createTokenResponse.expiresIn && Intrinsics.areEqual(this.idToken, createTokenResponse.idToken) && Intrinsics.areEqual(this.refreshToken, createTokenResponse.refreshToken) && Intrinsics.areEqual(this.tokenType, createTokenResponse.tokenType);
    }

    public final int hashCode() {
        String str = this.accessToken;
        int iHashCode = (((str != null ? str.hashCode() : 0) * 31) + this.expiresIn) * 31;
        String str2 = this.idToken;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.refreshToken;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.tokenType;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreateTokenResponse(accessToken=*** Sensitive Data Redacted ***,");
        sb.append("expiresIn=" + this.expiresIn + AbstractJsonLexerKt.COMMA);
        sb.append("idToken=*** Sensitive Data Redacted ***,refreshToken=*** Sensitive Data Redacted ***,");
        return SVGParser$$ExternalSyntheticOutline0.m(new StringBuilder("tokenType="), this.tokenType, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

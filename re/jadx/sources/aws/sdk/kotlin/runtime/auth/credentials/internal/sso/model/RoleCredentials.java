package aws.sdk.kotlin.runtime.auth.credentials.internal.sso.model;

import a.F$$ExternalSyntheticOutline1;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: RoleCredentials.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class RoleCredentials {
    public static final Companion Companion = new Companion(0);
    public final String accessKeyId;
    public final long expiration;
    public final String secretAccessKey;
    public final String sessionToken;

    /* JADX INFO: compiled from: RoleCredentials.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sso/model/RoleCredentials$Builder;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String accessKeyId;
        public long expiration;
        public String secretAccessKey;
        public String sessionToken;
    }

    /* JADX INFO: compiled from: RoleCredentials.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sso/model/RoleCredentials$Companion;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public RoleCredentials(Builder builder) {
        this.accessKeyId = builder.accessKeyId;
        this.expiration = builder.expiration;
        this.secretAccessKey = builder.secretAccessKey;
        this.sessionToken = builder.sessionToken;
    }

    public static RoleCredentials copy$default(RoleCredentials x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.runtime.auth.credentials.internal.sso.model.RoleCredentials$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(RoleCredentials.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.accessKeyId = x2.accessKeyId;
        builder.expiration = x2.expiration;
        builder.secretAccessKey = x2.secretAccessKey;
        builder.sessionToken = x2.sessionToken;
        block.invoke(builder);
        return new RoleCredentials(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RoleCredentials.class != obj.getClass()) {
            return false;
        }
        RoleCredentials roleCredentials = (RoleCredentials) obj;
        return Intrinsics.areEqual(this.accessKeyId, roleCredentials.accessKeyId) && this.expiration == roleCredentials.expiration && Intrinsics.areEqual(this.secretAccessKey, roleCredentials.secretAccessKey) && Intrinsics.areEqual(this.sessionToken, roleCredentials.sessionToken);
    }

    public final int hashCode() {
        String str = this.accessKeyId;
        int iM = F$$ExternalSyntheticOutline1.m((str != null ? str.hashCode() : 0) * 31, 31, this.expiration);
        String str2 = this.secretAccessKey;
        int iHashCode = (iM + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.sessionToken;
        return iHashCode + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoleCredentials(");
        StringBuilder sbM = Util$$ExternalSyntheticOutline0.m(new StringBuilder("accessKeyId="), this.accessKeyId, AbstractJsonLexerKt.COMMA, sb, "expiration=");
        sbM.append(this.expiration);
        sbM.append(AbstractJsonLexerKt.COMMA);
        sb.append(sbM.toString());
        sb.append("secretAccessKey=*** Sensitive Data Redacted ***,sessionToken=*** Sensitive Data Redacted ***)");
        return sb.toString();
    }
}

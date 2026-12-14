package aws.sdk.kotlin.runtime.auth.credentials.internal.sts.model;

import a.c$$ExternalSyntheticOutline0;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import aws.smithy.kotlin.runtime.time.Instant;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: Credentials.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Credentials {
    public static final Companion Companion = new Companion(0);
    public final String accessKeyId;
    public final Instant expiration;
    public final String secretAccessKey;
    public final String sessionToken;

    /* JADX INFO: compiled from: Credentials.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sts/model/Credentials$Builder;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String accessKeyId;
        public Instant expiration;
        public String secretAccessKey;
        public String sessionToken;
    }

    /* JADX INFO: compiled from: Credentials.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sts/model/Credentials$Companion;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public Credentials(Builder builder) {
        String str = builder.accessKeyId;
        if (str == null) {
            throw new IllegalArgumentException("A non-null value must be provided for accessKeyId");
        }
        this.accessKeyId = str;
        Instant instant = builder.expiration;
        if (instant == null) {
            throw new IllegalArgumentException("A non-null value must be provided for expiration");
        }
        this.expiration = instant;
        String str2 = builder.secretAccessKey;
        if (str2 == null) {
            throw new IllegalArgumentException("A non-null value must be provided for secretAccessKey");
        }
        this.secretAccessKey = str2;
        String str3 = builder.sessionToken;
        if (str3 == null) {
            throw new IllegalArgumentException("A non-null value must be provided for sessionToken");
        }
        this.sessionToken = str3;
    }

    public static Credentials copy$default(Credentials x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.runtime.auth.credentials.internal.sts.model.Credentials$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Credentials.Builder builder) {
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
        return new Credentials(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Credentials.class != obj.getClass()) {
            return false;
        }
        Credentials credentials = (Credentials) obj;
        return Intrinsics.areEqual(this.accessKeyId, credentials.accessKeyId) && Intrinsics.areEqual(this.expiration, credentials.expiration) && Intrinsics.areEqual(this.secretAccessKey, credentials.secretAccessKey) && Intrinsics.areEqual(this.sessionToken, credentials.sessionToken);
    }

    public final int hashCode() {
        return this.sessionToken.hashCode() + c$$ExternalSyntheticOutline0.m((this.expiration.value.hashCode() + (this.accessKeyId.hashCode() * 31)) * 31, 31, this.secretAccessKey);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Credentials(");
        StringBuilder sbM = Util$$ExternalSyntheticOutline0.m(new StringBuilder("accessKeyId="), this.accessKeyId, AbstractJsonLexerKt.COMMA, sb, "expiration=");
        sbM.append(this.expiration);
        sbM.append(AbstractJsonLexerKt.COMMA);
        sb.append(sbM.toString());
        sb.append("secretAccessKey=*** Sensitive Data Redacted ***,");
        return SVGParser$$ExternalSyntheticOutline0.m(new StringBuilder("sessionToken="), this.sessionToken, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

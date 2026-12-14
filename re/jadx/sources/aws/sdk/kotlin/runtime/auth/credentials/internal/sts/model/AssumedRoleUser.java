package aws.sdk.kotlin.runtime.auth.credentials.internal.sts.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: AssumedRoleUser.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AssumedRoleUser {
    public static final Companion Companion = new Companion(0);
    public final String arn;
    public final String assumedRoleId;

    /* JADX INFO: compiled from: AssumedRoleUser.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sts/model/AssumedRoleUser$Builder;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String arn;
        public String assumedRoleId;
    }

    /* JADX INFO: compiled from: AssumedRoleUser.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sts/model/AssumedRoleUser$Companion;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public AssumedRoleUser(Builder builder) {
        String str = builder.arn;
        if (str == null) {
            throw new IllegalArgumentException("A non-null value must be provided for arn");
        }
        this.arn = str;
        String str2 = builder.assumedRoleId;
        if (str2 == null) {
            throw new IllegalArgumentException("A non-null value must be provided for assumedRoleId");
        }
        this.assumedRoleId = str2;
    }

    public static AssumedRoleUser copy$default(AssumedRoleUser x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.runtime.auth.credentials.internal.sts.model.AssumedRoleUser$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(AssumedRoleUser.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.arn = x2.arn;
        builder.assumedRoleId = x2.assumedRoleId;
        block.invoke(builder);
        return new AssumedRoleUser(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AssumedRoleUser.class != obj.getClass()) {
            return false;
        }
        AssumedRoleUser assumedRoleUser = (AssumedRoleUser) obj;
        return Intrinsics.areEqual(this.arn, assumedRoleUser.arn) && Intrinsics.areEqual(this.assumedRoleId, assumedRoleUser.assumedRoleId);
    }

    public final int hashCode() {
        return this.assumedRoleId.hashCode() + (this.arn.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AssumedRoleUser(");
        return SVGParser$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("arn="), this.arn, AbstractJsonLexerKt.COMMA, sb, "assumedRoleId="), this.assumedRoleId, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

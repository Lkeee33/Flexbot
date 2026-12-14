package aws.sdk.kotlin.services.translate.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: EncryptionKey.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class EncryptionKey {
    public static final Companion Companion = new Companion(0);
    public final String id;
    public final EncryptionKeyType type;

    /* JADX INFO: compiled from: EncryptionKey.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/model/EncryptionKey$Builder;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String id;
        public EncryptionKeyType type;
    }

    /* JADX INFO: compiled from: EncryptionKey.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/model/EncryptionKey$Companion;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public EncryptionKey(Builder builder) {
        String str = builder.id;
        if (str == null) {
            throw new IllegalArgumentException("A non-null value must be provided for id");
        }
        this.id = str;
        EncryptionKeyType encryptionKeyType = builder.type;
        if (encryptionKeyType == null) {
            throw new IllegalArgumentException("A non-null value must be provided for type");
        }
        this.type = encryptionKeyType;
    }

    public static EncryptionKey copy$default(EncryptionKey x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.translate.model.EncryptionKey$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(EncryptionKey.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.id = x2.id;
        builder.type = x2.type;
        block.invoke(builder);
        return new EncryptionKey(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || EncryptionKey.class != obj.getClass()) {
            return false;
        }
        EncryptionKey encryptionKey = (EncryptionKey) obj;
        return Intrinsics.areEqual(this.id, encryptionKey.id) && Intrinsics.areEqual(this.type, encryptionKey.type);
    }

    public final int hashCode() {
        return this.type.hashCode() + (this.id.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EncryptionKey(");
        StringBuilder sbM = Util$$ExternalSyntheticOutline0.m(new StringBuilder("id="), this.id, AbstractJsonLexerKt.COMMA, sb, "type=");
        sbM.append(this.type);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

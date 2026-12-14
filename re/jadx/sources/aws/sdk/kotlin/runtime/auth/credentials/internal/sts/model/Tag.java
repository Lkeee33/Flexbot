package aws.sdk.kotlin.runtime.auth.credentials.internal.sts.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: Tag.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Tag {
    public static final Companion Companion = new Companion(0);
    public final String key;
    public final String value;

    /* JADX INFO: compiled from: Tag.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sts/model/Tag$Builder;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String key;
        public String value;
    }

    /* JADX INFO: compiled from: Tag.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/internal/sts/model/Tag$Companion;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public Tag(Builder builder) {
        String str = builder.key;
        if (str == null) {
            throw new IllegalArgumentException("A non-null value must be provided for key");
        }
        this.key = str;
        String str2 = builder.value;
        if (str2 == null) {
            throw new IllegalArgumentException("A non-null value must be provided for value");
        }
        this.value = str2;
    }

    public static Tag copy$default(Tag x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.runtime.auth.credentials.internal.sts.model.Tag$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Tag.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.key = x2.key;
        builder.value = x2.value;
        block.invoke(builder);
        return new Tag(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Tag.class != obj.getClass()) {
            return false;
        }
        Tag tag = (Tag) obj;
        return Intrinsics.areEqual(this.key, tag.key) && Intrinsics.areEqual(this.value, tag.value);
    }

    public final int hashCode() {
        return this.value.hashCode() + (this.key.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Tag(");
        return SVGParser$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("key="), this.key, AbstractJsonLexerKt.COMMA, sb, "value="), this.value, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

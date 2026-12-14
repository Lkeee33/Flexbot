package aws.sdk.kotlin.services.polly.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Lexicon.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Lexicon {
    public static final Companion Companion = new Companion(0);
    public final String content;
    public final String name;

    /* JADX INFO: compiled from: Lexicon.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/polly/model/Lexicon$Builder;", "", "<init>", "()V", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String content;
        public String name;
    }

    /* JADX INFO: compiled from: Lexicon.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/polly/model/Lexicon$Companion;", "", "<init>", "()V", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public Lexicon(Builder builder) {
        this.content = builder.content;
        this.name = builder.name;
    }

    public static Lexicon copy$default(Lexicon x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.polly.model.Lexicon$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Lexicon.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.content = x2.content;
        builder.name = x2.name;
        block.invoke(builder);
        return new Lexicon(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Lexicon.class != obj.getClass()) {
            return false;
        }
        Lexicon lexicon = (Lexicon) obj;
        return Intrinsics.areEqual(this.content, lexicon.content) && Intrinsics.areEqual(this.name, lexicon.name);
    }

    public final int hashCode() {
        String str = this.content;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.name;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return SVGParser$$ExternalSyntheticOutline0.m(new StringBuilder("name="), this.name, new StringBuilder("Lexicon(content=*** Sensitive Data Redacted ***,"), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

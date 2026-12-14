package aws.sdk.kotlin.services.textract.model;

import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: Query.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Query {
    public static final Companion Companion = new Companion(0);
    public final String alias;
    public final ArrayList pages;
    public final String text;

    /* JADX INFO: compiled from: Query.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/textract/model/Query$Builder;", "", "<init>", "()V", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String alias;
        public ArrayList pages;
        public String text;
    }

    /* JADX INFO: compiled from: Query.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/textract/model/Query$Companion;", "", "<init>", "()V", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public Query(Builder builder) {
        this.alias = builder.alias;
        this.pages = builder.pages;
        String str = builder.text;
        if (str == null) {
            throw new IllegalArgumentException("A non-null value must be provided for text");
        }
        this.text = str;
    }

    public static Query copy$default(Query x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.textract.model.Query$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Query.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.alias = x2.alias;
        builder.pages = x2.pages;
        builder.text = x2.text;
        block.invoke(builder);
        return new Query(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Query.class != obj.getClass()) {
            return false;
        }
        Query query = (Query) obj;
        return Intrinsics.areEqual(this.alias, query.alias) && Intrinsics.areEqual(this.pages, query.pages) && Intrinsics.areEqual(this.text, query.text);
    }

    public final int hashCode() {
        String str = this.alias;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        ArrayList arrayList = this.pages;
        return this.text.hashCode() + ((iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Query(");
        return SVGParser$$ExternalSyntheticOutline0.m(ProduceFrameSignal$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("alias="), this.alias, AbstractJsonLexerKt.COMMA, sb, "pages="), this.pages, AbstractJsonLexerKt.COMMA, sb, "text="), this.text, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

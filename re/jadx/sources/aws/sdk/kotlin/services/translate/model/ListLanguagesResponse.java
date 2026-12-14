package aws.sdk.kotlin.services.translate.model;

import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ListLanguagesResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ListLanguagesResponse {
    public static final Companion Companion = new Companion(0);
    public final DisplayLanguageCode displayLanguageCode;
    public final ArrayList languages;
    public final String nextToken;

    /* JADX INFO: compiled from: ListLanguagesResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/model/ListLanguagesResponse$Builder;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public DisplayLanguageCode displayLanguageCode;
        public ArrayList languages;
        public String nextToken;
    }

    /* JADX INFO: compiled from: ListLanguagesResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/model/ListLanguagesResponse$Companion;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ListLanguagesResponse(Builder builder) {
        this.displayLanguageCode = builder.displayLanguageCode;
        this.languages = builder.languages;
        this.nextToken = builder.nextToken;
    }

    public static ListLanguagesResponse copy$default(ListLanguagesResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.translate.model.ListLanguagesResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(ListLanguagesResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.displayLanguageCode = x2.displayLanguageCode;
        builder.languages = x2.languages;
        builder.nextToken = x2.nextToken;
        block.invoke(builder);
        return new ListLanguagesResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ListLanguagesResponse.class != obj.getClass()) {
            return false;
        }
        ListLanguagesResponse listLanguagesResponse = (ListLanguagesResponse) obj;
        return Intrinsics.areEqual(this.displayLanguageCode, listLanguagesResponse.displayLanguageCode) && Intrinsics.areEqual(this.languages, listLanguagesResponse.languages) && Intrinsics.areEqual(this.nextToken, listLanguagesResponse.nextToken);
    }

    public final int hashCode() {
        DisplayLanguageCode displayLanguageCode = this.displayLanguageCode;
        int iHashCode = (displayLanguageCode != null ? displayLanguageCode.hashCode() : 0) * 31;
        ArrayList arrayList = this.languages;
        int iHashCode2 = (iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31;
        String str = this.nextToken;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListLanguagesResponse(");
        sb.append("displayLanguageCode=" + this.displayLanguageCode + AbstractJsonLexerKt.COMMA);
        return SVGParser$$ExternalSyntheticOutline0.m(ProduceFrameSignal$$ExternalSyntheticOutline0.m(new StringBuilder("languages="), this.languages, AbstractJsonLexerKt.COMMA, sb, "nextToken="), this.nextToken, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

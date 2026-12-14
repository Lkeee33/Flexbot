package aws.sdk.kotlin.services.polly.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import aws.sdk.kotlin.services.comprehend.model.DocumentReaderConfig$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ListSpeechSynthesisTasksResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ListSpeechSynthesisTasksResponse {
    public static final Companion Companion = new Companion(0);
    public final String nextToken;
    public final ArrayList synthesisTasks;

    /* JADX INFO: compiled from: ListSpeechSynthesisTasksResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/polly/model/ListSpeechSynthesisTasksResponse$Builder;", "", "<init>", "()V", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String nextToken;
        public ArrayList synthesisTasks;
    }

    /* JADX INFO: compiled from: ListSpeechSynthesisTasksResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/polly/model/ListSpeechSynthesisTasksResponse$Companion;", "", "<init>", "()V", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ListSpeechSynthesisTasksResponse(Builder builder) {
        this.nextToken = builder.nextToken;
        this.synthesisTasks = builder.synthesisTasks;
    }

    public static ListSpeechSynthesisTasksResponse copy$default(ListSpeechSynthesisTasksResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.polly.model.ListSpeechSynthesisTasksResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(ListSpeechSynthesisTasksResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.nextToken = x2.nextToken;
        builder.synthesisTasks = x2.synthesisTasks;
        block.invoke(builder);
        return new ListSpeechSynthesisTasksResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ListSpeechSynthesisTasksResponse.class != obj.getClass()) {
            return false;
        }
        ListSpeechSynthesisTasksResponse listSpeechSynthesisTasksResponse = (ListSpeechSynthesisTasksResponse) obj;
        return Intrinsics.areEqual(this.nextToken, listSpeechSynthesisTasksResponse.nextToken) && Intrinsics.areEqual(this.synthesisTasks, listSpeechSynthesisTasksResponse.synthesisTasks);
    }

    public final int hashCode() {
        String str = this.nextToken;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        ArrayList arrayList = this.synthesisTasks;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListSpeechSynthesisTasksResponse(");
        return DocumentReaderConfig$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("nextToken="), this.nextToken, AbstractJsonLexerKt.COMMA, sb, "synthesisTasks="), this.synthesisTasks, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

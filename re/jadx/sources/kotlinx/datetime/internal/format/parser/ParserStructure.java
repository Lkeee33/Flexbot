package kotlinx.datetime.internal.format.parser;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Parser.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ParserStructure<Output> {
    public final List<ParserStructure<Output>> followedBy;
    public final List<ParserOperation<Output>> operations;

    /* JADX WARN: Multi-variable type inference failed */
    public ParserStructure(List<? extends ParserOperation<? super Output>> operations, List<? extends ParserStructure<? super Output>> followedBy) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        Intrinsics.checkNotNullParameter(followedBy, "followedBy");
        this.operations = operations;
        this.followedBy = followedBy;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.operations, ", ", null, null, 0, null, null, 62, null));
        sb.append('(');
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', CollectionsKt___CollectionsKt.joinToString$default(this.followedBy, ";", null, null, 0, null, null, 62, null), sb);
    }
}

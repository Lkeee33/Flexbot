package aws.sdk.kotlin.services.translate.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import aws.sdk.kotlin.services.comprehend.model.DocumentReaderConfig$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: AppliedTerminology.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AppliedTerminology {
    public static final Companion Companion = new Companion(0);
    public final String name;
    public final ArrayList terms;

    /* JADX INFO: compiled from: AppliedTerminology.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/model/AppliedTerminology$Builder;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String name;
        public ArrayList terms;
    }

    /* JADX INFO: compiled from: AppliedTerminology.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/model/AppliedTerminology$Companion;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public AppliedTerminology(Builder builder) {
        this.name = builder.name;
        this.terms = builder.terms;
    }

    public static AppliedTerminology copy$default(AppliedTerminology x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.translate.model.AppliedTerminology$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(AppliedTerminology.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.name = x2.name;
        builder.terms = x2.terms;
        block.invoke(builder);
        return new AppliedTerminology(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AppliedTerminology.class != obj.getClass()) {
            return false;
        }
        AppliedTerminology appliedTerminology = (AppliedTerminology) obj;
        return Intrinsics.areEqual(this.name, appliedTerminology.name) && Intrinsics.areEqual(this.terms, appliedTerminology.terms);
    }

    public final int hashCode() {
        String str = this.name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        ArrayList arrayList = this.terms;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppliedTerminology(");
        return DocumentReaderConfig$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("name="), this.name, AbstractJsonLexerKt.COMMA, sb, "terms="), this.terms, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

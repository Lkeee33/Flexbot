package aws.sdk.kotlin.services.comprehend.model;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetectSyntaxResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DetectSyntaxResponse {
    public static final Companion Companion = new Companion(0);
    public final ArrayList syntaxTokens;

    /* JADX INFO: compiled from: DetectSyntaxResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DetectSyntaxResponse$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public ArrayList syntaxTokens;
    }

    /* JADX INFO: compiled from: DetectSyntaxResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DetectSyntaxResponse$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DetectSyntaxResponse(Builder builder) {
        this.syntaxTokens = builder.syntaxTokens;
    }

    public static DetectSyntaxResponse copy$default(DetectSyntaxResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.DetectSyntaxResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(DetectSyntaxResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.syntaxTokens = x2.syntaxTokens;
        block.invoke(builder);
        return new DetectSyntaxResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && DetectSyntaxResponse.class == obj.getClass() && Intrinsics.areEqual(this.syntaxTokens, ((DetectSyntaxResponse) obj).syntaxTokens);
    }

    public final int hashCode() {
        ArrayList arrayList = this.syntaxTokens;
        if (arrayList != null) {
            return arrayList.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "DetectSyntaxResponse(*** Sensitive Data Redacted ***)";
    }
}

package aws.sdk.kotlin.services.comprehend.model;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetectDominantLanguageResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DetectDominantLanguageResponse {
    public static final Companion Companion = new Companion(0);
    public final ArrayList languages;

    /* JADX INFO: compiled from: DetectDominantLanguageResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DetectDominantLanguageResponse$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public ArrayList languages;
    }

    /* JADX INFO: compiled from: DetectDominantLanguageResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DetectDominantLanguageResponse$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DetectDominantLanguageResponse(Builder builder) {
        this.languages = builder.languages;
    }

    public static DetectDominantLanguageResponse copy$default(DetectDominantLanguageResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.DetectDominantLanguageResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(DetectDominantLanguageResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.languages = x2.languages;
        block.invoke(builder);
        return new DetectDominantLanguageResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && DetectDominantLanguageResponse.class == obj.getClass() && Intrinsics.areEqual(this.languages, ((DetectDominantLanguageResponse) obj).languages);
    }

    public final int hashCode() {
        ArrayList arrayList = this.languages;
        if (arrayList != null) {
            return arrayList.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "DetectDominantLanguageResponse(*** Sensitive Data Redacted ***)";
    }
}

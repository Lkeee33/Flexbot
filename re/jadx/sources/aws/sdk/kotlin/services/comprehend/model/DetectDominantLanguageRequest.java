package aws.sdk.kotlin.services.comprehend.model;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetectDominantLanguageRequest.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DetectDominantLanguageRequest {
    public static final Companion Companion = new Companion(0);
    public final String text;

    /* JADX INFO: compiled from: DetectDominantLanguageRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DetectDominantLanguageRequest$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String text;
    }

    /* JADX INFO: compiled from: DetectDominantLanguageRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DetectDominantLanguageRequest$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DetectDominantLanguageRequest(Builder builder) {
        this.text = builder.text;
    }

    public static DetectDominantLanguageRequest copy$default(DetectDominantLanguageRequest x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.DetectDominantLanguageRequest$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(DetectDominantLanguageRequest.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.text = x2.text;
        block.invoke(builder);
        return new DetectDominantLanguageRequest(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && DetectDominantLanguageRequest.class == obj.getClass() && Intrinsics.areEqual(this.text, ((DetectDominantLanguageRequest) obj).text);
    }

    public final int hashCode() {
        String str = this.text;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "DetectDominantLanguageRequest(text=*** Sensitive Data Redacted ***)";
    }
}

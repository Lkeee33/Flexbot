package aws.sdk.kotlin.services.rekognition.model;

import aws.sdk.kotlin.services.comprehend.model.BoundingBox$$ExternalSyntheticOutline0;
import aws.sdk.kotlin.services.comprehend.model.DocumentReaderConfig$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: Instance.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Instance {
    public static final Companion Companion = new Companion(0);
    public final BoundingBox boundingBox;
    public final Float confidence;
    public final ArrayList dominantColors;

    /* JADX INFO: compiled from: Instance.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Instance$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public BoundingBox boundingBox;
        public Float confidence;
        public ArrayList dominantColors;
    }

    /* JADX INFO: compiled from: Instance.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Instance$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public Instance(Builder builder) {
        this.boundingBox = builder.boundingBox;
        this.confidence = builder.confidence;
        this.dominantColors = builder.dominantColors;
    }

    public static Instance copy$default(Instance x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.Instance$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Instance.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.boundingBox = x2.boundingBox;
        builder.confidence = x2.confidence;
        builder.dominantColors = x2.dominantColors;
        block.invoke(builder);
        return new Instance(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj != null && Instance.class == obj.getClass()) {
                Instance instance = (Instance) obj;
                Float f2 = instance.confidence;
                if (Intrinsics.areEqual(this.boundingBox, instance.boundingBox)) {
                    Float f3 = this.confidence;
                    if (f3 != null) {
                        zEquals = f3.equals(f2);
                    } else {
                        zEquals = f2 == null;
                    }
                    if (zEquals && Intrinsics.areEqual(this.dominantColors, instance.dominantColors)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        BoundingBox boundingBox = this.boundingBox;
        int iHashCode = (boundingBox != null ? boundingBox.hashCode() : 0) * 31;
        Float f2 = this.confidence;
        int iHashCode2 = (iHashCode + (f2 != null ? f2.hashCode() : 0)) * 31;
        ArrayList arrayList = this.dominantColors;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Instance(");
        sb.append("boundingBox=" + this.boundingBox + AbstractJsonLexerKt.COMMA);
        return DocumentReaderConfig$$ExternalSyntheticOutline0.m(BoundingBox$$ExternalSyntheticOutline0.m(new StringBuilder("confidence="), this.confidence, AbstractJsonLexerKt.COMMA, sb, "dominantColors="), this.dominantColors, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

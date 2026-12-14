package aws.sdk.kotlin.services.rekognition.model;

import aws.sdk.kotlin.services.comprehend.model.DocumentReaderConfig$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: Geometry.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Geometry {
    public static final Companion Companion = new Companion(0);
    public final BoundingBox boundingBox;
    public final ArrayList polygon;

    /* JADX INFO: compiled from: Geometry.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Geometry$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public BoundingBox boundingBox;
        public ArrayList polygon;
    }

    /* JADX INFO: compiled from: Geometry.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Geometry$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public Geometry(Builder builder) {
        this.boundingBox = builder.boundingBox;
        this.polygon = builder.polygon;
    }

    public static Geometry copy$default(Geometry x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.Geometry$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Geometry.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.boundingBox = x2.boundingBox;
        builder.polygon = x2.polygon;
        block.invoke(builder);
        return new Geometry(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Geometry.class != obj.getClass()) {
            return false;
        }
        Geometry geometry = (Geometry) obj;
        return Intrinsics.areEqual(this.boundingBox, geometry.boundingBox) && Intrinsics.areEqual(this.polygon, geometry.polygon);
    }

    public final int hashCode() {
        BoundingBox boundingBox = this.boundingBox;
        int iHashCode = (boundingBox != null ? boundingBox.hashCode() : 0) * 31;
        ArrayList arrayList = this.polygon;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Geometry(");
        sb.append("boundingBox=" + this.boundingBox + AbstractJsonLexerKt.COMMA);
        return DocumentReaderConfig$$ExternalSyntheticOutline0.m(new StringBuilder("polygon="), this.polygon, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

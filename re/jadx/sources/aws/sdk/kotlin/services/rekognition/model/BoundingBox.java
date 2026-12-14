package aws.sdk.kotlin.services.rekognition.model;

import aws.sdk.kotlin.services.comprehend.model.BoundingBox$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: BoundingBox.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class BoundingBox {
    public static final Companion Companion = new Companion(0);
    public final Float height;
    public final Float left;
    public final Float top;
    public final Float width;

    /* JADX INFO: compiled from: BoundingBox.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/BoundingBox$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Float height;
        public Float left;
        public Float top;
        public Float width;
    }

    /* JADX INFO: compiled from: BoundingBox.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/BoundingBox$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public BoundingBox(Builder builder) {
        this.height = builder.height;
        this.left = builder.left;
        this.top = builder.top;
        this.width = builder.width;
    }

    public static BoundingBox copy$default(BoundingBox x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.BoundingBox$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(BoundingBox.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.height = x2.height;
        builder.left = x2.left;
        builder.top = x2.top;
        builder.width = x2.width;
        block.invoke(builder);
        return new BoundingBox(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        boolean zEquals3;
        boolean zEquals4;
        if (this == obj) {
            return true;
        }
        if (obj == null || BoundingBox.class != obj.getClass()) {
            return false;
        }
        BoundingBox boundingBox = (BoundingBox) obj;
        Float f2 = boundingBox.width;
        Float f3 = boundingBox.top;
        Float f4 = boundingBox.left;
        Float f5 = boundingBox.height;
        Float f6 = this.height;
        if (f6 != null) {
            zEquals = f6.equals(f5);
        } else {
            zEquals = f5 == null;
        }
        if (!zEquals) {
            return false;
        }
        Float f7 = this.left;
        if (f7 != null) {
            zEquals2 = f7.equals(f4);
        } else {
            zEquals2 = f4 == null;
        }
        if (!zEquals2) {
            return false;
        }
        Float f8 = this.top;
        if (f8 != null) {
            zEquals3 = f8.equals(f3);
        } else {
            zEquals3 = f3 == null;
        }
        if (!zEquals3) {
            return false;
        }
        Float f9 = this.width;
        if (f9 != null) {
            zEquals4 = f9.equals(f2);
        } else {
            zEquals4 = f2 == null;
        }
        return zEquals4;
    }

    public final int hashCode() {
        Float f2 = this.height;
        int iHashCode = (f2 != null ? f2.hashCode() : 0) * 31;
        Float f3 = this.left;
        int iHashCode2 = (iHashCode + (f3 != null ? f3.hashCode() : 0)) * 31;
        Float f4 = this.top;
        int iHashCode3 = (iHashCode2 + (f4 != null ? f4.hashCode() : 0)) * 31;
        Float f5 = this.width;
        return iHashCode3 + (f5 != null ? f5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BoundingBox(");
        StringBuilder sbM = BoundingBox$$ExternalSyntheticOutline0.m(BoundingBox$$ExternalSyntheticOutline0.m(BoundingBox$$ExternalSyntheticOutline0.m(new StringBuilder("height="), this.height, AbstractJsonLexerKt.COMMA, sb, "left="), this.left, AbstractJsonLexerKt.COMMA, sb, "top="), this.top, AbstractJsonLexerKt.COMMA, sb, "width=");
        sbM.append(this.width);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

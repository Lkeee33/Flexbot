package aws.sdk.kotlin.services.textract.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: BoundingBox.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class BoundingBox {
    public static final Companion Companion = new Companion(0);
    public final float height;
    public final float left;
    public final float top;
    public final float width;

    /* JADX INFO: compiled from: BoundingBox.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BoundingBox$Builder;", "", "<init>", "()V", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public float height;
        public float left;
        public float top;
        public float width;
    }

    /* JADX INFO: compiled from: BoundingBox.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BoundingBox$Companion;", "", "<init>", "()V", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.textract.model.BoundingBox$copy$1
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
        if (this == obj) {
            return true;
        }
        if (obj == null || BoundingBox.class != obj.getClass()) {
            return false;
        }
        BoundingBox boundingBox = (BoundingBox) obj;
        return Float.valueOf(this.height).equals(Float.valueOf(boundingBox.height)) && Float.valueOf(this.left).equals(Float.valueOf(boundingBox.left)) && Float.valueOf(this.top).equals(Float.valueOf(boundingBox.top)) && Float.valueOf(this.width).equals(Float.valueOf(boundingBox.width));
    }

    public final int hashCode() {
        return Float.hashCode(this.width) + MetricSchema$$ExternalSyntheticOutline1.m(this.top, MetricSchema$$ExternalSyntheticOutline1.m(this.left, Float.hashCode(this.height) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BoundingBox(");
        sb.append("height=" + this.height + AbstractJsonLexerKt.COMMA);
        sb.append("left=" + this.left + AbstractJsonLexerKt.COMMA);
        sb.append("top=" + this.top + AbstractJsonLexerKt.COMMA);
        StringBuilder sb2 = new StringBuilder("width=");
        sb2.append(this.width);
        sb.append(sb2.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

package aws.sdk.kotlin.services.textract.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: Point.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Point {
    public static final Companion Companion = new Companion(0);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float f366x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float f367y;

    /* JADX INFO: compiled from: Point.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/textract/model/Point$Builder;", "", "<init>", "()V", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public float f368x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f369y;
    }

    /* JADX INFO: compiled from: Point.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/textract/model/Point$Companion;", "", "<init>", "()V", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public Point(Builder builder) {
        this.f366x = builder.f368x;
        this.f367y = builder.f369y;
    }

    public static Point copy$default(Point x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.textract.model.Point$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Point.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.f368x = x2.f366x;
        builder.f369y = x2.f367y;
        block.invoke(builder);
        return new Point(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Point.class != obj.getClass()) {
            return false;
        }
        Point point = (Point) obj;
        return Float.valueOf(this.f366x).equals(Float.valueOf(point.f366x)) && Float.valueOf(this.f367y).equals(Float.valueOf(point.f367y));
    }

    public final int hashCode() {
        return Float.hashCode(this.f367y) + (Float.hashCode(this.f366x) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Point(");
        sb.append("x=" + this.f366x + AbstractJsonLexerKt.COMMA);
        StringBuilder sb2 = new StringBuilder("y=");
        sb2.append(this.f367y);
        sb.append(sb2.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

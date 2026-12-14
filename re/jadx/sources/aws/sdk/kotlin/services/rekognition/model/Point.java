package aws.sdk.kotlin.services.rekognition.model;

import aws.sdk.kotlin.services.comprehend.model.BoundingBox$$ExternalSyntheticOutline0;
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
    public final Float f362x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Float f363y;

    /* JADX INFO: compiled from: Point.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Point$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Float f364x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public Float f365y;
    }

    /* JADX INFO: compiled from: Point.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Point$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public Point(Builder builder) {
        this.f362x = builder.f364x;
        this.f363y = builder.f365y;
    }

    public static Point copy$default(Point x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.Point$copy$1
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
        builder.f364x = x2.f362x;
        builder.f365y = x2.f363y;
        block.invoke(builder);
        return new Point(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (this == obj) {
            return true;
        }
        if (obj == null || Point.class != obj.getClass()) {
            return false;
        }
        Point point = (Point) obj;
        Float f2 = point.f363y;
        Float f3 = point.f362x;
        Float f4 = this.f362x;
        if (f4 != null) {
            zEquals = f4.equals(f3);
        } else {
            zEquals = f3 == null;
        }
        if (!zEquals) {
            return false;
        }
        Float f5 = this.f363y;
        if (f5 != null) {
            zEquals2 = f5.equals(f2);
        } else {
            zEquals2 = f2 == null;
        }
        return zEquals2;
    }

    public final int hashCode() {
        Float f2 = this.f362x;
        int iHashCode = (f2 != null ? f2.hashCode() : 0) * 31;
        Float f3 = this.f363y;
        return iHashCode + (f3 != null ? f3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Point(");
        StringBuilder sbM = BoundingBox$$ExternalSyntheticOutline0.m(new StringBuilder("x="), this.f362x, AbstractJsonLexerKt.COMMA, sb, "y=");
        sbM.append(this.f363y);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

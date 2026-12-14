package aws.sdk.kotlin.services.comprehend.model;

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
    public final Float f354x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Float f355y;

    /* JADX INFO: compiled from: Point.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/Point$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Float f356x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public Float f357y;
    }

    /* JADX INFO: compiled from: Point.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/Point$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public Point(Builder builder) {
        this.f354x = builder.f356x;
        this.f355y = builder.f357y;
    }

    public static Point copy$default(Point x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.Point$copy$1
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
        builder.f356x = x2.f354x;
        builder.f357y = x2.f355y;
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
        Float f2 = point.f355y;
        Float f3 = point.f354x;
        Float f4 = this.f354x;
        if (f4 != null) {
            zEquals = f4.equals(f3);
        } else {
            zEquals = f3 == null;
        }
        if (!zEquals) {
            return false;
        }
        Float f5 = this.f355y;
        if (f5 != null) {
            zEquals2 = f5.equals(f2);
        } else {
            zEquals2 = f2 == null;
        }
        return zEquals2;
    }

    public final int hashCode() {
        Float f2 = this.f354x;
        int iHashCode = (f2 != null ? f2.hashCode() : 0) * 31;
        Float f3 = this.f355y;
        return iHashCode + (f3 != null ? f3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Point(");
        StringBuilder sbM = BoundingBox$$ExternalSyntheticOutline0.m(new StringBuilder("x="), this.f354x, AbstractJsonLexerKt.COMMA, sb, "y=");
        sbM.append(this.f355y);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

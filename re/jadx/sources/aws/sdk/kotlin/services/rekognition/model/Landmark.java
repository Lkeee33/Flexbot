package aws.sdk.kotlin.services.rekognition.model;

import aws.sdk.kotlin.services.comprehend.model.BoundingBox$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: Landmark.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Landmark {
    public static final Companion Companion = new Companion(0);
    public final LandmarkType type;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Float f358x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Float f359y;

    /* JADX INFO: compiled from: Landmark.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Landmark$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public LandmarkType type;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Float f360x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public Float f361y;
    }

    /* JADX INFO: compiled from: Landmark.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Landmark$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public Landmark(Builder builder) {
        this.type = builder.type;
        this.f358x = builder.f360x;
        this.f359y = builder.f361y;
    }

    public static Landmark copy$default(Landmark x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.Landmark$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Landmark.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.type = x2.type;
        builder.f360x = x2.f358x;
        builder.f361y = x2.f359y;
        block.invoke(builder);
        return new Landmark(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (this == obj) {
            return true;
        }
        if (obj == null || Landmark.class != obj.getClass()) {
            return false;
        }
        Landmark landmark = (Landmark) obj;
        Float f2 = landmark.f359y;
        Float f3 = landmark.f358x;
        if (!Intrinsics.areEqual(this.type, landmark.type)) {
            return false;
        }
        Float f4 = this.f358x;
        if (f4 != null) {
            zEquals = f4.equals(f3);
        } else {
            zEquals = f3 == null;
        }
        if (!zEquals) {
            return false;
        }
        Float f5 = this.f359y;
        if (f5 != null) {
            zEquals2 = f5.equals(f2);
        } else {
            zEquals2 = f2 == null;
        }
        return zEquals2;
    }

    public final int hashCode() {
        LandmarkType landmarkType = this.type;
        int iHashCode = (landmarkType != null ? landmarkType.hashCode() : 0) * 31;
        Float f2 = this.f358x;
        int iHashCode2 = (iHashCode + (f2 != null ? f2.hashCode() : 0)) * 31;
        Float f3 = this.f359y;
        return iHashCode2 + (f3 != null ? f3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Landmark(");
        sb.append("type=" + this.type + AbstractJsonLexerKt.COMMA);
        StringBuilder sbM = BoundingBox$$ExternalSyntheticOutline0.m(new StringBuilder("x="), this.f358x, AbstractJsonLexerKt.COMMA, sb, "y=");
        sbM.append(this.f359y);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

package aws.sdk.kotlin.services.rekognition.model;

import aws.sdk.kotlin.services.comprehend.model.BoundingBox$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: Pose.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Pose {
    public static final Companion Companion = new Companion(0);
    public final Float pitch;
    public final Float roll;
    public final Float yaw;

    /* JADX INFO: compiled from: Pose.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Pose$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Float pitch;
        public Float roll;
        public Float yaw;
    }

    /* JADX INFO: compiled from: Pose.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Pose$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public Pose(Builder builder) {
        this.pitch = builder.pitch;
        this.roll = builder.roll;
        this.yaw = builder.yaw;
    }

    public static Pose copy$default(Pose x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.Pose$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Pose.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.pitch = x2.pitch;
        builder.roll = x2.roll;
        builder.yaw = x2.yaw;
        block.invoke(builder);
        return new Pose(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        boolean zEquals3;
        if (this == obj) {
            return true;
        }
        if (obj == null || Pose.class != obj.getClass()) {
            return false;
        }
        Pose pose = (Pose) obj;
        Float f2 = pose.yaw;
        Float f3 = pose.roll;
        Float f4 = pose.pitch;
        Float f5 = this.pitch;
        if (f5 != null) {
            zEquals = f5.equals(f4);
        } else {
            zEquals = f4 == null;
        }
        if (!zEquals) {
            return false;
        }
        Float f6 = this.roll;
        if (f6 != null) {
            zEquals2 = f6.equals(f3);
        } else {
            zEquals2 = f3 == null;
        }
        if (!zEquals2) {
            return false;
        }
        Float f7 = this.yaw;
        if (f7 != null) {
            zEquals3 = f7.equals(f2);
        } else {
            zEquals3 = f2 == null;
        }
        return zEquals3;
    }

    public final int hashCode() {
        Float f2 = this.pitch;
        int iHashCode = (f2 != null ? f2.hashCode() : 0) * 31;
        Float f3 = this.roll;
        int iHashCode2 = (iHashCode + (f3 != null ? f3.hashCode() : 0)) * 31;
        Float f4 = this.yaw;
        return iHashCode2 + (f4 != null ? f4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pose(");
        StringBuilder sbM = BoundingBox$$ExternalSyntheticOutline0.m(BoundingBox$$ExternalSyntheticOutline0.m(new StringBuilder("pitch="), this.pitch, AbstractJsonLexerKt.COMMA, sb, "roll="), this.roll, AbstractJsonLexerKt.COMMA, sb, "yaw=");
        sbM.append(this.yaw);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

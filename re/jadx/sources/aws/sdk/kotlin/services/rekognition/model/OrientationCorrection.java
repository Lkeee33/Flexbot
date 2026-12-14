package aws.sdk.kotlin.services.rekognition.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OrientationCorrection.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0006\u0005\u0006\u0007\b\t\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/OrientationCorrection;", "", "<init>", "()V", "Companion", "Rotate0", "Rotate180", "Rotate270", "Rotate90", "SdkUnknown", "Laws/sdk/kotlin/services/rekognition/model/OrientationCorrection$Rotate0;", "Laws/sdk/kotlin/services/rekognition/model/OrientationCorrection$Rotate180;", "Laws/sdk/kotlin/services/rekognition/model/OrientationCorrection$Rotate270;", "Laws/sdk/kotlin/services/rekognition/model/OrientationCorrection$Rotate90;", "Laws/sdk/kotlin/services/rekognition/model/OrientationCorrection$SdkUnknown;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrientationCorrection {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<OrientationCorrection> values = CollectionsKt__CollectionsKt.listOf((Object[]) new OrientationCorrection[]{Rotate0.INSTANCE, Rotate180.INSTANCE, Rotate270.INSTANCE, Rotate90.INSTANCE});

    /* JADX INFO: compiled from: OrientationCorrection.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/OrientationCorrection$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/rekognition/model/OrientationCorrection;", "values", "Ljava/util/List;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static OrientationCorrection fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case 407607813:
                    if (value.equals("ROTATE_180")) {
                        return Rotate180.INSTANCE;
                    }
                    break;
                case 407608743:
                    if (value.equals("ROTATE_270")) {
                        return Rotate270.INSTANCE;
                    }
                    break;
                case 742322764:
                    if (value.equals("ROTATE_0")) {
                        return Rotate0.INSTANCE;
                    }
                    break;
                case 1537169531:
                    if (value.equals("ROTATE_90")) {
                        return Rotate90.INSTANCE;
                    }
                    break;
            }
            return new SdkUnknown(value);
        }
    }

    /* JADX INFO: compiled from: OrientationCorrection.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/OrientationCorrection$Rotate0;", "Laws/sdk/kotlin/services/rekognition/model/OrientationCorrection;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Rotate0 extends OrientationCorrection {
        public static final Rotate0 INSTANCE = new Rotate0();
        private static final String value = "ROTATE_0";

        private Rotate0() {
            super(0);
        }

        public final String toString() {
            return "Rotate0";
        }
    }

    /* JADX INFO: compiled from: OrientationCorrection.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/OrientationCorrection$Rotate180;", "Laws/sdk/kotlin/services/rekognition/model/OrientationCorrection;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Rotate180 extends OrientationCorrection {
        public static final Rotate180 INSTANCE = new Rotate180();
        private static final String value = "ROTATE_180";

        private Rotate180() {
            super(0);
        }

        public final String toString() {
            return "Rotate180";
        }
    }

    /* JADX INFO: compiled from: OrientationCorrection.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/OrientationCorrection$Rotate270;", "Laws/sdk/kotlin/services/rekognition/model/OrientationCorrection;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Rotate270 extends OrientationCorrection {
        public static final Rotate270 INSTANCE = new Rotate270();
        private static final String value = "ROTATE_270";

        private Rotate270() {
            super(0);
        }

        public final String toString() {
            return "Rotate270";
        }
    }

    /* JADX INFO: compiled from: OrientationCorrection.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/OrientationCorrection$Rotate90;", "Laws/sdk/kotlin/services/rekognition/model/OrientationCorrection;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Rotate90 extends OrientationCorrection {
        public static final Rotate90 INSTANCE = new Rotate90();
        private static final String value = "ROTATE_90";

        private Rotate90() {
            super(0);
        }

        public final String toString() {
            return "Rotate90";
        }
    }

    /* JADX INFO: compiled from: OrientationCorrection.kt */
    public static final class SdkUnknown extends OrientationCorrection {
        public final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SdkUnknown(String value) {
            super(0);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static SdkUnknown copy$default(SdkUnknown sdkUnknown, String value, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                value = sdkUnknown.value;
            }
            sdkUnknown.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            return new SdkUnknown(value);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SdkUnknown) && Intrinsics.areEqual(this.value, ((SdkUnknown) obj).value);
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        public final String toString() {
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.value, new StringBuilder("SdkUnknown("));
        }
    }

    private OrientationCorrection() {
    }

    public /* synthetic */ OrientationCorrection(int i2) {
        this();
    }
}

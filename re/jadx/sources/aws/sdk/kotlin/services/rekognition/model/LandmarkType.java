package aws.sdk.kotlin.services.rekognition.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LandmarkType.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001: \u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u001f$%&'()*+,-./0123456789:;<=>?@AB¨\u0006C"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "", "<init>", "()V", "Companion", "ChinBottom", "EyeLeft", "EyeRight", "LeftEyeBrowLeft", "LeftEyeBrowRight", "LeftEyeBrowUp", "LeftEyeDown", "LeftEyeLeft", "LeftEyeRight", "LeftEyeUp", "LeftPupil", "MidJawlineLeft", "MidJawlineRight", "MouthDown", "MouthLeft", "MouthRight", "MouthUp", "Nose", "NoseLeft", "NoseRight", "RightEyeBrowLeft", "RightEyeBrowRight", "RightEyeBrowUp", "RightEyeDown", "RightEyeLeft", "RightEyeRight", "RightEyeUp", "RightPupil", "UpperJawlineLeft", "UpperJawlineRight", "SdkUnknown", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$ChinBottom;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$EyeLeft;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$EyeRight;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$LeftEyeBrowLeft;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$LeftEyeBrowRight;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$LeftEyeBrowUp;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$LeftEyeDown;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$LeftEyeLeft;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$LeftEyeRight;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$LeftEyeUp;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$LeftPupil;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$MidJawlineLeft;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$MidJawlineRight;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$MouthDown;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$MouthLeft;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$MouthRight;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$MouthUp;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$Nose;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$NoseLeft;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$NoseRight;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$RightEyeBrowLeft;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$RightEyeBrowRight;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$RightEyeBrowUp;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$RightEyeDown;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$RightEyeLeft;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$RightEyeRight;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$RightEyeUp;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$RightPupil;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$SdkUnknown;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$UpperJawlineLeft;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType$UpperJawlineRight;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class LandmarkType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<LandmarkType> values = CollectionsKt__CollectionsKt.listOf((Object[]) new LandmarkType[]{ChinBottom.INSTANCE, EyeLeft.INSTANCE, EyeRight.INSTANCE, LeftEyeBrowLeft.INSTANCE, LeftEyeBrowRight.INSTANCE, LeftEyeBrowUp.INSTANCE, LeftEyeDown.INSTANCE, LeftEyeLeft.INSTANCE, LeftEyeRight.INSTANCE, LeftEyeUp.INSTANCE, LeftPupil.INSTANCE, MidJawlineLeft.INSTANCE, MidJawlineRight.INSTANCE, MouthDown.INSTANCE, MouthLeft.INSTANCE, MouthRight.INSTANCE, MouthUp.INSTANCE, Nose.INSTANCE, NoseLeft.INSTANCE, NoseRight.INSTANCE, RightEyeBrowLeft.INSTANCE, RightEyeBrowRight.INSTANCE, RightEyeBrowUp.INSTANCE, RightEyeDown.INSTANCE, RightEyeLeft.INSTANCE, RightEyeRight.INSTANCE, RightEyeUp.INSTANCE, RightPupil.INSTANCE, UpperJawlineLeft.INSTANCE, UpperJawlineRight.INSTANCE});

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$ChinBottom;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ChinBottom extends LandmarkType {
        public static final ChinBottom INSTANCE = new ChinBottom();
        private static final String value = "chinBottom";

        private ChinBottom() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "ChinBottom";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "values", "Ljava/util/List;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static LandmarkType fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -2123416811:
                    if (value.equals("chinBottom")) {
                        return ChinBottom.INSTANCE;
                    }
                    break;
                case -1944905159:
                    if (value.equals("upperJawlineLeft")) {
                        return UpperJawlineLeft.INSTANCE;
                    }
                    break;
                case -1411511312:
                    if (value.equals("rightEyeUp")) {
                        return RightEyeUp.INSTANCE;
                    }
                    break;
                case -1401460558:
                    if (value.equals("rightPupil")) {
                        return RightPupil.INSTANCE;
                    }
                    break;
                case -1380516245:
                    if (value.equals("eyeRight")) {
                        return EyeRight.INSTANCE;
                    }
                    break;
                case -1291641384:
                    if (value.equals("eyeLeft")) {
                        return EyeLeft.INSTANCE;
                    }
                    break;
                case -1144112855:
                    if (value.equals("leftEyeBrowLeft")) {
                        return LeftEyeBrowLeft.INSTANCE;
                    }
                    break;
                case -1102099142:
                    if (value.equals("leftEyeBrowRight")) {
                        return LeftEyeBrowRight.INSTANCE;
                    }
                    break;
                case -1041078284:
                    if (value.equals("rightEyeBrowLeft")) {
                        return RightEyeBrowLeft.INSTANCE;
                    }
                    break;
                case -853153581:
                    if (value.equals("midJawlineLeft")) {
                        return MidJawlineLeft.INSTANCE;
                    }
                    break;
                case -672296240:
                    if (value.equals("midJawlineRight")) {
                        return MidJawlineRight.INSTANCE;
                    }
                    break;
                case -156856790:
                    if (value.equals("upperJawlineRight")) {
                        return UpperJawlineRight.INSTANCE;
                    }
                    break;
                case 3387347:
                    if (value.equals("nose")) {
                        return Nose.INSTANCE;
                    }
                    break;
                case 311658557:
                    if (value.equals("leftEyeBrowUp")) {
                        return LeftEyeBrowUp.INSTANCE;
                    }
                    break;
                case 351989192:
                    if (value.equals("rightEyeBrowUp")) {
                        return RightEyeBrowUp.INSTANCE;
                    }
                    break;
                case 617290249:
                    if (value.equals("mouthDown")) {
                        return MouthDown.INSTANCE;
                    }
                    break;
                case 617518446:
                    if (value.equals("mouthLeft")) {
                        return MouthLeft.INSTANCE;
                    }
                    break;
                case 746791095:
                    if (value.equals("rightEyeDown")) {
                        return RightEyeDown.INSTANCE;
                    }
                    break;
                case 747019292:
                    if (value.equals("rightEyeLeft")) {
                        return RightEyeLeft.INSTANCE;
                    }
                    break;
                case 855837586:
                    if (value.equals("leftEyeRight")) {
                        return LeftEyeRight.INSTANCE;
                    }
                    break;
                case 881135113:
                    if (value.equals("noseRight")) {
                        return NoseRight.INSTANCE;
                    }
                    break;
                case 1243099586:
                    if (value.equals("mouthUp")) {
                        return MouthUp.INSTANCE;
                    }
                    break;
                case 1552261754:
                    if (value.equals("noseLeft")) {
                        return NoseLeft.INSTANCE;
                    }
                    break;
                case 1688422567:
                    if (value.equals("rightEyeRight")) {
                        return RightEyeRight.INSTANCE;
                    }
                    break;
                case 1718102245:
                    if (value.equals("leftEyeUp")) {
                        return LeftEyeUp.INSTANCE;
                    }
                    break;
                case 1728152999:
                    if (value.equals("leftPupil")) {
                        return LeftPupil.INSTANCE;
                    }
                    break;
                case 1828312172:
                    if (value.equals("leftEyeDown")) {
                        return LeftEyeDown.INSTANCE;
                    }
                    break;
                case 1828540369:
                    if (value.equals("leftEyeLeft")) {
                        return LeftEyeLeft.INSTANCE;
                    }
                    break;
                case 1968863637:
                    if (value.equals("mouthRight")) {
                        return MouthRight.INSTANCE;
                    }
                    break;
                case 2091972559:
                    if (value.equals("rightEyeBrowRight")) {
                        return RightEyeBrowRight.INSTANCE;
                    }
                    break;
            }
            return new SdkUnknown(value);
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$EyeLeft;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EyeLeft extends LandmarkType {
        public static final EyeLeft INSTANCE = new EyeLeft();
        private static final String value = "eyeLeft";

        private EyeLeft() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "EyeLeft";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$EyeRight;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EyeRight extends LandmarkType {
        public static final EyeRight INSTANCE = new EyeRight();
        private static final String value = "eyeRight";

        private EyeRight() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "EyeRight";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$LeftEyeBrowLeft;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LeftEyeBrowLeft extends LandmarkType {
        public static final LeftEyeBrowLeft INSTANCE = new LeftEyeBrowLeft();
        private static final String value = "leftEyeBrowLeft";

        private LeftEyeBrowLeft() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "LeftEyeBrowLeft";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$LeftEyeBrowRight;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LeftEyeBrowRight extends LandmarkType {
        public static final LeftEyeBrowRight INSTANCE = new LeftEyeBrowRight();
        private static final String value = "leftEyeBrowRight";

        private LeftEyeBrowRight() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "LeftEyeBrowRight";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$LeftEyeBrowUp;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LeftEyeBrowUp extends LandmarkType {
        public static final LeftEyeBrowUp INSTANCE = new LeftEyeBrowUp();
        private static final String value = "leftEyeBrowUp";

        private LeftEyeBrowUp() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "LeftEyeBrowUp";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$LeftEyeDown;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LeftEyeDown extends LandmarkType {
        public static final LeftEyeDown INSTANCE = new LeftEyeDown();
        private static final String value = "leftEyeDown";

        private LeftEyeDown() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "LeftEyeDown";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$LeftEyeLeft;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LeftEyeLeft extends LandmarkType {
        public static final LeftEyeLeft INSTANCE = new LeftEyeLeft();
        private static final String value = "leftEyeLeft";

        private LeftEyeLeft() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "LeftEyeLeft";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$LeftEyeRight;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LeftEyeRight extends LandmarkType {
        public static final LeftEyeRight INSTANCE = new LeftEyeRight();
        private static final String value = "leftEyeRight";

        private LeftEyeRight() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "LeftEyeRight";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$LeftEyeUp;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LeftEyeUp extends LandmarkType {
        public static final LeftEyeUp INSTANCE = new LeftEyeUp();
        private static final String value = "leftEyeUp";

        private LeftEyeUp() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "LeftEyeUp";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$LeftPupil;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LeftPupil extends LandmarkType {
        public static final LeftPupil INSTANCE = new LeftPupil();
        private static final String value = "leftPupil";

        private LeftPupil() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "LeftPupil";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$MidJawlineLeft;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MidJawlineLeft extends LandmarkType {
        public static final MidJawlineLeft INSTANCE = new MidJawlineLeft();
        private static final String value = "midJawlineLeft";

        private MidJawlineLeft() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "MidJawlineLeft";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$MidJawlineRight;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MidJawlineRight extends LandmarkType {
        public static final MidJawlineRight INSTANCE = new MidJawlineRight();
        private static final String value = "midJawlineRight";

        private MidJawlineRight() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "MidJawlineRight";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$MouthDown;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MouthDown extends LandmarkType {
        public static final MouthDown INSTANCE = new MouthDown();
        private static final String value = "mouthDown";

        private MouthDown() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "MouthDown";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$MouthLeft;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MouthLeft extends LandmarkType {
        public static final MouthLeft INSTANCE = new MouthLeft();
        private static final String value = "mouthLeft";

        private MouthLeft() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "MouthLeft";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$MouthRight;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MouthRight extends LandmarkType {
        public static final MouthRight INSTANCE = new MouthRight();
        private static final String value = "mouthRight";

        private MouthRight() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "MouthRight";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$MouthUp;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MouthUp extends LandmarkType {
        public static final MouthUp INSTANCE = new MouthUp();
        private static final String value = "mouthUp";

        private MouthUp() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "MouthUp";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$Nose;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Nose extends LandmarkType {
        public static final Nose INSTANCE = new Nose();
        private static final String value = "nose";

        private Nose() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Nose";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$NoseLeft;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NoseLeft extends LandmarkType {
        public static final NoseLeft INSTANCE = new NoseLeft();
        private static final String value = "noseLeft";

        private NoseLeft() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "NoseLeft";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$NoseRight;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NoseRight extends LandmarkType {
        public static final NoseRight INSTANCE = new NoseRight();
        private static final String value = "noseRight";

        private NoseRight() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "NoseRight";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$RightEyeBrowLeft;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RightEyeBrowLeft extends LandmarkType {
        public static final RightEyeBrowLeft INSTANCE = new RightEyeBrowLeft();
        private static final String value = "rightEyeBrowLeft";

        private RightEyeBrowLeft() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "RightEyeBrowLeft";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$RightEyeBrowRight;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RightEyeBrowRight extends LandmarkType {
        public static final RightEyeBrowRight INSTANCE = new RightEyeBrowRight();
        private static final String value = "rightEyeBrowRight";

        private RightEyeBrowRight() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "RightEyeBrowRight";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$RightEyeBrowUp;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RightEyeBrowUp extends LandmarkType {
        public static final RightEyeBrowUp INSTANCE = new RightEyeBrowUp();
        private static final String value = "rightEyeBrowUp";

        private RightEyeBrowUp() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "RightEyeBrowUp";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$RightEyeDown;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RightEyeDown extends LandmarkType {
        public static final RightEyeDown INSTANCE = new RightEyeDown();
        private static final String value = "rightEyeDown";

        private RightEyeDown() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "RightEyeDown";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$RightEyeLeft;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RightEyeLeft extends LandmarkType {
        public static final RightEyeLeft INSTANCE = new RightEyeLeft();
        private static final String value = "rightEyeLeft";

        private RightEyeLeft() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "RightEyeLeft";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$RightEyeRight;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RightEyeRight extends LandmarkType {
        public static final RightEyeRight INSTANCE = new RightEyeRight();
        private static final String value = "rightEyeRight";

        private RightEyeRight() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "RightEyeRight";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$RightEyeUp;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RightEyeUp extends LandmarkType {
        public static final RightEyeUp INSTANCE = new RightEyeUp();
        private static final String value = "rightEyeUp";

        private RightEyeUp() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "RightEyeUp";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$RightPupil;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RightPupil extends LandmarkType {
        public static final RightPupil INSTANCE = new RightPupil();
        private static final String value = "rightPupil";

        private RightPupil() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "RightPupil";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    public static final class SdkUnknown extends LandmarkType {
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

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return this.value;
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        public final String toString() {
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.value, new StringBuilder("SdkUnknown("));
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$UpperJawlineLeft;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UpperJawlineLeft extends LandmarkType {
        public static final UpperJawlineLeft INSTANCE = new UpperJawlineLeft();
        private static final String value = "upperJawlineLeft";

        private UpperJawlineLeft() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "UpperJawlineLeft";
        }
    }

    /* JADX INFO: compiled from: LandmarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/LandmarkType$UpperJawlineRight;", "Laws/sdk/kotlin/services/rekognition/model/LandmarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UpperJawlineRight extends LandmarkType {
        public static final UpperJawlineRight INSTANCE = new UpperJawlineRight();
        private static final String value = "upperJawlineRight";

        private UpperJawlineRight() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.LandmarkType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "UpperJawlineRight";
        }
    }

    private LandmarkType() {
    }

    public /* synthetic */ LandmarkType(int i2) {
        this();
    }

    public abstract String getValue();
}

package aws.sdk.kotlin.services.rekognition.model;

import com.amazon.rabbit.android.lasthundredyards.overview.taskhandlers.DetermineFulfillmentStateMachineOutcomeTask;
import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto.TakePhotoTaskHandlerContractKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: Attribute.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u000f\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000e\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f ¨\u0006!"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Attribute;", "", "<init>", "()V", "Companion", "AgeRange", "All", "Beard", DetermineFulfillmentStateMachineOutcomeTask.DEFAULT, "Emotions", "Eyeglasses", "EyesOpen", "EyeDirection", "FaceOccluded", "Gender", "MouthOpen", "Mustache", "Smile", "Sunglasses", "Laws/sdk/kotlin/services/rekognition/model/Attribute$AgeRange;", "Laws/sdk/kotlin/services/rekognition/model/Attribute$All;", "Laws/sdk/kotlin/services/rekognition/model/Attribute$Beard;", "Laws/sdk/kotlin/services/rekognition/model/Attribute$Default;", "Laws/sdk/kotlin/services/rekognition/model/Attribute$Emotions;", "Laws/sdk/kotlin/services/rekognition/model/Attribute$EyeDirection;", "Laws/sdk/kotlin/services/rekognition/model/Attribute$Eyeglasses;", "Laws/sdk/kotlin/services/rekognition/model/Attribute$EyesOpen;", "Laws/sdk/kotlin/services/rekognition/model/Attribute$FaceOccluded;", "Laws/sdk/kotlin/services/rekognition/model/Attribute$Gender;", "Laws/sdk/kotlin/services/rekognition/model/Attribute$MouthOpen;", "Laws/sdk/kotlin/services/rekognition/model/Attribute$Mustache;", "Laws/sdk/kotlin/services/rekognition/model/Attribute$Smile;", "Laws/sdk/kotlin/services/rekognition/model/Attribute$Sunglasses;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class Attribute {
    private static final List<Attribute> values = CollectionsKt__CollectionsKt.listOf((Object[]) new Attribute[]{AgeRange.INSTANCE, All.INSTANCE, Beard.INSTANCE, Default.INSTANCE, Emotions.INSTANCE, Eyeglasses.INSTANCE, EyesOpen.INSTANCE, EyeDirection.INSTANCE, FaceOccluded.INSTANCE, Gender.INSTANCE, MouthOpen.INSTANCE, Mustache.INSTANCE, Smile.INSTANCE, Sunglasses.INSTANCE});

    /* JADX INFO: compiled from: Attribute.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Attribute$AgeRange;", "Laws/sdk/kotlin/services/rekognition/model/Attribute;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AgeRange extends Attribute {
        public static final AgeRange INSTANCE = new AgeRange();
        private static final String value = "AGE_RANGE";

        private AgeRange() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.Attribute
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "AgeRange";
        }
    }

    /* JADX INFO: compiled from: Attribute.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Attribute$All;", "Laws/sdk/kotlin/services/rekognition/model/Attribute;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class All extends Attribute {
        public static final All INSTANCE = new All();
        private static final String value = "ALL";

        private All() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.Attribute
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "All";
        }
    }

    /* JADX INFO: compiled from: Attribute.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Attribute$Beard;", "Laws/sdk/kotlin/services/rekognition/model/Attribute;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Beard extends Attribute {
        public static final Beard INSTANCE = new Beard();
        private static final String value = "BEARD";

        private Beard() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.Attribute
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Beard";
        }
    }

    /* JADX INFO: compiled from: Attribute.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Attribute$Default;", "Laws/sdk/kotlin/services/rekognition/model/Attribute;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Default extends Attribute {
        public static final Default INSTANCE = new Default();
        private static final String value = TakePhotoTaskHandlerContractKt.DEFAULT;

        private Default() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.Attribute
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return DetermineFulfillmentStateMachineOutcomeTask.DEFAULT;
        }
    }

    /* JADX INFO: compiled from: Attribute.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Attribute$Emotions;", "Laws/sdk/kotlin/services/rekognition/model/Attribute;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Emotions extends Attribute {
        public static final Emotions INSTANCE = new Emotions();
        private static final String value = "EMOTIONS";

        private Emotions() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.Attribute
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Emotions";
        }
    }

    /* JADX INFO: compiled from: Attribute.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Attribute$EyeDirection;", "Laws/sdk/kotlin/services/rekognition/model/Attribute;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EyeDirection extends Attribute {
        public static final EyeDirection INSTANCE = new EyeDirection();
        private static final String value = "EYE_DIRECTION";

        private EyeDirection() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.Attribute
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "EyeDirection";
        }
    }

    /* JADX INFO: compiled from: Attribute.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Attribute$Eyeglasses;", "Laws/sdk/kotlin/services/rekognition/model/Attribute;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Eyeglasses extends Attribute {
        public static final Eyeglasses INSTANCE = new Eyeglasses();
        private static final String value = "EYEGLASSES";

        private Eyeglasses() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.Attribute
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Eyeglasses";
        }
    }

    /* JADX INFO: compiled from: Attribute.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Attribute$EyesOpen;", "Laws/sdk/kotlin/services/rekognition/model/Attribute;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EyesOpen extends Attribute {
        public static final EyesOpen INSTANCE = new EyesOpen();
        private static final String value = "EYES_OPEN";

        private EyesOpen() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.Attribute
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "EyesOpen";
        }
    }

    /* JADX INFO: compiled from: Attribute.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Attribute$FaceOccluded;", "Laws/sdk/kotlin/services/rekognition/model/Attribute;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FaceOccluded extends Attribute {
        public static final FaceOccluded INSTANCE = new FaceOccluded();
        private static final String value = "FACE_OCCLUDED";

        private FaceOccluded() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.Attribute
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "FaceOccluded";
        }
    }

    /* JADX INFO: compiled from: Attribute.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Attribute$Gender;", "Laws/sdk/kotlin/services/rekognition/model/Attribute;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Gender extends Attribute {
        public static final Gender INSTANCE = new Gender();
        private static final String value = "GENDER";

        private Gender() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.Attribute
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Gender";
        }
    }

    /* JADX INFO: compiled from: Attribute.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Attribute$MouthOpen;", "Laws/sdk/kotlin/services/rekognition/model/Attribute;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MouthOpen extends Attribute {
        public static final MouthOpen INSTANCE = new MouthOpen();
        private static final String value = "MOUTH_OPEN";

        private MouthOpen() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.Attribute
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "MouthOpen";
        }
    }

    /* JADX INFO: compiled from: Attribute.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Attribute$Mustache;", "Laws/sdk/kotlin/services/rekognition/model/Attribute;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Mustache extends Attribute {
        public static final Mustache INSTANCE = new Mustache();
        private static final String value = "MUSTACHE";

        private Mustache() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.Attribute
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Mustache";
        }
    }

    /* JADX INFO: compiled from: Attribute.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Attribute$Smile;", "Laws/sdk/kotlin/services/rekognition/model/Attribute;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Smile extends Attribute {
        public static final Smile INSTANCE = new Smile();
        private static final String value = "SMILE";

        private Smile() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.Attribute
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Smile";
        }
    }

    /* JADX INFO: compiled from: Attribute.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Attribute$Sunglasses;", "Laws/sdk/kotlin/services/rekognition/model/Attribute;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Sunglasses extends Attribute {
        public static final Sunglasses INSTANCE = new Sunglasses();
        private static final String value = "SUNGLASSES";

        private Sunglasses() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.Attribute
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Sunglasses";
        }
    }

    private Attribute() {
    }

    public /* synthetic */ Attribute(int i2) {
        this();
    }

    public abstract String getValue();
}

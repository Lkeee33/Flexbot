package aws.sdk.kotlin.services.rekognition.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmotionName.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u000b\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/EmotionName;", "", "<init>", "()V", "Companion", "Angry", "Calm", "Confused", "Disgusted", "Fear", "Happy", "Sad", "Surprised", "Unknown", "SdkUnknown", "Laws/sdk/kotlin/services/rekognition/model/EmotionName$Angry;", "Laws/sdk/kotlin/services/rekognition/model/EmotionName$Calm;", "Laws/sdk/kotlin/services/rekognition/model/EmotionName$Confused;", "Laws/sdk/kotlin/services/rekognition/model/EmotionName$Disgusted;", "Laws/sdk/kotlin/services/rekognition/model/EmotionName$Fear;", "Laws/sdk/kotlin/services/rekognition/model/EmotionName$Happy;", "Laws/sdk/kotlin/services/rekognition/model/EmotionName$Sad;", "Laws/sdk/kotlin/services/rekognition/model/EmotionName$SdkUnknown;", "Laws/sdk/kotlin/services/rekognition/model/EmotionName$Surprised;", "Laws/sdk/kotlin/services/rekognition/model/EmotionName$Unknown;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class EmotionName {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<EmotionName> values = CollectionsKt__CollectionsKt.listOf((Object[]) new EmotionName[]{Angry.INSTANCE, Calm.INSTANCE, Confused.INSTANCE, Disgusted.INSTANCE, Fear.INSTANCE, Happy.INSTANCE, Sad.INSTANCE, Surprised.INSTANCE, Unknown.INSTANCE});

    /* JADX INFO: compiled from: EmotionName.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/EmotionName$Angry;", "Laws/sdk/kotlin/services/rekognition/model/EmotionName;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Angry extends EmotionName {
        public static final Angry INSTANCE = new Angry();
        private static final String value = "ANGRY";

        private Angry() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.EmotionName
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Angry";
        }
    }

    /* JADX INFO: compiled from: EmotionName.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/EmotionName$Calm;", "Laws/sdk/kotlin/services/rekognition/model/EmotionName;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Calm extends EmotionName {
        public static final Calm INSTANCE = new Calm();
        private static final String value = "CALM";

        private Calm() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.EmotionName
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Calm";
        }
    }

    /* JADX INFO: compiled from: EmotionName.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/EmotionName$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/rekognition/model/EmotionName;", "values", "Ljava/util/List;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static EmotionName fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -1509597540:
                    if (value.equals("DISGUSTED")) {
                        return Disgusted.INSTANCE;
                    }
                    break;
                case 81846:
                    if (value.equals("SAD")) {
                        return Sad.INSTANCE;
                    }
                    break;
                case 2060895:
                    if (value.equals("CALM")) {
                        return Calm.INSTANCE;
                    }
                    break;
                case 2153776:
                    if (value.equals("FEAR")) {
                        return Fear.INSTANCE;
                    }
                    break;
                case 62423425:
                    if (value.equals("ANGRY")) {
                        return Angry.INSTANCE;
                    }
                    break;
                case 68509376:
                    if (value.equals("HAPPY")) {
                        return Happy.INSTANCE;
                    }
                    break;
                case 202856673:
                    if (value.equals("CONFUSED")) {
                        return Confused.INSTANCE;
                    }
                    break;
                case 249333371:
                    if (value.equals("SURPRISED")) {
                        return Surprised.INSTANCE;
                    }
                    break;
                case 433141802:
                    if (value.equals("UNKNOWN")) {
                        return Unknown.INSTANCE;
                    }
                    break;
            }
            return new SdkUnknown(value);
        }
    }

    /* JADX INFO: compiled from: EmotionName.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/EmotionName$Confused;", "Laws/sdk/kotlin/services/rekognition/model/EmotionName;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Confused extends EmotionName {
        public static final Confused INSTANCE = new Confused();
        private static final String value = "CONFUSED";

        private Confused() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.EmotionName
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Confused";
        }
    }

    /* JADX INFO: compiled from: EmotionName.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/EmotionName$Disgusted;", "Laws/sdk/kotlin/services/rekognition/model/EmotionName;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Disgusted extends EmotionName {
        public static final Disgusted INSTANCE = new Disgusted();
        private static final String value = "DISGUSTED";

        private Disgusted() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.EmotionName
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Disgusted";
        }
    }

    /* JADX INFO: compiled from: EmotionName.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/EmotionName$Fear;", "Laws/sdk/kotlin/services/rekognition/model/EmotionName;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Fear extends EmotionName {
        public static final Fear INSTANCE = new Fear();
        private static final String value = "FEAR";

        private Fear() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.EmotionName
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Fear";
        }
    }

    /* JADX INFO: compiled from: EmotionName.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/EmotionName$Happy;", "Laws/sdk/kotlin/services/rekognition/model/EmotionName;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Happy extends EmotionName {
        public static final Happy INSTANCE = new Happy();
        private static final String value = "HAPPY";

        private Happy() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.EmotionName
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Happy";
        }
    }

    /* JADX INFO: compiled from: EmotionName.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/EmotionName$Sad;", "Laws/sdk/kotlin/services/rekognition/model/EmotionName;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Sad extends EmotionName {
        public static final Sad INSTANCE = new Sad();
        private static final String value = "SAD";

        private Sad() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.EmotionName
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Sad";
        }
    }

    /* JADX INFO: compiled from: EmotionName.kt */
    public static final class SdkUnknown extends EmotionName {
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

        @Override // aws.sdk.kotlin.services.rekognition.model.EmotionName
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

    /* JADX INFO: compiled from: EmotionName.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/EmotionName$Surprised;", "Laws/sdk/kotlin/services/rekognition/model/EmotionName;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Surprised extends EmotionName {
        public static final Surprised INSTANCE = new Surprised();
        private static final String value = "SURPRISED";

        private Surprised() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.EmotionName
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Surprised";
        }
    }

    /* JADX INFO: compiled from: EmotionName.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/EmotionName$Unknown;", "Laws/sdk/kotlin/services/rekognition/model/EmotionName;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Unknown extends EmotionName {
        public static final Unknown INSTANCE = new Unknown();
        private static final String value = "UNKNOWN";

        private Unknown() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.EmotionName
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Unknown";
        }
    }

    private EmotionName() {
    }

    public /* synthetic */ EmotionName(int i2) {
        this();
    }

    public abstract String getValue();
}

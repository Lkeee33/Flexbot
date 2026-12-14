package aws.sdk.kotlin.services.comprehend.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SentimentType.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0006\u0005\u0006\u0007\b\t\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/SentimentType;", "", "<init>", "()V", "Companion", "Mixed", "Negative", "Neutral", "Positive", "SdkUnknown", "Laws/sdk/kotlin/services/comprehend/model/SentimentType$Mixed;", "Laws/sdk/kotlin/services/comprehend/model/SentimentType$Negative;", "Laws/sdk/kotlin/services/comprehend/model/SentimentType$Neutral;", "Laws/sdk/kotlin/services/comprehend/model/SentimentType$Positive;", "Laws/sdk/kotlin/services/comprehend/model/SentimentType$SdkUnknown;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class SentimentType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<SentimentType> values = CollectionsKt__CollectionsKt.listOf((Object[]) new SentimentType[]{Mixed.INSTANCE, Negative.INSTANCE, Neutral.INSTANCE, Positive.INSTANCE});

    /* JADX INFO: compiled from: SentimentType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/SentimentType$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/comprehend/model/SentimentType;", "values", "Ljava/util/List;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static SentimentType fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -1732662873:
                    if (value.equals("NEUTRAL")) {
                        return Neutral.INSTANCE;
                    }
                    break;
                case 73372635:
                    if (value.equals("MIXED")) {
                        return Mixed.INSTANCE;
                    }
                    break;
                case 1530431993:
                    if (value.equals("POSITIVE")) {
                        return Positive.INSTANCE;
                    }
                    break;
                case 1703738421:
                    if (value.equals("NEGATIVE")) {
                        return Negative.INSTANCE;
                    }
                    break;
            }
            return new SdkUnknown(value);
        }
    }

    /* JADX INFO: compiled from: SentimentType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/SentimentType$Mixed;", "Laws/sdk/kotlin/services/comprehend/model/SentimentType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Mixed extends SentimentType {
        public static final Mixed INSTANCE = new Mixed();
        private static final String value = "MIXED";

        private Mixed() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.SentimentType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Mixed";
        }
    }

    /* JADX INFO: compiled from: SentimentType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/SentimentType$Negative;", "Laws/sdk/kotlin/services/comprehend/model/SentimentType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Negative extends SentimentType {
        public static final Negative INSTANCE = new Negative();
        private static final String value = "NEGATIVE";

        private Negative() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.SentimentType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Negative";
        }
    }

    /* JADX INFO: compiled from: SentimentType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/SentimentType$Neutral;", "Laws/sdk/kotlin/services/comprehend/model/SentimentType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Neutral extends SentimentType {
        public static final Neutral INSTANCE = new Neutral();
        private static final String value = "NEUTRAL";

        private Neutral() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.SentimentType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Neutral";
        }
    }

    /* JADX INFO: compiled from: SentimentType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/SentimentType$Positive;", "Laws/sdk/kotlin/services/comprehend/model/SentimentType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Positive extends SentimentType {
        public static final Positive INSTANCE = new Positive();
        private static final String value = "POSITIVE";

        private Positive() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.SentimentType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Positive";
        }
    }

    /* JADX INFO: compiled from: SentimentType.kt */
    public static final class SdkUnknown extends SentimentType {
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

        @Override // aws.sdk.kotlin.services.comprehend.model.SentimentType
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

    private SentimentType() {
    }

    public /* synthetic */ SentimentType(int i2) {
        this();
    }

    public abstract String getValue();
}

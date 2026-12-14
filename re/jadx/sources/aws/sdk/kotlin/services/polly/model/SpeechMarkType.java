package aws.sdk.kotlin.services.polly.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechMarkType.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0006\u0005\u0006\u0007\b\t\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Laws/sdk/kotlin/services/polly/model/SpeechMarkType;", "", "<init>", "()V", "Companion", "Sentence", "Ssml", "Viseme", "Word", "SdkUnknown", "Laws/sdk/kotlin/services/polly/model/SpeechMarkType$SdkUnknown;", "Laws/sdk/kotlin/services/polly/model/SpeechMarkType$Sentence;", "Laws/sdk/kotlin/services/polly/model/SpeechMarkType$Ssml;", "Laws/sdk/kotlin/services/polly/model/SpeechMarkType$Viseme;", "Laws/sdk/kotlin/services/polly/model/SpeechMarkType$Word;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class SpeechMarkType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<SpeechMarkType> values = CollectionsKt__CollectionsKt.listOf((Object[]) new SpeechMarkType[]{Sentence.INSTANCE, Ssml.INSTANCE, Viseme.INSTANCE, Word.INSTANCE});

    /* JADX INFO: compiled from: SpeechMarkType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/polly/model/SpeechMarkType$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/polly/model/SpeechMarkType;", "values", "Ljava/util/List;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: SpeechMarkType.kt */
    public static final class SdkUnknown extends SpeechMarkType {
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

    /* JADX INFO: compiled from: SpeechMarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/SpeechMarkType$Sentence;", "Laws/sdk/kotlin/services/polly/model/SpeechMarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Sentence extends SpeechMarkType {
        public static final Sentence INSTANCE = new Sentence();
        private static final String value = "sentence";

        private Sentence() {
            super(0);
        }

        public final String toString() {
            return "Sentence";
        }
    }

    /* JADX INFO: compiled from: SpeechMarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/SpeechMarkType$Ssml;", "Laws/sdk/kotlin/services/polly/model/SpeechMarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Ssml extends SpeechMarkType {
        public static final Ssml INSTANCE = new Ssml();
        private static final String value = "ssml";

        private Ssml() {
            super(0);
        }

        public final String toString() {
            return "Ssml";
        }
    }

    /* JADX INFO: compiled from: SpeechMarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/SpeechMarkType$Viseme;", "Laws/sdk/kotlin/services/polly/model/SpeechMarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Viseme extends SpeechMarkType {
        public static final Viseme INSTANCE = new Viseme();
        private static final String value = "viseme";

        private Viseme() {
            super(0);
        }

        public final String toString() {
            return "Viseme";
        }
    }

    /* JADX INFO: compiled from: SpeechMarkType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/SpeechMarkType$Word;", "Laws/sdk/kotlin/services/polly/model/SpeechMarkType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Word extends SpeechMarkType {
        public static final Word INSTANCE = new Word();
        private static final String value = "word";

        private Word() {
            super(0);
        }

        public final String toString() {
            return "Word";
        }
    }

    private SpeechMarkType() {
    }

    public /* synthetic */ SpeechMarkType(int i2) {
        this();
    }
}

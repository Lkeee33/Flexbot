package aws.sdk.kotlin.services.polly.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import com.facebook.hermes.intl.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Engine.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0006\u0005\u0006\u0007\b\t\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Laws/sdk/kotlin/services/polly/model/Engine;", "", "<init>", "()V", "Companion", "Generative", "LongForm", "Neural", "Standard", "SdkUnknown", "Laws/sdk/kotlin/services/polly/model/Engine$Generative;", "Laws/sdk/kotlin/services/polly/model/Engine$LongForm;", "Laws/sdk/kotlin/services/polly/model/Engine$Neural;", "Laws/sdk/kotlin/services/polly/model/Engine$SdkUnknown;", "Laws/sdk/kotlin/services/polly/model/Engine$Standard;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class Engine {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<Engine> values = CollectionsKt__CollectionsKt.listOf((Object[]) new Engine[]{Generative.INSTANCE, LongForm.INSTANCE, Neural.INSTANCE, Standard.INSTANCE});

    /* JADX INFO: compiled from: Engine.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/polly/model/Engine$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/polly/model/Engine;", "values", "Ljava/util/List;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static Engine fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -1048886849:
                    if (value.equals("neural")) {
                        return Neural.INSTANCE;
                    }
                    break;
                case 81532277:
                    if (value.equals("long-form")) {
                        return LongForm.INSTANCE;
                    }
                    break;
                case 305703400:
                    if (value.equals("generative")) {
                        return Generative.INSTANCE;
                    }
                    break;
                case 1312628413:
                    if (value.equals(Constants.COLLATION_STANDARD)) {
                        return Standard.INSTANCE;
                    }
                    break;
            }
            return new SdkUnknown(value);
        }
    }

    /* JADX INFO: compiled from: Engine.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/Engine$Generative;", "Laws/sdk/kotlin/services/polly/model/Engine;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Generative extends Engine {
        public static final Generative INSTANCE = new Generative();
        private static final String value = "generative";

        private Generative() {
            super(0);
        }

        public final String toString() {
            return "Generative";
        }
    }

    /* JADX INFO: compiled from: Engine.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/Engine$LongForm;", "Laws/sdk/kotlin/services/polly/model/Engine;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LongForm extends Engine {
        public static final LongForm INSTANCE = new LongForm();
        private static final String value = "long-form";

        private LongForm() {
            super(0);
        }

        public final String toString() {
            return "LongForm";
        }
    }

    /* JADX INFO: compiled from: Engine.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/Engine$Neural;", "Laws/sdk/kotlin/services/polly/model/Engine;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Neural extends Engine {
        public static final Neural INSTANCE = new Neural();
        private static final String value = "neural";

        private Neural() {
            super(0);
        }

        public final String toString() {
            return "Neural";
        }
    }

    /* JADX INFO: compiled from: Engine.kt */
    public static final class SdkUnknown extends Engine {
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

    /* JADX INFO: compiled from: Engine.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/Engine$Standard;", "Laws/sdk/kotlin/services/polly/model/Engine;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Standard extends Engine {
        public static final Standard INSTANCE = new Standard();
        private static final String value = Constants.COLLATION_STANDARD;

        private Standard() {
            super(0);
        }

        public final String toString() {
            return "Standard";
        }
    }

    private Engine() {
    }

    public /* synthetic */ Engine(int i2) {
        this();
    }
}

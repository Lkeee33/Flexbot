package aws.sdk.kotlin.services.comprehend.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelStatus.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\n\u0005\u0006\u0007\b\t\n\u000b\f\r\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ModelStatus;", "", "<init>", "()V", "Companion", "Deleting", "InError", "Stopped", "StopRequested", "Submitted", "Trained", "TrainedWithWarning", "Training", "SdkUnknown", "Laws/sdk/kotlin/services/comprehend/model/ModelStatus$Deleting;", "Laws/sdk/kotlin/services/comprehend/model/ModelStatus$InError;", "Laws/sdk/kotlin/services/comprehend/model/ModelStatus$SdkUnknown;", "Laws/sdk/kotlin/services/comprehend/model/ModelStatus$StopRequested;", "Laws/sdk/kotlin/services/comprehend/model/ModelStatus$Stopped;", "Laws/sdk/kotlin/services/comprehend/model/ModelStatus$Submitted;", "Laws/sdk/kotlin/services/comprehend/model/ModelStatus$Trained;", "Laws/sdk/kotlin/services/comprehend/model/ModelStatus$TrainedWithWarning;", "Laws/sdk/kotlin/services/comprehend/model/ModelStatus$Training;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ModelStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<ModelStatus> values = CollectionsKt__CollectionsKt.listOf((Object[]) new ModelStatus[]{Deleting.INSTANCE, InError.INSTANCE, Stopped.INSTANCE, StopRequested.INSTANCE, Submitted.INSTANCE, Trained.INSTANCE, TrainedWithWarning.INSTANCE, Training.INSTANCE});

    /* JADX INFO: compiled from: ModelStatus.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ModelStatus$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/comprehend/model/ModelStatus;", "values", "Ljava/util/List;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static ModelStatus fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -1166336595:
                    if (value.equals("STOPPED")) {
                        return Stopped.INSTANCE;
                    }
                    break;
                case -1159694117:
                    if (value.equals("SUBMITTED")) {
                        return Submitted.INSTANCE;
                    }
                    break;
                case -605681839:
                    if (value.equals("STOP_REQUESTED")) {
                        return StopRequested.INSTANCE;
                    }
                    break;
                case -349230969:
                    if (value.equals("TRAINED")) {
                        return Trained.INSTANCE;
                    }
                    break;
                case 664140219:
                    if (value.equals("TRAINED_WITH_WARNING")) {
                        return TrainedWithWarning.INSTANCE;
                    }
                    break;
                case 1602343848:
                    if (value.equals("DELETING")) {
                        return Deleting.INSTANCE;
                    }
                    break;
                case 1667962446:
                    if (value.equals("IN_ERROR")) {
                        return InError.INSTANCE;
                    }
                    break;
                case 2058746074:
                    if (value.equals("TRAINING")) {
                        return Training.INSTANCE;
                    }
                    break;
            }
            return new SdkUnknown(value);
        }
    }

    /* JADX INFO: compiled from: ModelStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ModelStatus$Deleting;", "Laws/sdk/kotlin/services/comprehend/model/ModelStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Deleting extends ModelStatus {
        public static final Deleting INSTANCE = new Deleting();
        private static final String value = "DELETING";

        private Deleting() {
            super(0);
        }

        public final String toString() {
            return "Deleting";
        }
    }

    /* JADX INFO: compiled from: ModelStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ModelStatus$InError;", "Laws/sdk/kotlin/services/comprehend/model/ModelStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InError extends ModelStatus {
        public static final InError INSTANCE = new InError();
        private static final String value = "IN_ERROR";

        private InError() {
            super(0);
        }

        public final String toString() {
            return "InError";
        }
    }

    /* JADX INFO: compiled from: ModelStatus.kt */
    public static final class SdkUnknown extends ModelStatus {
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

    /* JADX INFO: compiled from: ModelStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ModelStatus$StopRequested;", "Laws/sdk/kotlin/services/comprehend/model/ModelStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class StopRequested extends ModelStatus {
        public static final StopRequested INSTANCE = new StopRequested();
        private static final String value = "STOP_REQUESTED";

        private StopRequested() {
            super(0);
        }

        public final String toString() {
            return "StopRequested";
        }
    }

    /* JADX INFO: compiled from: ModelStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ModelStatus$Stopped;", "Laws/sdk/kotlin/services/comprehend/model/ModelStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Stopped extends ModelStatus {
        public static final Stopped INSTANCE = new Stopped();
        private static final String value = "STOPPED";

        private Stopped() {
            super(0);
        }

        public final String toString() {
            return "Stopped";
        }
    }

    /* JADX INFO: compiled from: ModelStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ModelStatus$Submitted;", "Laws/sdk/kotlin/services/comprehend/model/ModelStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Submitted extends ModelStatus {
        public static final Submitted INSTANCE = new Submitted();
        private static final String value = "SUBMITTED";

        private Submitted() {
            super(0);
        }

        public final String toString() {
            return "Submitted";
        }
    }

    /* JADX INFO: compiled from: ModelStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ModelStatus$Trained;", "Laws/sdk/kotlin/services/comprehend/model/ModelStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Trained extends ModelStatus {
        public static final Trained INSTANCE = new Trained();
        private static final String value = "TRAINED";

        private Trained() {
            super(0);
        }

        public final String toString() {
            return "Trained";
        }
    }

    /* JADX INFO: compiled from: ModelStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ModelStatus$TrainedWithWarning;", "Laws/sdk/kotlin/services/comprehend/model/ModelStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TrainedWithWarning extends ModelStatus {
        public static final TrainedWithWarning INSTANCE = new TrainedWithWarning();
        private static final String value = "TRAINED_WITH_WARNING";

        private TrainedWithWarning() {
            super(0);
        }

        public final String toString() {
            return "TrainedWithWarning";
        }
    }

    /* JADX INFO: compiled from: ModelStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ModelStatus$Training;", "Laws/sdk/kotlin/services/comprehend/model/ModelStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Training extends ModelStatus {
        public static final Training INSTANCE = new Training();
        private static final String value = "TRAINING";

        private Training() {
            super(0);
        }

        public final String toString() {
            return "Training";
        }
    }

    private ModelStatus() {
    }

    public /* synthetic */ ModelStatus(int i2) {
        this();
    }
}

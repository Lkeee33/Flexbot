package aws.sdk.kotlin.services.polly.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.guidance.GuidanceActions;
import com.amazon.rabbit.flexOnboardingRabbitAndroid.singpass.SingpassFlowHandler;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskStatus.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0006\u0005\u0006\u0007\b\t\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Laws/sdk/kotlin/services/polly/model/TaskStatus;", "", "<init>", "()V", "Companion", GuidanceActions.COMPLETED, "Failed", "InProgress", "Scheduled", "SdkUnknown", "Laws/sdk/kotlin/services/polly/model/TaskStatus$Completed;", "Laws/sdk/kotlin/services/polly/model/TaskStatus$Failed;", "Laws/sdk/kotlin/services/polly/model/TaskStatus$InProgress;", "Laws/sdk/kotlin/services/polly/model/TaskStatus$Scheduled;", "Laws/sdk/kotlin/services/polly/model/TaskStatus$SdkUnknown;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class TaskStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<TaskStatus> values = CollectionsKt__CollectionsKt.listOf((Object[]) new TaskStatus[]{Completed.INSTANCE, Failed.INSTANCE, InProgress.INSTANCE, Scheduled.INSTANCE});

    /* JADX INFO: compiled from: TaskStatus.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/polly/model/TaskStatus$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/polly/model/TaskStatus;", "values", "Ljava/util/List;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: TaskStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/TaskStatus$Completed;", "Laws/sdk/kotlin/services/polly/model/TaskStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Completed extends TaskStatus {
        public static final Completed INSTANCE = new Completed();
        private static final String value = "completed";

        private Completed() {
            super(0);
        }

        public final String toString() {
            return GuidanceActions.COMPLETED;
        }
    }

    /* JADX INFO: compiled from: TaskStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/TaskStatus$Failed;", "Laws/sdk/kotlin/services/polly/model/TaskStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Failed extends TaskStatus {
        public static final Failed INSTANCE = new Failed();
        private static final String value = SingpassFlowHandler.STATUS_FAILED;

        private Failed() {
            super(0);
        }

        public final String toString() {
            return "Failed";
        }
    }

    /* JADX INFO: compiled from: TaskStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/TaskStatus$InProgress;", "Laws/sdk/kotlin/services/polly/model/TaskStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InProgress extends TaskStatus {
        public static final InProgress INSTANCE = new InProgress();
        private static final String value = "inProgress";

        private InProgress() {
            super(0);
        }

        public final String toString() {
            return "InProgress";
        }
    }

    /* JADX INFO: compiled from: TaskStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/TaskStatus$Scheduled;", "Laws/sdk/kotlin/services/polly/model/TaskStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Scheduled extends TaskStatus {
        public static final Scheduled INSTANCE = new Scheduled();
        private static final String value = "scheduled";

        private Scheduled() {
            super(0);
        }

        public final String toString() {
            return "Scheduled";
        }
    }

    /* JADX INFO: compiled from: TaskStatus.kt */
    public static final class SdkUnknown extends TaskStatus {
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

    private TaskStatus() {
    }

    public /* synthetic */ TaskStatus(int i2) {
        this();
    }
}

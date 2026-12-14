package aws.sdk.kotlin.services.comprehend.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.guidance.GuidanceActions;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JobStatus.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\b\u0005\u0006\u0007\b\t\n\u000b\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\f\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/JobStatus;", "", "<init>", "()V", "Companion", GuidanceActions.COMPLETED, "Failed", "InProgress", "Stopped", "StopRequested", "Submitted", "SdkUnknown", "Laws/sdk/kotlin/services/comprehend/model/JobStatus$Completed;", "Laws/sdk/kotlin/services/comprehend/model/JobStatus$Failed;", "Laws/sdk/kotlin/services/comprehend/model/JobStatus$InProgress;", "Laws/sdk/kotlin/services/comprehend/model/JobStatus$SdkUnknown;", "Laws/sdk/kotlin/services/comprehend/model/JobStatus$StopRequested;", "Laws/sdk/kotlin/services/comprehend/model/JobStatus$Stopped;", "Laws/sdk/kotlin/services/comprehend/model/JobStatus$Submitted;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class JobStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<JobStatus> values = CollectionsKt__CollectionsKt.listOf((Object[]) new JobStatus[]{Completed.INSTANCE, Failed.INSTANCE, InProgress.INSTANCE, Stopped.INSTANCE, StopRequested.INSTANCE, Submitted.INSTANCE});

    /* JADX INFO: compiled from: JobStatus.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/JobStatus$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/comprehend/model/JobStatus;", "values", "Ljava/util/List;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static JobStatus fromValue(String value) {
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
                case -604548089:
                    if (value.equals("IN_PROGRESS")) {
                        return InProgress.INSTANCE;
                    }
                    break;
                case 1383663147:
                    if (value.equals("COMPLETED")) {
                        return Completed.INSTANCE;
                    }
                    break;
                case 2066319421:
                    if (value.equals("FAILED")) {
                        return Failed.INSTANCE;
                    }
                    break;
            }
            return new SdkUnknown(value);
        }
    }

    /* JADX INFO: compiled from: JobStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/JobStatus$Completed;", "Laws/sdk/kotlin/services/comprehend/model/JobStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Completed extends JobStatus {
        public static final Completed INSTANCE = new Completed();
        private static final String value = "COMPLETED";

        private Completed() {
            super(0);
        }

        public final String toString() {
            return GuidanceActions.COMPLETED;
        }
    }

    /* JADX INFO: compiled from: JobStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/JobStatus$Failed;", "Laws/sdk/kotlin/services/comprehend/model/JobStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Failed extends JobStatus {
        public static final Failed INSTANCE = new Failed();
        private static final String value = "FAILED";

        private Failed() {
            super(0);
        }

        public final String toString() {
            return "Failed";
        }
    }

    /* JADX INFO: compiled from: JobStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/JobStatus$InProgress;", "Laws/sdk/kotlin/services/comprehend/model/JobStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InProgress extends JobStatus {
        public static final InProgress INSTANCE = new InProgress();
        private static final String value = "IN_PROGRESS";

        private InProgress() {
            super(0);
        }

        public final String toString() {
            return "InProgress";
        }
    }

    /* JADX INFO: compiled from: JobStatus.kt */
    public static final class SdkUnknown extends JobStatus {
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

    /* JADX INFO: compiled from: JobStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/JobStatus$StopRequested;", "Laws/sdk/kotlin/services/comprehend/model/JobStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class StopRequested extends JobStatus {
        public static final StopRequested INSTANCE = new StopRequested();
        private static final String value = "STOP_REQUESTED";

        private StopRequested() {
            super(0);
        }

        public final String toString() {
            return "StopRequested";
        }
    }

    /* JADX INFO: compiled from: JobStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/JobStatus$Stopped;", "Laws/sdk/kotlin/services/comprehend/model/JobStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Stopped extends JobStatus {
        public static final Stopped INSTANCE = new Stopped();
        private static final String value = "STOPPED";

        private Stopped() {
            super(0);
        }

        public final String toString() {
            return "Stopped";
        }
    }

    /* JADX INFO: compiled from: JobStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/JobStatus$Submitted;", "Laws/sdk/kotlin/services/comprehend/model/JobStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Submitted extends JobStatus {
        public static final Submitted INSTANCE = new Submitted();
        private static final String value = "SUBMITTED";

        private Submitted() {
            super(0);
        }

        public final String toString() {
            return "Submitted";
        }
    }

    private JobStatus() {
    }

    public /* synthetic */ JobStatus(int i2) {
        this();
    }
}

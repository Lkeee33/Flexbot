package aws.sdk.kotlin.services.rekognition.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaAnalysisJobStatus.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0007\u0005\u0006\u0007\b\t\n\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobStatus;", "", "<init>", "()V", "Companion", "Created", "Failed", "InProgress", "Queued", "Succeeded", "SdkUnknown", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobStatus$Created;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobStatus$Failed;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobStatus$InProgress;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobStatus$Queued;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobStatus$SdkUnknown;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobStatus$Succeeded;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MediaAnalysisJobStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<MediaAnalysisJobStatus> values = CollectionsKt__CollectionsKt.listOf((Object[]) new MediaAnalysisJobStatus[]{Created.INSTANCE, Failed.INSTANCE, InProgress.INSTANCE, Queued.INSTANCE, Succeeded.INSTANCE});

    /* JADX INFO: compiled from: MediaAnalysisJobStatus.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobStatus$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobStatus;", "values", "Ljava/util/List;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: MediaAnalysisJobStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobStatus$Created;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Created extends MediaAnalysisJobStatus {
        public static final Created INSTANCE = new Created();
        private static final String value = "CREATED";

        private Created() {
            super(0);
        }

        public final String toString() {
            return "Created";
        }
    }

    /* JADX INFO: compiled from: MediaAnalysisJobStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobStatus$Failed;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Failed extends MediaAnalysisJobStatus {
        public static final Failed INSTANCE = new Failed();
        private static final String value = "FAILED";

        private Failed() {
            super(0);
        }

        public final String toString() {
            return "Failed";
        }
    }

    /* JADX INFO: compiled from: MediaAnalysisJobStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobStatus$InProgress;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InProgress extends MediaAnalysisJobStatus {
        public static final InProgress INSTANCE = new InProgress();
        private static final String value = "IN_PROGRESS";

        private InProgress() {
            super(0);
        }

        public final String toString() {
            return "InProgress";
        }
    }

    /* JADX INFO: compiled from: MediaAnalysisJobStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobStatus$Queued;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Queued extends MediaAnalysisJobStatus {
        public static final Queued INSTANCE = new Queued();
        private static final String value = "QUEUED";

        private Queued() {
            super(0);
        }

        public final String toString() {
            return "Queued";
        }
    }

    /* JADX INFO: compiled from: MediaAnalysisJobStatus.kt */
    public static final class SdkUnknown extends MediaAnalysisJobStatus {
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

    /* JADX INFO: compiled from: MediaAnalysisJobStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobStatus$Succeeded;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Succeeded extends MediaAnalysisJobStatus {
        public static final Succeeded INSTANCE = new Succeeded();
        private static final String value = "SUCCEEDED";

        private Succeeded() {
            super(0);
        }

        public final String toString() {
            return "Succeeded";
        }
    }

    private MediaAnalysisJobStatus() {
    }

    public /* synthetic */ MediaAnalysisJobStatus(int i2) {
        this();
    }
}

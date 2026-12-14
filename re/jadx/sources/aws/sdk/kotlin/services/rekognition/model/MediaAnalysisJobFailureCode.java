package aws.sdk.kotlin.services.rekognition.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaAnalysisJobFailureCode.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u000b\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode;", "", "<init>", "()V", "Companion", "AccessDenied", "InternalError", "InvalidKmsKey", "InvalidManifest", "InvalidOutputConfig", "InvalidS3Object", "ResourceNotFound", "ResourceNotReady", "Throttled", "SdkUnknown", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode$AccessDenied;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode$InternalError;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode$InvalidKmsKey;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode$InvalidManifest;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode$InvalidOutputConfig;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode$InvalidS3Object;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode$ResourceNotFound;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode$ResourceNotReady;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode$SdkUnknown;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode$Throttled;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MediaAnalysisJobFailureCode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<MediaAnalysisJobFailureCode> values = CollectionsKt__CollectionsKt.listOf((Object[]) new MediaAnalysisJobFailureCode[]{AccessDenied.INSTANCE, InternalError.INSTANCE, InvalidKmsKey.INSTANCE, InvalidManifest.INSTANCE, InvalidOutputConfig.INSTANCE, InvalidS3Object.INSTANCE, ResourceNotFound.INSTANCE, ResourceNotReady.INSTANCE, Throttled.INSTANCE});

    /* JADX INFO: compiled from: MediaAnalysisJobFailureCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode$AccessDenied;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AccessDenied extends MediaAnalysisJobFailureCode {
        public static final AccessDenied INSTANCE = new AccessDenied();
        private static final String value = "ACCESS_DENIED";

        private AccessDenied() {
            super(0);
        }

        public final String toString() {
            return "AccessDenied";
        }
    }

    /* JADX INFO: compiled from: MediaAnalysisJobFailureCode.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode;", "values", "Ljava/util/List;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: MediaAnalysisJobFailureCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode$InternalError;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InternalError extends MediaAnalysisJobFailureCode {
        public static final InternalError INSTANCE = new InternalError();
        private static final String value = "INTERNAL_ERROR";

        private InternalError() {
            super(0);
        }

        public final String toString() {
            return "InternalError";
        }
    }

    /* JADX INFO: compiled from: MediaAnalysisJobFailureCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode$InvalidKmsKey;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InvalidKmsKey extends MediaAnalysisJobFailureCode {
        public static final InvalidKmsKey INSTANCE = new InvalidKmsKey();
        private static final String value = "INVALID_KMS_KEY";

        private InvalidKmsKey() {
            super(0);
        }

        public final String toString() {
            return "InvalidKmsKey";
        }
    }

    /* JADX INFO: compiled from: MediaAnalysisJobFailureCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode$InvalidManifest;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InvalidManifest extends MediaAnalysisJobFailureCode {
        public static final InvalidManifest INSTANCE = new InvalidManifest();
        private static final String value = "INVALID_MANIFEST";

        private InvalidManifest() {
            super(0);
        }

        public final String toString() {
            return "InvalidManifest";
        }
    }

    /* JADX INFO: compiled from: MediaAnalysisJobFailureCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode$InvalidOutputConfig;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InvalidOutputConfig extends MediaAnalysisJobFailureCode {
        public static final InvalidOutputConfig INSTANCE = new InvalidOutputConfig();
        private static final String value = "INVALID_OUTPUT_CONFIG";

        private InvalidOutputConfig() {
            super(0);
        }

        public final String toString() {
            return "InvalidOutputConfig";
        }
    }

    /* JADX INFO: compiled from: MediaAnalysisJobFailureCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode$InvalidS3Object;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InvalidS3Object extends MediaAnalysisJobFailureCode {
        public static final InvalidS3Object INSTANCE = new InvalidS3Object();
        private static final String value = "INVALID_S3_OBJECT";

        private InvalidS3Object() {
            super(0);
        }

        public final String toString() {
            return "InvalidS3Object";
        }
    }

    /* JADX INFO: compiled from: MediaAnalysisJobFailureCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode$ResourceNotFound;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ResourceNotFound extends MediaAnalysisJobFailureCode {
        public static final ResourceNotFound INSTANCE = new ResourceNotFound();
        private static final String value = "RESOURCE_NOT_FOUND";

        private ResourceNotFound() {
            super(0);
        }

        public final String toString() {
            return "ResourceNotFound";
        }
    }

    /* JADX INFO: compiled from: MediaAnalysisJobFailureCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode$ResourceNotReady;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ResourceNotReady extends MediaAnalysisJobFailureCode {
        public static final ResourceNotReady INSTANCE = new ResourceNotReady();
        private static final String value = "RESOURCE_NOT_READY";

        private ResourceNotReady() {
            super(0);
        }

        public final String toString() {
            return "ResourceNotReady";
        }
    }

    /* JADX INFO: compiled from: MediaAnalysisJobFailureCode.kt */
    public static final class SdkUnknown extends MediaAnalysisJobFailureCode {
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

    /* JADX INFO: compiled from: MediaAnalysisJobFailureCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode$Throttled;", "Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Throttled extends MediaAnalysisJobFailureCode {
        public static final Throttled INSTANCE = new Throttled();
        private static final String value = "THROTTLED";

        private Throttled() {
            super(0);
        }

        public final String toString() {
            return "Throttled";
        }
    }

    private MediaAnalysisJobFailureCode() {
    }

    public /* synthetic */ MediaAnalysisJobFailureCode(int i2) {
        this();
    }
}

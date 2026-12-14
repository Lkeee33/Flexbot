package aws.sdk.kotlin.services.textract.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import com.amazon.transportstops.model.StopRiskStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdapterVersionStatus.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0007\u0005\u0006\u0007\b\t\n\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Laws/sdk/kotlin/services/textract/model/AdapterVersionStatus;", "", "<init>", "()V", "Companion", "Active", "AtRisk", "CreationError", "CreationInProgress", "Deprecated", "SdkUnknown", "Laws/sdk/kotlin/services/textract/model/AdapterVersionStatus$Active;", "Laws/sdk/kotlin/services/textract/model/AdapterVersionStatus$AtRisk;", "Laws/sdk/kotlin/services/textract/model/AdapterVersionStatus$CreationError;", "Laws/sdk/kotlin/services/textract/model/AdapterVersionStatus$CreationInProgress;", "Laws/sdk/kotlin/services/textract/model/AdapterVersionStatus$Deprecated;", "Laws/sdk/kotlin/services/textract/model/AdapterVersionStatus$SdkUnknown;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AdapterVersionStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<AdapterVersionStatus> values = CollectionsKt__CollectionsKt.listOf((Object[]) new AdapterVersionStatus[]{Active.INSTANCE, AtRisk.INSTANCE, CreationError.INSTANCE, CreationInProgress.INSTANCE, Deprecated.INSTANCE});

    /* JADX INFO: compiled from: AdapterVersionStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/AdapterVersionStatus$Active;", "Laws/sdk/kotlin/services/textract/model/AdapterVersionStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Active extends AdapterVersionStatus {
        public static final Active INSTANCE = new Active();
        private static final String value = "ACTIVE";

        private Active() {
            super(0);
        }

        public final String toString() {
            return "Active";
        }
    }

    /* JADX INFO: compiled from: AdapterVersionStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/AdapterVersionStatus$AtRisk;", "Laws/sdk/kotlin/services/textract/model/AdapterVersionStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AtRisk extends AdapterVersionStatus {
        public static final AtRisk INSTANCE = new AtRisk();
        private static final String value = StopRiskStatus.AT_RISK;

        private AtRisk() {
            super(0);
        }

        public final String toString() {
            return "AtRisk";
        }
    }

    /* JADX INFO: compiled from: AdapterVersionStatus.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/textract/model/AdapterVersionStatus$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/textract/model/AdapterVersionStatus;", "values", "Ljava/util/List;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: AdapterVersionStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/AdapterVersionStatus$CreationError;", "Laws/sdk/kotlin/services/textract/model/AdapterVersionStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CreationError extends AdapterVersionStatus {
        public static final CreationError INSTANCE = new CreationError();
        private static final String value = "CREATION_ERROR";

        private CreationError() {
            super(0);
        }

        public final String toString() {
            return "CreationError";
        }
    }

    /* JADX INFO: compiled from: AdapterVersionStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/AdapterVersionStatus$CreationInProgress;", "Laws/sdk/kotlin/services/textract/model/AdapterVersionStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CreationInProgress extends AdapterVersionStatus {
        public static final CreationInProgress INSTANCE = new CreationInProgress();
        private static final String value = "CREATION_IN_PROGRESS";

        private CreationInProgress() {
            super(0);
        }

        public final String toString() {
            return "CreationInProgress";
        }
    }

    /* JADX INFO: compiled from: AdapterVersionStatus.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/AdapterVersionStatus$Deprecated;", "Laws/sdk/kotlin/services/textract/model/AdapterVersionStatus;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Deprecated extends AdapterVersionStatus {
        public static final Deprecated INSTANCE = new Deprecated();
        private static final String value = "DEPRECATED";

        private Deprecated() {
            super(0);
        }

        public final String toString() {
            return "Deprecated";
        }
    }

    /* JADX INFO: compiled from: AdapterVersionStatus.kt */
    public static final class SdkUnknown extends AdapterVersionStatus {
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

    private AdapterVersionStatus() {
    }

    public /* synthetic */ AdapterVersionStatus(int i2) {
        this();
    }
}

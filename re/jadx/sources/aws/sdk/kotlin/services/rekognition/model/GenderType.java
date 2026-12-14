package aws.sdk.kotlin.services.rekognition.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GenderType.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0004\u0005\u0006\u0007\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\b\t\n¨\u0006\u000b"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/GenderType;", "", "<init>", "()V", "Companion", "Female", "Male", "SdkUnknown", "Laws/sdk/kotlin/services/rekognition/model/GenderType$Female;", "Laws/sdk/kotlin/services/rekognition/model/GenderType$Male;", "Laws/sdk/kotlin/services/rekognition/model/GenderType$SdkUnknown;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class GenderType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<GenderType> values = CollectionsKt__CollectionsKt.listOf((Object[]) new GenderType[]{Female.INSTANCE, Male.INSTANCE});

    /* JADX INFO: compiled from: GenderType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/GenderType$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/rekognition/model/GenderType;", "values", "Ljava/util/List;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static GenderType fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (Intrinsics.areEqual(value, "Female")) {
                return Female.INSTANCE;
            }
            return Intrinsics.areEqual(value, "Male") ? Male.INSTANCE : new SdkUnknown(value);
        }
    }

    /* JADX INFO: compiled from: GenderType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/GenderType$Female;", "Laws/sdk/kotlin/services/rekognition/model/GenderType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Female extends GenderType {
        public static final Female INSTANCE = new Female();
        private static final String value = "Female";

        private Female() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.GenderType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Female";
        }
    }

    /* JADX INFO: compiled from: GenderType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/GenderType$Male;", "Laws/sdk/kotlin/services/rekognition/model/GenderType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Male extends GenderType {
        public static final Male INSTANCE = new Male();
        private static final String value = "Male";

        private Male() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.rekognition.model.GenderType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Male";
        }
    }

    /* JADX INFO: compiled from: GenderType.kt */
    public static final class SdkUnknown extends GenderType {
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

        @Override // aws.sdk.kotlin.services.rekognition.model.GenderType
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

    private GenderType() {
    }

    public /* synthetic */ GenderType(int i2) {
        this();
    }

    public abstract String getValue();
}

package aws.sdk.kotlin.services.textract.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureType.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0007\u0005\u0006\u0007\b\t\n\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Laws/sdk/kotlin/services/textract/model/FeatureType;", "", "<init>", "()V", "Companion", "Forms", "Layout", "Queries", "Signatures", "Tables", "SdkUnknown", "Laws/sdk/kotlin/services/textract/model/FeatureType$Forms;", "Laws/sdk/kotlin/services/textract/model/FeatureType$Layout;", "Laws/sdk/kotlin/services/textract/model/FeatureType$Queries;", "Laws/sdk/kotlin/services/textract/model/FeatureType$SdkUnknown;", "Laws/sdk/kotlin/services/textract/model/FeatureType$Signatures;", "Laws/sdk/kotlin/services/textract/model/FeatureType$Tables;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class FeatureType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<FeatureType> values = CollectionsKt__CollectionsKt.listOf((Object[]) new FeatureType[]{Forms.INSTANCE, Layout.INSTANCE, Queries.INSTANCE, Signatures.INSTANCE, Tables.INSTANCE});

    /* JADX INFO: compiled from: FeatureType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/textract/model/FeatureType$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/textract/model/FeatureType;", "values", "Ljava/util/List;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static FeatureType fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -2056392918:
                    if (value.equals("LAYOUT")) {
                        return Layout.INSTANCE;
                    }
                    break;
                case -1828048283:
                    if (value.equals("TABLES")) {
                        return Tables.INSTANCE;
                    }
                    break;
                case -593532229:
                    if (value.equals("SIGNATURES")) {
                        return Signatures.INSTANCE;
                    }
                    break;
                case 67081231:
                    if (value.equals("FORMS")) {
                        return Forms.INSTANCE;
                    }
                    break;
                case 1373070150:
                    if (value.equals("QUERIES")) {
                        return Queries.INSTANCE;
                    }
                    break;
            }
            return new SdkUnknown(value);
        }
    }

    /* JADX INFO: compiled from: FeatureType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/FeatureType$Forms;", "Laws/sdk/kotlin/services/textract/model/FeatureType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Forms extends FeatureType {
        public static final Forms INSTANCE = new Forms();
        private static final String value = "FORMS";

        private Forms() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.textract.model.FeatureType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Forms";
        }
    }

    /* JADX INFO: compiled from: FeatureType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/FeatureType$Layout;", "Laws/sdk/kotlin/services/textract/model/FeatureType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Layout extends FeatureType {
        public static final Layout INSTANCE = new Layout();
        private static final String value = "LAYOUT";

        private Layout() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.textract.model.FeatureType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Layout";
        }
    }

    /* JADX INFO: compiled from: FeatureType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/FeatureType$Queries;", "Laws/sdk/kotlin/services/textract/model/FeatureType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Queries extends FeatureType {
        public static final Queries INSTANCE = new Queries();
        private static final String value = "QUERIES";

        private Queries() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.textract.model.FeatureType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Queries";
        }
    }

    /* JADX INFO: compiled from: FeatureType.kt */
    public static final class SdkUnknown extends FeatureType {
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

        @Override // aws.sdk.kotlin.services.textract.model.FeatureType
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

    /* JADX INFO: compiled from: FeatureType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/FeatureType$Signatures;", "Laws/sdk/kotlin/services/textract/model/FeatureType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Signatures extends FeatureType {
        public static final Signatures INSTANCE = new Signatures();
        private static final String value = "SIGNATURES";

        private Signatures() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.textract.model.FeatureType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Signatures";
        }
    }

    /* JADX INFO: compiled from: FeatureType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/FeatureType$Tables;", "Laws/sdk/kotlin/services/textract/model/FeatureType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Tables extends FeatureType {
        public static final Tables INSTANCE = new Tables();
        private static final String value = "TABLES";

        private Tables() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.textract.model.FeatureType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Tables";
        }
    }

    private FeatureType() {
    }

    public /* synthetic */ FeatureType(int i2) {
        this();
    }

    public abstract String getValue();
}

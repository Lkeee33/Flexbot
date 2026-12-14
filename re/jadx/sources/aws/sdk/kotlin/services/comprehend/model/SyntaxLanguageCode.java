package aws.sdk.kotlin.services.comprehend.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import com.amazon.rabbit.breaks.perks.PerksBannerProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SyntaxLanguageCode.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\b\u0005\u0006\u0007\b\t\n\u000b\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\f\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode;", "", "<init>", "()V", "Companion", "De", "En", "Es", "Fr", "It", "Pt", "SdkUnknown", "Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode$De;", "Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode$En;", "Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode$Es;", "Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode$Fr;", "Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode$It;", "Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode$Pt;", "Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode$SdkUnknown;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class SyntaxLanguageCode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<SyntaxLanguageCode> values = CollectionsKt__CollectionsKt.listOf((Object[]) new SyntaxLanguageCode[]{De.INSTANCE, En.INSTANCE, Es.INSTANCE, Fr.INSTANCE, It.INSTANCE, Pt.INSTANCE});

    /* JADX INFO: compiled from: SyntaxLanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode;", "values", "Ljava/util/List;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static SyntaxLanguageCode fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            int iHashCode = value.hashCode();
            if (iHashCode != 3201) {
                if (iHashCode != 3241) {
                    if (iHashCode != 3246) {
                        if (iHashCode != 3276) {
                            if (iHashCode != 3371) {
                                if (iHashCode == 3588 && value.equals("pt")) {
                                    return Pt.INSTANCE;
                                }
                            } else if (value.equals("it")) {
                                return It.INSTANCE;
                            }
                        } else if (value.equals("fr")) {
                            return Fr.INSTANCE;
                        }
                    } else if (value.equals("es")) {
                        return Es.INSTANCE;
                    }
                } else if (value.equals(PerksBannerProvider.FALLBACK_LANGUAGE)) {
                    return En.INSTANCE;
                }
            } else if (value.equals("de")) {
                return De.INSTANCE;
            }
            return new SdkUnknown(value);
        }
    }

    /* JADX INFO: compiled from: SyntaxLanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode$De;", "Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class De extends SyntaxLanguageCode {
        public static final De INSTANCE = new De();
        private static final String value = "de";

        private De() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.SyntaxLanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "De";
        }
    }

    /* JADX INFO: compiled from: SyntaxLanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode$En;", "Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class En extends SyntaxLanguageCode {
        public static final En INSTANCE = new En();
        private static final String value = PerksBannerProvider.FALLBACK_LANGUAGE;

        private En() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.SyntaxLanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "En";
        }
    }

    /* JADX INFO: compiled from: SyntaxLanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode$Es;", "Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Es extends SyntaxLanguageCode {
        public static final Es INSTANCE = new Es();
        private static final String value = "es";

        private Es() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.SyntaxLanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Es";
        }
    }

    /* JADX INFO: compiled from: SyntaxLanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode$Fr;", "Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Fr extends SyntaxLanguageCode {
        public static final Fr INSTANCE = new Fr();
        private static final String value = "fr";

        private Fr() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.SyntaxLanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Fr";
        }
    }

    /* JADX INFO: compiled from: SyntaxLanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode$It;", "Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class It extends SyntaxLanguageCode {
        public static final It INSTANCE = new It();
        private static final String value = "it";

        private It() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.SyntaxLanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "It";
        }
    }

    /* JADX INFO: compiled from: SyntaxLanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode$Pt;", "Laws/sdk/kotlin/services/comprehend/model/SyntaxLanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Pt extends SyntaxLanguageCode {
        public static final Pt INSTANCE = new Pt();
        private static final String value = "pt";

        private Pt() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.SyntaxLanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Pt";
        }
    }

    /* JADX INFO: compiled from: SyntaxLanguageCode.kt */
    public static final class SdkUnknown extends SyntaxLanguageCode {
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

        @Override // aws.sdk.kotlin.services.comprehend.model.SyntaxLanguageCode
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

    private SyntaxLanguageCode() {
    }

    public /* synthetic */ SyntaxLanguageCode(int i2) {
        this();
    }

    public abstract String getValue();
}

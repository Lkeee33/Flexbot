package aws.sdk.kotlin.services.comprehend.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import com.amazon.rabbit.breaks.perks.PerksBannerProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.crypto.mlkem.MLKEMEngine;

/* JADX INFO: compiled from: LanguageCode.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u000e\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\r\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e¨\u0006\u001f"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/LanguageCode;", "", "<init>", "()V", "Companion", "Ar", "De", "En", "Es", "Fr", "Hi", "It", "Ja", "Ko", "Pt", "Zh", "ZhTw", "SdkUnknown", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode$Ar;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode$De;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode$En;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode$Es;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode$Fr;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode$Hi;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode$It;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode$Ja;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode$Ko;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode$Pt;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode$SdkUnknown;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode$Zh;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode$ZhTw;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class LanguageCode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<LanguageCode> values = CollectionsKt__CollectionsKt.listOf((Object[]) new LanguageCode[]{Ar.INSTANCE, De.INSTANCE, En.INSTANCE, Es.INSTANCE, Fr.INSTANCE, Hi.INSTANCE, It.INSTANCE, Ja.INSTANCE, Ko.INSTANCE, Pt.INSTANCE, Zh.INSTANCE, ZhTw.INSTANCE});

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/LanguageCode$Ar;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Ar extends LanguageCode {
        public static final Ar INSTANCE = new Ar();
        private static final String value = "ar";

        private Ar() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Ar";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/LanguageCode$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode;", "values", "Ljava/util/List;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static LanguageCode fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case 3121:
                    if (value.equals("ar")) {
                        return Ar.INSTANCE;
                    }
                    break;
                case 3201:
                    if (value.equals("de")) {
                        return De.INSTANCE;
                    }
                    break;
                case 3241:
                    if (value.equals(PerksBannerProvider.FALLBACK_LANGUAGE)) {
                        return En.INSTANCE;
                    }
                    break;
                case 3246:
                    if (value.equals("es")) {
                        return Es.INSTANCE;
                    }
                    break;
                case 3276:
                    if (value.equals("fr")) {
                        return Fr.INSTANCE;
                    }
                    break;
                case MLKEMEngine.KyberQ /* 3329 */:
                    if (value.equals("hi")) {
                        return Hi.INSTANCE;
                    }
                    break;
                case 3371:
                    if (value.equals("it")) {
                        return It.INSTANCE;
                    }
                    break;
                case 3383:
                    if (value.equals("ja")) {
                        return Ja.INSTANCE;
                    }
                    break;
                case 3428:
                    if (value.equals("ko")) {
                        return Ko.INSTANCE;
                    }
                    break;
                case 3588:
                    if (value.equals("pt")) {
                        return Pt.INSTANCE;
                    }
                    break;
                case 3886:
                    if (value.equals("zh")) {
                        return Zh.INSTANCE;
                    }
                    break;
                case 115813762:
                    if (value.equals("zh-TW")) {
                        return ZhTw.INSTANCE;
                    }
                    break;
            }
            return new SdkUnknown(value);
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/LanguageCode$De;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class De extends LanguageCode {
        public static final De INSTANCE = new De();
        private static final String value = "de";

        private De() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "De";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/LanguageCode$En;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class En extends LanguageCode {
        public static final En INSTANCE = new En();
        private static final String value = PerksBannerProvider.FALLBACK_LANGUAGE;

        private En() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "En";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/LanguageCode$Es;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Es extends LanguageCode {
        public static final Es INSTANCE = new Es();
        private static final String value = "es";

        private Es() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Es";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/LanguageCode$Fr;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Fr extends LanguageCode {
        public static final Fr INSTANCE = new Fr();
        private static final String value = "fr";

        private Fr() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Fr";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/LanguageCode$Hi;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Hi extends LanguageCode {
        public static final Hi INSTANCE = new Hi();
        private static final String value = "hi";

        private Hi() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Hi";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/LanguageCode$It;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class It extends LanguageCode {
        public static final It INSTANCE = new It();
        private static final String value = "it";

        private It() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "It";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/LanguageCode$Ja;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Ja extends LanguageCode {
        public static final Ja INSTANCE = new Ja();
        private static final String value = "ja";

        private Ja() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Ja";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/LanguageCode$Ko;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Ko extends LanguageCode {
        public static final Ko INSTANCE = new Ko();
        private static final String value = "ko";

        private Ko() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Ko";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/LanguageCode$Pt;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Pt extends LanguageCode {
        public static final Pt INSTANCE = new Pt();
        private static final String value = "pt";

        private Pt() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Pt";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    public static final class SdkUnknown extends LanguageCode {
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

        @Override // aws.sdk.kotlin.services.comprehend.model.LanguageCode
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

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/LanguageCode$Zh;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Zh extends LanguageCode {
        public static final Zh INSTANCE = new Zh();
        private static final String value = "zh";

        private Zh() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Zh";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/LanguageCode$ZhTw;", "Laws/sdk/kotlin/services/comprehend/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ZhTw extends LanguageCode {
        public static final ZhTw INSTANCE = new ZhTw();
        private static final String value = "zh-TW";

        private ZhTw() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "ZhTw";
        }
    }

    private LanguageCode() {
    }

    public /* synthetic */ LanguageCode(int i2) {
        this();
    }

    public abstract String getValue();
}

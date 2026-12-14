package aws.sdk.kotlin.services.polly.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LanguageCode.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:,\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001+0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ¨\u0006["}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode;", "", "<init>", "()V", "Companion", "ArAe", "Arb", "CaEs", "CmnCn", "CsCz", "CyGb", "DaDk", "DeAt", "DeCh", "DeDe", "EnAu", "EnGb", "EnGbWls", "EnIe", "EnIn", "EnNz", "EnSg", "EnUs", "EnZa", "EsEs", "EsMx", "EsUs", "FiFi", "FrBe", "FrCa", "FrFr", "HiIn", "IsIs", "ItIt", "JaJp", "KoKr", "NbNo", "NlBe", "NlNl", "PlPl", "PtBr", "PtPt", "RoRo", "RuRu", "SvSe", "TrTr", "YueCn", "SdkUnknown", "Laws/sdk/kotlin/services/polly/model/LanguageCode$ArAe;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$Arb;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$CaEs;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$CmnCn;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$CsCz;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$CyGb;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$DaDk;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$DeAt;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$DeCh;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$DeDe;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$EnAu;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$EnGb;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$EnGbWls;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$EnIe;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$EnIn;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$EnNz;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$EnSg;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$EnUs;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$EnZa;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$EsEs;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$EsMx;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$EsUs;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$FiFi;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$FrBe;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$FrCa;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$FrFr;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$HiIn;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$IsIs;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$ItIt;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$JaJp;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$KoKr;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$NbNo;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$NlBe;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$NlNl;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$PlPl;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$PtBr;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$PtPt;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$RoRo;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$RuRu;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$SdkUnknown;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$SvSe;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$TrTr;", "Laws/sdk/kotlin/services/polly/model/LanguageCode$YueCn;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class LanguageCode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<LanguageCode> values = CollectionsKt__CollectionsKt.listOf((Object[]) new LanguageCode[]{ArAe.INSTANCE, Arb.INSTANCE, CaEs.INSTANCE, CmnCn.INSTANCE, CsCz.INSTANCE, CyGb.INSTANCE, DaDk.INSTANCE, DeAt.INSTANCE, DeCh.INSTANCE, DeDe.INSTANCE, EnAu.INSTANCE, EnGb.INSTANCE, EnGbWls.INSTANCE, EnIe.INSTANCE, EnIn.INSTANCE, EnNz.INSTANCE, EnSg.INSTANCE, EnUs.INSTANCE, EnZa.INSTANCE, EsEs.INSTANCE, EsMx.INSTANCE, EsUs.INSTANCE, FiFi.INSTANCE, FrBe.INSTANCE, FrCa.INSTANCE, FrFr.INSTANCE, HiIn.INSTANCE, IsIs.INSTANCE, ItIt.INSTANCE, JaJp.INSTANCE, KoKr.INSTANCE, NbNo.INSTANCE, NlBe.INSTANCE, NlNl.INSTANCE, PlPl.INSTANCE, PtBr.INSTANCE, PtPt.INSTANCE, RoRo.INSTANCE, RuRu.INSTANCE, SvSe.INSTANCE, TrTr.INSTANCE, YueCn.INSTANCE});

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$ArAe;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ArAe extends LanguageCode {
        public static final ArAe INSTANCE = new ArAe();
        private static final String value = "ar-AE";

        private ArAe() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "ArAe";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$Arb;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Arb extends LanguageCode {
        public static final Arb INSTANCE = new Arb();
        private static final String value = "arb";

        private Arb() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Arb";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$CaEs;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CaEs extends LanguageCode {
        public static final CaEs INSTANCE = new CaEs();
        private static final String value = "ca-ES";

        private CaEs() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "CaEs";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$CmnCn;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CmnCn extends LanguageCode {
        public static final CmnCn INSTANCE = new CmnCn();
        private static final String value = "cmn-CN";

        private CmnCn() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "CmnCn";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "values", "Ljava/util/List;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
                case -1356695148:
                    if (value.equals("cmn-CN")) {
                        return CmnCn.INSTANCE;
                    }
                    break;
                case -719733777:
                    if (value.equals("yue-CN")) {
                        return YueCn.INSTANCE;
                    }
                    break;
                case -350657072:
                    if (value.equals("en-GB-WLS")) {
                        return EnGbWls.INSTANCE;
                    }
                    break;
                case 96849:
                    if (value.equals("arb")) {
                        return Arb.INSTANCE;
                    }
                    break;
                case 93023040:
                    if (value.equals("ar-AE")) {
                        return ArAe.INSTANCE;
                    }
                    break;
                case 94363773:
                    if (value.equals("ca-ES")) {
                        return CaEs.INSTANCE;
                    }
                    break;
                case 94899956:
                    if (value.equals("cs-CZ")) {
                        return CsCz.INSTANCE;
                    }
                    break;
                case 95078802:
                    if (value.equals("cy-GB")) {
                        return CyGb.INSTANCE;
                    }
                    break;
                case 95287255:
                    if (value.equals("da-DK")) {
                        return DaDk.INSTANCE;
                    }
                    break;
                case 95406335:
                    if (value.equals("de-AT")) {
                        return DeAt.INSTANCE;
                    }
                    break;
                case 95406385:
                    if (value.equals("de-CH")) {
                        return DeCh.INSTANCE;
                    }
                    break;
                case 95406413:
                    if (value.equals("de-DE")) {
                        return DeDe.INSTANCE;
                    }
                    break;
                case 96597976:
                    if (value.equals("en-AU")) {
                        return EnAu.INSTANCE;
                    }
                    break;
                case 96598143:
                    if (value.equals("en-GB")) {
                        return EnGb.INSTANCE;
                    }
                    break;
                case 96598208:
                    if (value.equals("en-IE")) {
                        return EnIe.INSTANCE;
                    }
                    break;
                case 96598217:
                    if (value.equals("en-IN")) {
                        return EnIn.INSTANCE;
                    }
                    break;
                case 96598384:
                    if (value.equals("en-NZ")) {
                        return EnNz.INSTANCE;
                    }
                    break;
                case 96598520:
                    if (value.equals("en-SG")) {
                        return EnSg.INSTANCE;
                    }
                    break;
                case 96598594:
                    if (value.equals("en-US")) {
                        return EnUs.INSTANCE;
                    }
                    break;
                case 96598731:
                    if (value.equals("en-ZA")) {
                        return EnZa.INSTANCE;
                    }
                    break;
                case 96747053:
                    if (value.equals("es-ES")) {
                        return EsEs.INSTANCE;
                    }
                    break;
                case 96747306:
                    if (value.equals("es-MX")) {
                        return EsMx.INSTANCE;
                    }
                    break;
                case 96747549:
                    if (value.equals("es-US")) {
                        return EsUs.INSTANCE;
                    }
                    break;
                case 97372685:
                    if (value.equals("fi-FI")) {
                        return FiFi.INSTANCE;
                    }
                    break;
                case 97640676:
                    if (value.equals("fr-BE")) {
                        return FrBe.INSTANCE;
                    }
                    break;
                case 97640703:
                    if (value.equals("fr-CA")) {
                        return FrCa.INSTANCE;
                    }
                    break;
                case 97640813:
                    if (value.equals("fr-FR")) {
                        return FrFr.INSTANCE;
                    }
                    break;
                case 99219825:
                    if (value.equals("hi-IN")) {
                        return HiIn.INSTANCE;
                    }
                    break;
                case 100441261:
                    if (value.equals("is-IS")) {
                        return IsIs.INSTANCE;
                    }
                    break;
                case 100471053:
                    if (value.equals("it-IT")) {
                        return ItIt.INSTANCE;
                    }
                    break;
                case 100828572:
                    if (value.equals("ja-JP")) {
                        return JaJp.INSTANCE;
                    }
                    break;
                case 102169200:
                    if (value.equals("ko-KR")) {
                        return KoKr.INSTANCE;
                    }
                    break;
                case 104552570:
                    if (value.equals("nb-NO")) {
                        return NbNo.INSTANCE;
                    }
                    break;
                case 104850098:
                    if (value.equals("nl-BE")) {
                        return NlBe.INSTANCE;
                    }
                    break;
                case 104850477:
                    if (value.equals("nl-NL")) {
                        return NlNl.INSTANCE;
                    }
                    break;
                case 106697581:
                    if (value.equals("pl-PL")) {
                        return PlPl.INSTANCE;
                    }
                    break;
                case 106935481:
                    if (value.equals("pt-BR")) {
                        return PtBr.INSTANCE;
                    }
                    break;
                case 106935917:
                    if (value.equals("pt-PT")) {
                        return PtPt.INSTANCE;
                    }
                    break;
                case 108634061:
                    if (value.equals("ro-RO")) {
                        return RoRo.INSTANCE;
                    }
                    break;
                case 108812813:
                    if (value.equals("ru-RU")) {
                        return RuRu.INSTANCE;
                    }
                    break;
                case 109766140:
                    if (value.equals("sv-SE")) {
                        return SvSe.INSTANCE;
                    }
                    break;
                case 110570541:
                    if (value.equals("tr-TR")) {
                        return TrTr.INSTANCE;
                    }
                    break;
            }
            return new SdkUnknown(value);
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$CsCz;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CsCz extends LanguageCode {
        public static final CsCz INSTANCE = new CsCz();
        private static final String value = "cs-CZ";

        private CsCz() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "CsCz";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$CyGb;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CyGb extends LanguageCode {
        public static final CyGb INSTANCE = new CyGb();
        private static final String value = "cy-GB";

        private CyGb() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "CyGb";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$DaDk;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DaDk extends LanguageCode {
        public static final DaDk INSTANCE = new DaDk();
        private static final String value = "da-DK";

        private DaDk() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "DaDk";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$DeAt;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DeAt extends LanguageCode {
        public static final DeAt INSTANCE = new DeAt();
        private static final String value = "de-AT";

        private DeAt() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "DeAt";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$DeCh;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DeCh extends LanguageCode {
        public static final DeCh INSTANCE = new DeCh();
        private static final String value = "de-CH";

        private DeCh() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "DeCh";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$DeDe;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DeDe extends LanguageCode {
        public static final DeDe INSTANCE = new DeDe();
        private static final String value = "de-DE";

        private DeDe() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "DeDe";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$EnAu;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EnAu extends LanguageCode {
        public static final EnAu INSTANCE = new EnAu();
        private static final String value = "en-AU";

        private EnAu() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "EnAu";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$EnGb;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EnGb extends LanguageCode {
        public static final EnGb INSTANCE = new EnGb();
        private static final String value = "en-GB";

        private EnGb() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "EnGb";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$EnGbWls;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EnGbWls extends LanguageCode {
        public static final EnGbWls INSTANCE = new EnGbWls();
        private static final String value = "en-GB-WLS";

        private EnGbWls() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "EnGbWls";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$EnIe;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EnIe extends LanguageCode {
        public static final EnIe INSTANCE = new EnIe();
        private static final String value = "en-IE";

        private EnIe() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "EnIe";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$EnIn;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EnIn extends LanguageCode {
        public static final EnIn INSTANCE = new EnIn();
        private static final String value = "en-IN";

        private EnIn() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "EnIn";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$EnNz;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EnNz extends LanguageCode {
        public static final EnNz INSTANCE = new EnNz();
        private static final String value = "en-NZ";

        private EnNz() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "EnNz";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$EnSg;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EnSg extends LanguageCode {
        public static final EnSg INSTANCE = new EnSg();
        private static final String value = "en-SG";

        private EnSg() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "EnSg";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$EnUs;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EnUs extends LanguageCode {
        public static final EnUs INSTANCE = new EnUs();
        private static final String value = "en-US";

        private EnUs() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "EnUs";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$EnZa;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EnZa extends LanguageCode {
        public static final EnZa INSTANCE = new EnZa();
        private static final String value = "en-ZA";

        private EnZa() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "EnZa";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$EsEs;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EsEs extends LanguageCode {
        public static final EsEs INSTANCE = new EsEs();
        private static final String value = "es-ES";

        private EsEs() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "EsEs";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$EsMx;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EsMx extends LanguageCode {
        public static final EsMx INSTANCE = new EsMx();
        private static final String value = "es-MX";

        private EsMx() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "EsMx";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$EsUs;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EsUs extends LanguageCode {
        public static final EsUs INSTANCE = new EsUs();
        private static final String value = "es-US";

        private EsUs() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "EsUs";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$FiFi;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FiFi extends LanguageCode {
        public static final FiFi INSTANCE = new FiFi();
        private static final String value = "fi-FI";

        private FiFi() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "FiFi";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$FrBe;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FrBe extends LanguageCode {
        public static final FrBe INSTANCE = new FrBe();
        private static final String value = "fr-BE";

        private FrBe() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "FrBe";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$FrCa;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FrCa extends LanguageCode {
        public static final FrCa INSTANCE = new FrCa();
        private static final String value = "fr-CA";

        private FrCa() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "FrCa";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$FrFr;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FrFr extends LanguageCode {
        public static final FrFr INSTANCE = new FrFr();
        private static final String value = "fr-FR";

        private FrFr() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "FrFr";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$HiIn;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HiIn extends LanguageCode {
        public static final HiIn INSTANCE = new HiIn();
        private static final String value = "hi-IN";

        private HiIn() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "HiIn";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$IsIs;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class IsIs extends LanguageCode {
        public static final IsIs INSTANCE = new IsIs();
        private static final String value = "is-IS";

        private IsIs() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "IsIs";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$ItIt;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ItIt extends LanguageCode {
        public static final ItIt INSTANCE = new ItIt();
        private static final String value = "it-IT";

        private ItIt() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "ItIt";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$JaJp;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class JaJp extends LanguageCode {
        public static final JaJp INSTANCE = new JaJp();
        private static final String value = "ja-JP";

        private JaJp() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "JaJp";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$KoKr;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class KoKr extends LanguageCode {
        public static final KoKr INSTANCE = new KoKr();
        private static final String value = "ko-KR";

        private KoKr() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "KoKr";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$NbNo;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NbNo extends LanguageCode {
        public static final NbNo INSTANCE = new NbNo();
        private static final String value = "nb-NO";

        private NbNo() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "NbNo";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$NlBe;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NlBe extends LanguageCode {
        public static final NlBe INSTANCE = new NlBe();
        private static final String value = "nl-BE";

        private NlBe() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "NlBe";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$NlNl;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NlNl extends LanguageCode {
        public static final NlNl INSTANCE = new NlNl();
        private static final String value = "nl-NL";

        private NlNl() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "NlNl";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$PlPl;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PlPl extends LanguageCode {
        public static final PlPl INSTANCE = new PlPl();
        private static final String value = "pl-PL";

        private PlPl() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "PlPl";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$PtBr;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PtBr extends LanguageCode {
        public static final PtBr INSTANCE = new PtBr();
        private static final String value = "pt-BR";

        private PtBr() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "PtBr";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$PtPt;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PtPt extends LanguageCode {
        public static final PtPt INSTANCE = new PtPt();
        private static final String value = "pt-PT";

        private PtPt() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "PtPt";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$RoRo;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RoRo extends LanguageCode {
        public static final RoRo INSTANCE = new RoRo();
        private static final String value = "ro-RO";

        private RoRo() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "RoRo";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$RuRu;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RuRu extends LanguageCode {
        public static final RuRu INSTANCE = new RuRu();
        private static final String value = "ru-RU";

        private RuRu() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "RuRu";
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

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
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
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$SvSe;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SvSe extends LanguageCode {
        public static final SvSe INSTANCE = new SvSe();
        private static final String value = "sv-SE";

        private SvSe() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "SvSe";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$TrTr;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TrTr extends LanguageCode {
        public static final TrTr INSTANCE = new TrTr();
        private static final String value = "tr-TR";

        private TrTr() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "TrTr";
        }
    }

    /* JADX INFO: compiled from: LanguageCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LanguageCode$YueCn;", "Laws/sdk/kotlin/services/polly/model/LanguageCode;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class YueCn extends LanguageCode {
        public static final YueCn INSTANCE = new YueCn();
        private static final String value = "yue-CN";

        private YueCn() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.LanguageCode
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "YueCn";
        }
    }

    private LanguageCode() {
    }

    public /* synthetic */ LanguageCode(int i2) {
        this();
    }

    public abstract String getValue();
}

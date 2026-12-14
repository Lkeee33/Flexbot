package com.amazon.rabbit.android.auth.loginv2;

import com.amazon.rabbit.android.RabbitFlavor;
import com.amazon.rabbit.android.accessinformation.citibox.CitiboxBleTimeline;
import com.amazon.rabbit.android.onroad.core.groupstops.IndiaGroupStopsGateImpl;
import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto.TakePhotoTaskHandlerContractKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DEFAULT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: CountryFlavor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\bY\b\u0086\u0081\u0002\u0018\u0000 ]2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001]B\u001b\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\¨\u0006^"}, d2 = {"Lcom/amazon/rabbit/android/auth/loginv2/CountryFlavor;", "", "country", "", "flavor", "Lcom/amazon/rabbit/android/RabbitFlavor;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/amazon/rabbit/android/RabbitFlavor;)V", "getCountry", "()Ljava/lang/String;", "getFlavor", "()Lcom/amazon/rabbit/android/RabbitFlavor;", TakePhotoTaskHandlerContractKt.DEFAULT, "USGAMMA", "USDEVICEFARM", "USBETA", "USPROD", "GBGAMMA", "GBDEVICEFARM", "GBBETA", "GBPROD", "IEBETA", "IEGAMMA", "IEDEVICEFARM", "IEPROD", "DEGAMMA", "DEDEVICEFARM", "DEBETA", "DEPROD", "NLGAMMA", "NLDEVICEFARM", "NLBETA", "NLPROD", "ATGAMMA", "ATPROD", "INBETA", "INGAMMA", "INDEVICEFARM", "INPROD", "AEBETA", "AEGAMMA", "AEDEVICEFARM", "AEPROD", "JPBETA", "JPGAMMA", "JPDEVICEFARM", "JPPROD", "ITGAMMA", "ITDEVICEFARM", "ITBETA", "ITPROD", "FRGAMMA", "FRDEVICEFARM", "FRBETA", "FRPROD", "ESGAMMA", "ESDEVICEFARM", "ESBETA", "ESPROD", "CAGAMMA", "CADEVICEFARM", "CABETA", "CAPROD", "MXGAMMA", "MXDEVICEFARM", "MXPROD", "SGGAMMA", "SGDEVICEFARM", "SGBETA", "SGPROD", "AUGAMMA", "AUBETA", "AUPROD", "BRBETA", "BRGAMMA", "BRDEVICEFARM", "BRPROD", "SABETA", "SAGAMMA", "SADEVICEFARM", "SAPROD", "EGBETA", "EGGAMMA", "EGDEVICEFARM", "EGPROD", "BEBETA", "BEGAMMA", "BEDEVICEFARM", "BEPROD", "TRBETA", "TRGAMMA", "TRDEVICEFARM", "TRPROD", "Companion", "RabbitAndroidAuth_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CountryFlavor {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CountryFlavor[] $VALUES;
    public static final CountryFlavor AEBETA;
    public static final CountryFlavor AEDEVICEFARM;
    public static final CountryFlavor AEGAMMA;
    public static final CountryFlavor AEPROD;
    public static final CountryFlavor ATGAMMA;
    public static final CountryFlavor ATPROD;
    public static final CountryFlavor AUBETA;
    public static final CountryFlavor AUGAMMA;
    public static final CountryFlavor AUPROD;
    public static final CountryFlavor BEBETA;
    public static final CountryFlavor BEDEVICEFARM;
    public static final CountryFlavor BEGAMMA;
    public static final CountryFlavor BEPROD;
    public static final CountryFlavor BRBETA;
    public static final CountryFlavor BRDEVICEFARM;
    public static final CountryFlavor BRGAMMA;
    public static final CountryFlavor BRPROD;
    public static final CountryFlavor CABETA;
    public static final CountryFlavor CADEVICEFARM;
    public static final CountryFlavor CAGAMMA;
    public static final CountryFlavor CAPROD;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final CountryFlavor DEBETA;
    public static final CountryFlavor DEDEVICEFARM;
    public static final CountryFlavor DEFAULT;
    public static final CountryFlavor DEGAMMA;
    public static final CountryFlavor DEPROD;
    public static final CountryFlavor EGBETA;
    public static final CountryFlavor EGDEVICEFARM;
    public static final CountryFlavor EGGAMMA;
    public static final CountryFlavor EGPROD;
    public static final CountryFlavor ESBETA;
    public static final CountryFlavor ESDEVICEFARM;
    public static final CountryFlavor ESGAMMA;
    public static final CountryFlavor ESPROD;
    public static final CountryFlavor FRBETA;
    public static final CountryFlavor FRDEVICEFARM;
    public static final CountryFlavor FRGAMMA;
    public static final CountryFlavor FRPROD;
    public static final CountryFlavor GBBETA;
    public static final CountryFlavor GBDEVICEFARM;
    public static final CountryFlavor GBGAMMA;
    public static final CountryFlavor GBPROD;
    public static final CountryFlavor IEBETA;
    public static final CountryFlavor IEDEVICEFARM;
    public static final CountryFlavor IEGAMMA;
    public static final CountryFlavor IEPROD;
    public static final CountryFlavor INBETA;
    public static final CountryFlavor INDEVICEFARM;
    public static final CountryFlavor INGAMMA;
    public static final CountryFlavor INPROD;
    public static final CountryFlavor ITBETA;
    public static final CountryFlavor ITDEVICEFARM;
    public static final CountryFlavor ITGAMMA;
    public static final CountryFlavor ITPROD;
    public static final CountryFlavor JPBETA;
    public static final CountryFlavor JPDEVICEFARM;
    public static final CountryFlavor JPGAMMA;
    public static final CountryFlavor JPPROD;
    public static final CountryFlavor MXDEVICEFARM;
    public static final CountryFlavor MXGAMMA;
    public static final CountryFlavor MXPROD;
    public static final CountryFlavor NLBETA;
    public static final CountryFlavor NLDEVICEFARM;
    public static final CountryFlavor NLGAMMA;
    public static final CountryFlavor NLPROD;
    public static final CountryFlavor SABETA;
    public static final CountryFlavor SADEVICEFARM;
    public static final CountryFlavor SAGAMMA;
    public static final CountryFlavor SAPROD;
    public static final CountryFlavor SGBETA;
    public static final CountryFlavor SGDEVICEFARM;
    public static final CountryFlavor SGGAMMA;
    public static final CountryFlavor SGPROD;
    public static final CountryFlavor TRBETA;
    public static final CountryFlavor TRDEVICEFARM;
    public static final CountryFlavor TRGAMMA;
    public static final CountryFlavor TRPROD;
    public static final CountryFlavor USBETA;
    public static final CountryFlavor USDEVICEFARM;
    public static final CountryFlavor USGAMMA;
    public static final CountryFlavor USPROD;
    private static CountryFlavor sCurrentCountryFlavor;
    private final String country;
    private final RabbitFlavor flavor;

    /* JADX INFO: compiled from: CountryFlavor.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0007J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/auth/loginv2/CountryFlavor$Companion;", "", "<init>", "()V", "sCurrentCountryFlavor", "Lcom/amazon/rabbit/android/auth/loginv2/CountryFlavor;", "getCurrentCountryFlavor", "setCurrentCountryFlavor", "", "flavor", "RabbitAndroidAuth_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final CountryFlavor getCurrentCountryFlavor() {
            return CountryFlavor.sCurrentCountryFlavor;
        }

        @JvmStatic
        public final void setCurrentCountryFlavor(CountryFlavor flavor) {
            Intrinsics.checkNotNullParameter(flavor, "flavor");
            CountryFlavor.sCurrentCountryFlavor = flavor;
        }
    }

    private static final /* synthetic */ CountryFlavor[] $values() {
        return new CountryFlavor[]{DEFAULT, USGAMMA, USDEVICEFARM, USBETA, USPROD, GBGAMMA, GBDEVICEFARM, GBBETA, GBPROD, IEBETA, IEGAMMA, IEDEVICEFARM, IEPROD, DEGAMMA, DEDEVICEFARM, DEBETA, DEPROD, NLGAMMA, NLDEVICEFARM, NLBETA, NLPROD, ATGAMMA, ATPROD, INBETA, INGAMMA, INDEVICEFARM, INPROD, AEBETA, AEGAMMA, AEDEVICEFARM, AEPROD, JPBETA, JPGAMMA, JPDEVICEFARM, JPPROD, ITGAMMA, ITDEVICEFARM, ITBETA, ITPROD, FRGAMMA, FRDEVICEFARM, FRBETA, FRPROD, ESGAMMA, ESDEVICEFARM, ESBETA, ESPROD, CAGAMMA, CADEVICEFARM, CABETA, CAPROD, MXGAMMA, MXDEVICEFARM, MXPROD, SGGAMMA, SGDEVICEFARM, SGBETA, SGPROD, AUGAMMA, AUBETA, AUPROD, BRBETA, BRGAMMA, BRDEVICEFARM, BRPROD, SABETA, SAGAMMA, SADEVICEFARM, SAPROD, EGBETA, EGGAMMA, EGDEVICEFARM, EGPROD, BEBETA, BEGAMMA, BEDEVICEFARM, BEPROD, TRBETA, TRGAMMA, TRDEVICEFARM, TRPROD};
    }

    static {
        RabbitFlavor rabbitFlavor = RabbitFlavor.GAMMA;
        CountryFlavor countryFlavor = new CountryFlavor(TakePhotoTaskHandlerContractKt.DEFAULT, 0, null, rabbitFlavor);
        DEFAULT = countryFlavor;
        USGAMMA = new CountryFlavor("USGAMMA", 1, "US", rabbitFlavor);
        RabbitFlavor rabbitFlavor2 = RabbitFlavor.DEVICEFARM;
        USDEVICEFARM = new CountryFlavor("USDEVICEFARM", 2, "US", rabbitFlavor2);
        RabbitFlavor rabbitFlavor3 = RabbitFlavor.BETA;
        USBETA = new CountryFlavor("USBETA", 3, "US", rabbitFlavor3);
        RabbitFlavor rabbitFlavor4 = RabbitFlavor.PROD;
        USPROD = new CountryFlavor("USPROD", 4, "US", rabbitFlavor4);
        GBGAMMA = new CountryFlavor("GBGAMMA", 5, "GB", rabbitFlavor);
        GBDEVICEFARM = new CountryFlavor("GBDEVICEFARM", 6, "GB", rabbitFlavor2);
        GBBETA = new CountryFlavor("GBBETA", 7, "GB", rabbitFlavor3);
        GBPROD = new CountryFlavor("GBPROD", 8, "GB", rabbitFlavor4);
        IEBETA = new CountryFlavor("IEBETA", 9, "IE", rabbitFlavor3);
        IEGAMMA = new CountryFlavor("IEGAMMA", 10, "IE", rabbitFlavor);
        IEDEVICEFARM = new CountryFlavor("IEDEVICEFARM", 11, "IE", rabbitFlavor2);
        IEPROD = new CountryFlavor("IEPROD", 12, "IE", rabbitFlavor4);
        DEGAMMA = new CountryFlavor("DEGAMMA", 13, "DE", rabbitFlavor);
        DEDEVICEFARM = new CountryFlavor("DEDEVICEFARM", 14, "DE", rabbitFlavor2);
        DEBETA = new CountryFlavor("DEBETA", 15, "DE", rabbitFlavor3);
        DEPROD = new CountryFlavor("DEPROD", 16, "DE", rabbitFlavor4);
        NLGAMMA = new CountryFlavor("NLGAMMA", 17, "NL", rabbitFlavor);
        NLDEVICEFARM = new CountryFlavor("NLDEVICEFARM", 18, "NL", rabbitFlavor2);
        NLBETA = new CountryFlavor("NLBETA", 19, "NL", rabbitFlavor3);
        NLPROD = new CountryFlavor("NLPROD", 20, "NL", rabbitFlavor4);
        ATGAMMA = new CountryFlavor("ATGAMMA", 21, "AT", rabbitFlavor);
        ATPROD = new CountryFlavor("ATPROD", 22, "AT", rabbitFlavor4);
        INBETA = new CountryFlavor("INBETA", 23, IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE, rabbitFlavor3);
        INGAMMA = new CountryFlavor("INGAMMA", 24, IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE, rabbitFlavor);
        INDEVICEFARM = new CountryFlavor("INDEVICEFARM", 25, IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE, rabbitFlavor2);
        INPROD = new CountryFlavor("INPROD", 26, IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE, rabbitFlavor4);
        AEBETA = new CountryFlavor("AEBETA", 27, "AE", rabbitFlavor3);
        AEGAMMA = new CountryFlavor("AEGAMMA", 28, "AE", rabbitFlavor);
        AEDEVICEFARM = new CountryFlavor("AEDEVICEFARM", 29, "AE", rabbitFlavor2);
        AEPROD = new CountryFlavor("AEPROD", 30, "AE", rabbitFlavor4);
        JPBETA = new CountryFlavor("JPBETA", 31, "JP", rabbitFlavor3);
        JPGAMMA = new CountryFlavor("JPGAMMA", 32, "JP", rabbitFlavor);
        JPDEVICEFARM = new CountryFlavor("JPDEVICEFARM", 33, "JP", rabbitFlavor2);
        JPPROD = new CountryFlavor("JPPROD", 34, "JP", rabbitFlavor4);
        ITGAMMA = new CountryFlavor("ITGAMMA", 35, "IT", rabbitFlavor);
        ITDEVICEFARM = new CountryFlavor("ITDEVICEFARM", 36, "IT", rabbitFlavor2);
        ITBETA = new CountryFlavor("ITBETA", 37, "IT", rabbitFlavor3);
        ITPROD = new CountryFlavor("ITPROD", 38, "IT", rabbitFlavor4);
        FRGAMMA = new CountryFlavor("FRGAMMA", 39, "FR", rabbitFlavor);
        FRDEVICEFARM = new CountryFlavor("FRDEVICEFARM", 40, "FR", rabbitFlavor2);
        FRBETA = new CountryFlavor("FRBETA", 41, "FR", rabbitFlavor3);
        FRPROD = new CountryFlavor("FRPROD", 42, "FR", rabbitFlavor4);
        ESGAMMA = new CountryFlavor("ESGAMMA", 43, "ES", rabbitFlavor);
        ESDEVICEFARM = new CountryFlavor("ESDEVICEFARM", 44, "ES", rabbitFlavor2);
        ESBETA = new CountryFlavor("ESBETA", 45, "ES", rabbitFlavor3);
        ESPROD = new CountryFlavor("ESPROD", 46, "ES", rabbitFlavor4);
        CAGAMMA = new CountryFlavor("CAGAMMA", 47, "CA", rabbitFlavor);
        CADEVICEFARM = new CountryFlavor("CADEVICEFARM", 48, "CA", rabbitFlavor2);
        CABETA = new CountryFlavor("CABETA", 49, "CA", rabbitFlavor3);
        CAPROD = new CountryFlavor("CAPROD", 50, "CA", rabbitFlavor4);
        MXGAMMA = new CountryFlavor("MXGAMMA", 51, "MX", rabbitFlavor);
        MXDEVICEFARM = new CountryFlavor("MXDEVICEFARM", 52, "MX", rabbitFlavor2);
        MXPROD = new CountryFlavor("MXPROD", 53, "MX", rabbitFlavor4);
        SGGAMMA = new CountryFlavor("SGGAMMA", 54, "SG", rabbitFlavor);
        SGDEVICEFARM = new CountryFlavor("SGDEVICEFARM", 55, "SG", rabbitFlavor2);
        SGBETA = new CountryFlavor("SGBETA", 56, "SG", rabbitFlavor3);
        SGPROD = new CountryFlavor("SGPROD", 57, "SG", rabbitFlavor4);
        AUGAMMA = new CountryFlavor("AUGAMMA", 58, "AU", rabbitFlavor);
        AUBETA = new CountryFlavor("AUBETA", 59, "AU", rabbitFlavor3);
        AUPROD = new CountryFlavor("AUPROD", 60, "AU", rabbitFlavor4);
        BRBETA = new CountryFlavor("BRBETA", 61, CitiboxBleTimeline.BLE_READY, rabbitFlavor3);
        BRGAMMA = new CountryFlavor("BRGAMMA", 62, CitiboxBleTimeline.BLE_READY, rabbitFlavor);
        BRDEVICEFARM = new CountryFlavor("BRDEVICEFARM", 63, CitiboxBleTimeline.BLE_READY, rabbitFlavor2);
        BRPROD = new CountryFlavor("BRPROD", 64, CitiboxBleTimeline.BLE_READY, rabbitFlavor4);
        SABETA = new CountryFlavor("SABETA", 65, "SA", rabbitFlavor3);
        SAGAMMA = new CountryFlavor("SAGAMMA", 66, "SA", rabbitFlavor);
        SADEVICEFARM = new CountryFlavor("SADEVICEFARM", 67, "SA", rabbitFlavor2);
        SAPROD = new CountryFlavor("SAPROD", 68, "SA", rabbitFlavor4);
        EGBETA = new CountryFlavor("EGBETA", 69, "EG", rabbitFlavor3);
        EGGAMMA = new CountryFlavor("EGGAMMA", 70, "EG", rabbitFlavor);
        EGDEVICEFARM = new CountryFlavor("EGDEVICEFARM", 71, "EG", rabbitFlavor2);
        EGPROD = new CountryFlavor("EGPROD", 72, "EG", rabbitFlavor4);
        BEBETA = new CountryFlavor("BEBETA", 73, "BE", rabbitFlavor3);
        BEGAMMA = new CountryFlavor("BEGAMMA", 74, "BE", rabbitFlavor);
        BEDEVICEFARM = new CountryFlavor("BEDEVICEFARM", 75, "BE", rabbitFlavor2);
        BEPROD = new CountryFlavor("BEPROD", 76, "BE", rabbitFlavor4);
        TRBETA = new CountryFlavor("TRBETA", 77, "TR", rabbitFlavor3);
        TRGAMMA = new CountryFlavor("TRGAMMA", 78, "TR", rabbitFlavor);
        TRDEVICEFARM = new CountryFlavor("TRDEVICEFARM", 79, "TR", rabbitFlavor2);
        TRPROD = new CountryFlavor("TRPROD", 80, "TR", rabbitFlavor4);
        CountryFlavor[] countryFlavorArr$values = $values();
        $VALUES = countryFlavorArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(countryFlavorArr$values);
        INSTANCE = new Companion(null);
        sCurrentCountryFlavor = countryFlavor;
    }

    private CountryFlavor(String str, int i2, String str2, RabbitFlavor rabbitFlavor) {
        super(str, i2);
        this.country = str2;
        this.flavor = rabbitFlavor;
    }

    @JvmStatic
    public static final CountryFlavor getCurrentCountryFlavor() {
        return INSTANCE.getCurrentCountryFlavor();
    }

    public static EnumEntries<CountryFlavor> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final void setCurrentCountryFlavor(CountryFlavor countryFlavor) {
        INSTANCE.setCurrentCountryFlavor(countryFlavor);
    }

    public static CountryFlavor valueOf(String str) {
        return (CountryFlavor) Enum.valueOf(CountryFlavor.class, str);
    }

    public static CountryFlavor[] values() {
        return (CountryFlavor[]) $VALUES.clone();
    }

    public final String getCountry() {
        return this.country;
    }

    public final RabbitFlavor getFlavor() {
        return this.flavor;
    }
}

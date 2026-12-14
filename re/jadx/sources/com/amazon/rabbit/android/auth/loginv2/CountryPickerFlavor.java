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
/* JADX INFO: compiled from: CountryPickerFlavor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\bY\b\u0086\u0081\u0002\u0018\u0000 ]2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001]B\u001b\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\¨\u0006^"}, d2 = {"Lcom/amazon/rabbit/android/auth/loginv2/CountryPickerFlavor;", "", "country", "", "flavor", "Lcom/amazon/rabbit/android/RabbitFlavor;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/amazon/rabbit/android/RabbitFlavor;)V", "getCountry", "()Ljava/lang/String;", "getFlavor", "()Lcom/amazon/rabbit/android/RabbitFlavor;", TakePhotoTaskHandlerContractKt.DEFAULT, "AEPROD", "ATPROD", "AUPROD", "BEPROD", "BRPROD", "CAPROD", "DEPROD", "EGPROD", "ESPROD", "FRPROD", "GBPROD", "IEPROD", "INPROD", "ITPROD", "JPPROD", "MXPROD", "NLPROD", "SAPROD", "SGPROD", "TRPROD", "USPROD", "AEGAMMA", "ATGAMMA", "AUGAMMA", "BEGAMMA", "BRGAMMA", "CAGAMMA", "DEGAMMA", "EGGAMMA", "ESGAMMA", "FRGAMMA", "GBGAMMA", "IEGAMMA", "INGAMMA", "ITGAMMA", "JPGAMMA", "MXGAMMA", "NLGAMMA", "SAGAMMA", "SGGAMMA", "TRGAMMA", "USGAMMA", "AEBETA", "AUBETA", "BEBETA", "BRBETA", "CABETA", "DEBETA", "EGBETA", "ESBETA", "FRBETA", "GBBETA", "IEBETA", "INBETA", "ITBETA", "JPBETA", "NLBETA", "SABETA", "SGBETA", "TRBETA", "USBETA", "AEDEVICEFARM", "BEDEVICEFARM", "BRDEVICEFARM", "CADEVICEFARM", "DEDEVICEFARM", "EGDEVICEFARM", "ESDEVICEFARM", "FRDEVICEFARM", "GBDEVICEFARM", "IEDEVICEFARM", "INDEVICEFARM", "ITDEVICEFARM", "JPDEVICEFARM", "MXDEVICEFARM", "NLDEVICEFARM", "SADEVICEFARM", "SGDEVICEFARM", "TRDEVICEFARM", "USDEVICEFARM", "Companion", "RabbitAndroidAuth_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CountryPickerFlavor {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CountryPickerFlavor[] $VALUES;
    public static final CountryPickerFlavor AEBETA;
    public static final CountryPickerFlavor AEDEVICEFARM;
    public static final CountryPickerFlavor AEGAMMA;
    public static final CountryPickerFlavor AEPROD;
    public static final CountryPickerFlavor ATGAMMA;
    public static final CountryPickerFlavor ATPROD;
    public static final CountryPickerFlavor AUBETA;
    public static final CountryPickerFlavor AUGAMMA;
    public static final CountryPickerFlavor AUPROD;
    public static final CountryPickerFlavor BEBETA;
    public static final CountryPickerFlavor BEDEVICEFARM;
    public static final CountryPickerFlavor BEGAMMA;
    public static final CountryPickerFlavor BEPROD;
    public static final CountryPickerFlavor BRBETA;
    public static final CountryPickerFlavor BRDEVICEFARM;
    public static final CountryPickerFlavor BRGAMMA;
    public static final CountryPickerFlavor BRPROD;
    public static final CountryPickerFlavor CABETA;
    public static final CountryPickerFlavor CADEVICEFARM;
    public static final CountryPickerFlavor CAGAMMA;
    public static final CountryPickerFlavor CAPROD;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final CountryPickerFlavor DEBETA;
    public static final CountryPickerFlavor DEDEVICEFARM;
    public static final CountryPickerFlavor DEFAULT;
    public static final CountryPickerFlavor DEGAMMA;
    public static final CountryPickerFlavor DEPROD;
    public static final CountryPickerFlavor EGBETA;
    public static final CountryPickerFlavor EGDEVICEFARM;
    public static final CountryPickerFlavor EGGAMMA;
    public static final CountryPickerFlavor EGPROD;
    public static final CountryPickerFlavor ESBETA;
    public static final CountryPickerFlavor ESDEVICEFARM;
    public static final CountryPickerFlavor ESGAMMA;
    public static final CountryPickerFlavor ESPROD;
    public static final CountryPickerFlavor FRBETA;
    public static final CountryPickerFlavor FRDEVICEFARM;
    public static final CountryPickerFlavor FRGAMMA;
    public static final CountryPickerFlavor FRPROD;
    public static final CountryPickerFlavor GBBETA;
    public static final CountryPickerFlavor GBDEVICEFARM;
    public static final CountryPickerFlavor GBGAMMA;
    public static final CountryPickerFlavor GBPROD;
    public static final CountryPickerFlavor IEBETA;
    public static final CountryPickerFlavor IEDEVICEFARM;
    public static final CountryPickerFlavor IEGAMMA;
    public static final CountryPickerFlavor IEPROD;
    public static final CountryPickerFlavor INBETA;
    public static final CountryPickerFlavor INDEVICEFARM;
    public static final CountryPickerFlavor INGAMMA;
    public static final CountryPickerFlavor INPROD;
    public static final CountryPickerFlavor ITBETA;
    public static final CountryPickerFlavor ITDEVICEFARM;
    public static final CountryPickerFlavor ITGAMMA;
    public static final CountryPickerFlavor ITPROD;
    public static final CountryPickerFlavor JPBETA;
    public static final CountryPickerFlavor JPDEVICEFARM;
    public static final CountryPickerFlavor JPGAMMA;
    public static final CountryPickerFlavor JPPROD;
    public static final CountryPickerFlavor MXDEVICEFARM;
    public static final CountryPickerFlavor MXGAMMA;
    public static final CountryPickerFlavor MXPROD;
    public static final CountryPickerFlavor NLBETA;
    public static final CountryPickerFlavor NLDEVICEFARM;
    public static final CountryPickerFlavor NLGAMMA;
    public static final CountryPickerFlavor NLPROD;
    public static final CountryPickerFlavor SABETA;
    public static final CountryPickerFlavor SADEVICEFARM;
    public static final CountryPickerFlavor SAGAMMA;
    public static final CountryPickerFlavor SAPROD;
    public static final CountryPickerFlavor SGBETA;
    public static final CountryPickerFlavor SGDEVICEFARM;
    public static final CountryPickerFlavor SGGAMMA;
    public static final CountryPickerFlavor SGPROD;
    public static final CountryPickerFlavor TRBETA;
    public static final CountryPickerFlavor TRDEVICEFARM;
    public static final CountryPickerFlavor TRGAMMA;
    public static final CountryPickerFlavor TRPROD;
    public static final CountryPickerFlavor USBETA;
    public static final CountryPickerFlavor USDEVICEFARM;
    public static final CountryPickerFlavor USGAMMA;
    public static final CountryPickerFlavor USPROD;
    private static CountryPickerFlavor sCurrentCountryFlavor;
    private final String country;
    private final RabbitFlavor flavor;

    /* JADX INFO: compiled from: CountryPickerFlavor.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0007J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/auth/loginv2/CountryPickerFlavor$Companion;", "", "<init>", "()V", "sCurrentCountryFlavor", "Lcom/amazon/rabbit/android/auth/loginv2/CountryPickerFlavor;", "getCurrentCountryFlavor", "setCurrentCountryFlavor", "", "flavor", "RabbitAndroidAuth_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final CountryPickerFlavor getCurrentCountryFlavor() {
            return CountryPickerFlavor.sCurrentCountryFlavor;
        }

        @JvmStatic
        public final void setCurrentCountryFlavor(CountryPickerFlavor flavor) {
            Intrinsics.checkNotNullParameter(flavor, "flavor");
            CountryPickerFlavor.sCurrentCountryFlavor = flavor;
        }
    }

    private static final /* synthetic */ CountryPickerFlavor[] $values() {
        return new CountryPickerFlavor[]{DEFAULT, AEPROD, ATPROD, AUPROD, BEPROD, BRPROD, CAPROD, DEPROD, EGPROD, ESPROD, FRPROD, GBPROD, IEPROD, INPROD, ITPROD, JPPROD, MXPROD, NLPROD, SAPROD, SGPROD, TRPROD, USPROD, AEGAMMA, ATGAMMA, AUGAMMA, BEGAMMA, BRGAMMA, CAGAMMA, DEGAMMA, EGGAMMA, ESGAMMA, FRGAMMA, GBGAMMA, IEGAMMA, INGAMMA, ITGAMMA, JPGAMMA, MXGAMMA, NLGAMMA, SAGAMMA, SGGAMMA, TRGAMMA, USGAMMA, AEBETA, AUBETA, BEBETA, BRBETA, CABETA, DEBETA, EGBETA, ESBETA, FRBETA, GBBETA, IEBETA, INBETA, ITBETA, JPBETA, NLBETA, SABETA, SGBETA, TRBETA, USBETA, AEDEVICEFARM, BEDEVICEFARM, BRDEVICEFARM, CADEVICEFARM, DEDEVICEFARM, EGDEVICEFARM, ESDEVICEFARM, FRDEVICEFARM, GBDEVICEFARM, IEDEVICEFARM, INDEVICEFARM, ITDEVICEFARM, JPDEVICEFARM, MXDEVICEFARM, NLDEVICEFARM, SADEVICEFARM, SGDEVICEFARM, TRDEVICEFARM, USDEVICEFARM};
    }

    static {
        RabbitFlavor rabbitFlavor = RabbitFlavor.GAMMA;
        CountryPickerFlavor countryPickerFlavor = new CountryPickerFlavor(TakePhotoTaskHandlerContractKt.DEFAULT, 0, null, rabbitFlavor);
        DEFAULT = countryPickerFlavor;
        RabbitFlavor rabbitFlavor2 = RabbitFlavor.PROD;
        AEPROD = new CountryPickerFlavor("AEPROD", 1, "AE", rabbitFlavor2);
        ATPROD = new CountryPickerFlavor("ATPROD", 2, "AT", rabbitFlavor2);
        AUPROD = new CountryPickerFlavor("AUPROD", 3, "AU", rabbitFlavor2);
        BEPROD = new CountryPickerFlavor("BEPROD", 4, "BE", rabbitFlavor2);
        BRPROD = new CountryPickerFlavor("BRPROD", 5, CitiboxBleTimeline.BLE_READY, rabbitFlavor2);
        CAPROD = new CountryPickerFlavor("CAPROD", 6, "CA", rabbitFlavor2);
        DEPROD = new CountryPickerFlavor("DEPROD", 7, "DE", rabbitFlavor2);
        EGPROD = new CountryPickerFlavor("EGPROD", 8, "EG", rabbitFlavor2);
        ESPROD = new CountryPickerFlavor("ESPROD", 9, "ES", rabbitFlavor2);
        FRPROD = new CountryPickerFlavor("FRPROD", 10, "FR", rabbitFlavor2);
        GBPROD = new CountryPickerFlavor("GBPROD", 11, "GB", rabbitFlavor2);
        IEPROD = new CountryPickerFlavor("IEPROD", 12, "IE", rabbitFlavor2);
        INPROD = new CountryPickerFlavor("INPROD", 13, IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE, rabbitFlavor2);
        ITPROD = new CountryPickerFlavor("ITPROD", 14, "IT", rabbitFlavor2);
        JPPROD = new CountryPickerFlavor("JPPROD", 15, "JP", rabbitFlavor2);
        MXPROD = new CountryPickerFlavor("MXPROD", 16, "MX", rabbitFlavor2);
        NLPROD = new CountryPickerFlavor("NLPROD", 17, "NL", rabbitFlavor2);
        SAPROD = new CountryPickerFlavor("SAPROD", 18, "SA", rabbitFlavor2);
        SGPROD = new CountryPickerFlavor("SGPROD", 19, "SG", rabbitFlavor2);
        TRPROD = new CountryPickerFlavor("TRPROD", 20, "TR", rabbitFlavor2);
        USPROD = new CountryPickerFlavor("USPROD", 21, "US", rabbitFlavor2);
        AEGAMMA = new CountryPickerFlavor("AEGAMMA", 22, "AE", rabbitFlavor);
        ATGAMMA = new CountryPickerFlavor("ATGAMMA", 23, "AT", rabbitFlavor);
        AUGAMMA = new CountryPickerFlavor("AUGAMMA", 24, "AU", rabbitFlavor);
        BEGAMMA = new CountryPickerFlavor("BEGAMMA", 25, "BE", rabbitFlavor);
        BRGAMMA = new CountryPickerFlavor("BRGAMMA", 26, CitiboxBleTimeline.BLE_READY, rabbitFlavor);
        CAGAMMA = new CountryPickerFlavor("CAGAMMA", 27, "CA", rabbitFlavor);
        DEGAMMA = new CountryPickerFlavor("DEGAMMA", 28, "DE", rabbitFlavor);
        EGGAMMA = new CountryPickerFlavor("EGGAMMA", 29, "EG", rabbitFlavor);
        ESGAMMA = new CountryPickerFlavor("ESGAMMA", 30, "ES", rabbitFlavor);
        FRGAMMA = new CountryPickerFlavor("FRGAMMA", 31, "FR", rabbitFlavor);
        GBGAMMA = new CountryPickerFlavor("GBGAMMA", 32, "GB", rabbitFlavor);
        IEGAMMA = new CountryPickerFlavor("IEGAMMA", 33, "IE", rabbitFlavor);
        INGAMMA = new CountryPickerFlavor("INGAMMA", 34, IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE, rabbitFlavor);
        ITGAMMA = new CountryPickerFlavor("ITGAMMA", 35, "IT", rabbitFlavor);
        JPGAMMA = new CountryPickerFlavor("JPGAMMA", 36, "JP", rabbitFlavor);
        MXGAMMA = new CountryPickerFlavor("MXGAMMA", 37, "MX", rabbitFlavor);
        NLGAMMA = new CountryPickerFlavor("NLGAMMA", 38, "NL", rabbitFlavor);
        SAGAMMA = new CountryPickerFlavor("SAGAMMA", 39, "SA", rabbitFlavor);
        SGGAMMA = new CountryPickerFlavor("SGGAMMA", 40, "SG", rabbitFlavor);
        TRGAMMA = new CountryPickerFlavor("TRGAMMA", 41, "TR", rabbitFlavor);
        USGAMMA = new CountryPickerFlavor("USGAMMA", 42, "US", rabbitFlavor);
        RabbitFlavor rabbitFlavor3 = RabbitFlavor.BETA;
        AEBETA = new CountryPickerFlavor("AEBETA", 43, "AE", rabbitFlavor3);
        AUBETA = new CountryPickerFlavor("AUBETA", 44, "AU", rabbitFlavor3);
        BEBETA = new CountryPickerFlavor("BEBETA", 45, "BE", rabbitFlavor3);
        BRBETA = new CountryPickerFlavor("BRBETA", 46, CitiboxBleTimeline.BLE_READY, rabbitFlavor3);
        CABETA = new CountryPickerFlavor("CABETA", 47, "CA", rabbitFlavor3);
        DEBETA = new CountryPickerFlavor("DEBETA", 48, "DE", rabbitFlavor3);
        EGBETA = new CountryPickerFlavor("EGBETA", 49, "EG", rabbitFlavor3);
        ESBETA = new CountryPickerFlavor("ESBETA", 50, "ES", rabbitFlavor3);
        FRBETA = new CountryPickerFlavor("FRBETA", 51, "FR", rabbitFlavor3);
        GBBETA = new CountryPickerFlavor("GBBETA", 52, "GB", rabbitFlavor3);
        IEBETA = new CountryPickerFlavor("IEBETA", 53, "IE", rabbitFlavor3);
        INBETA = new CountryPickerFlavor("INBETA", 54, IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE, rabbitFlavor3);
        ITBETA = new CountryPickerFlavor("ITBETA", 55, "IT", rabbitFlavor3);
        JPBETA = new CountryPickerFlavor("JPBETA", 56, "JP", rabbitFlavor3);
        NLBETA = new CountryPickerFlavor("NLBETA", 57, "NL", rabbitFlavor3);
        SABETA = new CountryPickerFlavor("SABETA", 58, "SA", rabbitFlavor3);
        SGBETA = new CountryPickerFlavor("SGBETA", 59, "SG", rabbitFlavor3);
        TRBETA = new CountryPickerFlavor("TRBETA", 60, "TR", rabbitFlavor3);
        USBETA = new CountryPickerFlavor("USBETA", 61, "US", rabbitFlavor3);
        RabbitFlavor rabbitFlavor4 = RabbitFlavor.DEVICEFARM;
        AEDEVICEFARM = new CountryPickerFlavor("AEDEVICEFARM", 62, "AE", rabbitFlavor4);
        BEDEVICEFARM = new CountryPickerFlavor("BEDEVICEFARM", 63, "BE", rabbitFlavor4);
        BRDEVICEFARM = new CountryPickerFlavor("BRDEVICEFARM", 64, CitiboxBleTimeline.BLE_READY, rabbitFlavor4);
        CADEVICEFARM = new CountryPickerFlavor("CADEVICEFARM", 65, "CA", rabbitFlavor4);
        DEDEVICEFARM = new CountryPickerFlavor("DEDEVICEFARM", 66, "DE", rabbitFlavor4);
        EGDEVICEFARM = new CountryPickerFlavor("EGDEVICEFARM", 67, "EG", rabbitFlavor4);
        ESDEVICEFARM = new CountryPickerFlavor("ESDEVICEFARM", 68, "ES", rabbitFlavor4);
        FRDEVICEFARM = new CountryPickerFlavor("FRDEVICEFARM", 69, "FR", rabbitFlavor4);
        GBDEVICEFARM = new CountryPickerFlavor("GBDEVICEFARM", 70, "GB", rabbitFlavor4);
        IEDEVICEFARM = new CountryPickerFlavor("IEDEVICEFARM", 71, "IE", rabbitFlavor4);
        INDEVICEFARM = new CountryPickerFlavor("INDEVICEFARM", 72, IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE, rabbitFlavor4);
        ITDEVICEFARM = new CountryPickerFlavor("ITDEVICEFARM", 73, "IT", rabbitFlavor4);
        JPDEVICEFARM = new CountryPickerFlavor("JPDEVICEFARM", 74, "JP", rabbitFlavor4);
        MXDEVICEFARM = new CountryPickerFlavor("MXDEVICEFARM", 75, "MX", rabbitFlavor4);
        NLDEVICEFARM = new CountryPickerFlavor("NLDEVICEFARM", 76, "NL", rabbitFlavor4);
        SADEVICEFARM = new CountryPickerFlavor("SADEVICEFARM", 77, "SA", rabbitFlavor4);
        SGDEVICEFARM = new CountryPickerFlavor("SGDEVICEFARM", 78, "SG", rabbitFlavor4);
        TRDEVICEFARM = new CountryPickerFlavor("TRDEVICEFARM", 79, "TR", rabbitFlavor4);
        USDEVICEFARM = new CountryPickerFlavor("USDEVICEFARM", 80, "US", rabbitFlavor4);
        CountryPickerFlavor[] countryPickerFlavorArr$values = $values();
        $VALUES = countryPickerFlavorArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(countryPickerFlavorArr$values);
        INSTANCE = new Companion(null);
        sCurrentCountryFlavor = countryPickerFlavor;
    }

    private CountryPickerFlavor(String str, int i2, String str2, RabbitFlavor rabbitFlavor) {
        super(str, i2);
        this.country = str2;
        this.flavor = rabbitFlavor;
    }

    @JvmStatic
    public static final CountryPickerFlavor getCurrentCountryFlavor() {
        return INSTANCE.getCurrentCountryFlavor();
    }

    public static EnumEntries<CountryPickerFlavor> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final void setCurrentCountryFlavor(CountryPickerFlavor countryPickerFlavor) {
        INSTANCE.setCurrentCountryFlavor(countryPickerFlavor);
    }

    public static CountryPickerFlavor valueOf(String str) {
        return (CountryPickerFlavor) Enum.valueOf(CountryPickerFlavor.class, str);
    }

    public static CountryPickerFlavor[] values() {
        return (CountryPickerFlavor[]) $VALUES.clone();
    }

    public final String getCountry() {
        return this.country;
    }

    public final RabbitFlavor getFlavor() {
        return this.flavor;
    }
}

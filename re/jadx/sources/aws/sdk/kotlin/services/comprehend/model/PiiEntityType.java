package aws.sdk.kotlin.services.comprehend.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import com.amazon.rabbit.android.guidance.MediaType;
import com.amazonaws.SDKGlobalConfiguration;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PiiEntityType.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:'\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001&+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOP¨\u0006Q"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "", "<init>", "()V", "Companion", "Address", "Age", "All", "AwsAccessKey", "AwsSecretKey", "BankAccountNumber", "BankRouting", "CaHealthNumber", "CaSocialInsuranceNumber", "CreditDebitCvv", "CreditDebitExpiry", "CreditDebitNumber", ExifInterface.TAG_DATETIME, "DriverId", "Email", "InternationalBankAccountNumber", "InAadhaar", "InNrega", "InPermanentAccountNumber", "InVoterNumber", "IpAddress", "LicensePlate", "MacAddress", StandardDeliveryMetrics.NAME, "PassportNumber", "Password", "Phone", "Pin", "Ssn", "SwiftCode", "UkNationalHealthServiceNumber", "UkNationalInsuranceNumber", "UkUniqueTaxpayerReferenceNumber", "Url", "Username", "UsIndividualTaxIdentificationNumber", "VehicleIdentificationNumber", "SdkUnknown", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$Address;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$Age;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$All;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$AwsAccessKey;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$AwsSecretKey;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$BankAccountNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$BankRouting;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$CaHealthNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$CaSocialInsuranceNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$CreditDebitCvv;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$CreditDebitExpiry;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$CreditDebitNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$DateTime;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$DriverId;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$Email;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$InAadhaar;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$InNrega;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$InPermanentAccountNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$InVoterNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$InternationalBankAccountNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$IpAddress;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$LicensePlate;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$MacAddress;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$Name;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$PassportNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$Password;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$Phone;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$Pin;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$SdkUnknown;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$Ssn;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$SwiftCode;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$UkNationalHealthServiceNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$UkNationalInsuranceNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$UkUniqueTaxpayerReferenceNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$Url;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$UsIndividualTaxIdentificationNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$Username;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$VehicleIdentificationNumber;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PiiEntityType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<PiiEntityType> values = CollectionsKt__CollectionsKt.listOf((Object[]) new PiiEntityType[]{Address.INSTANCE, Age.INSTANCE, All.INSTANCE, AwsAccessKey.INSTANCE, AwsSecretKey.INSTANCE, BankAccountNumber.INSTANCE, BankRouting.INSTANCE, CaHealthNumber.INSTANCE, CaSocialInsuranceNumber.INSTANCE, CreditDebitCvv.INSTANCE, CreditDebitExpiry.INSTANCE, CreditDebitNumber.INSTANCE, DateTime.INSTANCE, DriverId.INSTANCE, Email.INSTANCE, InternationalBankAccountNumber.INSTANCE, InAadhaar.INSTANCE, InNrega.INSTANCE, InPermanentAccountNumber.INSTANCE, InVoterNumber.INSTANCE, IpAddress.INSTANCE, LicensePlate.INSTANCE, MacAddress.INSTANCE, Name.INSTANCE, PassportNumber.INSTANCE, Password.INSTANCE, Phone.INSTANCE, Pin.INSTANCE, Ssn.INSTANCE, SwiftCode.INSTANCE, UkNationalHealthServiceNumber.INSTANCE, UkNationalInsuranceNumber.INSTANCE, UkUniqueTaxpayerReferenceNumber.INSTANCE, Url.INSTANCE, Username.INSTANCE, UsIndividualTaxIdentificationNumber.INSTANCE, VehicleIdentificationNumber.INSTANCE});

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$Address;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Address extends PiiEntityType {
        public static final Address INSTANCE = new Address();
        private static final String value = "ADDRESS";

        private Address() {
            super(0);
        }

        public final String toString() {
            return "Address";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$Age;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Age extends PiiEntityType {
        public static final Age INSTANCE = new Age();
        private static final String value = "AGE";

        private Age() {
            super(0);
        }

        public final String toString() {
            return "Age";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$All;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class All extends PiiEntityType {
        public static final All INSTANCE = new All();
        private static final String value = "ALL";

        private All() {
            super(0);
        }

        public final String toString() {
            return "All";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$AwsAccessKey;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AwsAccessKey extends PiiEntityType {
        public static final AwsAccessKey INSTANCE = new AwsAccessKey();
        private static final String value = SDKGlobalConfiguration.ALTERNATE_ACCESS_KEY_ENV_VAR;

        private AwsAccessKey() {
            super(0);
        }

        public final String toString() {
            return "AwsAccessKey";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$AwsSecretKey;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AwsSecretKey extends PiiEntityType {
        public static final AwsSecretKey INSTANCE = new AwsSecretKey();
        private static final String value = SDKGlobalConfiguration.SECRET_KEY_ENV_VAR;

        private AwsSecretKey() {
            super(0);
        }

        public final String toString() {
            return "AwsSecretKey";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$BankAccountNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BankAccountNumber extends PiiEntityType {
        public static final BankAccountNumber INSTANCE = new BankAccountNumber();
        private static final String value = "BANK_ACCOUNT_NUMBER";

        private BankAccountNumber() {
            super(0);
        }

        public final String toString() {
            return "BankAccountNumber";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$BankRouting;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BankRouting extends PiiEntityType {
        public static final BankRouting INSTANCE = new BankRouting();
        private static final String value = "BANK_ROUTING";

        private BankRouting() {
            super(0);
        }

        public final String toString() {
            return "BankRouting";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$CaHealthNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CaHealthNumber extends PiiEntityType {
        public static final CaHealthNumber INSTANCE = new CaHealthNumber();
        private static final String value = "CA_HEALTH_NUMBER";

        private CaHealthNumber() {
            super(0);
        }

        public final String toString() {
            return "CaHealthNumber";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$CaSocialInsuranceNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CaSocialInsuranceNumber extends PiiEntityType {
        public static final CaSocialInsuranceNumber INSTANCE = new CaSocialInsuranceNumber();
        private static final String value = "CA_SOCIAL_INSURANCE_NUMBER";

        private CaSocialInsuranceNumber() {
            super(0);
        }

        public final String toString() {
            return "CaSocialInsuranceNumber";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "values", "Ljava/util/List;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$CreditDebitCvv;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CreditDebitCvv extends PiiEntityType {
        public static final CreditDebitCvv INSTANCE = new CreditDebitCvv();
        private static final String value = "CREDIT_DEBIT_CVV";

        private CreditDebitCvv() {
            super(0);
        }

        public final String toString() {
            return "CreditDebitCvv";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$CreditDebitExpiry;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CreditDebitExpiry extends PiiEntityType {
        public static final CreditDebitExpiry INSTANCE = new CreditDebitExpiry();
        private static final String value = "CREDIT_DEBIT_EXPIRY";

        private CreditDebitExpiry() {
            super(0);
        }

        public final String toString() {
            return "CreditDebitExpiry";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$CreditDebitNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CreditDebitNumber extends PiiEntityType {
        public static final CreditDebitNumber INSTANCE = new CreditDebitNumber();
        private static final String value = "CREDIT_DEBIT_NUMBER";

        private CreditDebitNumber() {
            super(0);
        }

        public final String toString() {
            return "CreditDebitNumber";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$DateTime;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DateTime extends PiiEntityType {
        public static final DateTime INSTANCE = new DateTime();
        private static final String value = "DATE_TIME";

        private DateTime() {
            super(0);
        }

        public final String toString() {
            return ExifInterface.TAG_DATETIME;
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$DriverId;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DriverId extends PiiEntityType {
        public static final DriverId INSTANCE = new DriverId();
        private static final String value = "DRIVER_ID";

        private DriverId() {
            super(0);
        }

        public final String toString() {
            return "DriverId";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$Email;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Email extends PiiEntityType {
        public static final Email INSTANCE = new Email();
        private static final String value = "EMAIL";

        private Email() {
            super(0);
        }

        public final String toString() {
            return "Email";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$InAadhaar;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InAadhaar extends PiiEntityType {
        public static final InAadhaar INSTANCE = new InAadhaar();
        private static final String value = "IN_AADHAAR";

        private InAadhaar() {
            super(0);
        }

        public final String toString() {
            return "InAadhaar";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$InNrega;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InNrega extends PiiEntityType {
        public static final InNrega INSTANCE = new InNrega();
        private static final String value = "IN_NREGA";

        private InNrega() {
            super(0);
        }

        public final String toString() {
            return "InNrega";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$InPermanentAccountNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InPermanentAccountNumber extends PiiEntityType {
        public static final InPermanentAccountNumber INSTANCE = new InPermanentAccountNumber();
        private static final String value = "IN_PERMANENT_ACCOUNT_NUMBER";

        private InPermanentAccountNumber() {
            super(0);
        }

        public final String toString() {
            return "InPermanentAccountNumber";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$InVoterNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InVoterNumber extends PiiEntityType {
        public static final InVoterNumber INSTANCE = new InVoterNumber();
        private static final String value = "IN_VOTER_NUMBER";

        private InVoterNumber() {
            super(0);
        }

        public final String toString() {
            return "InVoterNumber";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$InternationalBankAccountNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InternationalBankAccountNumber extends PiiEntityType {
        public static final InternationalBankAccountNumber INSTANCE = new InternationalBankAccountNumber();
        private static final String value = "INTERNATIONAL_BANK_ACCOUNT_NUMBER";

        private InternationalBankAccountNumber() {
            super(0);
        }

        public final String toString() {
            return "InternationalBankAccountNumber";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$IpAddress;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class IpAddress extends PiiEntityType {
        public static final IpAddress INSTANCE = new IpAddress();
        private static final String value = "IP_ADDRESS";

        private IpAddress() {
            super(0);
        }

        public final String toString() {
            return "IpAddress";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$LicensePlate;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LicensePlate extends PiiEntityType {
        public static final LicensePlate INSTANCE = new LicensePlate();
        private static final String value = "LICENSE_PLATE";

        private LicensePlate() {
            super(0);
        }

        public final String toString() {
            return "LicensePlate";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$MacAddress;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MacAddress extends PiiEntityType {
        public static final MacAddress INSTANCE = new MacAddress();
        private static final String value = "MAC_ADDRESS";

        private MacAddress() {
            super(0);
        }

        public final String toString() {
            return "MacAddress";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$Name;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Name extends PiiEntityType {
        public static final Name INSTANCE = new Name();
        private static final String value = "NAME";

        private Name() {
            super(0);
        }

        public final String toString() {
            return StandardDeliveryMetrics.NAME;
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$PassportNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PassportNumber extends PiiEntityType {
        public static final PassportNumber INSTANCE = new PassportNumber();
        private static final String value = "PASSPORT_NUMBER";

        private PassportNumber() {
            super(0);
        }

        public final String toString() {
            return "PassportNumber";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$Password;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Password extends PiiEntityType {
        public static final Password INSTANCE = new Password();
        private static final String value = "PASSWORD";

        private Password() {
            super(0);
        }

        public final String toString() {
            return "Password";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$Phone;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Phone extends PiiEntityType {
        public static final Phone INSTANCE = new Phone();
        private static final String value = "PHONE";

        private Phone() {
            super(0);
        }

        public final String toString() {
            return "Phone";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$Pin;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Pin extends PiiEntityType {
        public static final Pin INSTANCE = new Pin();
        private static final String value = "PIN";

        private Pin() {
            super(0);
        }

        public final String toString() {
            return "Pin";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    public static final class SdkUnknown extends PiiEntityType {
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

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$Ssn;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Ssn extends PiiEntityType {
        public static final Ssn INSTANCE = new Ssn();
        private static final String value = "SSN";

        private Ssn() {
            super(0);
        }

        public final String toString() {
            return "Ssn";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$SwiftCode;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SwiftCode extends PiiEntityType {
        public static final SwiftCode INSTANCE = new SwiftCode();
        private static final String value = "SWIFT_CODE";

        private SwiftCode() {
            super(0);
        }

        public final String toString() {
            return "SwiftCode";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$UkNationalHealthServiceNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UkNationalHealthServiceNumber extends PiiEntityType {
        public static final UkNationalHealthServiceNumber INSTANCE = new UkNationalHealthServiceNumber();
        private static final String value = "UK_NATIONAL_HEALTH_SERVICE_NUMBER";

        private UkNationalHealthServiceNumber() {
            super(0);
        }

        public final String toString() {
            return "UkNationalHealthServiceNumber";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$UkNationalInsuranceNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UkNationalInsuranceNumber extends PiiEntityType {
        public static final UkNationalInsuranceNumber INSTANCE = new UkNationalInsuranceNumber();
        private static final String value = "UK_NATIONAL_INSURANCE_NUMBER";

        private UkNationalInsuranceNumber() {
            super(0);
        }

        public final String toString() {
            return "UkNationalInsuranceNumber";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$UkUniqueTaxpayerReferenceNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UkUniqueTaxpayerReferenceNumber extends PiiEntityType {
        public static final UkUniqueTaxpayerReferenceNumber INSTANCE = new UkUniqueTaxpayerReferenceNumber();
        private static final String value = "UK_UNIQUE_TAXPAYER_REFERENCE_NUMBER";

        private UkUniqueTaxpayerReferenceNumber() {
            super(0);
        }

        public final String toString() {
            return "UkUniqueTaxpayerReferenceNumber";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$Url;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Url extends PiiEntityType {
        public static final Url INSTANCE = new Url();
        private static final String value = MediaType.URL;

        private Url() {
            super(0);
        }

        public final String toString() {
            return "Url";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$UsIndividualTaxIdentificationNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UsIndividualTaxIdentificationNumber extends PiiEntityType {
        public static final UsIndividualTaxIdentificationNumber INSTANCE = new UsIndividualTaxIdentificationNumber();
        private static final String value = "US_INDIVIDUAL_TAX_IDENTIFICATION_NUMBER";

        private UsIndividualTaxIdentificationNumber() {
            super(0);
        }

        public final String toString() {
            return "UsIndividualTaxIdentificationNumber";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$Username;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Username extends PiiEntityType {
        public static final Username INSTANCE = new Username();
        private static final String value = "USERNAME";

        private Username() {
            super(0);
        }

        public final String toString() {
            return "Username";
        }
    }

    /* JADX INFO: compiled from: PiiEntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiEntityType$VehicleIdentificationNumber;", "Laws/sdk/kotlin/services/comprehend/model/PiiEntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class VehicleIdentificationNumber extends PiiEntityType {
        public static final VehicleIdentificationNumber INSTANCE = new VehicleIdentificationNumber();
        private static final String value = "VEHICLE_IDENTIFICATION_NUMBER";

        private VehicleIdentificationNumber() {
            super(0);
        }

        public final String toString() {
            return "VehicleIdentificationNumber";
        }
    }

    private PiiEntityType() {
    }

    public /* synthetic */ PiiEntityType(int i2) {
        this();
    }
}

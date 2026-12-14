package com.amazon.invoicetransactionaggregator.model;

import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdjustmentReason.kt */
/* JADX INFO: loaded from: classes24.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\bD\b\u0087\u0001\u0018\u0000 F2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002EFB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bD¨\u0006G"}, d2 = {"Lcom/amazon/invoicetransactionaggregator/model/AdjustmentReason;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "FLEX_WEEKLY_INCOME_TAX", "VALID_SCHEDULE_DELIVERIES_NO_PAYMENT", "FIRST_DISPUTE_NO_EVIDENCE_OF_WORK", "TIP_ISSUE", "IMSS_CONTRIBUTIONS_REFUND", "SEA_ABWMP_ONBOARDING_VIDEO", "GARNISHMENT", "BLOCK_ABANDONED", "CALI_PADSA_EARNINGS_ADJUSTMENT", "FONACOT_EMPLOYEE_LOAN", "JP_CASH_BONUS_PRODP_PAYMENT", "ALIMONY_PAYMENT", "CENTRAL_LONDON_PREMIUM_PAY", "PACKAGES_LOST_DAMAGED", "SG_CPF_AMAZON_CONTRIBUTION_GOVT", "THANK_YOU_BONUS", "ONTARIO_DPWRA_ADJUSTMENT", "WORKED_BEYOND_SCHEDULE", "INCORRECT_BLOCK_RATE", "ALEXA_THANK_MY_DRIVER", "CHECKIN_FRAUD", "DELIVERED_PACKAGES_NO_CHECKIN", "PERCENTAGE_ALIMONY_PAYMENT", "ADDITIONAL_HOUSING_LOAN_INFONAVIT", "SEA_ABWMP_CANCEL_WITH_CAUSE", "IN_APP_PROMO_REWARD", "FLEX_MONTHLY_INCOME_TAX_ADJUSTMENT", "HEALTH_SUBSIDY", "FLEX_PROFIT_SHARING_TAX", "PACKAGES_LOST_DAMAGED_REFUND", "SEA_ORDINANCE_NUM_126094", "SG_CPF_DP_CONTRIBUTION_GOVT", "MONTHLY_INFONAVIT_LOAN_ADJUSTMENT", "SEA_ORDINANCE_NUM_126091", "APP_MALFUNCTION", "WEEKLY_INFONAVIT_LOAN_ESTIMATION", "CA_SICK_PAY_AB_1867", "CALI_PADSA_HEALTH_SUBSIDY", "SG_CPF_AMAZON_CONTRIBUTION_DP", "LSE_PAYMENT", "INFONAVIT_LOAN_REFUND", "AU_BLUECARD_TRAINING_PAYMENT", "HOUSING_INFONAVIT_INSURANCE", "FIRST_TIME_CHECKIN_ISSUE", "POD_INCENTIVE", "SEA_PAID_SICK_AND_SAFE_TIME", "AVD_NC_TRAINING_COMPLETION_PAYMENT", "FLEX_RECONCILED_LABOR_CLAIM", "INSURANCE_FEE", "OTHER", "ERP_PARKING_REIMBURSEMENT", "SG_CPF_DP_DEDUCTION", "PAY_ADJUSTMENT", "SG_CPF_AMAZON_CONTRIBUTION_DP_DEDUCTION", "SEA_ABWMP_EARNINGS_ADJUSTMENT", "WEEKLY_IMSS_ESTIMATION", "TOLL_REIMBURSEMENT", "FLEX_RECONCILED_LABOR_CLAIM_GP", "DP_SELF_REPORTED_OVERPAY", "FLEX_SEVERANCE_INCOME_TAX", "MONTHLY_IMSS_ADJUSTMENT", "Adapter", "Companion", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
public enum AdjustmentReason {
    FLEX_WEEKLY_INCOME_TAX("FLEX_WEEKLY_INCOME_TAX"),
    VALID_SCHEDULE_DELIVERIES_NO_PAYMENT("VALID_SCHEDULE_DELIVERIES_NO_PAYMENT"),
    FIRST_DISPUTE_NO_EVIDENCE_OF_WORK("FIRST_DISPUTE_NO_EVIDENCE_OF_WORK"),
    TIP_ISSUE("TIP_ISSUE"),
    IMSS_CONTRIBUTIONS_REFUND("IMSS_CONTRIBUTIONS_REFUND"),
    SEA_ABWMP_ONBOARDING_VIDEO("SEA_ABWMP_ONBOARDING_VIDEO"),
    GARNISHMENT("GARNISHMENT"),
    BLOCK_ABANDONED("BLOCK_ABANDONED"),
    CALI_PADSA_EARNINGS_ADJUSTMENT("CALI_PADSA_EARNINGS_ADJUSTMENT"),
    FONACOT_EMPLOYEE_LOAN("FONACOT_EMPLOYEE_LOAN"),
    JP_CASH_BONUS_PRODP_PAYMENT("JP_CASH_BONUS_PRODP_PAYMENT"),
    ALIMONY_PAYMENT("ALIMONY_PAYMENT"),
    CENTRAL_LONDON_PREMIUM_PAY("CENTRAL_LONDON_PREMIUM_PAY"),
    PACKAGES_LOST_DAMAGED("PACKAGES_LOST_DAMAGED"),
    SG_CPF_AMAZON_CONTRIBUTION_GOVT("SG_CPF_AMAZON_CONTRIBUTION_GOVT"),
    THANK_YOU_BONUS("THANK_YOU_BONUS"),
    ONTARIO_DPWRA_ADJUSTMENT("ONTARIO_DPWRA_ADJUSTMENT"),
    WORKED_BEYOND_SCHEDULE("WORKED_BEYOND_SCHEDULE"),
    INCORRECT_BLOCK_RATE("INCORRECT_BLOCK_RATE"),
    ALEXA_THANK_MY_DRIVER("ALEXA_THANK_MY_DRIVER"),
    CHECKIN_FRAUD("CHECKIN_FRAUD"),
    DELIVERED_PACKAGES_NO_CHECKIN("DELIVERED_PACKAGES_NO_CHECKIN"),
    PERCENTAGE_ALIMONY_PAYMENT("PERCENTAGE_ALIMONY_PAYMENT"),
    ADDITIONAL_HOUSING_LOAN_INFONAVIT("ADDITIONAL_HOUSING_LOAN_INFONAVIT"),
    SEA_ABWMP_CANCEL_WITH_CAUSE("SEA_ABWMP_CANCEL_WITH_CAUSE"),
    IN_APP_PROMO_REWARD("IN_APP_PROMO_REWARD"),
    FLEX_MONTHLY_INCOME_TAX_ADJUSTMENT("FLEX_MONTHLY_INCOME_TAX_ADJUSTMENT"),
    HEALTH_SUBSIDY("HEALTH_SUBSIDY"),
    FLEX_PROFIT_SHARING_TAX("FLEX_PROFIT_SHARING_TAX"),
    PACKAGES_LOST_DAMAGED_REFUND("PACKAGES_LOST_DAMAGED_REFUND"),
    SEA_ORDINANCE_NUM_126094("SEA_ORDINANCE_NUM_126094"),
    SG_CPF_DP_CONTRIBUTION_GOVT("SG_CPF_DP_CONTRIBUTION_GOVT"),
    MONTHLY_INFONAVIT_LOAN_ADJUSTMENT("MONTHLY_INFONAVIT_LOAN_ADJUSTMENT"),
    SEA_ORDINANCE_NUM_126091("SEA_ORDINANCE_NUM_126091"),
    APP_MALFUNCTION("APP_MALFUNCTION"),
    WEEKLY_INFONAVIT_LOAN_ESTIMATION("WEEKLY_INFONAVIT_LOAN_ESTIMATION"),
    CA_SICK_PAY_AB_1867("CA_SICK_PAY_AB_1867"),
    CALI_PADSA_HEALTH_SUBSIDY("CALI_PADSA_HEALTH_SUBSIDY"),
    SG_CPF_AMAZON_CONTRIBUTION_DP("SG_CPF_AMAZON_CONTRIBUTION_DP"),
    LSE_PAYMENT("LSE_PAYMENT"),
    INFONAVIT_LOAN_REFUND("INFONAVIT_LOAN_REFUND"),
    AU_BLUECARD_TRAINING_PAYMENT("AU_BLUECARD_TRAINING_PAYMENT"),
    HOUSING_INFONAVIT_INSURANCE("HOUSING_INFONAVIT_INSURANCE"),
    FIRST_TIME_CHECKIN_ISSUE("FIRST_TIME_CHECKIN_ISSUE"),
    POD_INCENTIVE("POD_INCENTIVE"),
    SEA_PAID_SICK_AND_SAFE_TIME("SEA_PAID_SICK_AND_SAFE_TIME"),
    AVD_NC_TRAINING_COMPLETION_PAYMENT("AVD_NC_TRAINING_COMPLETION_PAYMENT"),
    FLEX_RECONCILED_LABOR_CLAIM("FLEX_RECONCILED_LABOR_CLAIM"),
    INSURANCE_FEE("INSURANCE_FEE"),
    OTHER("OTHER"),
    ERP_PARKING_REIMBURSEMENT("ERP_PARKING_REIMBURSEMENT"),
    SG_CPF_DP_DEDUCTION("SG_CPF_DP_DEDUCTION"),
    PAY_ADJUSTMENT("PAY_ADJUSTMENT"),
    SG_CPF_AMAZON_CONTRIBUTION_DP_DEDUCTION("SG_CPF_AMAZON_CONTRIBUTION_DP_DEDUCTION"),
    SEA_ABWMP_EARNINGS_ADJUSTMENT("SEA_ABWMP_EARNINGS_ADJUSTMENT"),
    WEEKLY_IMSS_ESTIMATION("WEEKLY_IMSS_ESTIMATION"),
    TOLL_REIMBURSEMENT("TOLL_REIMBURSEMENT"),
    FLEX_RECONCILED_LABOR_CLAIM_GP("FLEX_RECONCILED_LABOR_CLAIM_GP"),
    DP_SELF_REPORTED_OVERPAY("DP_SELF_REPORTED_OVERPAY"),
    FLEX_SEVERANCE_INCOME_TAX("FLEX_SEVERANCE_INCOME_TAX"),
    MONTHLY_IMSS_ADJUSTMENT("MONTHLY_IMSS_ADJUSTMENT");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: AdjustmentReason.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/invoicetransactionaggregator/model/AdjustmentReason$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/invoicetransactionaggregator/model/AdjustmentReason;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Adapter extends TypeAdapter<AdjustmentReason> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public AdjustmentReason read(JsonReader reader) throws IOException {
            Intrinsics.checkParameterIsNotNull(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = AdjustmentReason.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkExpressionValueIsNotNull(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, AdjustmentReason v2) throws IOException {
            Intrinsics.checkParameterIsNotNull(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: AdjustmentReason.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/invoicetransactionaggregator/model/AdjustmentReason$Companion;", "", "()V", "forValue", "Lcom/amazon/invoicetransactionaggregator/model/AdjustmentReason;", "strValue", "", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final AdjustmentReason forValue(String strValue) {
            Intrinsics.checkParameterIsNotNull(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -2122840990:
                    if (strValue.equals("BLOCK_ABANDONED")) {
                        return AdjustmentReason.BLOCK_ABANDONED;
                    }
                    break;
                case -1932760693:
                    if (strValue.equals("MONTHLY_INFONAVIT_LOAN_ADJUSTMENT")) {
                        return AdjustmentReason.MONTHLY_INFONAVIT_LOAN_ADJUSTMENT;
                    }
                    break;
                case -1870624002:
                    if (strValue.equals("FLEX_RECONCILED_LABOR_CLAIM_GP")) {
                        return AdjustmentReason.FLEX_RECONCILED_LABOR_CLAIM_GP;
                    }
                    break;
                case -1774172564:
                    if (strValue.equals("INCORRECT_BLOCK_RATE")) {
                        return AdjustmentReason.INCORRECT_BLOCK_RATE;
                    }
                    break;
                case -1527360124:
                    if (strValue.equals("PAY_ADJUSTMENT")) {
                        return AdjustmentReason.PAY_ADJUSTMENT;
                    }
                    break;
                case -1483797742:
                    if (strValue.equals("ALIMONY_PAYMENT")) {
                        return AdjustmentReason.ALIMONY_PAYMENT;
                    }
                    break;
                case -1384308533:
                    if (strValue.equals("ADDITIONAL_HOUSING_LOAN_INFONAVIT")) {
                        return AdjustmentReason.ADDITIONAL_HOUSING_LOAN_INFONAVIT;
                    }
                    break;
                case -1306144422:
                    if (strValue.equals("FLEX_SEVERANCE_INCOME_TAX")) {
                        return AdjustmentReason.FLEX_SEVERANCE_INCOME_TAX;
                    }
                    break;
                case -1277675955:
                    if (strValue.equals("SEA_ABWMP_ONBOARDING_VIDEO")) {
                        return AdjustmentReason.SEA_ABWMP_ONBOARDING_VIDEO;
                    }
                    break;
                case -1276044355:
                    if (strValue.equals("WEEKLY_INFONAVIT_LOAN_ESTIMATION")) {
                        return AdjustmentReason.WEEKLY_INFONAVIT_LOAN_ESTIMATION;
                    }
                    break;
                case -1274534552:
                    if (strValue.equals("INFONAVIT_LOAN_REFUND")) {
                        return AdjustmentReason.INFONAVIT_LOAN_REFUND;
                    }
                    break;
                case -1030615069:
                    if (strValue.equals("SG_CPF_DP_DEDUCTION")) {
                        return AdjustmentReason.SG_CPF_DP_DEDUCTION;
                    }
                    break;
                case -960145739:
                    if (strValue.equals("ERP_PARKING_REIMBURSEMENT")) {
                        return AdjustmentReason.ERP_PARKING_REIMBURSEMENT;
                    }
                    break;
                case -953891254:
                    if (strValue.equals("FLEX_RECONCILED_LABOR_CLAIM")) {
                        return AdjustmentReason.FLEX_RECONCILED_LABOR_CLAIM;
                    }
                    break;
                case -938190706:
                    if (strValue.equals("FONACOT_EMPLOYEE_LOAN")) {
                        return AdjustmentReason.FONACOT_EMPLOYEE_LOAN;
                    }
                    break;
                case -927203679:
                    if (strValue.equals("CALI_PADSA_EARNINGS_ADJUSTMENT")) {
                        return AdjustmentReason.CALI_PADSA_EARNINGS_ADJUSTMENT;
                    }
                    break;
                case -850134024:
                    if (strValue.equals("WORKED_BEYOND_SCHEDULE")) {
                        return AdjustmentReason.WORKED_BEYOND_SCHEDULE;
                    }
                    break;
                case -803145811:
                    if (strValue.equals("FLEX_WEEKLY_INCOME_TAX")) {
                        return AdjustmentReason.FLEX_WEEKLY_INCOME_TAX;
                    }
                    break;
                case -792643569:
                    if (strValue.equals("CA_SICK_PAY_AB_1867")) {
                        return AdjustmentReason.CA_SICK_PAY_AB_1867;
                    }
                    break;
                case -729214869:
                    if (strValue.equals("AU_BLUECARD_TRAINING_PAYMENT")) {
                        return AdjustmentReason.AU_BLUECARD_TRAINING_PAYMENT;
                    }
                    break;
                case -716582474:
                    if (strValue.equals("MONTHLY_IMSS_ADJUSTMENT")) {
                        return AdjustmentReason.MONTHLY_IMSS_ADJUSTMENT;
                    }
                    break;
                case -425849275:
                    if (strValue.equals("LSE_PAYMENT")) {
                        return AdjustmentReason.LSE_PAYMENT;
                    }
                    break;
                case -351229683:
                    if (strValue.equals("JP_CASH_BONUS_PRODP_PAYMENT")) {
                        return AdjustmentReason.JP_CASH_BONUS_PRODP_PAYMENT;
                    }
                    break;
                case -296447469:
                    if (strValue.equals("SG_CPF_DP_CONTRIBUTION_GOVT")) {
                        return AdjustmentReason.SG_CPF_DP_CONTRIBUTION_GOVT;
                    }
                    break;
                case -261770401:
                    if (strValue.equals("FLEX_MONTHLY_INCOME_TAX_ADJUSTMENT")) {
                        return AdjustmentReason.FLEX_MONTHLY_INCOME_TAX_ADJUSTMENT;
                    }
                    break;
                case -132674328:
                    if (strValue.equals("DP_SELF_REPORTED_OVERPAY")) {
                        return AdjustmentReason.DP_SELF_REPORTED_OVERPAY;
                    }
                    break;
                case -60455922:
                    if (strValue.equals("AVD_NC_TRAINING_COMPLETION_PAYMENT")) {
                        return AdjustmentReason.AVD_NC_TRAINING_COMPLETION_PAYMENT;
                    }
                    break;
                case 10656906:
                    if (strValue.equals("THANK_YOU_BONUS")) {
                        return AdjustmentReason.THANK_YOU_BONUS;
                    }
                    break;
                case 14357455:
                    if (strValue.equals("IMSS_CONTRIBUTIONS_REFUND")) {
                        return AdjustmentReason.IMSS_CONTRIBUTIONS_REFUND;
                    }
                    break;
                case 75532016:
                    if (strValue.equals("OTHER")) {
                        return AdjustmentReason.OTHER;
                    }
                    break;
                case 108022214:
                    if (strValue.equals("DELIVERED_PACKAGES_NO_CHECKIN")) {
                        return AdjustmentReason.DELIVERED_PACKAGES_NO_CHECKIN;
                    }
                    break;
                case 155396791:
                    if (strValue.equals("SG_CPF_AMAZON_CONTRIBUTION_DP_DEDUCTION")) {
                        return AdjustmentReason.SG_CPF_AMAZON_CONTRIBUTION_DP_DEDUCTION;
                    }
                    break;
                case 166299953:
                    if (strValue.equals("SG_CPF_AMAZON_CONTRIBUTION_DP")) {
                        return AdjustmentReason.SG_CPF_AMAZON_CONTRIBUTION_DP;
                    }
                    break;
                case 229174803:
                    if (strValue.equals("FLEX_PROFIT_SHARING_TAX")) {
                        return AdjustmentReason.FLEX_PROFIT_SHARING_TAX;
                    }
                    break;
                case 355268869:
                    if (strValue.equals("ONTARIO_DPWRA_ADJUSTMENT")) {
                        return AdjustmentReason.ONTARIO_DPWRA_ADJUSTMENT;
                    }
                    break;
                case 399292038:
                    if (strValue.equals("SEA_ORDINANCE_NUM_126091")) {
                        return AdjustmentReason.SEA_ORDINANCE_NUM_126091;
                    }
                    break;
                case 399292041:
                    if (strValue.equals("SEA_ORDINANCE_NUM_126094")) {
                        return AdjustmentReason.SEA_ORDINANCE_NUM_126094;
                    }
                    break;
                case 454265000:
                    if (strValue.equals("HEALTH_SUBSIDY")) {
                        return AdjustmentReason.HEALTH_SUBSIDY;
                    }
                    break;
                case 503206246:
                    if (strValue.equals("GARNISHMENT")) {
                        return AdjustmentReason.GARNISHMENT;
                    }
                    break;
                case 513357778:
                    if (strValue.equals("APP_MALFUNCTION")) {
                        return AdjustmentReason.APP_MALFUNCTION;
                    }
                    break;
                case 663956712:
                    if (strValue.equals("WEEKLY_IMSS_ESTIMATION")) {
                        return AdjustmentReason.WEEKLY_IMSS_ESTIMATION;
                    }
                    break;
                case 674905226:
                    if (strValue.equals("ALEXA_THANK_MY_DRIVER")) {
                        return AdjustmentReason.ALEXA_THANK_MY_DRIVER;
                    }
                    break;
                case 775986512:
                    if (strValue.equals("VALID_SCHEDULE_DELIVERIES_NO_PAYMENT")) {
                        return AdjustmentReason.VALID_SCHEDULE_DELIVERIES_NO_PAYMENT;
                    }
                    break;
                case 814811233:
                    if (strValue.equals("INSURANCE_FEE")) {
                        return AdjustmentReason.INSURANCE_FEE;
                    }
                    break;
                case 900556043:
                    if (strValue.equals("SG_CPF_AMAZON_CONTRIBUTION_GOVT")) {
                        return AdjustmentReason.SG_CPF_AMAZON_CONTRIBUTION_GOVT;
                    }
                    break;
                case 1064202711:
                    if (strValue.equals("IN_APP_PROMO_REWARD")) {
                        return AdjustmentReason.IN_APP_PROMO_REWARD;
                    }
                    break;
                case 1175754757:
                    if (strValue.equals("FIRST_DISPUTE_NO_EVIDENCE_OF_WORK")) {
                        return AdjustmentReason.FIRST_DISPUTE_NO_EVIDENCE_OF_WORK;
                    }
                    break;
                case 1230403691:
                    if (strValue.equals("PACKAGES_LOST_DAMAGED_REFUND")) {
                        return AdjustmentReason.PACKAGES_LOST_DAMAGED_REFUND;
                    }
                    break;
                case 1230752621:
                    if (strValue.equals("PERCENTAGE_ALIMONY_PAYMENT")) {
                        return AdjustmentReason.PERCENTAGE_ALIMONY_PAYMENT;
                    }
                    break;
                case 1292680876:
                    if (strValue.equals("PACKAGES_LOST_DAMAGED")) {
                        return AdjustmentReason.PACKAGES_LOST_DAMAGED;
                    }
                    break;
                case 1322952505:
                    if (strValue.equals("HOUSING_INFONAVIT_INSURANCE")) {
                        return AdjustmentReason.HOUSING_INFONAVIT_INSURANCE;
                    }
                    break;
                case 1457153546:
                    if (strValue.equals("CALI_PADSA_HEALTH_SUBSIDY")) {
                        return AdjustmentReason.CALI_PADSA_HEALTH_SUBSIDY;
                    }
                    break;
                case 1469853187:
                    if (strValue.equals("CENTRAL_LONDON_PREMIUM_PAY")) {
                        return AdjustmentReason.CENTRAL_LONDON_PREMIUM_PAY;
                    }
                    break;
                case 1532167865:
                    if (strValue.equals("SEA_PAID_SICK_AND_SAFE_TIME")) {
                        return AdjustmentReason.SEA_PAID_SICK_AND_SAFE_TIME;
                    }
                    break;
                case 1565930417:
                    if (strValue.equals("POD_INCENTIVE")) {
                        return AdjustmentReason.POD_INCENTIVE;
                    }
                    break;
                case 1841423908:
                    if (strValue.equals("FIRST_TIME_CHECKIN_ISSUE")) {
                        return AdjustmentReason.FIRST_TIME_CHECKIN_ISSUE;
                    }
                    break;
                case 1944375285:
                    if (strValue.equals("TIP_ISSUE")) {
                        return AdjustmentReason.TIP_ISSUE;
                    }
                    break;
                case 1982360607:
                    if (strValue.equals("SEA_ABWMP_CANCEL_WITH_CAUSE")) {
                        return AdjustmentReason.SEA_ABWMP_CANCEL_WITH_CAUSE;
                    }
                    break;
                case 2006505965:
                    if (strValue.equals("SEA_ABWMP_EARNINGS_ADJUSTMENT")) {
                        return AdjustmentReason.SEA_ABWMP_EARNINGS_ADJUSTMENT;
                    }
                    break;
                case 2057532306:
                    if (strValue.equals("CHECKIN_FRAUD")) {
                        return AdjustmentReason.CHECKIN_FRAUD;
                    }
                    break;
                case 2095756564:
                    if (strValue.equals("TOLL_REIMBURSEMENT")) {
                        return AdjustmentReason.TOLL_REIMBURSEMENT;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    AdjustmentReason(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final AdjustmentReason forValue(String str) {
        return INSTANCE.forValue(str);
    }

    public final String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}

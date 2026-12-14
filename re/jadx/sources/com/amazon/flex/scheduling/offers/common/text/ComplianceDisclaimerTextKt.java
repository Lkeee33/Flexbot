package com.amazon.flex.scheduling.offers.common.text;

import android.content.Context;
import com.amazon.flex.scheduling.R;
import com.amazon.flex.scheduling.data.offer.model.Disclaimer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComplianceDisclaimerText.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"toComplianceDisclaimer", "Lcom/amazon/flex/scheduling/offers/common/text/ComplianceDisclaimerCopy;", "Lcom/amazon/flex/scheduling/data/offer/model/Disclaimer;", "context", "Landroid/content/Context;", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ComplianceDisclaimerTextKt {

    /* JADX INFO: compiled from: ComplianceDisclaimerText.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Disclaimer.values().length];
            try {
                iArr[Disclaimer.CPF_COMPLIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Disclaimer.FPA_COMPLIANCE_ESTIMATES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Disclaimer.FPA_COMPLIANCE_TERMS_OF_SERVICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Disclaimer.MULTI_TURN_PRICING_TERMS_OF_SERVICE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Disclaimer.NO_ALCOHOL_AND_BULKY_ITEMS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final ComplianceDisclaimerCopy toComplianceDisclaimer(Disclaimer disclaimer, Context context) {
        Intrinsics.checkNotNullParameter(disclaimer, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        int i2 = WhenMappings.$EnumSwitchMapping$0[disclaimer.ordinal()];
        if (i2 == 1) {
            String string = context.getString(R.string.offer_details_compliance_primary_disclaimer_label);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = context.getString(R.string.offer_details_cpf_compliance_secondary_disclaimer_label);
            String string3 = context.getString(R.string.offer_details_cpf_compliance_disclaimer_description_label);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return new ComplianceDisclaimerCopy(string, string2, string3);
        }
        if (i2 != 2 && i2 != 3) {
            if (i2 == 4 || i2 == 5) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        String string4 = context.getString(R.string.offer_details_compliance_primary_disclaimer_label);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        Unit unit = Unit.INSTANCE;
        return new ComplianceDisclaimerCopy(string4, null, context.getString(R.string.offer_details_fpa_compliance_disclaimer_delivery_estimates_label) + "\n\n" + context.getString(R.string.offer_details_cpf_compliance_disclaimer_terms_of_service_label));
    }
}

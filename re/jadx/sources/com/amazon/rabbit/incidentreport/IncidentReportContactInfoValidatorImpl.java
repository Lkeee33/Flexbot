package com.amazon.rabbit.incidentreport;

import androidx.autofill.HintConstants;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.incidentreport.IncidentReportContactInfoValidator;
import com.amazon.lastmile.incidentreport.models.IncidentReportInvolvedPerson;
import com.amazon.rabbit.android.presentation.util.PhoneNumberValidator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IncidentReportContactInfoValidatorImpl.kt */
/* JADX INFO: loaded from: classes15.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J!\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/incidentreport/IncidentReportContactInfoValidatorImpl;", "Lcom/amazon/lastmile/incidentreport/IncidentReportContactInfoValidator;", "phoneNumberValidator", "Lcom/amazon/rabbit/android/presentation/util/PhoneNumberValidator;", "<init>", "(Lcom/amazon/rabbit/android/presentation/util/PhoneNumberValidator;)V", "isContactInfoValid", "", "incidentReportInvolvedPerson", "Lcom/amazon/lastmile/incidentreport/models/IncidentReportInvolvedPerson;", "isPhoneNumberValid", "countryCode", "", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "", "(Ljava/lang/Integer;Ljava/lang/String;)Z", "RabbitIncidentReport-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class IncidentReportContactInfoValidatorImpl implements IncidentReportContactInfoValidator {
    public static final int $stable = 8;
    private final PhoneNumberValidator phoneNumberValidator;

    public IncidentReportContactInfoValidatorImpl(PhoneNumberValidator phoneNumberValidator) {
        Intrinsics.checkNotNullParameter(phoneNumberValidator, "phoneNumberValidator");
        this.phoneNumberValidator = phoneNumberValidator;
    }

    private final boolean isPhoneNumberValid(Integer countryCode, String phoneNumber) {
        if (countryCode != null && phoneNumber != null) {
            boolean zIsCountryCodeValid = this.phoneNumberValidator.isCountryCodeValid(countryCode.intValue());
            boolean zIsPhoneNumberValid = this.phoneNumberValidator.isPhoneNumberValid(countryCode.intValue(), phoneNumber);
            if (zIsCountryCodeValid && zIsPhoneNumberValid) {
                return true;
            }
        }
        return false;
    }

    @Override // com.amazon.lastmile.incidentreport.IncidentReportContactInfoValidator
    public boolean isContactInfoValid(IncidentReportInvolvedPerson incidentReportInvolvedPerson) {
        Intrinsics.checkNotNullParameter(incidentReportInvolvedPerson, "incidentReportInvolvedPerson");
        String phoneNumber = incidentReportInvolvedPerson.getPhoneNumber();
        if (phoneNumber == null || phoneNumber.length() == 0) {
            return true;
        }
        return isPhoneNumberValid(incidentReportInvolvedPerson.getCountryCode(), incidentReportInvolvedPerson.getPhoneNumber());
    }
}

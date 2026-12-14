package com.amazon.rabbit.android.presentation.util;

import android.telephony.PhoneNumberUtils;
import androidx.annotation.NonNull;
import com.amazon.rabbit.android.log.RLog;
import com.google.common.base.Strings;
import com.google.i18n.phonenumbers.NumberParseException;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.google.i18n.phonenumbers.Phonenumber$PhoneNumber;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes27.dex */
public class PhoneNumberValidator {
    public static final int INTERNATIONAL_NUMBER_LENGTH = 10;
    public static final String INTERNATIONAL_REGION_CODE = "001";
    public static final String INVALID_REGION_CODE = "ZZ";
    private static final String TAG = "PhoneNumberValidator";
    private final PhoneNumberUtil mPhoneNumberUtil;

    @Inject
    public PhoneNumberValidator(PhoneNumberUtil phoneNumberUtil) {
        this.mPhoneNumberUtil = phoneNumberUtil;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003e  */
    public boolean doPhoneNumberMatch(String str, String str2) {
        PhoneNumberUtil.MatchType matchTypeIsNumberMatch;
        PhoneNumberUtil phoneNumberUtil = this.mPhoneNumberUtil;
        phoneNumberUtil.getClass();
        try {
            matchTypeIsNumberMatch = phoneNumberUtil.isNumberMatch(phoneNumberUtil.parse(str, INVALID_REGION_CODE), str2);
        } catch (NumberParseException e2) {
            if (e2.errorType == NumberParseException.ErrorType.INVALID_COUNTRY_CODE) {
                try {
                    matchTypeIsNumberMatch = phoneNumberUtil.isNumberMatch(phoneNumberUtil.parse(str2, INVALID_REGION_CODE), str);
                } catch (NumberParseException e3) {
                    if (e3.errorType == NumberParseException.ErrorType.INVALID_COUNTRY_CODE) {
                        try {
                            Phonenumber$PhoneNumber phonenumber$PhoneNumber = new Phonenumber$PhoneNumber();
                            Phonenumber$PhoneNumber phonenumber$PhoneNumber2 = new Phonenumber$PhoneNumber();
                            phoneNumberUtil.parseHelper(str, null, false, phonenumber$PhoneNumber);
                            phoneNumberUtil.parseHelper(str2, null, false, phonenumber$PhoneNumber2);
                            matchTypeIsNumberMatch = PhoneNumberUtil.isNumberMatch(phonenumber$PhoneNumber, phonenumber$PhoneNumber2);
                        } catch (NumberParseException unused) {
                            matchTypeIsNumberMatch = PhoneNumberUtil.MatchType.NOT_A_NUMBER;
                        }
                    } else {
                        matchTypeIsNumberMatch = PhoneNumberUtil.MatchType.NOT_A_NUMBER;
                    }
                }
            } else {
                matchTypeIsNumberMatch = PhoneNumberUtil.MatchType.NOT_A_NUMBER;
            }
        }
        return matchTypeIsNumberMatch == PhoneNumberUtil.MatchType.EXACT_MATCH || matchTypeIsNumberMatch == PhoneNumberUtil.MatchType.NSN_MATCH;
    }

    public String format(Phonenumber$PhoneNumber phonenumber$PhoneNumber) {
        return this.mPhoneNumberUtil.format(phonenumber$PhoneNumber, PhoneNumberUtil.PhoneNumberFormat.E164);
    }

    public String formatNumberForView(String str) {
        return PhoneNumberUtils.formatNumber(str, Locale.getDefault().getCountry());
    }

    public String getFormattedPhoneNumber(int i2, @NonNull String str) throws NumberParseException {
        String strRemoveNonNumericsFromPhoneNumber = removeNonNumericsFromPhoneNumber(str);
        if (!isInternationalNetworkCode(i2)) {
            return format(parsePhoneNumber(i2, strRemoveNonNumericsFromPhoneNumber));
        }
        return getFormattedPhoneNumber(i2 + strRemoveNonNumericsFromPhoneNumber);
    }

    public String getFormattedPhoneNumber(String str) {
        return (str == null || str.startsWith("+")) ? str : "+".concat(str);
    }

    public int getPhoneCountryCode(String str) throws NumberParseException {
        return this.mPhoneNumberUtil.parse(str, INVALID_REGION_CODE).countryCode_;
    }

    public String getPhoneNumberRegionCode(int i2, String str) {
        if (isInternationalNetworkCode(i2)) {
            return "001";
        }
        for (String str2 : this.mPhoneNumberUtil.getRegionCodesForCountryCode(i2)) {
            PhoneNumberUtil phoneNumberUtil = this.mPhoneNumberUtil;
            phoneNumberUtil.getClass();
            try {
                Phonenumber$PhoneNumber phonenumber$PhoneNumber = phoneNumberUtil.parse(str, str2);
                PhoneNumberUtil.PhoneNumberType phoneNumberType = PhoneNumberUtil.PhoneNumberType.UNKNOWN;
                String nationalSignificantNumber = PhoneNumberUtil.getNationalSignificantNumber(phonenumber$PhoneNumber);
                int i3 = phonenumber$PhoneNumber.countryCode_;
                PhoneNumberUtil.ValidationResult validationResultTestNumberLength = !phoneNumberUtil.countryCallingCodeToRegionCodeMap.containsKey(Integer.valueOf(i3)) ? PhoneNumberUtil.ValidationResult.INVALID_COUNTRY_CODE : PhoneNumberUtil.testNumberLength(nationalSignificantNumber, phoneNumberUtil.getMetadataForRegionOrCallingCode(i3, phoneNumberUtil.getRegionCodeForCountryCode(i3)), phoneNumberType);
                if (validationResultTestNumberLength == PhoneNumberUtil.ValidationResult.IS_POSSIBLE || validationResultTestNumberLength == PhoneNumberUtil.ValidationResult.IS_POSSIBLE_LOCAL_ONLY) {
                    try {
                        if (this.mPhoneNumberUtil.isValidNumberForRegion(this.mPhoneNumberUtil.parse(str, str2), str2)) {
                            return str2;
                        }
                    } catch (NumberParseException e2) {
                        RLog.w(TAG, "NumberParseException while parsing phone number", e2);
                    }
                }
            } catch (NumberParseException unused) {
            }
        }
        return INVALID_REGION_CODE;
    }

    public boolean isCountryCodeValid(int i2) {
        return !this.mPhoneNumberUtil.getRegionCodesForCountryCode(i2).isEmpty();
    }

    public boolean isInternationalNetworkCode(int i2) {
        List<String> regionCodesForCountryCode = this.mPhoneNumberUtil.getRegionCodesForCountryCode(i2);
        return regionCodesForCountryCode != null && regionCodesForCountryCode.get(0).equals("001");
    }

    public boolean isPhoneNumberValid(int i2, String str) {
        if (!isCountryCodeValid(i2)) {
            try {
                parsePhoneNumber(str);
                return true;
            } catch (NumberParseException unused) {
                return false;
            }
        }
        String phoneNumberRegionCode = getPhoneNumberRegionCode(i2, str);
        if ("001".equals(phoneNumberRegionCode)) {
            return str.length() >= 10;
        }
        return !INVALID_REGION_CODE.equals(phoneNumberRegionCode);
    }

    public boolean isPhoneNumberValid(String str) {
        if (Strings.isNullOrEmpty(str)) {
            RLog.i(TAG, "Empty number obtained from SIM");
            return false;
        }
        try {
            Phonenumber$PhoneNumber phoneNumber = parsePhoneNumber(str);
            return isPhoneNumberValid(phoneNumber.countryCode_, String.valueOf(phoneNumber.nationalNumber_));
        } catch (NumberParseException e2) {
            RLog.w(TAG, "NumberParseException while parsing phoneNumber", e2);
            return false;
        }
    }

    public boolean isPhoneNumberValid(String str, String str2) {
        try {
            return this.mPhoneNumberUtil.isValidNumberForRegion(parsePhoneNumber(str, str2), str);
        } catch (NumberParseException e2) {
            RLog.e(TAG, "NumberParseException while parsing phone number", e2);
            return false;
        }
    }

    public Phonenumber$PhoneNumber parsePhoneNumber(int i2, String str) throws NumberParseException {
        return this.mPhoneNumberUtil.parse(str, getPhoneNumberRegionCode(i2, str));
    }

    public Phonenumber$PhoneNumber parsePhoneNumber(String str) throws NumberParseException {
        return this.mPhoneNumberUtil.parse(str, INVALID_REGION_CODE);
    }

    public Phonenumber$PhoneNumber parsePhoneNumber(String str, String str2) throws NumberParseException {
        return this.mPhoneNumberUtil.parse(str2, str);
    }

    public String removeNonNumericsFromPhoneNumber(String str) {
        return str == null ? str : str.replaceAll("[^0-9]", "");
    }
}

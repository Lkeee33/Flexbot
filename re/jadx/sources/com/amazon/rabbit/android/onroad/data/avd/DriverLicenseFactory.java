package com.amazon.rabbit.android.onroad.data.avd;

import com.amazon.rabbit.android.onroad.data.avd.model.DriverLicense;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes8.dex */
@Singleton
public class DriverLicenseFactory {
    private static final String FIRST_LINE_PREFIX_REGEX = "[\\r0-9A-Z ]+(DL|ID)[0-9A-Z]+(DL|ID)";

    @Inject
    public DriverLicenseFactory() {
    }

    private Map<String, String> parseUSLicense(String str) {
        HashMap map = new HashMap();
        for (String strReplaceFirst : str.split("\n")) {
            if (map.isEmpty()) {
                strReplaceFirst = strReplaceFirst.replaceFirst(FIRST_LINE_PREFIX_REGEX, "");
            }
            String strTrim = strReplaceFirst.trim();
            if (strTrim.length() >= 4) {
                map.put(strTrim.substring(0, 3), strTrim.substring(3));
            }
        }
        return map;
    }

    public DriverLicense buildFromBarcode(String str) {
        return new DriverLicense(parseUSLicense(str), EnumSet.of(DriverLicense.Flags.RELAXED_COUNTRY_VALIDATION));
    }
}

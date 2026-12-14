package net.sf.scuba.data;

import a.F$$ExternalSyntheticOutline3;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes20.dex */
public abstract class Country implements Serializable {
    private static final Logger LOGGER = Logger.getLogger("net.sf.scuba");
    private static final Class<?>[] SUB_CLASSES = {UnicodeCountry.class, ISOCountry.class, TestCountry.class};
    private static final long serialVersionUID = 9117477643532355118L;

    private static Country fromAlpha2(String str) {
        for (Country country : values()) {
            if (country.toAlpha2Code().equals(str)) {
                return country;
            }
        }
        throw new IllegalArgumentException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Unknown country code ", str));
    }

    private static Country fromAlpha3(String str) {
        for (Country country : values()) {
            if (country.toAlpha3Code().equals(str)) {
                return country;
            }
        }
        throw new IllegalArgumentException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Unknown country code ", str));
    }

    public static Country getInstance(int i2) {
        for (Country country : values()) {
            if (country.valueOf() == i2) {
                return country;
            }
        }
        throw new IllegalArgumentException(F$$ExternalSyntheticOutline3.m(i2, new StringBuilder("Illegal country code")));
    }

    public static Country getInstance(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Illegal country code");
        }
        String strTrim = str.trim();
        int length = strTrim.length();
        if (length == 2) {
            return fromAlpha2(strTrim);
        }
        if (length == 3) {
            return fromAlpha3(strTrim);
        }
        throw new IllegalArgumentException("Illegal country code ".concat(strTrim));
    }

    public static Country[] values() {
        ArrayList arrayList = new ArrayList();
        for (Class<?> cls : SUB_CLASSES) {
            if (Country.class.isAssignableFrom(cls)) {
                try {
                    arrayList.addAll(Arrays.asList((Country[]) cls.getMethod("values", null).invoke(null, null)));
                } catch (Exception e2) {
                    LOGGER.log(Level.WARNING, "Exception", (Throwable) e2);
                }
            }
        }
        Country[] countryArr = new Country[arrayList.size()];
        arrayList.toArray(countryArr);
        return countryArr;
    }

    public abstract String getName();

    public abstract String getNationality();

    public abstract String toAlpha2Code();

    public abstract String toAlpha3Code();

    public abstract int valueOf();
}

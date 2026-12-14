package org.eclipse.paho.client.mqttv3;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.io.UnsupportedEncodingException;
import org.eclipse.paho.client.mqttv3.util.Strings;

/* JADX INFO: loaded from: classes21.dex */
public final class MqttTopic {
    private static final int MAX_TOPIC_LEN = 65535;
    private static final int MIN_TOPIC_LEN = 1;
    public static final String MULTI_LEVEL_WILDCARD = "#";
    public static final String MULTI_LEVEL_WILDCARD_PATTERN = "/#";
    private static final char NUL = 0;
    public static final String SINGLE_LEVEL_WILDCARD = "+";
    public static final String TOPIC_LEVEL_SEPARATOR = "/";
    public static final String TOPIC_WILDCARDS = "#+";

    public static boolean isMatched(String str, String str2) throws IllegalArgumentException {
        int length = str2.length();
        int length2 = str.length();
        validate(str, true);
        validate(str2, false);
        if (str.equals(str2)) {
            return true;
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < length2 && i3 < length) {
            if (str.charAt(i2) != '#') {
                if ((str2.charAt(i3) == '/' && str.charAt(i2) != '/') || (str.charAt(i2) != '+' && str.charAt(i2) != '#' && str.charAt(i2) != str2.charAt(i3))) {
                    break;
                }
                if (str.charAt(i2) == '+') {
                    int i4 = i3 + 1;
                    while (i4 < length && str2.charAt(i4) != '/') {
                        i4 = i3 + 2;
                        i3++;
                    }
                }
                i2++;
                i3++;
            } else {
                i3 = length;
                i2 = length2;
                break;
            }
        }
        if (i3 == length && i2 == length2) {
            return true;
        }
        if (str.length() - i2 > 0 && i3 == length) {
            if (str2.charAt(i3 - 1) == '/' && str.charAt(i2) == '#') {
                return true;
            }
            if (str.length() - i2 > 1 && str.substring(i2, i2 + 2).equals(MULTI_LEVEL_WILDCARD_PATTERN)) {
                return true;
            }
        }
        return false;
    }

    public static void validate(String str, boolean z2) throws IllegalArgumentException {
        try {
            int length = str.getBytes("UTF-8").length;
            if (length < 1 || length > 65535) {
                throw new IllegalArgumentException(String.format("Invalid topic length, should be in range[%d, %d]!", 1, 65535));
            }
            if (!z2) {
                if (Strings.containsAny(str, TOPIC_WILDCARDS)) {
                    throw new IllegalArgumentException("The topic name MUST NOT contain any wildcard characters (#+)");
                }
            } else {
                if (Strings.equalsAny(str, new String[]{"#", "+"})) {
                    return;
                }
                if (Strings.countMatches(str, "#") > 1 || (str.contains("#") && !str.endsWith(MULTI_LEVEL_WILDCARD_PATTERN))) {
                    throw new IllegalArgumentException("Invalid usage of multi-level wildcard in topic string: ".concat(str));
                }
                validateSingleLevelWildcard(str);
            }
        } catch (UnsupportedEncodingException e2) {
            throw new IllegalStateException(e2.getMessage());
        }
    }

    private static void validateSingleLevelWildcard(String str) {
        char cCharAt = "+".charAt(0);
        char cCharAt2 = "/".charAt(0);
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 - 1;
            char c2 = i3 >= 0 ? charArray[i3] : (char) 0;
            int i4 = i2 + 1;
            char c3 = i4 < length ? charArray[i4] : (char) 0;
            if (charArray[i2] == cCharAt && ((c2 != cCharAt2 && c2 != 0) || (c3 != cCharAt2 && c3 != 0))) {
                throw new IllegalArgumentException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Invalid usage of single-level wildcard in topic string '", str, "'!"));
            }
            i2 = i4;
        }
    }
}

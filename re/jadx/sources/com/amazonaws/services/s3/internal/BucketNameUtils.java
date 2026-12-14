package com.amazonaws.services.s3.internal;

import a.G$$ExternalSyntheticOutline0;
import com.amazonaws.services.s3.model.InstructionFileId;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes18.dex */
public enum BucketNameUtils {
    ;

    private static final Pattern IP_ADDRESS_PATTERN = Pattern.compile("(\\d+\\.){3}\\d+");
    private static final int MAX_BUCKET_NAME_LENGTH = 63;
    private static final int MIN_BUCKET_NAME_LENGTH = 3;

    private static boolean exception(boolean z2, String str) {
        if (z2) {
            throw new IllegalArgumentException(str);
        }
        return false;
    }

    public static boolean isDNSBucketName(String str) {
        return isValidV2BucketName(str);
    }

    public static boolean isValidV2BucketName(String str) {
        return isValidV2BucketName(str, false);
    }

    private static boolean isValidV2BucketName(String str, boolean z2) {
        if (str == null) {
            return exception(z2, "Bucket name cannot be null");
        }
        if (str.length() < 3 || str.length() > 63) {
            return exception(z2, "Bucket name should be between 3 and 63 characters long");
        }
        if (IP_ADDRESS_PATTERN.matcher(str).matches()) {
            return exception(z2, "Bucket name must not be formatted as an IP Address");
        }
        int i2 = 0;
        char c2 = 0;
        while (i2 < str.length()) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                return exception(z2, "Bucket name should not contain uppercase characters");
            }
            if (cCharAt == ' ' || cCharAt == '\t' || cCharAt == '\r' || cCharAt == '\n') {
                return exception(z2, "Bucket name should not contain white space");
            }
            if (cCharAt == '.') {
                if (c2 == 0) {
                    return exception(z2, "Bucket name should not begin with a period");
                }
                if (c2 == '.') {
                    return exception(z2, "Bucket name should not contain two adjacent periods");
                }
                if (c2 == '-') {
                    return exception(z2, "Bucket name should not contain dashes next to periods");
                }
            } else if (cCharAt == '-') {
                if (c2 == '.') {
                    return exception(z2, "Bucket name should not contain dashes next to periods");
                }
                if (c2 == 0) {
                    return exception(z2, "Bucket name should not begin with a '-'");
                }
            } else if (cCharAt < '0' || ((cCharAt > '9' && cCharAt < 'a') || cCharAt > 'z')) {
                return exception(z2, G$$ExternalSyntheticOutline0.m("Bucket name should not contain '", cCharAt, "'"));
            }
            i2++;
            c2 = cCharAt;
        }
        if (c2 == '.' || c2 == '-') {
            return exception(z2, "Bucket name should not end with '-' or '.'");
        }
        return !str.contains(InstructionFileId.DOT);
    }

    public static void validateBucketName(String str) {
        isValidV2BucketName(str, true);
    }
}

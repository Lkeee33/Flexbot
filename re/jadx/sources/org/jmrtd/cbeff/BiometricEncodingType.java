package org.jmrtd.cbeff;

/* JADX INFO: loaded from: classes21.dex */
public enum BiometricEncodingType {
    UNKNOWN,
    ISO_19794,
    ISO_39794;

    public static BiometricEncodingType fromBDBTag(int i2) {
        if (i2 != 24366) {
            return i2 != 32558 ? UNKNOWN : ISO_39794;
        }
        return ISO_19794;
    }
}

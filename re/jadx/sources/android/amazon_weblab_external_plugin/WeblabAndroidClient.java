package android.amazon_weblab_external_plugin;

/* JADX INFO: loaded from: classes.dex */
public class WeblabAndroidClient {
    public static native int configApplySetting(String str, String str2);

    public static native int configApplyVerifiedSetting(String str, String str2, String str3);

    public static native int flush();

    public static native int getTreatment(String str, String str2, String str3, String str4);

    public static native int getTreatmentNoTrigger(String str, String str2, String str3, String str4, byte[] bArr, int i2);

    public static native int hasLocalOverride(String str);

    public static native int init(String str, String str2, String str3, String str4, String str5, int i2, int i3);

    public static native int initWithConfig(String str, String str2, String str3, String str4, String str5, int i2, int i3, String str6, String str7);

    public static native int recordTrigger(int i2, byte[] bArr);

    public static native int removeLocalOverride(String str);

    public static native int setLocalOverride(String str, int i2);
}

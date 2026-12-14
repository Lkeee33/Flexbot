package com.eze.api;

import com.ezetap.sdk.EzeConstants$LoginAuthMode;
import com.ezetap.sdk.EzetapApiConfig;
import com.ezetap.sdk.storage.EzetapUIContext;

/* JADX INFO: loaded from: classes27.dex */
public class EzetapUserConfig {
    private static final String APP_KEY = "appKey";
    private static final String AUTH_MODE = "authMode";
    private static final String CURRENCY_CODE = "currencyCode";
    private static final String EZETAP_API_CONFIG = "ezeUserConfig";
    private static final String FLAG_CAPTURE_SIGN = "captureSignature";
    private static final String MERCHANT_NAME = "merchantName";
    private static final String MODE = "mode";
    private static final String PREFERRED_CHANNEL = "preferredChannel";
    private static EzetapApiConfig ezeUserConfig = null;
    private static String password = null;
    private static boolean prepareDevice = false;
    private static boolean supportNewerDevices = false;
    private static String userName;
    private static Boolean playStoreHosting = Boolean.FALSE;
    private static String subscriberId = null;
    private static String deviceSerial = null;
    private static String ezeTapUserConfigSettings = null;

    private EzetapUserConfig() {
    }

    public static String getDeviceSerial() {
        return deviceSerial;
    }

    public static String getEzeTapUserConfigSettings() {
        return ezeTapUserConfigSettings;
    }

    public static EzetapApiConfig getEzeUserConfig() {
        EzetapApiConfig ezetapApiConfig = ezeUserConfig;
        if (ezetapApiConfig != null) {
            return ezetapApiConfig;
        }
        EzetapUIContext.getContext().getClass();
        Object obj = EzetapUIContext.get(AUTH_MODE);
        EzetapUIContext.getContext().getClass();
        Object obj2 = EzetapUIContext.get("ezeUserConfig.appKey");
        EzetapUIContext.getContext().getClass();
        Object obj3 = EzetapUIContext.get("ezeUserConfig.merchantName");
        EzetapUIContext.getContext().getClass();
        Object obj4 = EzetapUIContext.get("ezeUserConfig.currencyCode");
        EzetapUIContext.getContext().getClass();
        Object obj5 = EzetapUIContext.get("ezeUserConfig.mode");
        EzetapUIContext.getContext().getClass();
        Object obj6 = EzetapUIContext.get("ezeUserConfig.captureSignature");
        EzeConstants$LoginAuthMode ezeConstants$LoginAuthModeValueOf = obj != null ? EzeConstants$LoginAuthMode.valueOf(obj.toString()) : null;
        String string = obj2 != null ? obj2.toString() : null;
        String string2 = obj3 != null ? obj3.toString() : null;
        String string3 = obj4 != null ? obj4.toString() : null;
        String string4 = obj5 != null ? obj5.toString() : null;
        boolean zBooleanValue = (obj6 != null ? Boolean.valueOf(Boolean.parseBoolean(obj6.toString())) : null).booleanValue();
        EzetapApiConfig ezetapApiConfig2 = new EzetapApiConfig(ezeConstants$LoginAuthModeValueOf, string, string2, string3, string4);
        ezetapApiConfig2.captureSignature = zBooleanValue;
        return ezetapApiConfig2;
    }

    public static String getPassword() {
        return password;
    }

    public static Boolean getPlayStoreHosting() {
        return playStoreHosting;
    }

    public static boolean getPrepareDevice() {
        return prepareDevice;
    }

    public static String getSubscriberId() {
        return subscriberId;
    }

    public static String getUserName() {
        return userName;
    }

    public static boolean isPrepareDevice() {
        return prepareDevice;
    }

    public static boolean isSupportNewerDevices() {
        return supportNewerDevices;
    }

    public static void setDeviceSerial(String str) {
        deviceSerial = str;
    }

    public static void setEzeTapUserConfigSettings(String str) {
        ezeTapUserConfigSettings = str;
    }

    public static void setEzeUserConfig(EzetapApiConfig ezetapApiConfig) {
        if (ezetapApiConfig == null) {
            EzetapUIContext.getContext().getClass();
            if (EzetapUIContext.ctxMap.containsKey(EZETAP_API_CONFIG)) {
                EzetapUIContext.ctxMap.remove(EZETAP_API_CONFIG);
                return;
            }
            return;
        }
        String str = ezetapApiConfig.currencyCode;
        String str2 = ezetapApiConfig.merchantName;
        EzeConstants$LoginAuthMode ezeConstants$LoginAuthMode = ezetapApiConfig.authMode;
        if (ezeConstants$LoginAuthMode != null) {
            EzetapUIContext context = EzetapUIContext.getContext();
            String strName = ezeConstants$LoginAuthMode.name();
            context.getClass();
            EzetapUIContext.put("ezeUserConfig.authMode", strName);
        }
        if (ezetapApiConfig.appKey != null) {
            EzetapUIContext context2 = EzetapUIContext.getContext();
            String str3 = ezetapApiConfig.appKey;
            context2.getClass();
            EzetapUIContext.put("ezeUserConfig.appKey", str3);
        }
        if (str2 != null) {
            EzetapUIContext.getContext().getClass();
            EzetapUIContext.put("ezeUserConfig.merchantName", str2);
        }
        if (str != null) {
            EzetapUIContext.getContext().getClass();
            EzetapUIContext.put("ezeUserConfig.currencyCode", str);
        }
        if (ezetapApiConfig.mode != null) {
            EzetapUIContext context3 = EzetapUIContext.getContext();
            String str4 = ezetapApiConfig.mode;
            context3.getClass();
            EzetapUIContext.put("ezeUserConfig.mode", str4);
        }
        EzetapUIContext context4 = EzetapUIContext.getContext();
        String str5 = ezetapApiConfig.captureSignature + "";
        context4.getClass();
        EzetapUIContext.put("ezeUserConfig.captureSignature", str5);
        ezeUserConfig = ezetapApiConfig;
    }

    public static void setPassword(String str) {
        password = str;
    }

    public static void setPlayStoreHosting(Boolean bool) {
        playStoreHosting = bool;
    }

    public static void setPrepareDevice(boolean z2) {
        prepareDevice = z2;
    }

    public static void setSubscriberId(String str) {
        subscriberId = str;
    }

    public static void setSupportNewerDevices(boolean z2) {
        supportNewerDevices = z2;
    }

    public static void setUserName(String str) {
        userName = str;
    }
}

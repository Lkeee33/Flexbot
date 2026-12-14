package com.amazon.weblab.mobile.service;

import android.content.Context;
import android.net.Uri;
import com.amazon.weblab.mobile.metrics.ApplicationContextHolder;
import com.amazon.weblab.mobile.model.CustomerInfo;
import com.amazon.weblab.mobile.model.MobileWeblabException;
import com.amazon.weblab.mobile.model.SessionInfo;
import com.amazon.weblab.mobile.settings.IMobileWeblabClientAttributes;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
class ServiceRequest {
    private static final String ACCEPT_KEY = "accept";
    private static final String ANDROID_FAILED_PACKAGE_NAME = "ANDROID_FAILED_PACKAGE_NAME";
    private static final String APP_ID_PARAM = "app-id";
    private static final int APP_NAME_MAX_SIZE = 50;
    private static final String APP_NAME_TOO_LONG_SUFFIX = "...";
    private static final String APP_VERSION_PARAM = "app-version";
    private static final String CLIENT_ID_KEY = "x-client-id";
    private static final String DIRECTED_ID_PARAM = "directed-id";
    private static final String HOST_APPLICATION_PARAM = "host-app";
    private static final String JSON_CONTENT_TYPE = "application/json";
    private static final String LIBRARY_ID_PARAM = "library-id";
    protected static final String LIBRARY_ID_VERSION = "1";
    private static final String MARKETPLACE_ID_PARAM = "marketplace-id";
    private static final String OS_PARAM = "os";
    private static final String OS_VERSION_PARAM = "os-version";
    private static final int PACKAGE_NAME_MAX_SIZE = 50;
    private static final String SESSION_ID_PARAM = "session-id";
    private static final String STAGE_PARAMETER_NAME = "stage";
    private String mAppVersion;
    private Map<String, String> mClientAttributes;
    String mClientIdentifier;
    private String mDirectedId;
    private MobileWeblabDomain mDomainParameterValue;
    private String mMarketplaceId;
    private String mOS;
    private String mOSVersion;
    private String mSessionId;
    private String mXClientId;

    public ServiceRequest(IMobileWeblabClientAttributes iMobileWeblabClientAttributes, SessionInfo sessionInfo, CustomerInfo customerInfo) {
        if (sessionInfo == null) {
            throw new IllegalArgumentException("info can't be null.");
        }
        if (iMobileWeblabClientAttributes == null) {
            throw new IllegalArgumentException("attributes can't be null.");
        }
        if (iMobileWeblabClientAttributes.getApplicationName() == null || iMobileWeblabClientAttributes.getApplicationName().isEmpty()) {
            throw new IllegalArgumentException("App name can't be null or empty.");
        }
        if (iMobileWeblabClientAttributes.getApplicationVersion() == null || iMobileWeblabClientAttributes.getApplicationVersion().isEmpty()) {
            throw new IllegalArgumentException("App version can't be null or empty.");
        }
        if (iMobileWeblabClientAttributes.getOSName() == null) {
            throw new IllegalArgumentException("OS can't be null.");
        }
        if (iMobileWeblabClientAttributes.getOSVersion() == null || iMobileWeblabClientAttributes.getOSVersion().isEmpty()) {
            throw new IllegalArgumentException("OS version can't be null or empty.");
        }
        if (iMobileWeblabClientAttributes.getClientAttributes() == null) {
            throw new IllegalArgumentException("client attributes can't be null");
        }
        this.mSessionId = sessionInfo.getSessionId();
        this.mMarketplaceId = sessionInfo.getMarketplaceId();
        this.mDirectedId = customerInfo.getDirectedId();
        this.mXClientId = iMobileWeblabClientAttributes.getApplicationName();
        this.mAppVersion = iMobileWeblabClientAttributes.getApplicationVersion();
        this.mOS = iMobileWeblabClientAttributes.getOSName().toString();
        this.mOSVersion = iMobileWeblabClientAttributes.getOSVersion();
        this.mClientAttributes = iMobileWeblabClientAttributes.getClientAttributes();
        this.mClientIdentifier = iMobileWeblabClientAttributes.getIdentifier();
        this.mDomainParameterValue = iMobileWeblabClientAttributes.getDomain();
    }

    private String getHostAppName() {
        try {
            Context applicationContext = ApplicationContextHolder.getApplicationContext();
            String string = applicationContext.getApplicationInfo().loadLabel(applicationContext.getPackageManager()).toString();
            if (string.equals("")) {
                return null;
            }
            if (string.length() <= 50) {
                return string;
            }
            return string.substring(0, 50) + APP_NAME_TOO_LONG_SUFFIX;
        } catch (Exception unused) {
            return null;
        }
    }

    private String getPackageName() {
        try {
            String packageName = ApplicationContextHolder.getApplicationContext().getPackageName();
            if (packageName.length() <= 50) {
                return packageName;
            }
            return packageName.substring(0, 50) + APP_NAME_TOO_LONG_SUFFIX;
        } catch (Exception unused) {
            return ANDROID_FAILED_PACKAGE_NAME;
        }
    }

    public void appendParamToUrl(Uri.Builder builder) {
        builder.appendQueryParameter("session-id", this.mSessionId);
        builder.appendQueryParameter(MARKETPLACE_ID_PARAM, this.mMarketplaceId);
        String str = this.mDirectedId;
        if (str != null && !str.isEmpty()) {
            builder.appendQueryParameter(DIRECTED_ID_PARAM, this.mDirectedId);
        }
        builder.appendQueryParameter(APP_VERSION_PARAM, this.mAppVersion);
        builder.appendQueryParameter(OS_PARAM, this.mOS);
        builder.appendQueryParameter(OS_VERSION_PARAM, this.mOSVersion);
        builder.appendQueryParameter(APP_ID_PARAM, getPackageName());
        builder.appendQueryParameter(LIBRARY_ID_PARAM, "1");
        String hostAppName = getHostAppName();
        if (hostAppName != null) {
            builder.appendQueryParameter(HOST_APPLICATION_PARAM, hostAppName);
        }
        for (Map.Entry<String, String> entry : this.mClientAttributes.entrySet()) {
            builder.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        MobileWeblabDomain mobileWeblabDomain = this.mDomainParameterValue;
        if (mobileWeblabDomain == null || mobileWeblabDomain == MobileWeblabDomain.PROD) {
            return;
        }
        builder.appendQueryParameter(STAGE_PARAMETER_NAME, mobileWeblabDomain.getDomainValue());
    }

    public String constructPayload() throws MobileWeblabException {
        return null;
    }

    public Map<String, String> getHttpHeaders() {
        HashMap map = new HashMap();
        map.put(ACCEPT_KEY, "application/json");
        map.put(CLIENT_ID_KEY, this.mXClientId);
        return map;
    }
}

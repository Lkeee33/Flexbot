package com.amazon.rabbit.android.shared.data.config;

import kotlin.Metadata;

/* JADX INFO: compiled from: RabbitConfiguration.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0018\bf\u0018\u00002\u00020\u0001J\b\u0010'\u001a\u00020\u000bH&J\b\u0010*\u001a\u00020\u000bH&J\b\u0010+\u001a\u00020\u000bH&J\b\u0010,\u001a\u00020\u000bH&J\b\u0010-\u001a\u00020\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\fR\u0012\u0010\r\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0005R\u0012\u0010\u000f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0005R\u0012\u0010\u0011\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\fR\u0012\u0010\u0012\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u0012\u0010\u0013\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0005R\u0012\u0010\u0015\u001a\u00020\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0012\u0010\u0019\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\fR\u0012\u0010\u001a\u001a\u00020\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0018R\u0012\u0010\u001c\u001a\u00020\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0018R\u0012\u0010\u001e\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\fR\u0012\u0010\u001f\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\fR\u0012\u0010 \u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0005R\u0012\u0010\"\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0005R\u0012\u0010$\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0005R\u0012\u0010&\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\fR\u0012\u0010(\u001a\u00020\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0018¨\u0006.À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/shared/data/config/RabbitConfiguration;", "", "supportEmail", "", "getSupportEmail", "()Ljava/lang/String;", "emergencySupportNumber", "getEmergencySupportNumber", "amazonSafetyHelplineNumber", "getAmazonSafetyHelplineNumber", "isDialCallDirectlyEnabled", "", "()Z", "supportPhoneNumber", "getSupportPhoneNumber", "keySupportPhoneNumber", "getKeySupportPhoneNumber", "isPhoneNumberVerificationMandatory", "isOfflineMapsUseExternalStorage", "marketplace", "getMarketplace", "tipsTimeFrameHours", "", "getTipsTimeFrameHours", "()I", "isDepositNextDay", "madsConnectTimeout", "getMadsConnectTimeout", "madsReadTimeout", "getMadsReadTimeout", "isOnboardingSupported", "isRegionalizationSupported", "pinpointCognitoId", "getPinpointCognitoId", "wifiFingerprintRegion", "getWifiFingerprintRegion", "wifiFingerprintFirehose", "getWifiFingerprintFirehose", "isEnableBottleDeposit", "checkSreconForEnablingC2C", "sensorRecorderBufferSize", "getSensorRecorderBufferSize", "doesPhoneNumberFromSimRequireVerification", "isPhoneNumberVerificationEnabledAccordingToLocalConfig", "isEnableOffRoadCallSupport", "isPhoneNumberVerificationSharedDeviceEnabledAccordingToLocalConfig", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RabbitConfiguration {
    boolean checkSreconForEnablingC2C();

    boolean doesPhoneNumberFromSimRequireVerification();

    String getAmazonSafetyHelplineNumber();

    String getEmergencySupportNumber();

    String getKeySupportPhoneNumber();

    int getMadsConnectTimeout();

    int getMadsReadTimeout();

    String getMarketplace();

    String getPinpointCognitoId();

    int getSensorRecorderBufferSize();

    String getSupportEmail();

    String getSupportPhoneNumber();

    int getTipsTimeFrameHours();

    String getWifiFingerprintFirehose();

    String getWifiFingerprintRegion();

    boolean isDepositNextDay();

    boolean isDialCallDirectlyEnabled();

    boolean isEnableBottleDeposit();

    boolean isEnableOffRoadCallSupport();

    boolean isOfflineMapsUseExternalStorage();

    boolean isOnboardingSupported();

    boolean isPhoneNumberVerificationEnabledAccordingToLocalConfig();

    boolean isPhoneNumberVerificationMandatory();

    boolean isPhoneNumberVerificationSharedDeviceEnabledAccordingToLocalConfig();

    boolean isRegionalizationSupported();
}

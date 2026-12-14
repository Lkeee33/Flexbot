package com.scandit.datacapture.core.internal.module.capture;

import a.c$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import com.google.protobuf.DescriptorProtos$$ExternalSyntheticOutline0;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeRecognitionContextSettings {
    final String applicationId;
    final boolean delayedRegistration;
    final String deviceId;
    final String deviceModelName;
    final String deviceName;
    final String externalId;
    final String frameworkName;
    final String licenseKey;
    final String platform;
    final String platformVersion;
    final ArrayList<String> signatureHashes;
    final String writableAbsolutePath;

    public NativeRecognitionContextSettings(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, ArrayList<String> arrayList, boolean z2) {
        this.licenseKey = str;
        this.writableAbsolutePath = str2;
        this.platform = str3;
        this.platformVersion = str4;
        this.frameworkName = str5;
        this.deviceModelName = str6;
        this.applicationId = str7;
        this.deviceName = str8;
        this.deviceId = str9;
        this.externalId = str10;
        this.signatureHashes = arrayList;
        this.delayedRegistration = z2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof NativeRecognitionContextSettings)) {
            return false;
        }
        NativeRecognitionContextSettings nativeRecognitionContextSettings = (NativeRecognitionContextSettings) obj;
        return this.licenseKey.equals(nativeRecognitionContextSettings.licenseKey) && this.writableAbsolutePath.equals(nativeRecognitionContextSettings.writableAbsolutePath) && this.platform.equals(nativeRecognitionContextSettings.platform) && this.platformVersion.equals(nativeRecognitionContextSettings.platformVersion) && this.frameworkName.equals(nativeRecognitionContextSettings.frameworkName) && this.deviceModelName.equals(nativeRecognitionContextSettings.deviceModelName) && this.applicationId.equals(nativeRecognitionContextSettings.applicationId) && this.deviceName.equals(nativeRecognitionContextSettings.deviceName) && this.deviceId.equals(nativeRecognitionContextSettings.deviceId) && this.externalId.equals(nativeRecognitionContextSettings.externalId) && this.signatureHashes.equals(nativeRecognitionContextSettings.signatureHashes) && this.delayedRegistration == nativeRecognitionContextSettings.delayedRegistration;
    }

    public String getApplicationId() {
        return this.applicationId;
    }

    public boolean getDelayedRegistration() {
        return this.delayedRegistration;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceModelName() {
        return this.deviceModelName;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public String getExternalId() {
        return this.externalId;
    }

    public String getFrameworkName() {
        return this.frameworkName;
    }

    public String getLicenseKey() {
        return this.licenseKey;
    }

    public String getPlatform() {
        return this.platform;
    }

    public String getPlatformVersion() {
        return this.platformVersion;
    }

    public ArrayList<String> getSignatureHashes() {
        return this.signatureHashes;
    }

    public String getWritableAbsolutePath() {
        return this.writableAbsolutePath;
    }

    public int hashCode() {
        return DescriptorProtos$$ExternalSyntheticOutline0.m(this.signatureHashes, c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(ErrorCode.SYNC_EES, 31, this.licenseKey), 31, this.writableAbsolutePath), 31, this.platform), 31, this.platformVersion), 31, this.frameworkName), 31, this.deviceModelName), 31, this.applicationId), 31, this.deviceName), 31, this.deviceId), 31, this.externalId), 31) + (this.delayedRegistration ? 1 : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativeRecognitionContextSettings{licenseKey=");
        sb.append(this.licenseKey);
        sb.append(",writableAbsolutePath=");
        sb.append(this.writableAbsolutePath);
        sb.append(",platform=");
        sb.append(this.platform);
        sb.append(",platformVersion=");
        sb.append(this.platformVersion);
        sb.append(",frameworkName=");
        sb.append(this.frameworkName);
        sb.append(",deviceModelName=");
        sb.append(this.deviceModelName);
        sb.append(",applicationId=");
        sb.append(this.applicationId);
        sb.append(",deviceName=");
        sb.append(this.deviceName);
        sb.append(",deviceId=");
        sb.append(this.deviceId);
        sb.append(",externalId=");
        sb.append(this.externalId);
        sb.append(",signatureHashes=");
        sb.append(this.signatureHashes);
        sb.append(",delayedRegistration=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.delayedRegistration, VectorFormat.DEFAULT_SUFFIX);
    }
}

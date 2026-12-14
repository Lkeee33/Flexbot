package com.amazon.rabbitmetrics.telemetry;

import android.app.Application;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.media3.common.MimeTypes;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.regions.Regions;
import java.io.File;

/* JADX INFO: loaded from: classes17.dex */
public class TelemetryEventClientConfig {
    private final String appId;
    private final Application application;
    private final String clientId;
    private final String cognitoPoolId;
    private final long maxStorageSizeBytes;
    private final Regions region;
    private final File storageFolder;
    private final String streamName;

    public static class TelemetryEventClientConfigBuilder {
        private String appId;
        private Application application;
        private String clientId;
        private String cognitoPoolId;
        private long maxStorageSizeBytes;
        private Regions region;
        private File storageFolder;
        private String streamName;

        public TelemetryEventClientConfigBuilder appId(String str) {
            this.appId = str;
            return this;
        }

        public TelemetryEventClientConfigBuilder application(Application application) {
            this.application = application;
            return this;
        }

        public TelemetryEventClientConfig build() {
            return new TelemetryEventClientConfig(this.application, this.appId, this.cognitoPoolId, this.storageFolder, this.region, this.streamName, this.clientId, this.maxStorageSizeBytes);
        }

        public TelemetryEventClientConfigBuilder clientId(String str) {
            this.clientId = str;
            return this;
        }

        public TelemetryEventClientConfigBuilder cognitoPoolId(String str) {
            this.cognitoPoolId = str;
            return this;
        }

        public TelemetryEventClientConfigBuilder maxStorageSizeBytes(long j2) {
            this.maxStorageSizeBytes = j2;
            return this;
        }

        public TelemetryEventClientConfigBuilder region(Regions regions) {
            this.region = regions;
            return this;
        }

        public TelemetryEventClientConfigBuilder storageFolder(File file) {
            this.storageFolder = file;
            return this;
        }

        public TelemetryEventClientConfigBuilder streamName(String str) {
            this.streamName = str;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("TelemetryEventClientConfig.TelemetryEventClientConfigBuilder(application=");
            sb.append(this.application);
            sb.append(", appId=");
            sb.append(this.appId);
            sb.append(", cognitoPoolId=");
            sb.append(this.cognitoPoolId);
            sb.append(", storageFolder=");
            sb.append(this.storageFolder);
            sb.append(", region=");
            sb.append(this.region);
            sb.append(", streamName=");
            sb.append(this.streamName);
            sb.append(", clientId=");
            sb.append(this.clientId);
            sb.append(", maxStorageSizeBytes=");
            return PendingValue$$ExternalSyntheticOutline0.m(this.maxStorageSizeBytes, CrashDetailKeys.CLOSED_PARENTHESIS, sb);
        }
    }

    public TelemetryEventClientConfig(Application application, String str, String str2, File file, Regions regions, String str3, String str4, long j2) {
        if (application == null) {
            throw new NullPointerException(MimeTypes.BASE_TYPE_APPLICATION);
        }
        if (str == null) {
            throw new NullPointerException("appId");
        }
        if (str2 == null) {
            throw new NullPointerException("cognitoPoolId");
        }
        if (file == null) {
            throw new NullPointerException("storageFolder");
        }
        if (regions == null) {
            throw new NullPointerException("region");
        }
        if (str3 == null) {
            throw new NullPointerException("streamName");
        }
        if (str4 == null) {
            throw new NullPointerException(BaseTexMexInfoProvider.CLIENT_ID);
        }
        this.application = application;
        this.appId = str;
        this.cognitoPoolId = str2;
        this.storageFolder = file;
        this.region = regions;
        this.streamName = str3;
        this.clientId = str4;
        this.maxStorageSizeBytes = j2;
    }

    public static TelemetryEventClientConfigBuilder builder() {
        return new TelemetryEventClientConfigBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof TelemetryEventClientConfig;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TelemetryEventClientConfig)) {
            return false;
        }
        TelemetryEventClientConfig telemetryEventClientConfig = (TelemetryEventClientConfig) obj;
        if (!telemetryEventClientConfig.canEqual(this)) {
            return false;
        }
        Application application = getApplication();
        Application application2 = telemetryEventClientConfig.getApplication();
        if (application != null ? !application.equals(application2) : application2 != null) {
            return false;
        }
        String appId = getAppId();
        String appId2 = telemetryEventClientConfig.getAppId();
        if (appId != null ? !appId.equals(appId2) : appId2 != null) {
            return false;
        }
        String cognitoPoolId = getCognitoPoolId();
        String cognitoPoolId2 = telemetryEventClientConfig.getCognitoPoolId();
        if (cognitoPoolId != null ? !cognitoPoolId.equals(cognitoPoolId2) : cognitoPoolId2 != null) {
            return false;
        }
        File storageFolder = getStorageFolder();
        File storageFolder2 = telemetryEventClientConfig.getStorageFolder();
        if (storageFolder != null ? !storageFolder.equals(storageFolder2) : storageFolder2 != null) {
            return false;
        }
        Regions region = getRegion();
        Regions region2 = telemetryEventClientConfig.getRegion();
        if (region != null ? !region.equals(region2) : region2 != null) {
            return false;
        }
        String streamName = getStreamName();
        String streamName2 = telemetryEventClientConfig.getStreamName();
        if (streamName != null ? !streamName.equals(streamName2) : streamName2 != null) {
            return false;
        }
        String clientId = getClientId();
        String clientId2 = telemetryEventClientConfig.getClientId();
        if (clientId != null ? clientId.equals(clientId2) : clientId2 == null) {
            return getMaxStorageSizeBytes() == telemetryEventClientConfig.getMaxStorageSizeBytes();
        }
        return false;
    }

    public String getAppId() {
        return this.appId;
    }

    public Application getApplication() {
        return this.application;
    }

    public String getClientId() {
        return this.clientId;
    }

    public String getCognitoPoolId() {
        return this.cognitoPoolId;
    }

    public long getMaxStorageSizeBytes() {
        return this.maxStorageSizeBytes;
    }

    public Regions getRegion() {
        return this.region;
    }

    public File getStorageFolder() {
        return this.storageFolder;
    }

    public String getStreamName() {
        return this.streamName;
    }

    public int hashCode() {
        Application application = getApplication();
        int iHashCode = application == null ? 0 : application.hashCode();
        String appId = getAppId();
        int iHashCode2 = ((iHashCode + 59) * 59) + (appId == null ? 0 : appId.hashCode());
        String cognitoPoolId = getCognitoPoolId();
        int iHashCode3 = (iHashCode2 * 59) + (cognitoPoolId == null ? 0 : cognitoPoolId.hashCode());
        File storageFolder = getStorageFolder();
        int iHashCode4 = (iHashCode3 * 59) + (storageFolder == null ? 0 : storageFolder.hashCode());
        Regions region = getRegion();
        int iHashCode5 = (iHashCode4 * 59) + (region == null ? 0 : region.hashCode());
        String streamName = getStreamName();
        int iHashCode6 = (iHashCode5 * 59) + (streamName == null ? 0 : streamName.hashCode());
        String clientId = getClientId();
        int i2 = iHashCode6 * 59;
        int iHashCode7 = clientId != null ? clientId.hashCode() : 0;
        long maxStorageSizeBytes = getMaxStorageSizeBytes();
        return ((i2 + iHashCode7) * 59) + ((int) ((maxStorageSizeBytes >>> 32) ^ maxStorageSizeBytes));
    }
}

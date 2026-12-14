package com.amazon.switchyard.mads.sdk.downloader;

import a.G$$ExternalSyntheticOutline0;
import android.app.Application;
import android.app.DownloadManager;
import android.content.ContentResolver;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import androidx.annotation.Nullable;
import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentMetrics;
import com.amazon.switchyard.logging.dagger.Module;
import com.amazon.switchyard.logging.dagger.Provides;
import com.amazon.switchyard.logging.javax.inject.Singleton;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import com.amazon.switchyard.mads.sdk.model.AppDownloadInfo;
import com.amazon.switchyard.mads.sdk.model.AppManifest;
import com.amazon.switchyard.mads.sdk.model.PatchDownloadInfo;
import com.amazon.switchyard.mads.sdk.state.UpdateStateMachine;
import com.amazon.switchyard.sdk.core.metrics.SwitchYardMetrics;

/* JADX INFO: loaded from: classes18.dex */
@Module
class PayloadAcquisitionModule {
    private final AppManifest mAppManifest;
    private final Application mApplication;
    private UpdateStateMachine mLegacyState;
    private SwitchYardMetrics mMetrics;
    private final UpdateDownloadRequest mUpdateDownloadRequest;

    public static class PayloadAcquisitionModuleBuilder {
        private AppManifest appManifest;
        private Application application;
        private UpdateStateMachine legacyState;
        private SwitchYardMetrics metrics;
        private UpdateDownloadRequest updateDownloadRequest;

        public PayloadAcquisitionModuleBuilder appManifest(AppManifest appManifest) {
            if (appManifest == null) {
                throw new NullPointerException("appManifest is marked non-null but is null");
            }
            this.appManifest = appManifest;
            return this;
        }

        public PayloadAcquisitionModuleBuilder application(Application application) {
            if (application == null) {
                throw new NullPointerException("application is marked non-null but is null");
            }
            this.application = application;
            return this;
        }

        public PayloadAcquisitionModule build() {
            return new PayloadAcquisitionModule(this.application, this.appManifest, this.updateDownloadRequest, this.legacyState, this.metrics);
        }

        public PayloadAcquisitionModuleBuilder legacyState(UpdateStateMachine updateStateMachine) {
            if (updateStateMachine == null) {
                throw new NullPointerException("legacyState is marked non-null but is null");
            }
            this.legacyState = updateStateMachine;
            return this;
        }

        public PayloadAcquisitionModuleBuilder metrics(SwitchYardMetrics switchYardMetrics) {
            if (switchYardMetrics == null) {
                throw new NullPointerException("metrics is marked non-null but is null");
            }
            this.metrics = switchYardMetrics;
            return this;
        }

        public String toString() {
            return "PayloadAcquisitionModule.PayloadAcquisitionModuleBuilder(application=" + this.application + ", appManifest=" + this.appManifest + ", updateDownloadRequest=" + this.updateDownloadRequest + ", legacyState=" + this.legacyState + ", metrics=" + this.metrics + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        public PayloadAcquisitionModuleBuilder updateDownloadRequest(UpdateDownloadRequest updateDownloadRequest) {
            if (updateDownloadRequest == null) {
                throw new NullPointerException("updateDownloadRequest is marked non-null but is null");
            }
            this.updateDownloadRequest = updateDownloadRequest;
            return this;
        }
    }

    public PayloadAcquisitionModule(Application application, AppManifest appManifest, UpdateDownloadRequest updateDownloadRequest, UpdateStateMachine updateStateMachine, SwitchYardMetrics switchYardMetrics) {
        if (application == null) {
            throw new NullPointerException("application is marked non-null but is null");
        }
        if (appManifest == null) {
            throw new NullPointerException("appManifest is marked non-null but is null");
        }
        if (updateDownloadRequest == null) {
            throw new NullPointerException("updateDownloadRequest is marked non-null but is null");
        }
        if (updateStateMachine == null) {
            throw new NullPointerException("legacyState is marked non-null but is null");
        }
        if (switchYardMetrics == null) {
            throw new NullPointerException("metrics is marked non-null but is null");
        }
        this.mApplication = application;
        this.mAppManifest = appManifest;
        this.mUpdateDownloadRequest = updateDownloadRequest;
        this.mLegacyState = updateStateMachine;
        this.mMetrics = switchYardMetrics;
    }

    public static PayloadAcquisitionModuleBuilder builder() {
        return new PayloadAcquisitionModuleBuilder();
    }

    @Singleton
    @Provides
    public AppDownloadInfo provideAppDownloadInfo(AppManifest appManifest, UpdateDownloadRequest updateDownloadRequest) {
        for (AppDownloadInfo appDownloadInfo : appManifest.getAppDownloadInfoList()) {
            if (updateDownloadRequest.appName.equals(appDownloadInfo.getAppName())) {
                return appDownloadInfo;
            }
        }
        throw new IllegalStateException(G$$ExternalSyntheticOutline0.m(new StringBuilder("appName: "), updateDownloadRequest.appName, " not found in manifest."));
    }

    @Singleton
    @Provides
    public PackageManager provideAppInfo() {
        return this.mApplication.getPackageManager();
    }

    @Provides
    public AppManifest provideAppManifest() {
        return this.mAppManifest;
    }

    @Provides
    public Application provideApplication() {
        return this.mApplication;
    }

    @Provides
    public UpdateRequestCallback provideCallback() {
        return this.mUpdateDownloadRequest.callback;
    }

    @Singleton
    @Provides
    public ConnectivityManager provideConnectivityManager() {
        return (ConnectivityManager) this.mApplication.getSystemService(LicensePlateEnrollmentMetrics.DESCRIPTION_CONNECTIVITY);
    }

    @Singleton
    @Provides
    public ContentResolver provideContentResolver() {
        return this.mApplication.getContentResolver();
    }

    @Singleton
    @Provides
    public DownloadManager provideDownloadManager() {
        return (DownloadManager) this.mApplication.getSystemService("download");
    }

    @Nullable
    @Singleton
    @Provides
    public PatchDownloadInfo providePatchDownloadInfo(AppManifest appManifest, UpdateDownloadRequest updateDownloadRequest) {
        for (PatchDownloadInfo patchDownloadInfo : appManifest.getPatchDownloadInfoList()) {
            if (updateDownloadRequest.appName.equals(patchDownloadInfo.getAppName())) {
                return patchDownloadInfo;
            }
        }
        return null;
    }

    @Singleton
    @Provides
    public PatchStatusRecorder providePatchStatusRecorder() {
        return new PatchStatusRecorder(this.mApplication.getSharedPreferences(MadsConstants.MADS_SHARED_PREFS_FILE, 0));
    }

    @Provides
    public Payload.Props providePayloadProps(AppDownloadInfo appDownloadInfo) {
        return Payload.Props.builder().appBundleName(this.mUpdateDownloadRequest.appBundleName).appName(this.mUpdateDownloadRequest.appName).packageName(this.mUpdateDownloadRequest.packageName).displayName(this.mUpdateDownloadRequest.displayName).newVersion(appDownloadInfo.getAppVersion()).build();
    }

    @Singleton
    @Provides
    public SharedPreferencesPayloadState providePayloadState() {
        Application application = this.mApplication;
        UpdateDownloadRequest updateDownloadRequest = this.mUpdateDownloadRequest;
        return new SharedPreferencesPayloadState(application.getSharedPreferences(Camera2CameraImpl$$ExternalSyntheticOutline1.m("mads_shared_prefs_file_", updateDownloadRequest.appBundleName, "_", updateDownloadRequest.appName), 0));
    }

    @Singleton
    @Provides
    public Runtime provideRuntime() {
        return Runtime.getRuntime();
    }

    @Provides
    public SwitchYardMetrics provideSwitchYardMetrics() {
        return this.mMetrics;
    }

    @Singleton
    @Provides
    public UpdateDownloadRequest provideUpdateDownloadRequest() {
        return this.mUpdateDownloadRequest;
    }

    @Provides
    public UpdateStateMachine provideUpdateStateMachine() {
        return this.mLegacyState;
    }
}

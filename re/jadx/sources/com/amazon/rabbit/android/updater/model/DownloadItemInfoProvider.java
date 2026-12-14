package com.amazon.rabbit.android.updater.model;

import android.content.Context;
import com.amazon.client.metrics.thirdparty.MetricEvent;
import com.amazon.rabbit.android.business.releasenotes.ReleaseNotesManager;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.metrics.MetricKeys;
import com.amazon.rabbit.android.log.metrics.Metrics;
import com.amazon.rabbit.android.updater.RabbitMadsClientFactory;
import com.amazon.rabbit.platform.properties.AppProperties;
import com.amazon.rabbit.platform.properties.RabbitBuildProperties;
import com.amazon.switchyard.mads.sdk.model.AppDownloadInfo;
import com.amazon.switchyard.mads.sdk.model.AppManifest;
import com.amazon.switchyard.mads.sdk.model.DeviceIncompatibleException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes12.dex */
@Singleton
public class DownloadItemInfoProvider {
    private static final String TAG = "DownloadItemInfoProvider";
    private final AppProperties mAppProperties;
    private final Context mContext;
    private final DownloadReleaseNotesHelper mDownloadReleaseNotesHelper;
    private boolean mIsDeviceCompatible = true;
    private Map<String, DownloadItemInfo> mItemInfoMap = new HashMap();
    private final RabbitBuildProperties mRabbitBuildProperties;
    private final RabbitGroupingAttributes mRabbitGroupingAttributes;
    private final RabbitMadsClientFactory mRabbitMadsClientFactory;
    private final ReleaseNotesManager mReleaseNotesManager;

    @Inject
    public DownloadItemInfoProvider(Context context, RabbitMadsClientFactory rabbitMadsClientFactory, ReleaseNotesManager releaseNotesManager, DownloadReleaseNotesHelper downloadReleaseNotesHelper, RabbitGroupingAttributes rabbitGroupingAttributes, AppProperties appProperties, RabbitBuildProperties rabbitBuildProperties) {
        this.mAppProperties = appProperties;
        rabbitGroupingAttributes.setCurrentVersion(String.valueOf(appProperties.getVersionCode()));
        this.mRabbitGroupingAttributes = rabbitGroupingAttributes;
        this.mContext = context;
        this.mRabbitMadsClientFactory = rabbitMadsClientFactory;
        this.mReleaseNotesManager = releaseNotesManager;
        this.mDownloadReleaseNotesHelper = downloadReleaseNotesHelper;
        this.mRabbitBuildProperties = rabbitBuildProperties;
    }

    public void fetchItemInfo() throws FailedToFetchItemInfoException {
        this.mIsDeviceCompatible = true;
        MetricEvent metricEventCreateEvent = Metrics.createEvent(MetricKeys.OPERATION_UPDATE_FETCH_INFO);
        try {
            try {
                try {
                    AppManifest appManifestWithRetries = this.mRabbitMadsClientFactory.create().getAppManifestWithRetries(this.mRabbitBuildProperties.getMadsAppBundleName(), this.mRabbitGroupingAttributes);
                    List<AppDownloadInfo> appDownloadInfoList = appManifestWithRetries.getAppDownloadInfoList();
                    LinkedList<DownloadItemInfo> linkedList = new LinkedList();
                    boolean zIsForced = appManifestWithRetries.isForced();
                    boolean z2 = !zIsForced;
                    for (AppDownloadInfo appDownloadInfo : appDownloadInfoList) {
                        linkedList.add(new DownloadItemInfo(appDownloadInfo.getAppName(), appDownloadInfo.getAppUrl(), appDownloadInfo.getAppVersion(), z2));
                    }
                    metricEventCreateEvent.addCounter(MetricKeys.COUNTER_MADS_FAILED, 0.0d);
                    RLog.i(TAG, "%s update retrieved from MADS.", !zIsForced ? "Recommended" : "Forced");
                    Metrics.record(metricEventCreateEvent);
                    String version = null;
                    for (DownloadItemInfo downloadItemInfo : linkedList) {
                        if (downloadItemInfo != null) {
                            this.mItemInfoMap.put(downloadItemInfo.getName(), downloadItemInfo);
                            if (this.mRabbitBuildProperties.getMadsRabbitAppName().equals(downloadItemInfo.getName())) {
                                version = downloadItemInfo.getVersion();
                            }
                        }
                    }
                    if (version != null) {
                        RLog.i(TAG, "Requesting release notes for new app version: ".concat(version));
                        String strDownloadReleaseNotesJson = this.mDownloadReleaseNotesHelper.downloadReleaseNotesJson(linkedList);
                        if (strDownloadReleaseNotesJson != null) {
                            this.mReleaseNotesManager.storeReleaseNotes(this.mContext, version, strDownloadReleaseNotesJson);
                        }
                    }
                } catch (Exception e2) {
                    metricEventCreateEvent.addCounter(MetricKeys.COUNTER_MADS_FAILED, 1.0d);
                    throw new FailedToFetchItemInfoException("Failed to get AppInfo: " + e2.getMessage(), e2);
                }
            } catch (DeviceIncompatibleException unused) {
                this.mIsDeviceCompatible = false;
                Metrics.record(metricEventCreateEvent);
            }
        } catch (Throwable th) {
            Metrics.record(metricEventCreateEvent);
            throw th;
        }
    }

    public DownloadItemInfo getInfoByItemName(String str) {
        if (this.mItemInfoMap.containsKey(str)) {
            return this.mItemInfoMap.get(str);
        }
        return null;
    }

    public boolean isDeviceCompatible() {
        return this.mIsDeviceCompatible;
    }

    public void restoreFromMadsManifest(AppManifest appManifest) {
        for (AppDownloadInfo appDownloadInfo : appManifest.getAppDownloadInfoList()) {
            DownloadItemInfo downloadItemInfo = new DownloadItemInfo(appDownloadInfo.getAppName(), appDownloadInfo.getAppUrl(), appDownloadInfo.getAppVersion(), !appManifest.isForced());
            this.mItemInfoMap.put(downloadItemInfo.getName(), downloadItemInfo);
        }
    }

    public void setItemInfoMap(Map<String, DownloadItemInfo> map) {
        this.mItemInfoMap = map;
    }
}

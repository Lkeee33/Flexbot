package com.amazon.rabbit.android.updater.model;

import com.amazon.rabbit.platform.properties.RabbitBuildProperties;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes12.dex */
@Singleton
public class DownloadItemConfigProvider {
    private static final String LOG_TAG = "DownloadItemConfigProvider";
    private static final int RETRY_COUNT_RABBIT_APP = 3;
    private final Map<String, DownloadItemConfig> mConfigMap;
    private final List<DownloadItemConfig> mPostLoginList;
    private final List<DownloadItemConfig> mPreLoginList;
    RabbitBuildProperties mRabbitBuildProperties;

    @Inject
    public DownloadItemConfigProvider(RabbitBuildProperties rabbitBuildProperties) {
        this.mRabbitBuildProperties = rabbitBuildProperties;
        HashMap map = new HashMap();
        this.mConfigMap = map;
        this.mPreLoginList = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.mPostLoginList = arrayList;
        DownloadItemConfig downloadItemConfigCreateRabbitAppConfig = createRabbitAppConfig();
        arrayList.add(downloadItemConfigCreateRabbitAppConfig);
        map.put(this.mRabbitBuildProperties.getMadsRabbitAppName(), downloadItemConfigCreateRabbitAppConfig);
    }

    private DownloadItemConfig createRabbitAppConfig() {
        DownloadItemConfig downloadItemConfig = new DownloadItemConfig(this.mRabbitBuildProperties.getMadsRabbitAppName(), DownloadItemConstants.FILE_NAME_RABBIT_APP, this.mRabbitBuildProperties.getMadsRabbitAppName(), null, DownloadItemConstants.PACKAGE_NAME_RABBIT_APP);
        downloadItemConfig.setItemType(DownloadItemConfig.ItemType.APK);
        downloadItemConfig.setRetryCount(3);
        downloadItemConfig.setIsAvailForCrowdSourceDevice(true);
        return downloadItemConfig;
    }

    @Deprecated
    public DownloadItemConfig getConfigByItemName(String str) {
        if (this.mConfigMap.containsKey(str)) {
            return this.mConfigMap.get(str);
        }
        return null;
    }

    @Deprecated
    public final List<DownloadItemConfig> getPostLoginOrderList() {
        return this.mPostLoginList;
    }

    @Deprecated
    public final List<DownloadItemConfig> getPreLoginOrderList() {
        return this.mPreLoginList;
    }
}

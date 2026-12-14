package com.amazon.rabbit.android.data.remoteconfig;

import android.content.Context;
import androidx.datastore.DataStoreDelegateKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.remoteconfig.model.AppVersionComparator;
import com.amazon.rabbit.android.data.remoteconfig.model.AppVersions;
import com.amazon.rabbit.android.data.remoteconfig.model.ConfigSpecifications;
import com.amazon.rabbit.android.data.remoteconfig.model.Configuration;
import com.amazon.rabbit.android.data.remoteconfig.model.Feature;
import com.amazon.rabbit.android.data.remoteconfig.model.Features;
import com.amazon.rabbit.android.data.remoteconfig.model.Features.FeaturesDeserializer;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.log.metrics.Metrics;
import com.amazon.rabbit.android.updater.ConfigDownloader;
import com.amazon.rabbit.android.updater.model.DownloadInfo;
import com.amazon.rabbit.android.util.CollectionUtils;
import com.amazon.rabbit.android.util.StreamUtil;
import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.withpersona.sdk2.commonmark.parser.Parser$Builder$$ExternalSyntheticLambda0;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes3.dex */
public class RemoteConfigurationManager {
    private static final String CONFIG_ROOT_PATH = "config/";
    private static final String DEFAULT_CONFIG_VERSION_NAME = "Default";
    private static final String FALLBACK_CONFIG_FILE_NAME = "remoteConfiguration.json";
    private static final String METRIC_KEY_OPERATION_FETCH_REMOTE_CONFIGURATION = "Operation_Mads_Fetch_Remote_Configuration";
    private static final String TAG = "RemoteConfigurationManager";
    private final AppVersionComparator mAppVersionComparator = new AppVersionComparator();
    private volatile Configuration mConfiguration;
    private final Context mContext;
    private final RemoteConfigStorageProvider mRemoteConfigStorageProvider;
    private final ConfigDownloader mRemoteConfigurationDownloader;
    private final String mVersionName;

    public RemoteConfigurationManager(RemoteConfigStorageProvider remoteConfigStorageProvider, ConfigDownloader configDownloader, Context context, String str) {
        this.mRemoteConfigStorageProvider = remoteConfigStorageProvider;
        this.mRemoteConfigurationDownloader = configDownloader;
        this.mContext = context;
        this.mVersionName = str;
    }

    private void createRemoteConfiguration(String str, Reader reader, boolean z2) {
        if (reader == null) {
            return;
        }
        if (shouldSkipCreate(z2, str, this.mConfiguration)) {
            RLog.i(TAG, "createRemoteConfiguration - skipped (same version: " + str + CrashDetailKeys.CLOSED_PARENTHESIS);
            return;
        }
        String str2 = TAG;
        DataStoreDelegateKt$$ExternalSyntheticOutline0.m("createRemoteConfiguration - parse start, version: ", str, str2);
        try {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.registerTypeAdapter(Features.class, new Features().new FeaturesDeserializer());
            Gson gsonCreate = gsonBuilder.create();
            Type type = new TypeToken<Configuration>() { // from class: com.amazon.rabbit.android.data.remoteconfig.RemoteConfigurationManager.1
            }.getType();
            if (type == null) {
                return;
            }
            this.mConfiguration = filterConfiguration(this.mVersionName, (Configuration) gsonCreate.fromJson(reader, type), str);
            RLog.i(str2, "createRemoteConfiguration - parse end, mConfiguration created for version: " + str);
        } catch (JsonSyntaxException e2) {
            RLog.wtf(TAG, "Json version: " + str + " caused the exception", e2);
        } finally {
            StreamUtil.closeQuietly(reader);
        }
    }

    private Configuration filterConfiguration(String str, Configuration configuration, String str2) {
        List<ConfigSpecifications> configs = configuration.getConfigs();
        ArrayList arrayList = new ArrayList();
        for (ConfigSpecifications configSpecifications : configs) {
            AppVersions appVersions = configSpecifications.getAppVersions();
            String is = appVersions.getIs();
            if (matchVersionCriteriaForConfig(str, appVersions) || (is != null && StringUtils.isEmpty(is.toString()))) {
                arrayList.add(configSpecifications);
            }
        }
        Collections.sort(arrayList, Collections.reverseOrder(new RemoteConfigurationManager$$ExternalSyntheticLambda0()));
        return new Configuration.RemoteConfigurationBuilder().withConfigs(arrayList).withVersion(str2).build();
    }

    private List<String> getIs(Object obj) {
        if (obj instanceof String) {
            return Collections.singletonList(obj.toString());
        }
        return obj instanceof List ? (List) obj : Collections.EMPTY_LIST;
    }

    private boolean isForceUpdate(DownloadInfo downloadInfo) {
        return (downloadInfo == null || downloadInfo.isCanSkipUpdate()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$filterConfiguration$0(ConfigSpecifications configSpecifications, ConfigSpecifications configSpecifications2) {
        return configSpecifications.getAppVersions().compareToWithinPrioritized(configSpecifications2.getAppVersions());
    }

    private Reader loadDefaultConfigFile(String str) throws IOException {
        try {
            return new BufferedReader(new InputStreamReader(this.mContext.getAssets().open(str), Charsets.UTF_8));
        } catch (IOException e2) {
            RLog.e(TAG, "No default config found for the path: %s", str);
            throw e2;
        }
    }

    private boolean matchVersionCriteriaForConfig(String str, AppVersions appVersions) {
        List<String> within = appVersions.getWithin();
        List<String> is = getIs(appVersions.getIs());
        if (CollectionUtils.isNullOrEmpty(within) || within.size() >= 3) {
            if (!CollectionUtils.isNullOrEmpty(is)) {
                return is.contains(str);
            }
        } else if (this.mAppVersionComparator.compare(str, within.get(0)) >= 0) {
            return within.size() <= 1 || this.mAppVersionComparator.compare(str, within.get(1)) <= 0;
        }
        return false;
    }

    private Pair<Boolean, Boolean> matchVersionCriteriaForConfigAndProvideBlockType(String str, AppVersions appVersions) {
        List<String> within = appVersions.getWithin();
        List<String> is = getIs(appVersions.getIs());
        if (CollectionUtils.isNullOrEmpty(within) || within.size() >= 3) {
            if (!CollectionUtils.isNullOrEmpty(is)) {
                return new Pair<>(Boolean.valueOf(is.contains(str)), Boolean.FALSE);
            }
            Boolean bool = Boolean.FALSE;
            return new Pair<>(bool, bool);
        }
        if (this.mAppVersionComparator.compare(str, within.get(0)) < 0) {
            return new Pair<>(Boolean.FALSE, Boolean.TRUE);
        }
        if (within.size() > 1) {
            return new Pair<>(Boolean.valueOf(this.mAppVersionComparator.compare(str, within.get(1)) <= 0), Boolean.TRUE);
        }
        Boolean bool2 = Boolean.TRUE;
        return new Pair<>(bool2, bool2);
    }

    public void createRemoteConfiguration() throws IOException {
        createRemoteConfiguration(true);
    }

    public void createRemoteConfiguration(boolean z2) throws IOException {
        String str = TAG;
        Parser$Builder$$ExternalSyntheticLambda0.m("createRemoteConfiguration - disk read start, forceCreate: ", str, z2);
        android.util.Pair<String, Reader> remoteConfigVersionAndJson = this.mRemoteConfigStorageProvider.getRemoteConfigVersionAndJson(this.mContext);
        String str2 = (String) remoteConfigVersionAndJson.first;
        Reader readerLoadDefaultConfigFile = (Reader) remoteConfigVersionAndJson.second;
        if (readerLoadDefaultConfigFile == null) {
            readerLoadDefaultConfigFile = loadDefaultConfigFile("config/remoteConfiguration.json");
            RLog.i(str, "createRemoteConfiguration - loaded bundled fallback config");
            str2 = "Default";
        } else {
            DataStoreDelegateKt$$ExternalSyntheticOutline0.m("createRemoteConfiguration - disk read end, version: ", str2, str);
        }
        createRemoteConfiguration(str2, readerLoadDefaultConfigFile, z2);
    }

    public boolean fetchRemoteConfiguration() {
        if (!isForceUpdate(this.mRemoteConfigurationDownloader.downloadConfig(Metrics.createEvent(METRIC_KEY_OPERATION_FETCH_REMOTE_CONFIGURATION)))) {
            return true;
        }
        try {
            createRemoteConfiguration();
            return true;
        } catch (IOException e2) {
            RLog.e(TAG, "Unable to create configuration for forced update due to %s", e2);
            return true;
        }
    }

    public String getConfigVersion() {
        if (this.mConfiguration != null) {
            return this.mConfiguration.getVersion();
        }
        return null;
    }

    public Configuration getConfiguration() {
        return this.mConfiguration;
    }

    public List<Feature> getFeatureSpecification(RemoteConfigId remoteConfigId) {
        if (this.mConfiguration == null) {
            try {
                createRemoteConfiguration();
            } catch (IOException e2) {
                RLog.e(TAG, "Failed to create remote config due to %s for feature %s", e2, remoteConfigId);
                return Lists.newArrayList();
            }
        }
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        boolean z2 = false;
        boolean z3 = false;
        for (ConfigSpecifications configSpecifications : this.mConfiguration.getConfigs()) {
            Pair<Boolean, Boolean> pairMatchVersionCriteriaForConfigAndProvideBlockType = matchVersionCriteriaForConfigAndProvideBlockType(this.mVersionName, configSpecifications.getAppVersions());
            if (pairMatchVersionCriteriaForConfigAndProvideBlockType.first.booleanValue() && !z3) {
                RemoteConfigHelper remoteConfigHelper = RemoteConfigHelper.INSTANCE;
                boolean zDoesFeatureExist = remoteConfigHelper.doesFeatureExist(configSpecifications, remoteConfigId);
                boolean z4 = pairMatchVersionCriteriaForConfigAndProvideBlockType.second.booleanValue() && zDoesFeatureExist;
                if (zDoesFeatureExist) {
                    arrayListNewArrayList.addAll(remoteConfigHelper.getAllFeaturesForEnum(configSpecifications, remoteConfigId));
                }
                z3 = z4;
                z2 = true;
            }
        }
        if (z2) {
            return arrayListNewArrayList;
        }
        RLog.i(TAG, "No match found for app version {}.", this.mVersionName);
        for (ConfigSpecifications configSpecifications2 : this.mConfiguration.getConfigs()) {
            String is = configSpecifications2.getAppVersions().getIs();
            if (is != null && StringUtils.isEmpty(is.toString())) {
                List<Feature> list = configSpecifications2.getFeatures().getRabbitFeatureListMap().get(remoteConfigId.getId());
                if (!CollectionUtils.isNullOrEmpty(list)) {
                    return Lists.newArrayList(list);
                }
            }
        }
        return Lists.newArrayList();
    }

    public boolean shouldSkipCreate(boolean z2, String str, Configuration configuration) {
        if (z2 || configuration == null || Objects.equals(configuration.getVersion(), "Default")) {
            return false;
        }
        return Objects.equals(configuration.getVersion(), str);
    }
}

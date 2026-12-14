package com.amazon.client.metrics.thirdparty.configuration;

import com.amazon.client.metrics.thirdparty.PeriodicMetricReporter;
import com.amazon.dp.logger.DPLogger;
import com.amazonaws.mobileconnectors.remoteconfiguration.RemoteConfigurationManager;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes23.dex */
public class MetricsAllowlistConfigurationManager {
    protected static final String ALLOWLIST_FAILED_CACHED_ALLOWLIST_LOAD_COUNT = "DCMAllowlistCacheLoadFailureCount";
    protected static final String ALLOWLIST_FAILED_REMOTE_UPDATE_COUNT = "DCMAllowlistRemoteUpdateFailureCount";
    protected static final String ALLOWLIST_FAILED_TO_DOWNLOAD_BF_FROM_S3_COUNT = "DCMAllowlistFailedToDownloadBFCount";
    protected static final String ALLOWLIST_FAILED_TO_WRITE_TO_DISK_COUNT = "DCMAllowlistFailedToWriteToDiskCount";
    protected static final String ALLOWLIST_SUCCESSFUL_CACHED_ALLOWLIST_LOAD_COUNT = "DCMAllowlistCacheLoadSuccessCount";
    protected static final String ALLOWLIST_SUCCESSFUL_REMOTE_UPDATE_COUNT = "DCMAllowlistRemoteUpdateSuccessCount";
    private static final DPLogger log = new DPLogger((Class<?>) MetricsAllowlistConfigurationManager.class);
    private AtomicReference<MetricsAllowlistConfiguration> mAllowlistReference;
    private MetricsBloomFilterFileManager mMetricsBloomFilterFileManager;
    private MetricsBloomFilterS3Syncer mMetricsBloomFilterS3Syncer;
    private PeriodicMetricReporter mPeriodicMetricReporter;

    public MetricsAllowlistConfigurationManager(MetricsBloomFilterFileManager metricsBloomFilterFileManager, MetricsBloomFilterS3Syncer metricsBloomFilterS3Syncer, PeriodicMetricReporter periodicMetricReporter) {
        this.mMetricsBloomFilterFileManager = metricsBloomFilterFileManager;
        this.mMetricsBloomFilterS3Syncer = metricsBloomFilterS3Syncer;
        this.mPeriodicMetricReporter = periodicMetricReporter;
        AtomicReference<MetricsAllowlistConfiguration> atomicReference = new AtomicReference<>();
        this.mAllowlistReference = atomicReference;
        atomicReference.set(null);
    }

    private MetricsAllowlistConfiguration createConfigurationSetup(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        log.debug("updateConfiguration", jSONObject.toString(), new Object[0]);
        try {
            boolean z2 = jSONObject.getBoolean(MetricsConfigurationConstants.ALLOW_METRICS_KEY);
            int i2 = jSONObject.getInt(MetricsConfigurationConstants.BASE_BACKOFF_SEC_KEY);
            boolean z3 = jSONObject.getBoolean("enable");
            JSONObject jSONObject2 = jSONObject.getJSONObject("filter");
            String string = jSONObject2.getString("domain");
            int i3 = jSONObject2.getInt(MetricsConfigurationConstants.PREFIX_MIRRORS_KEY);
            String string2 = jSONObject2.getString("key");
            String string3 = jSONObject2.getString(MetricsConfigurationConstants.MD5_KEY);
            String string4 = jSONObject2.getString("etag");
            int i4 = jSONObject2.getInt(MetricsConfigurationConstants.SIZE_KEY);
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = jSONObject2.getJSONArray(MetricsConfigurationConstants.SALTS_KEY);
            for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                arrayList.add(jSONArray.getString(i5));
            }
            return new MetricsAllowlistConfiguration(z2, z3, i2, string, i3, string2, string3, string4, i4, arrayList);
        } catch (JSONException e2) {
            log.warn("updateConfiguration", "Failed to update configuration! Allowlist will not be updated! A JSON field is missing, exception is:" + e2.getMessage(), new Object[0]);
            return null;
        }
    }

    public MetricsAllowlistConfiguration getMetricsAllowlistConfiguration() {
        return this.mAllowlistReference.get();
    }

    public boolean initializeWithCachedValues(RemoteConfigurationManager remoteConfigurationManager) {
        DPLogger dPLogger = log;
        dPLogger.debug("initializeWithCachedValues", "Initializing Allowlist with cached Arcus configurations", new Object[0]);
        MetricsAllowlistConfiguration metricsAllowlistConfigurationCreateConfigurationSetup = createConfigurationSetup(remoteConfigurationManager.openConfiguration().getAsJsonObject());
        if (metricsAllowlistConfigurationCreateConfigurationSetup == null || !this.mMetricsBloomFilterFileManager.doesBloomFilterExistOnDisk(metricsAllowlistConfigurationCreateConfigurationSetup.getETag())) {
            String strFindEtagForValidComboOnDisk = this.mMetricsBloomFilterFileManager.findEtagForValidComboOnDisk();
            if (strFindEtagForValidComboOnDisk == null) {
                dPLogger.warn("initializeWithCachedValues", "Could not find valid eTAG combination, allowlist disabled!", new Object[0]);
                this.mPeriodicMetricReporter.getMetricEvent().incrementCounter(ALLOWLIST_FAILED_CACHED_ALLOWLIST_LOAD_COUNT, 1.0d);
                return false;
            }
            dPLogger.info("initializeWithCachedValues", "No bloom filter for Arcus config in db found, but found the following valid etag on disk: ".concat(strFindEtagForValidComboOnDisk), new Object[0]);
            JSONObject arcusFile = this.mMetricsBloomFilterFileManager.readArcusFile(strFindEtagForValidComboOnDisk);
            if (arcusFile == null) {
                dPLogger.warn("initializeWithCachedValues", "Encountered unexpected error when reading Arcus json, allowlist disabled!", new Object[0]);
                this.mPeriodicMetricReporter.getMetricEvent().incrementCounter(ALLOWLIST_FAILED_CACHED_ALLOWLIST_LOAD_COUNT, 1.0d);
                return false;
            }
            metricsAllowlistConfigurationCreateConfigurationSetup = createConfigurationSetup(arcusFile);
            if (metricsAllowlistConfigurationCreateConfigurationSetup == null) {
                dPLogger.warn("initializeWithCachedValues", "Encountered unexpected error when processing Arcus json, allowlist disabled!", new Object[0]);
                this.mPeriodicMetricReporter.getMetricEvent().incrementCounter(ALLOWLIST_FAILED_CACHED_ALLOWLIST_LOAD_COUNT, 1.0d);
                return false;
            }
        }
        byte[] bArrLoadBloomFilterFile = this.mMetricsBloomFilterFileManager.loadBloomFilterFile(metricsAllowlistConfigurationCreateConfigurationSetup.getETag(), metricsAllowlistConfigurationCreateConfigurationSetup.getMD5());
        if (bArrLoadBloomFilterFile == null || bArrLoadBloomFilterFile.length == 0) {
            dPLogger.warn("initializeWithCachedValues", "Bloom filter file ran into issues", new Object[0]);
            this.mPeriodicMetricReporter.getMetricEvent().incrementCounter(ALLOWLIST_FAILED_CACHED_ALLOWLIST_LOAD_COUNT, 1.0d);
            return false;
        }
        metricsAllowlistConfigurationCreateConfigurationSetup.setBloomFilterFileContent(bArrLoadBloomFilterFile);
        this.mAllowlistReference.set(metricsAllowlistConfigurationCreateConfigurationSetup);
        dPLogger.info("initializeWithCachedValues", "Bloom filter successfully loaded", new Object[0]);
        this.mPeriodicMetricReporter.getMetricEvent().incrementCounter(ALLOWLIST_SUCCESSFUL_CACHED_ALLOWLIST_LOAD_COUNT, 1.0d);
        return true;
    }

    public boolean updateWithRemoteConfiguration(JSONObject jSONObject) throws Throwable {
        MetricsAllowlistConfiguration metricsAllowlistConfigurationCreateConfigurationSetup = createConfigurationSetup(jSONObject);
        if (metricsAllowlistConfigurationCreateConfigurationSetup == null) {
            log.error("updateWithRemoteConfiguration", "Failed to set allowlist - Arcus conversion failed!", new Object[0]);
            this.mPeriodicMetricReporter.getMetricEvent().incrementCounter(ALLOWLIST_FAILED_REMOTE_UPDATE_COUNT, 1.0d);
            return false;
        }
        if (this.mMetricsBloomFilterFileManager.doesBloomFilterExistOnDisk(metricsAllowlistConfigurationCreateConfigurationSetup.getETag())) {
            if (!this.mMetricsBloomFilterFileManager.doesArcusConfigExistOnDisk(metricsAllowlistConfigurationCreateConfigurationSetup.getETag())) {
                log.debug("updateWithRemoteConfiguration", "Arcus file does not appear to exist on disk, writing now", new Object[0]);
                this.mMetricsBloomFilterFileManager.writeNewArcusConfigToDisk(metricsAllowlistConfigurationCreateConfigurationSetup, jSONObject);
            }
            log.debug("updateWithRemoteConfiguration", "ETag file already exists on disk, skipping s3 sync", new Object[0]);
            return true;
        }
        byte[] bArrDownloadFilterFromS3 = this.mMetricsBloomFilterS3Syncer.downloadFilterFromS3(metricsAllowlistConfigurationCreateConfigurationSetup);
        if (bArrDownloadFilterFromS3 == null || !this.mMetricsBloomFilterFileManager.validateMd5(bArrDownloadFilterFromS3, metricsAllowlistConfigurationCreateConfigurationSetup.getMD5())) {
            log.warn("updateWithRemoteConfiguration", "Failed to download filter file from S3, new allowlist download failed", new Object[0]);
            this.mPeriodicMetricReporter.getMetricEvent().incrementCounter(ALLOWLIST_FAILED_TO_DOWNLOAD_BF_FROM_S3_COUNT, 1.0d);
            this.mPeriodicMetricReporter.getMetricEvent().incrementCounter(ALLOWLIST_FAILED_REMOTE_UPDATE_COUNT, 1.0d);
            return false;
        }
        metricsAllowlistConfigurationCreateConfigurationSetup.setBloomFilterFileContent(bArrDownloadFilterFromS3);
        this.mAllowlistReference.set(metricsAllowlistConfigurationCreateConfigurationSetup);
        DPLogger dPLogger = log;
        dPLogger.info("updateWithRemoteConfiguration", "Bloom filter Update succeeded and is in use", new Object[0]);
        if (!this.mMetricsBloomFilterFileManager.writeNewAllowlistConfigurationToDisk(metricsAllowlistConfigurationCreateConfigurationSetup, bArrDownloadFilterFromS3, jSONObject)) {
            dPLogger.warn("updateWithRemoteConfiguration", "Write to disk failed! Configuration updated, but not properly persisted", new Object[0]);
            this.mPeriodicMetricReporter.getMetricEvent().incrementCounter(ALLOWLIST_FAILED_TO_WRITE_TO_DISK_COUNT, 1.0d);
        }
        this.mPeriodicMetricReporter.getMetricEvent().incrementCounter(ALLOWLIST_SUCCESSFUL_REMOTE_UPDATE_COUNT, 1.0d);
        dPLogger.info("updateWithRemoteConfiguration", "New bloom filter successfully written to disk", new Object[0]);
        return true;
    }
}

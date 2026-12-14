package com.amazon.client.metrics.thirdparty.configuration;

import com.amazon.geospatial.itinerary.persistence.ItineraryPersistenceManagerImpl;

/* JADX INFO: loaded from: classes23.dex */
public class MetricsBatchPipelineConfiguration implements BatchPipelineConfiguration {
    private BatchQueueType mBatchQueueType;
    private final BatchTransmitterType mBatchTransmitterType;
    private final BoundedNumberEvaluator mBoundedCheckBatchOpenTimeMillis;
    private final BoundedNumberEvaluator mBoundedExpiryTimeMillis;
    private final BoundedNumberEvaluator mBoundedMaxBatchOpenTimeMillis;
    private final BoundedNumberEvaluator mBoundedMaxBatchQueueCapacityBytes;
    private final BoundedNumberEvaluator mBoundedMaxBatchQueueEntries;
    private final BoundedNumberEvaluator mBoundedMaxNumEntriesPerBatch;
    private final BoundedNumberEvaluator mBoundedMaxSizePerBatchBytes;
    private final BoundedNumberEvaluator mBoundedPurgePeriodMillis;
    private final BoundedNumberEvaluator mBoundedTransmissionPeriodMillis;
    private String mDirectoryPrefix;

    @Deprecated
    public MetricsBatchPipelineConfiguration(long j2, long j3, int i2, int i3, int i4, int i5, long j4, long j5, long j6, BatchTransmitterType batchTransmitterType) {
        this(null, null, j2, j3, i2, i3, i4, i5, j4, j5, j6, batchTransmitterType);
    }

    public MetricsBatchPipelineConfiguration(BatchQueueType batchQueueType, String str, long j2, long j3, int i2, int i3, int i4, int i5, long j4, long j5, long j6, BatchTransmitterType batchTransmitterType) {
        this.mBatchQueueType = batchQueueType;
        this.mDirectoryPrefix = str;
        this.mBoundedMaxBatchOpenTimeMillis = new BoundedNumberEvaluator(com.amazon.minerva.client.thirdparty.configuration.MetricsConfigurationConstants.MAX_BATCH_OPEN_TIME_MILLIS, 500L, 604800000L, j2);
        this.mBoundedCheckBatchOpenTimeMillis = new BoundedNumberEvaluator(com.amazon.minerva.client.thirdparty.configuration.MetricsConfigurationConstants.CHECK_BATCH_OPEN_TIME_MILLIS, 500L, 86400000L, j3);
        this.mBoundedMaxBatchQueueCapacityBytes = new BoundedNumberEvaluator("MaxBatchQueueCapacityBytes", 1024L, 10485760L, i4);
        this.mBoundedMaxNumEntriesPerBatch = new BoundedNumberEvaluator(com.amazon.minerva.client.thirdparty.configuration.MetricsConfigurationConstants.MAX_BATCH_ENTRIES, 1L, 1000000L, i2);
        this.mBoundedMaxSizePerBatchBytes = new BoundedNumberEvaluator(com.amazon.minerva.client.thirdparty.configuration.MetricsConfigurationConstants.MAX_BATCH_SIZE_BYTES, 1024L, 1048576L, i3);
        this.mBoundedMaxBatchQueueEntries = new BoundedNumberEvaluator("MaxBatchQueueEntries", 1L, 10000L, i5);
        this.mBoundedExpiryTimeMillis = new BoundedNumberEvaluator(com.amazon.minerva.client.thirdparty.configuration.MetricsConfigurationConstants.EXPIRY_TIME_MILLIS, 86400000L, 3888000000L, j4);
        this.mBoundedPurgePeriodMillis = new BoundedNumberEvaluator(com.amazon.minerva.client.thirdparty.configuration.MetricsConfigurationConstants.PURGE_PERIOD_MILLIS, 3600000L, ItineraryPersistenceManagerImpl.EXPIRATION_DURATION_MILLIS, j5);
        this.mBoundedTransmissionPeriodMillis = new BoundedNumberEvaluator(com.amazon.minerva.client.thirdparty.configuration.MetricsConfigurationConstants.TRANSMISSION_PERIOD_MILLIS, 10000L, 86400000L, j6);
        this.mBatchTransmitterType = batchTransmitterType;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MetricsBatchPipelineConfiguration metricsBatchPipelineConfiguration = (MetricsBatchPipelineConfiguration) obj;
        return metricsBatchPipelineConfiguration.getBatchQueueType() == getBatchQueueType() && (metricsBatchPipelineConfiguration.getDirectoryPrefix() != null ? metricsBatchPipelineConfiguration.getDirectoryPrefix().equals(getDirectoryPrefix()) : getDirectoryPrefix() == null) && metricsBatchPipelineConfiguration.getCheckBatchOpenTimeMillis() == getCheckBatchOpenTimeMillis() && metricsBatchPipelineConfiguration.getMaxBatchOpenTimeMillis() == getMaxBatchOpenTimeMillis() && metricsBatchPipelineConfiguration.getMaxBatchQueueEntries() == getMaxBatchQueueEntries() && metricsBatchPipelineConfiguration.getMaxBatchQueueCapacityBytes() == getMaxBatchQueueCapacityBytes() && metricsBatchPipelineConfiguration.getMaxNumEntriesPerBatch() == getMaxNumEntriesPerBatch() && metricsBatchPipelineConfiguration.getMaxSizePerBatchBytes() == getMaxSizePerBatchBytes() && metricsBatchPipelineConfiguration.getExpiryTimeMillis() == getExpiryTimeMillis() && metricsBatchPipelineConfiguration.getPurgePeriodMillis() == getPurgePeriodMillis() && metricsBatchPipelineConfiguration.getTransmissionPeriodMillis() == getTransmissionPeriodMillis() && metricsBatchPipelineConfiguration.getBatchTransmitterType() == getBatchTransmitterType();
    }

    @Override // com.amazon.client.metrics.thirdparty.configuration.BatchPipelineConfiguration
    public BatchQueueType getBatchQueueType() {
        return this.mBatchQueueType;
    }

    @Override // com.amazon.client.metrics.thirdparty.configuration.BatchPipelineConfiguration
    public BatchTransmitterType getBatchTransmitterType() {
        return this.mBatchTransmitterType;
    }

    @Override // com.amazon.client.metrics.thirdparty.configuration.BatchPipelineConfiguration
    public long getCheckBatchOpenTimeMillis() {
        return this.mBoundedCheckBatchOpenTimeMillis.getValue();
    }

    @Override // com.amazon.client.metrics.thirdparty.configuration.BatchPipelineConfiguration
    public String getDirectoryPrefix() {
        return this.mDirectoryPrefix;
    }

    @Override // com.amazon.client.metrics.thirdparty.configuration.BatchPipelineConfiguration
    public long getExpiryTimeMillis() {
        return this.mBoundedExpiryTimeMillis.getValue();
    }

    @Override // com.amazon.client.metrics.thirdparty.configuration.BatchPipelineConfiguration
    public long getMaxBatchOpenTimeMillis() {
        return this.mBoundedMaxBatchOpenTimeMillis.getValue();
    }

    @Override // com.amazon.client.metrics.thirdparty.configuration.BatchPipelineConfiguration
    public long getMaxBatchQueueCapacityBytes() {
        return this.mBoundedMaxBatchQueueCapacityBytes.getValue();
    }

    @Override // com.amazon.client.metrics.thirdparty.configuration.BatchPipelineConfiguration
    public long getMaxBatchQueueEntries() {
        return this.mBoundedMaxBatchQueueEntries.getValue();
    }

    @Override // com.amazon.client.metrics.thirdparty.configuration.BatchPipelineConfiguration
    public long getMaxNumEntriesPerBatch() {
        return this.mBoundedMaxNumEntriesPerBatch.getValue();
    }

    @Override // com.amazon.client.metrics.thirdparty.configuration.BatchPipelineConfiguration
    public long getMaxSizePerBatchBytes() {
        return this.mBoundedMaxSizePerBatchBytes.getValue();
    }

    @Override // com.amazon.client.metrics.thirdparty.configuration.BatchPipelineConfiguration
    public long getPurgePeriodMillis() {
        return this.mBoundedPurgePeriodMillis.getValue();
    }

    @Override // com.amazon.client.metrics.thirdparty.configuration.BatchPipelineConfiguration
    public long getTransmissionPeriodMillis() {
        return this.mBoundedTransmissionPeriodMillis.getValue();
    }

    public int hashCode() {
        return getBatchTransmitterType().hashCode() + Long.valueOf(getTransmissionPeriodMillis()).hashCode() + Long.valueOf(getPurgePeriodMillis()).hashCode() + Long.valueOf(getExpiryTimeMillis()).hashCode() + Long.valueOf(getMaxSizePerBatchBytes()).hashCode() + Long.valueOf(getMaxNumEntriesPerBatch()).hashCode() + Long.valueOf(getMaxBatchQueueCapacityBytes()).hashCode() + Long.valueOf(getMaxBatchQueueEntries()).hashCode() + Long.valueOf(getMaxBatchOpenTimeMillis()).hashCode() + Long.valueOf(getCheckBatchOpenTimeMillis()).hashCode() + (getBatchQueueType() == null ? 0 : getBatchQueueType().hashCode()) + (getDirectoryPrefix() != null ? getDirectoryPrefix().hashCode() : 0);
    }

    @Override // com.amazon.client.metrics.thirdparty.configuration.BatchPipelineConfiguration
    public void setBatchQueueType(BatchQueueType batchQueueType) {
        if (this.mBatchQueueType == null) {
            this.mBatchQueueType = batchQueueType;
        }
    }

    @Override // com.amazon.client.metrics.thirdparty.configuration.BatchPipelineConfiguration
    public void setDirectoryPrefix(String str) {
        if (this.mDirectoryPrefix == null) {
            this.mDirectoryPrefix = str;
        }
    }

    @Override // com.amazon.client.metrics.thirdparty.configuration.BatchPipelineConfiguration
    public void updateBatchPipelineConfigurationBasedOnRemoteSettings(BatchPipelineConfiguration batchPipelineConfiguration) {
        throw new UnsupportedOperationException("Updating Batch Pipeline for Metrics 3p library is not available");
    }
}

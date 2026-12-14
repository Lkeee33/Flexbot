package com.amazon.rabbit.android.scheduler.job;

import com.amazon.rabbit.android.data.sync.SyncManager;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.birbit.android.jobqueue.Params;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: classes11.dex */
class PrioritySyncJob extends SyncJob {
    private static final String JOB_TAG = "Operation_Priority_Sync";
    private final SyncManager mSyncManager;
    private boolean shouldRecordMetric;

    public PrioritySyncJob(SyncManager syncManager, MobileAnalyticsHelper mobileAnalyticsHelper, Bus bus) {
        Params params = new Params(100);
        params.addTags(JOB_TAG);
        params.singleId = JOB_TAG;
        super(params, mobileAnalyticsHelper, bus);
        this.shouldRecordMetric = false;
        this.mSyncManager = syncManager;
    }

    @Override // com.amazon.rabbit.android.scheduler.job.SyncJob
    public void runJob() throws Exception {
        try {
            this.mSyncManager.prioritySync();
        } catch (Exception e2) {
            this.shouldRecordMetric = true;
            throw e2;
        }
    }

    @Override // com.amazon.rabbit.android.scheduler.job.SyncJob
    public boolean shouldRecordMetric() {
        return this.shouldRecordMetric;
    }
}

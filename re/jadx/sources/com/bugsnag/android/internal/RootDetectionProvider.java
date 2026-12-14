package com.bugsnag.android.internal;

import com.bugsnag.android.ClientObservable;
import com.bugsnag.android.DeviceBuildInfo;
import com.bugsnag.android.Logger;
import com.bugsnag.android.RootDetector;
import com.bugsnag.android.internal.dag.RunnableProvider;

/* JADX INFO: compiled from: RootDetectionProvider.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class RootDetectionProvider extends RunnableProvider<Boolean> {
    public final ClientObservable clientObservable;
    public final DeviceBuildInfo deviceBuildInfo;
    public boolean isRooted;
    public final Logger logger;

    public RootDetectionProvider(DeviceBuildInfo deviceBuildInfo, ClientObservable clientObservable, Logger logger) {
        this.deviceBuildInfo = deviceBuildInfo;
        this.clientObservable = clientObservable;
        this.logger = logger;
    }

    @Override // com.bugsnag.android.internal.dag.RunnableProvider
    public final Boolean invoke() {
        this.isRooted = new RootDetector(this.deviceBuildInfo, this.logger).isRooted();
        this.clientObservable.postSynchronizeState();
        return Boolean.valueOf(this.isRooted);
    }
}

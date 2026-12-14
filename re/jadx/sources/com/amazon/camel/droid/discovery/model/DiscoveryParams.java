package com.amazon.camel.droid.discovery.model;

import com.amazon.camel.droid.communication.LockerModule;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Timer;

/* JADX INFO: loaded from: classes23.dex */
public class DiscoveryParams {
    private Boolean discardBusy;
    private SettableFuture<LockerModule> future;
    private Long moduleId;
    private Timer timeoutHandler;

    public static class DiscoveryParamsBuilder {
        private Boolean discardBusy;
        private SettableFuture<LockerModule> future;
        private Long moduleId;
        private Timer timeoutHandler;

        public DiscoveryParams build() {
            return new DiscoveryParams(this.future, this.moduleId, this.discardBusy, this.timeoutHandler);
        }

        public DiscoveryParamsBuilder discardBusy(Boolean bool) {
            if (bool == null) {
                throw new NullPointerException("discardBusy is marked non-null but is null");
            }
            this.discardBusy = bool;
            return this;
        }

        public DiscoveryParamsBuilder future(SettableFuture<LockerModule> settableFuture) {
            if (settableFuture == null) {
                throw new NullPointerException("future is marked non-null but is null");
            }
            this.future = settableFuture;
            return this;
        }

        public DiscoveryParamsBuilder moduleId(Long l2) {
            if (l2 == null) {
                throw new NullPointerException("moduleId is marked non-null but is null");
            }
            this.moduleId = l2;
            return this;
        }

        public DiscoveryParamsBuilder timeoutHandler(Timer timer) {
            if (timer == null) {
                throw new NullPointerException("timeoutHandler is marked non-null but is null");
            }
            this.timeoutHandler = timer;
            return this;
        }

        public String toString() {
            return "DiscoveryParams.DiscoveryParamsBuilder(future=" + this.future + ", moduleId=" + this.moduleId + ", discardBusy=" + this.discardBusy + ", timeoutHandler=" + this.timeoutHandler + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public DiscoveryParams(SettableFuture<LockerModule> settableFuture, Long l2, Boolean bool, Timer timer) {
        if (settableFuture == null) {
            throw new NullPointerException("future is marked non-null but is null");
        }
        if (l2 == null) {
            throw new NullPointerException("moduleId is marked non-null but is null");
        }
        if (bool == null) {
            throw new NullPointerException("discardBusy is marked non-null but is null");
        }
        if (timer == null) {
            throw new NullPointerException("timeoutHandler is marked non-null but is null");
        }
        this.future = settableFuture;
        this.moduleId = l2;
        this.discardBusy = bool;
        this.timeoutHandler = timer;
    }

    public static DiscoveryParamsBuilder builder() {
        return new DiscoveryParamsBuilder();
    }

    public Boolean getDiscardBusy() {
        return this.discardBusy;
    }

    public SettableFuture<LockerModule> getFuture() {
        return this.future;
    }

    public Long getModuleId() {
        return this.moduleId;
    }

    public Timer getTimeoutHandler() {
        return this.timeoutHandler;
    }
}

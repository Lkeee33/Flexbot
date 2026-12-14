package com.amazon.accesspointdxcore.modules.odin.recommender.model;

import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public class RecommendModulesToConnectRequest {
    private Boolean optimizeForPickupIfLowCapacity;

    public static class RecommendModulesToConnectRequestBuilder {
        private Boolean optimizeForPickupIfLowCapacity;

        public RecommendModulesToConnectRequest build() {
            return new RecommendModulesToConnectRequest(this.optimizeForPickupIfLowCapacity);
        }

        public RecommendModulesToConnectRequestBuilder optimizeForPickupIfLowCapacity(Boolean bool) {
            this.optimizeForPickupIfLowCapacity = bool;
            return this;
        }

        public String toString() {
            return IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(new StringBuilder("RecommendModulesToConnectRequest.RecommendModulesToConnectRequestBuilder(optimizeForPickupIfLowCapacity="), this.optimizeForPickupIfLowCapacity, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public RecommendModulesToConnectRequest(Boolean bool) {
        this.optimizeForPickupIfLowCapacity = bool;
    }

    public static RecommendModulesToConnectRequestBuilder builder() {
        return new RecommendModulesToConnectRequestBuilder();
    }

    public Boolean getOptimizeForPickupIfLowCapacity() {
        return this.optimizeForPickupIfLowCapacity;
    }
}

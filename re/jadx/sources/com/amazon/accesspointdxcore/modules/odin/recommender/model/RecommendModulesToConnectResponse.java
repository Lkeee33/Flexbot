package com.amazon.accesspointdxcore.modules.odin.recommender.model;

import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public class RecommendModulesToConnectResponse {
    private List<String> modules;
    private Boolean optimizedForPickup;

    public static class RecommendModulesToConnectResponseBuilder {
        private List<String> modules;
        private Boolean optimizedForPickup;

        public RecommendModulesToConnectResponse build() {
            return new RecommendModulesToConnectResponse(this.modules, this.optimizedForPickup);
        }

        public RecommendModulesToConnectResponseBuilder modules(List<String> list) {
            if (list == null) {
                throw new NullPointerException("modules is marked non-null but is null");
            }
            this.modules = list;
            return this;
        }

        public RecommendModulesToConnectResponseBuilder optimizedForPickup(Boolean bool) {
            this.optimizedForPickup = bool;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("RecommendModulesToConnectResponse.RecommendModulesToConnectResponseBuilder(modules=");
            sb.append(this.modules);
            sb.append(", optimizedForPickup=");
            return IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(sb, this.optimizedForPickup, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public RecommendModulesToConnectResponse(List<String> list, Boolean bool) {
        if (list == null) {
            throw new NullPointerException("modules is marked non-null but is null");
        }
        this.modules = list;
        this.optimizedForPickup = bool;
    }

    public static RecommendModulesToConnectResponseBuilder builder() {
        return new RecommendModulesToConnectResponseBuilder();
    }

    public List<String> getModules() {
        return this.modules;
    }

    public Boolean getOptimizedForPickup() {
        return this.optimizedForPickup;
    }

    public String toString() {
        return "RecommendModulesToConnectResponse(modules=" + getModules() + ", optimizedForPickup=" + getOptimizedForPickup() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

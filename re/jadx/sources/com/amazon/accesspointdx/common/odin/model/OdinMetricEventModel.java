package com.amazon.accesspointdx.common.odin.model;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public class OdinMetricEventModel {
    private String actionType;
    private String eventName;

    public static class OdinMetricEventModelBuilder {
        private String actionType;
        private String eventName;

        public OdinMetricEventModelBuilder actionType(String str) {
            if (str == null) {
                throw new NullPointerException("actionType is marked non-null but is null");
            }
            this.actionType = str;
            return this;
        }

        public OdinMetricEventModel build() {
            return new OdinMetricEventModel(this.eventName, this.actionType);
        }

        public OdinMetricEventModelBuilder eventName(String str) {
            if (str == null) {
                throw new NullPointerException("eventName is marked non-null but is null");
            }
            this.eventName = str;
            return this;
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("OdinMetricEventModel.OdinMetricEventModelBuilder(eventName=", this.eventName, ", actionType=", this.actionType, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public OdinMetricEventModel(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("eventName is marked non-null but is null");
        }
        if (str2 == null) {
            throw new NullPointerException("actionType is marked non-null but is null");
        }
        this.eventName = str;
        this.actionType = str2;
    }

    public static OdinMetricEventModelBuilder builder() {
        return new OdinMetricEventModelBuilder();
    }

    public String getActionType() {
        return this.actionType;
    }

    public String getEventName() {
        return this.eventName;
    }
}

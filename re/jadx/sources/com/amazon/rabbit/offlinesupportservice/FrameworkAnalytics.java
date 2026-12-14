package com.amazon.rabbit.offlinesupportservice;

/* JADX INFO: loaded from: classes16.dex */
@Deprecated
public interface FrameworkAnalytics {
    public static final FrameworkAnalytics NOOP = new FrameworkAnalytics() { // from class: com.amazon.rabbit.offlinesupportservice.FrameworkAnalytics.1
        @Override // com.amazon.rabbit.offlinesupportservice.FrameworkAnalytics
        public void recordKeyRetrieval(boolean z2) {
        }
    };

    void recordKeyRetrieval(boolean z2);
}

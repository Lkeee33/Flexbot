package com.amazon.rabbit.android.data.remoteconfig;

/* JADX INFO: loaded from: classes3.dex */
public interface RemoteConfigEvaluationStrategy {
    <T> T getFeatureValue(RemoteConfigId remoteConfigId, Class<T> cls);
}

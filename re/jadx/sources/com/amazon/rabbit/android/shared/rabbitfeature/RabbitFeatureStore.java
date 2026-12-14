package com.amazon.rabbit.android.shared.rabbitfeature;

import com.amazon.rabbit.android.data.stops.model.Stop;

/* JADX INFO: loaded from: classes11.dex */
public interface RabbitFeatureStore {
    boolean isFeatureEnabled(RabbitFeature rabbitFeature);

    boolean isFeatureEnabled(RabbitFeature rabbitFeature, Stop stop);
}

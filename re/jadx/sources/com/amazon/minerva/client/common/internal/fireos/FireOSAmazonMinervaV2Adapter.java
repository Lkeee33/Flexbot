package com.amazon.minerva.client.common.internal.fireos;

import android.content.Context;
import com.amazon.minerva.client.api.AmazonMinervaV2;
import com.amazon.minerva.client.common.api.MetricEvent;
import com.amazon.minerva.client.common.api.callback.MetricRecordCallback;
import com.amazon.minerva.client.common.internal.AmazonMinervaV2Adapter;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes26.dex */
public class FireOSAmazonMinervaV2Adapter extends FireOSAmazonMinervaAdapter implements AmazonMinervaV2Adapter {
    AmazonMinervaV2 mAmazonMinervaV2Delegate;

    /* JADX INFO: renamed from: com.amazon.minerva.client.common.internal.fireos.FireOSAmazonMinervaV2Adapter$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    public FireOSAmazonMinervaV2Adapter(Context context, String str) {
        AmazonMinervaV2 amazonMinervaV2BuildV2 = super.createBuilder(context, str).buildV2();
        this.mAmazonMinervaV2Delegate = amazonMinervaV2BuildV2;
        super.setMinervaClient(amazonMinervaV2BuildV2);
    }

    @Override // com.amazon.minerva.client.common.internal.AmazonMinervaV2Adapter
    public void record(MetricEvent metricEvent, MetricRecordCallback metricRecordCallback) {
        FireOSMetricRecordCallback fireOSMetricRecordCallback = new FireOSMetricRecordCallback(metricRecordCallback);
        this.mAmazonMinervaV2Delegate.record(((FireOSMetricEventAdapter) metricEvent.getMetricEventDelegate()).getFireOsMetricEvent(), fireOSMetricRecordCallback);
    }

    @Override // com.amazon.minerva.client.common.internal.AmazonMinervaV2Adapter
    public Future<Void> upload() {
        CompletableFuture completableFuture = new CompletableFuture();
        completableFuture.complete(null);
        return completableFuture;
    }
}

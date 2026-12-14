package com.amazon.rabbit.android.onroad.core.config;

import com.amazon.rabbit.android.onroad.core.transporter.OpsType;
import kotlin.Metadata;

/* JADX INFO: compiled from: OnRoadConfigurationProvider.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/config/OnRoadConfigurationProvider;", "", "onRoadConfiguration", "Lcom/amazon/rabbit/android/onroad/core/config/OnRoadConfiguration;", "getOnRoadConfiguration", "()Lcom/amazon/rabbit/android/onroad/core/config/OnRoadConfiguration;", "getOnRoadConfigurationByOpsType", "opsType", "Lcom/amazon/rabbit/android/onroad/core/transporter/OpsType;", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OnRoadConfigurationProvider {
    OnRoadConfiguration getOnRoadConfiguration();

    OnRoadConfiguration getOnRoadConfigurationByOpsType(OpsType opsType);
}

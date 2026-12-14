package com.amazon.rabbit.android.payments.mposprovider.weblab;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigKey;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigValueType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RabbitPaymentsSrecons.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/payments/mposprovider/weblab/RabbitPaymentsSrecons;", "", "<init>", "()V", "ENABLE_CASHLOAD_EXPANSION", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "PAYNOW_VISIBILITY", "RABBIT_ANDROID_ENABLE_COD_METRIC_GAPS", "MposProvider_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitPaymentsSrecons {
    public static final RemoteConfigId ENABLE_CASHLOAD_EXPANSION;
    public static final RabbitPaymentsSrecons INSTANCE = new RabbitPaymentsSrecons();
    public static final RemoteConfigId PAYNOW_VISIBILITY;
    public static final RemoteConfigId RABBIT_ANDROID_ENABLE_COD_METRIC_GAPS;

    static {
        RemoteConfigValueType remoteConfigValueType = RemoteConfigValueType.BOOLEAN;
        ENABLE_CASHLOAD_EXPANSION = new RemoteConfigKey("RABBIT_ANDROID_ENABLE_CASHLOAD_EXPANSION", remoteConfigValueType, false, 4, null);
        int i2 = 4;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z2 = false;
        PAYNOW_VISIBILITY = new RemoteConfigKey("RABBIT_ANDROID_PAYNOW_VISIBILITY", remoteConfigValueType, z2, i2, defaultConstructorMarker);
        RABBIT_ANDROID_ENABLE_COD_METRIC_GAPS = new RemoteConfigKey("RABBIT_ANDROID_ENABLE_COD_METRIC_GAPS", remoteConfigValueType, z2, i2, defaultConstructorMarker);
    }

    private RabbitPaymentsSrecons() {
    }
}

package com.amazon.rabbit.android.payments.mposprovider.weblab;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import kotlin.Metadata;

/* JADX INFO: compiled from: RabbitPaymentsSreconsComponent.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0017J\b\u0010\u0005\u001a\u00020\u0003H\u0017¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/payments/mposprovider/weblab/RabbitPaymentsSreconsComponent;", "", "provideEnableCashloadExpansionSrecon", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "providePayNowVisibilitySrecon", "provideFixCodMetricGaps", "MposProvider_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RabbitPaymentsSreconsComponent {

    /* JADX INFO: compiled from: RabbitPaymentsSreconsComponent.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static RemoteConfigId provideEnableCashloadExpansionSrecon(RabbitPaymentsSreconsComponent rabbitPaymentsSreconsComponent) {
            return RabbitPaymentsSreconsComponent.super.provideEnableCashloadExpansionSrecon();
        }

        @Deprecated
        public static RemoteConfigId provideFixCodMetricGaps(RabbitPaymentsSreconsComponent rabbitPaymentsSreconsComponent) {
            return RabbitPaymentsSreconsComponent.super.provideFixCodMetricGaps();
        }

        @Deprecated
        public static RemoteConfigId providePayNowVisibilitySrecon(RabbitPaymentsSreconsComponent rabbitPaymentsSreconsComponent) {
            return RabbitPaymentsSreconsComponent.super.providePayNowVisibilitySrecon();
        }
    }

    default RemoteConfigId provideEnableCashloadExpansionSrecon() {
        return RabbitPaymentsSrecons.ENABLE_CASHLOAD_EXPANSION;
    }

    default RemoteConfigId provideFixCodMetricGaps() {
        return RabbitPaymentsSrecons.RABBIT_ANDROID_ENABLE_COD_METRIC_GAPS;
    }

    default RemoteConfigId providePayNowVisibilitySrecon() {
        return RabbitPaymentsSrecons.PAYNOW_VISIBILITY;
    }
}

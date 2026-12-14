package com.amazon.rabbit.android.securedelivery.data;

import android.content.Context;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.onroad.core.securedelivery.DeliveryMethod;
import com.amazon.rabbit.data.synchronizers.LocalStateMachineBundle;
import com.amazon.rabbit.data.synchronizers.RiseStateMachineBundle;
import com.amazon.rabbit.data.synchronizers.StateMachineDataSynchronizer;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureDeliveryStateMachineDataSource.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/data/SecureDeliveryWorkflowStateMachineDataSynchronizer;", "Lcom/amazon/rabbit/data/synchronizers/StateMachineDataSynchronizer;", "deliveryMethod", "Lcom/amazon/rabbit/android/onroad/core/securedelivery/DeliveryMethod;", "<init>", "(Lcom/amazon/rabbit/android/onroad/core/securedelivery/DeliveryMethod;)V", "getDeliveryMethod", "()Lcom/amazon/rabbit/android/onroad/core/securedelivery/DeliveryMethod;", "getStateMachineAssets", "", "Lcom/amazon/rabbit/data/synchronizers/RiseStateMachineBundle;", "getStateMachineLocalAssets", "Lcom/amazon/rabbit/data/synchronizers/LocalStateMachineBundle;", "context", "Landroid/content/Context;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class SecureDeliveryWorkflowStateMachineDataSynchronizer extends StateMachineDataSynchronizer {
    private final DeliveryMethod deliveryMethod;

    public SecureDeliveryWorkflowStateMachineDataSynchronizer(DeliveryMethod deliveryMethod) {
        Intrinsics.checkNotNullParameter(deliveryMethod, "deliveryMethod");
        this.deliveryMethod = deliveryMethod;
        DaggerAndroid.inject(this);
    }

    public final DeliveryMethod getDeliveryMethod() {
        return this.deliveryMethod;
    }

    @Override // com.amazon.rabbit.data.synchronizers.StateMachineDataSynchronizer
    public List<RiseStateMachineBundle> getStateMachineAssets() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.amazon.rabbit.data.synchronizers.StateMachineDataSynchronizer
    public List<LocalStateMachineBundle> getStateMachineLocalAssets(Context context) {
        List<LocalStateMachineBundle> listEmptyList;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            DeliveryMethod deliveryMethod = this.deliveryMethod;
            if (deliveryMethod != DeliveryMethod.GARAGE) {
                return SecureDeliveryStateMachineDataSourceKt.getStateMachineFiles(context, deliveryMethod);
            }
            SecureDeliveryStateMachineAsset asset = SecureDeliveryStateMachineAsset.INSTANCE.getAsset(deliveryMethod);
            if (asset == null) {
                throw new RuntimeException("No SecureDeliveryStateMachineAsset found for " + this.deliveryMethod);
            }
            List<LocalStateMachineBundle> secureDeliveryStateMachineAssets = SecureDeliveryStateMachineDataSourceKt.getSecureDeliveryStateMachineAssets(context, asset.getStateMachinePath());
            try {
                listEmptyList = SecureDeliveryStateMachineDataSourceKt.getSecureDeliveryStateMachineAssets(context, PNVStateMachineDataSynchronizer.PNV_SM_PATH);
            } catch (Exception e2) {
                RLog.e("SecureDeliveryWorkflowStateMachineDataSynchronizer", "Unable to load PNV assets for Garage synchronizer: " + e2, (Throwable) null);
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            return CollectionsKt___CollectionsKt.plus((Collection) secureDeliveryStateMachineAssets, (Iterable) listEmptyList);
        } catch (Exception e3) {
            RLog.e("SecureDeliveryWorkflowStateMachineDataSynchronizer", "Unable to get secure delivery state machine local assets due to " + e3, (Throwable) null);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }
}

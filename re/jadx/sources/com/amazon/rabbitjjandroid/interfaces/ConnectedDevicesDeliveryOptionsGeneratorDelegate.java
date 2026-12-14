package com.amazon.rabbitjjandroid.interfaces;

import com.amazon.jackjack.datamodels.stop.StopReasonCodes;
import com.amazon.rabbitjj.locationProvider.LocationFusionMetricConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ConnectedDevicesDeliveryOptionsGeneratorDelegate.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesDeliveryOptionsGeneratorDelegate;", "", "generateReasonCodes", "Lcom/amazon/jackjack/datamodels/stop/StopReasonCodes;", "stopId", "", LocationFusionMetricConstants.KEY_SUBSTOP_IDS, "", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ConnectedDevicesDeliveryOptionsGeneratorDelegate {
    Object generateReasonCodes(String str, List<String> list, Continuation<? super StopReasonCodes> continuation);
}

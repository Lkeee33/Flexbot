package com.amazon.rabbitjjandroid.interfaces;

import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import com.amazon.rabbit.android.presentation.delivery.PhotoCaptureActivity;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ConnectedDevicesMobilyticsReporter.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0010\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\bJj\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0013H¦@¢\u0006\u0002\u0010\u0014J.\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0017JR\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u001cJJ\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH¦@¢\u0006\u0002\u0010\u001fJB\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH¦@¢\u0006\u0002\u0010\"¨\u0006#À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesMobilyticsReporter;", "", "recordBarcodeScan", "", OptionalModuleUtils.BARCODE, "", "stopId", "substopId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordDeliveryComplete", "actionType", "locationAccuracy", "", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, PhotoCaptureActivity.IS_SIMULTANEOUS_DELIVERY, "", "trIdToSubstopIdMap", "", "(Ljava/lang/String;FLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordPackageScan", "scannedTrId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordPhotoOnDelivery", "reasonCode", "externalAccountId", "subStopAddressId", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordPhotoOnDeliveryRequired", "substopAddressId", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordPhotoOnDeliveryBypass", "bypassReason", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ConnectedDevicesMobilyticsReporter {

    /* JADX INFO: compiled from: ConnectedDevicesMobilyticsReporter.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object recordDeliveryComplete$default(ConnectedDevicesMobilyticsReporter connectedDevicesMobilyticsReporter, String str, float f2, List list, String str2, String str3, List list2, boolean z2, Map map, Continuation continuation, int i2, Object obj) {
        if (obj == null) {
            return connectedDevicesMobilyticsReporter.recordDeliveryComplete(str, f2, list, str2, str3, list2, (i2 & 64) != 0 ? false : z2, (i2 & 128) != 0 ? MapsKt__MapsKt.emptyMap() : map, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordDeliveryComplete");
    }

    Object recordBarcodeScan(String str, String str2, String str3, Continuation<? super Unit> continuation);

    Object recordDeliveryComplete(String str, float f2, List<String> list, String str2, String str3, List<String> list2, boolean z2, Map<String, String> map, Continuation<? super Unit> continuation);

    Object recordPackageScan(String str, String str2, String str3, String str4, Continuation<? super Unit> continuation);

    Object recordPhotoOnDelivery(String str, String str2, List<String> list, List<String> list2, String str3, String str4, String str5, Continuation<? super Unit> continuation);

    Object recordPhotoOnDeliveryBypass(String str, String str2, String str3, List<String> list, List<String> list2, Continuation<? super Unit> continuation);

    Object recordPhotoOnDeliveryRequired(String str, List<String> list, String str2, String str3, String str4, List<String> list2, Continuation<? super Unit> continuation);
}

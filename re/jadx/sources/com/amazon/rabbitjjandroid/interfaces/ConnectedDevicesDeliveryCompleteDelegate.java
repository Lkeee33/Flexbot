package com.amazon.rabbitjjandroid.interfaces;

import com.amazon.location.model.Location;
import com.amazon.rabbit.android.presentation.delivery.PhotoCaptureActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ConnectedDevicesDeliveryCompleteDelegate.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001JX\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u0011JZ\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u0015J4\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH¦@¢\u0006\u0002\u0010\u0018¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesDeliveryCompleteDelegate;", "", "completeSubstop", "", "stopId", "", "substopId", "reason", "location", "Lcom/amazon/location/model/Location;", "scannables", "", "shouldAutoComplete", "", "timestampInMillis", "", PhotoCaptureActivity.IS_SIMULTANEOUS_DELIVERY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/location/model/Location;Ljava/util/List;ZJZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitPOD", "podImageBytes", "", "([BLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/location/model/Location;JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordPhotoBypass", "bypassReason", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ConnectedDevicesDeliveryCompleteDelegate {

    /* JADX INFO: compiled from: ConnectedDevicesDeliveryCompleteDelegate.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object completeSubstop$default(ConnectedDevicesDeliveryCompleteDelegate connectedDevicesDeliveryCompleteDelegate, String str, String str2, String str3, Location location, List list, boolean z2, long j2, boolean z3, Continuation continuation, int i2, Object obj) {
        if (obj == null) {
            return connectedDevicesDeliveryCompleteDelegate.completeSubstop(str, str2, str3, location, list, z2, j2, (i2 & 128) != 0 ? false : z3, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: completeSubstop");
    }

    static /* synthetic */ Object submitPOD$default(ConnectedDevicesDeliveryCompleteDelegate connectedDevicesDeliveryCompleteDelegate, byte[] bArr, List list, String str, String str2, String str3, Location location, long j2, boolean z2, Continuation continuation, int i2, Object obj) {
        if (obj == null) {
            return connectedDevicesDeliveryCompleteDelegate.submitPOD(bArr, list, str, str2, str3, location, j2, (i2 & 128) != 0 ? false : z2, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: submitPOD");
    }

    Object completeSubstop(String str, String str2, String str3, Location location, List<String> list, boolean z2, long j2, boolean z3, Continuation<? super Unit> continuation);

    Object recordPhotoBypass(String str, String str2, String str3, List<String> list, Continuation<? super Unit> continuation);

    Object submitPOD(byte[] bArr, List<String> list, String str, String str2, String str3, Location location, long j2, boolean z2, Continuation<? super Unit> continuation);
}

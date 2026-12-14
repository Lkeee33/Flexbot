package com.citibox.devices.data.datasources;

import com.amazon.rabbit.android.presentation.pickup.fsm.FSMConstants;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import com.citibox.devices.data.model.ResponseApiModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DeviceDataSource.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0007J&\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/citibox/devices/data/datasources/DeviceDataSource;", "", FSMConstants.SNOW_APP_HOST, "Lcom/citibox/devices/data/model/ResponseApiModel;", MadsConstants.JSON_DEVICE_TOKEN, "", "startPath", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "operation", "continuation", ExtendedNewsfeedRow.BODY, "", "(Ljava/lang/String;Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android-lib-devices-data_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface DeviceDataSource {
    Object open(String str, String str2, Continuation<? super ResponseApiModel> continuation);

    Object operation(String str, String str2, byte[] bArr, Continuation<? super ResponseApiModel> continuation);
}

package com.citibox.ble.data.datasources.device;

import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.citibox.ble.models.ConnectionState;
import com.citibox.ble.models.Priority;
import com.citibox.ble.models.WriteType;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: DeviceDataSource.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\fH¦@¢\u0006\u0002\u0010\u0011J&\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u0017JJ\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00192\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000e2\u001c\u0010\u001a\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001bH¦@¢\u0006\u0002\u0010\u001dJ\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020!H¦@¢\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ6\u0010$\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020'2\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010(R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006)"}, d2 = {"Lcom/citibox/ble/data/datasources/device/DeviceDataSource;", "", "mtu", "", "getMtu", "()I", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/citibox/ble/models/ConnectionState;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "connect", "", "timeout", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disconnect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "", "service", "Ljava/util/UUID;", "characteristic", "(Ljava/util/UUID;Ljava/util/UUID;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveNotifications", "Lkotlinx/coroutines/flow/Flow;", "onSubscription", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Ljava/util/UUID;Ljava/util/UUID;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestConnectionPriority", "", ExtendedNewsfeedRow.PRIORITY, "Lcom/citibox/ble/models/Priority;", "(JLcom/citibox/ble/models/Priority;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rssi", "write", "data", "writeType", "Lcom/citibox/ble/models/WriteType;", "(Ljava/util/UUID;Ljava/util/UUID;[BLcom/citibox/ble/models/WriteType;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface DeviceDataSource {
    Object connect(long j2, Continuation<? super Unit> continuation);

    Object disconnect(Continuation<? super Unit> continuation);

    int getMtu();

    StateFlow<ConnectionState> getState();

    Object read(UUID uuid, UUID uuid2, long j2, Continuation<? super byte[]> continuation);

    Object receiveNotifications(UUID uuid, UUID uuid2, long j2, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Flow<byte[]>> continuation);

    Object requestConnectionPriority(long j2, Priority priority, Continuation<? super Boolean> continuation);

    Object rssi(long j2, Continuation<? super Integer> continuation);

    Object write(UUID uuid, UUID uuid2, byte[] bArr, WriteType writeType, long j2, Continuation<? super Unit> continuation);
}

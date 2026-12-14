package com.amazon.camel.droid.communication;

import com.amazon.camel.droid.common.exceptions.CamelCoreException;
import com.amazon.camel.droid.communication.exceptions.LockerModuleException;
import com.amazon.camel.droid.communication.model.ConnectionInfo;
import com.amazon.camel.droid.communication.model.ConnectionStatus;
import com.amazon.camel.droid.communication.model.SlotStatus;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import io.reactivex.rxjava3.core.Observable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes23.dex */
public interface LockerModule {
    SettableFuture<Observable<ConnectionStatus>> connect(ConnectionInfo connectionInfo) throws CamelCoreException, LockerModuleException;

    void disconnect() throws CamelCoreException, LockerModuleException;

    SettableFuture<Map<Integer, SlotStatus>> getSlotsStatus(String str, List<Integer> list) throws CamelCoreException, LockerModuleException;

    Boolean isConnected();

    ListenableFuture<Observable<SlotStatus>> openEmptySlot(String str, Integer num) throws CamelCoreException, LockerModuleException;

    ListenableFuture<Observable<SlotStatus>> openOccupiedSlot(String str, Integer num) throws CamelCoreException, LockerModuleException;

    SettableFuture<Void> ping(String str) throws CamelCoreException, LockerModuleException;
}

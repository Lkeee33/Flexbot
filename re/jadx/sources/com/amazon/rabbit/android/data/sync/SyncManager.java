package com.amazon.rabbit.android.data.sync;

import com.amazon.rabbit.android.data.gateway.NetworkFailureException;

/* JADX INFO: loaded from: classes28.dex */
public interface SyncManager {
    void depositRefundOrderSync();

    void fastSync() throws NetworkFailureException, DataSyncFailedException;

    void fetchAndCreateRemoteConfigSync() throws NetworkFailureException, DataSyncFailedException;

    void inactivitySync() throws NetworkFailureException, DataSyncFailedException;

    void itasSync() throws NetworkFailureException, DataSyncFailedException;

    void postLoginSync() throws NetworkFailureException, DataSyncFailedException;

    void postOnDutySync() throws NetworkFailureException, DataSyncFailedException;

    void postSwitchDevicesSync() throws NetworkFailureException, DataSyncFailedException;

    void preLoginSync() throws NetworkFailureException, DataSyncFailedException;

    void preLogoutSync() throws NetworkFailureException, DataSyncFailedException;

    void preOffDutySync() throws NetworkFailureException, DataSyncFailedException;

    void prioritySync() throws NetworkFailureException, DataSyncFailedException;

    void remoteConfigSync();

    void riseSync();

    void sync() throws NetworkFailureException, DataSyncFailedException;

    void syncActiveDeviceStatus() throws NetworkFailureException, DataSyncFailedException;

    void syncNewOffers() throws NetworkFailureException, DataSyncFailedException;

    void syncTrs() throws NetworkFailureException, DataSyncFailedException;

    void uploadGeotrace() throws NetworkFailureException, DataSyncFailedException;

    void uploadTrsAndItemsSync() throws NetworkFailureException, DataSyncFailedException;
}

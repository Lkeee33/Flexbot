package com.bugsnag.android;

import android.content.Context;
import android.content.SharedPreferences;
import com.bugsnag.android.internal.BackgroundTaskService;
import com.bugsnag.android.internal.BugsnagStoreMigrator;
import com.bugsnag.android.internal.ImmutableConfig;
import com.bugsnag.android.internal.TaskType;
import com.bugsnag.android.internal.dag.BackgroundDependencyModule;
import com.bugsnag.android.internal.dag.RunnableProvider;
import java.io.File;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: StorageModule.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class StorageModule extends BackgroundDependencyModule {
    public final StorageModule$special$$inlined$provider$1 bugsnagDir;
    public final StorageModule$special$$inlined$map$bugsnag_android_core_release$1 deviceId;
    public final ImmutableConfig immutableConfig;
    public final StorageModule$special$$inlined$map$bugsnag_android_core_release$2 lastRunInfo;
    public final StorageModule$special$$inlined$provider$5 lastRunInfoStore;
    public final StorageModule$special$$inlined$provider$6 sessionStore;
    public final StorageModule$special$$inlined$provider$2 sharedPrefMigrator;
    public final StorageModule$special$$inlined$provider$4 userStore;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.bugsnag.android.StorageModule$special$$inlined$map$bugsnag_android_core_release$1, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.bugsnag.android.StorageModule$special$$inlined$provider$4, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.bugsnag.android.StorageModule$special$$inlined$provider$5, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.bugsnag.android.StorageModule$special$$inlined$provider$1, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.bugsnag.android.StorageModule$special$$inlined$provider$2, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.bugsnag.android.StorageModule$special$$inlined$provider$3, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.bugsnag.android.StorageModule$special$$inlined$provider$6, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.bugsnag.android.StorageModule$special$$inlined$map$bugsnag_android_core_release$2, java.lang.Runnable] */
    public StorageModule(final Context context, ImmutableConfig immutableConfig, BackgroundTaskService backgroundTaskService) {
        TaskType taskType = TaskType.IO;
        super(backgroundTaskService, taskType);
        this.immutableConfig = immutableConfig;
        ?? r3 = new RunnableProvider<File>() { // from class: com.bugsnag.android.StorageModule$special$$inlined$provider$1
            @Override // com.bugsnag.android.internal.dag.RunnableProvider
            public final File invoke() {
                return BugsnagStoreMigrator.migrateLegacyFiles(this.this$0.immutableConfig.persistenceDirectory);
            }
        };
        backgroundTaskService.execute(taskType, r3);
        this.bugsnagDir = r3;
        ?? r4 = new RunnableProvider<SharedPrefMigrator>() { // from class: com.bugsnag.android.StorageModule$special$$inlined$provider$2
            @Override // com.bugsnag.android.internal.dag.RunnableProvider
            public final SharedPrefMigrator invoke() {
                return new SharedPrefMigrator(context);
            }
        };
        backgroundTaskService.execute(taskType, r4);
        this.sharedPrefMigrator = r4;
        final ?? r5 = new RunnableProvider<DeviceIdStore>() { // from class: com.bugsnag.android.StorageModule$special$$inlined$provider$3
            @Override // com.bugsnag.android.internal.dag.RunnableProvider
            public final DeviceIdStore invoke() {
                StorageModule storageModule = this.this$0;
                StorageModule$special$$inlined$provider$2 storageModule$special$$inlined$provider$2 = storageModule.sharedPrefMigrator;
                Logger logger = storageModule.immutableConfig.logger;
                return new DeviceIdStore(context, storageModule$special$$inlined$provider$2, storageModule.immutableConfig, logger);
            }
        };
        backgroundTaskService.execute(taskType, r5);
        ?? r2 = new RunnableProvider<DeviceIdStore.DeviceIds>() { // from class: com.bugsnag.android.StorageModule$special$$inlined$map$bugsnag_android_core_release$1
            @Override // com.bugsnag.android.internal.dag.RunnableProvider
            public final DeviceIdStore.DeviceIds invoke() {
                String strLoadDeviceId;
                DeviceIdStore deviceIdStore = get();
                synchronized (deviceIdStore) {
                    DeviceIdStore.DeviceIds deviceIds = deviceIdStore.deviceIds;
                    if (deviceIds != null) {
                        return deviceIds;
                    }
                    deviceIdStore.persistence = new DeviceIdFilePersistence(deviceIdStore.deviceIdFile, deviceIdStore.deviceIdGenerator, deviceIdStore.logger);
                    deviceIdStore.internalPersistence = new DeviceIdFilePersistence(deviceIdStore.internalDeviceIdFile, deviceIdStore.internalDeviceIdGenerator, deviceIdStore.logger);
                    DeviceIdFilePersistence deviceIdFilePersistence = null;
                    String strLoadDeviceId2 = null;
                    if (deviceIdStore.generateId) {
                        DeviceIdFilePersistence deviceIdFilePersistence2 = deviceIdStore.persistence;
                        if (deviceIdFilePersistence2 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("persistence");
                            deviceIdFilePersistence2 = null;
                        }
                        strLoadDeviceId = deviceIdFilePersistence2.loadDeviceId(false);
                        if (strLoadDeviceId == null) {
                            SharedPreferences sharedPreferences = deviceIdStore.sharedPrefMigrator.get().prefs;
                            strLoadDeviceId = sharedPreferences != null ? sharedPreferences.getString("install.iud", null) : null;
                            if (strLoadDeviceId == null) {
                                DeviceIdFilePersistence deviceIdFilePersistence3 = deviceIdStore.persistence;
                                if (deviceIdFilePersistence3 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("persistence");
                                    deviceIdFilePersistence3 = null;
                                }
                                strLoadDeviceId = deviceIdFilePersistence3.loadDeviceId(true);
                            }
                        }
                    } else {
                        strLoadDeviceId = null;
                    }
                    if (deviceIdStore.generateId) {
                        DeviceIdFilePersistence deviceIdFilePersistence4 = deviceIdStore.internalPersistence;
                        if (deviceIdFilePersistence4 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("internalPersistence");
                        } else {
                            deviceIdFilePersistence = deviceIdFilePersistence4;
                        }
                        strLoadDeviceId2 = deviceIdFilePersistence.loadDeviceId(true);
                    }
                    if (strLoadDeviceId != null || strLoadDeviceId2 != null) {
                        deviceIdStore.deviceIds = new DeviceIdStore.DeviceIds(strLoadDeviceId, strLoadDeviceId2);
                    }
                    return deviceIdStore.deviceIds;
                }
            }
        };
        backgroundTaskService.execute(taskType, r2);
        this.deviceId = r2;
        ?? r6 = new RunnableProvider<UserStore>() { // from class: com.bugsnag.android.StorageModule$special$$inlined$provider$4
            @Override // com.bugsnag.android.internal.dag.RunnableProvider
            public final UserStore invoke() {
                StorageModule storageModule = this.this$0;
                return new UserStore(storageModule.immutableConfig.persistUser, storageModule.bugsnagDir, storageModule.deviceId, storageModule.sharedPrefMigrator, storageModule.immutableConfig.logger);
            }
        };
        backgroundTaskService.execute(taskType, r6);
        this.userStore = r6;
        final ?? r7 = new RunnableProvider<LastRunInfoStore>() { // from class: com.bugsnag.android.StorageModule$special$$inlined$provider$5
            @Override // com.bugsnag.android.internal.dag.RunnableProvider
            public final LastRunInfoStore invoke() {
                return new LastRunInfoStore(this.this$0.immutableConfig);
            }
        };
        backgroundTaskService.execute(taskType, r7);
        this.lastRunInfoStore = r7;
        ?? r8 = new RunnableProvider<SessionStore>() { // from class: com.bugsnag.android.StorageModule$special$$inlined$provider$6
            @Override // com.bugsnag.android.internal.dag.RunnableProvider
            public final SessionStore invoke() {
                StorageModule storageModule = this.this$0;
                return new SessionStore(storageModule.bugsnagDir.get(), storageModule.immutableConfig.maxPersistedSessions, storageModule.immutableConfig.apiKey, storageModule.immutableConfig.logger);
            }
        };
        backgroundTaskService.execute(taskType, r8);
        this.sessionStore = r8;
        ?? r9 = new RunnableProvider<LastRunInfo>() { // from class: com.bugsnag.android.StorageModule$special$$inlined$map$bugsnag_android_core_release$2
            @Override // com.bugsnag.android.internal.dag.RunnableProvider
            public final LastRunInfo invoke() {
                LastRunInfo lastRunInfoLoadImpl;
                LastRunInfoStore lastRunInfoStore = get();
                ReentrantReadWriteLock.ReadLock lock = lastRunInfoStore.lock.readLock();
                lock.lock();
                try {
                    lastRunInfoLoadImpl = lastRunInfoStore.loadImpl();
                } catch (Throwable th) {
                    try {
                        lastRunInfoStore.logger.w("Unexpectedly failed to load LastRunInfo.", th);
                        lastRunInfoLoadImpl = null;
                    } catch (Throwable th2) {
                        lock.unlock();
                        throw th2;
                    }
                }
                lock.unlock();
                lastRunInfoStore.persist(new LastRunInfo(0, false, false));
                return lastRunInfoLoadImpl;
            }
        };
        backgroundTaskService.execute(taskType, r9);
        this.lastRunInfo = r9;
    }
}

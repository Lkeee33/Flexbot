package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.compose.foundation.text.TextLinkScope$$ExternalSyntheticLambda12;
import com.facebook.react.modules.debug.DevMenuModule$$ExternalSyntheticLambda0;
import com.google.android.datatransport.TransportFactory;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.gms.tasks.zzw;
import com.google.firebase.FirebaseApp;
import com.google.firebase.events.EventHandler;
import com.google.firebase.events.Subscriber;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.internal.DataCollectionConfigStorage;
import com.google.firebase.platforminfo.UserAgentPublisher;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes14.dex */
public class FirebaseMessaging {
    private static final String EXTRA_DUMMY_P_INTENT = "app";
    static final String GMS_PACKAGE = "com.google.android.gms";

    @Deprecated
    public static final String INSTANCE_ID_SCOPE = "FCM";
    private static final long MAX_DELAY_SEC = TimeUnit.HOURS.toSeconds(8);
    private static final long MIN_DELAY_SEC = 30;
    private static final String SEND_INTENT_ACTION = "com.google.android.gcm.intent.SEND";
    private static final String SUBTYPE_DEFAULT = "";
    static final String TAG = "FirebaseMessaging";

    @GuardedBy("FirebaseMessaging.class")
    private static Store store;

    @GuardedBy("FirebaseMessaging.class")
    @VisibleForTesting
    static ScheduledExecutorService syncExecutor;

    @Nullable
    @SuppressLint({"FirebaseUnknownNullness"})
    @VisibleForTesting
    static TransportFactory transportFactory;
    public final AutoInit autoInit;
    public final Context context;
    public final Executor fileExecutor;
    public final FirebaseApp firebaseApp;
    public final FirebaseInstallationsApi fis;
    public final GmsRpc gmsRpc;

    @Nullable
    public final FirebaseInstanceIdInternal iid;
    public final ScheduledExecutorService initExecutor;
    public final Metadata metadata;
    public final RequestDeduplicator requestDeduplicator;

    @GuardedBy("this")
    public boolean syncScheduledOrRunning;
    public final ExecutorService taskExecutor;

    public class AutoInit {
        private static final String AUTO_INIT_PREF = "auto_init";
        private static final String FCM_PREFERENCES = "com.google.firebase.messaging";
        private static final String MANIFEST_METADATA_AUTO_INIT_ENABLED = "firebase_messaging_auto_init_enabled";

        @Nullable
        @GuardedBy("this")
        public Boolean autoInitEnabled;

        @GuardedBy("this")
        public boolean initialized;
        public final Subscriber subscriber;

        public AutoInit(Subscriber subscriber) {
            this.subscriber = subscriber;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [com.google.firebase.messaging.FirebaseMessaging$AutoInit$$ExternalSyntheticLambda0] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final synchronized boolean isEnabled() {
            boolean z2;
            boolean zBooleanValue;
            try {
                synchronized (this) {
                    try {
                        if (!this.initialized) {
                            Boolean enabled = readEnabled();
                            this.autoInitEnabled = enabled;
                            if (enabled == null) {
                                this.subscriber.subscribe(new EventHandler() { // from class: com.google.firebase.messaging.FirebaseMessaging$AutoInit$$ExternalSyntheticLambda0
                                    @Override // com.google.firebase.events.EventHandler
                                    public final void handle() {
                                        FirebaseMessaging.AutoInit autoInit = this.f$0;
                                        if (autoInit.isEnabled()) {
                                            FirebaseMessaging.this.startSyncIfNecessary();
                                        }
                                    }
                                });
                            }
                            this.initialized = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return zBooleanValue;
            } catch (Throwable th2) {
                throw th2;
            }
            Boolean bool = this.autoInitEnabled;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                FirebaseApp firebaseApp = FirebaseMessaging.this.firebaseApp;
                firebaseApp.checkNotDeleted();
                DataCollectionConfigStorage dataCollectionConfigStorage = firebaseApp.dataCollectionConfigStorage.get();
                synchronized (dataCollectionConfigStorage) {
                    z2 = dataCollectionConfigStorage.dataCollectionDefaultEnabled;
                }
                zBooleanValue = z2;
            }
            return zBooleanValue;
        }

        @Nullable
        public final Boolean readEnabled() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            FirebaseApp firebaseApp = FirebaseMessaging.this.firebaseApp;
            firebaseApp.checkNotDeleted();
            Context context = firebaseApp.applicationContext;
            SharedPreferences sharedPreferences = context.getSharedPreferences(FCM_PREFERENCES, 0);
            if (sharedPreferences.contains(AUTO_INIT_PREF)) {
                return Boolean.valueOf(sharedPreferences.getBoolean(AUTO_INIT_PREF, false));
            }
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey(MANIFEST_METADATA_AUTO_INIT_ENABLED)) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean(MANIFEST_METADATA_AUTO_INIT_ENABLED));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
    }

    public static Task $r8$lambda$iYz0ZfMWZsQuwME2NEL9R0ImLwk(FirebaseMessaging firebaseMessaging, String str, Store.Token token, String str2) {
        Store store2 = getStore(firebaseMessaging.context);
        FirebaseApp firebaseApp = firebaseMessaging.firebaseApp;
        firebaseApp.checkNotDeleted();
        String persistenceKey = FirebaseApp.DEFAULT_APP_NAME.equals(firebaseApp.name) ? "" : firebaseApp.getPersistenceKey();
        String appVersionCode = firebaseMessaging.metadata.getAppVersionCode();
        synchronized (store2) {
            String strEncode = Store.Token.encode(str2, appVersionCode, System.currentTimeMillis());
            if (strEncode != null) {
                SharedPreferences.Editor editorEdit = store2.store.edit();
                editorEdit.putString(persistenceKey + "|T|" + str + "|*", strEncode);
                editorEdit.commit();
            }
        }
        if (token == null || !str2.equals(token.token)) {
            FirebaseApp firebaseApp2 = firebaseMessaging.firebaseApp;
            firebaseApp2.checkNotDeleted();
            if (FirebaseApp.DEFAULT_APP_NAME.equals(firebaseApp2.name)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    firebaseApp2.checkNotDeleted();
                }
                Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
                intent.putExtra("token", str2);
                new FcmBroadcastProcessor(firebaseMessaging.context).process(intent);
            }
        }
        return Tasks.forResult(str2);
    }

    public FirebaseMessaging() {
        throw null;
    }

    public FirebaseMessaging(FirebaseApp firebaseApp, @Nullable FirebaseInstanceIdInternal firebaseInstanceIdInternal, Provider<UserAgentPublisher> provider, Provider<HeartBeatInfo> provider2, FirebaseInstallationsApi firebaseInstallationsApi, @Nullable TransportFactory transportFactory2, Subscriber subscriber) {
        firebaseApp.checkNotDeleted();
        Context context = firebaseApp.applicationContext;
        Metadata metadata = new Metadata(context);
        GmsRpc gmsRpc = new GmsRpc(firebaseApp, metadata, provider, provider2, firebaseInstallationsApi);
        ExecutorService executorServiceNewTaskExecutor = FcmExecutors.newTaskExecutor();
        ScheduledExecutorService scheduledExecutorServiceNewInitExecutor = FcmExecutors.newInitExecutor();
        Executor executorNewFileIOExecutor = FcmExecutors.newFileIOExecutor();
        this.syncScheduledOrRunning = false;
        transportFactory = transportFactory2;
        this.firebaseApp = firebaseApp;
        this.iid = firebaseInstanceIdInternal;
        this.fis = firebaseInstallationsApi;
        this.autoInit = new AutoInit(subscriber);
        firebaseApp.checkNotDeleted();
        this.context = context;
        FcmLifecycleCallbacks fcmLifecycleCallbacks = new FcmLifecycleCallbacks();
        this.metadata = metadata;
        this.taskExecutor = executorServiceNewTaskExecutor;
        this.gmsRpc = gmsRpc;
        this.requestDeduplicator = new RequestDeduplicator(executorServiceNewTaskExecutor);
        this.initExecutor = scheduledExecutorServiceNewInitExecutor;
        this.fileExecutor = executorNewFileIOExecutor;
        firebaseApp.checkNotDeleted();
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(fcmLifecycleCallbacks);
        } else {
            Log.w("FirebaseMessaging", "Context " + context + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (firebaseInstanceIdInternal != null) {
            firebaseInstanceIdInternal.addNewTokenListener();
        }
        scheduledExecutorServiceNewInitExecutor.execute(new DevMenuModule$$ExternalSyntheticLambda0(this, 2));
        TopicsSubscriber.createInstance(this, metadata, gmsRpc, context, FcmExecutors.newTopicsSyncExecutor()).addOnSuccessListener(scheduledExecutorServiceNewInitExecutor, new FirebaseMessaging$$ExternalSyntheticLambda1(this));
        scheduledExecutorServiceNewInitExecutor.execute(new FirebaseMessaging$$ExternalSyntheticLambda2(this, 0));
    }

    @VisibleForTesting
    public static synchronized void clearStoreForTest() {
        store = null;
    }

    public static void clearTransportFactoryForTest() {
        transportFactory = null;
    }

    @SuppressLint({"ThreadPoolCreation"})
    public static void enqueueTaskWithDelaySeconds(long j2, Runnable runnable) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (syncExecutor == null) {
                    syncExecutor = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("TAG"));
                }
                syncExecutor.schedule(runnable, j2, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public static synchronized FirebaseMessaging getInstance() {
        return getInstance(FirebaseApp.getInstance());
    }

    @NonNull
    @Keep
    public static synchronized FirebaseMessaging getInstance(@NonNull FirebaseApp firebaseApp) {
        FirebaseMessaging firebaseMessaging;
        firebaseApp.checkNotDeleted();
        firebaseMessaging = (FirebaseMessaging) firebaseApp.componentRuntime.get(FirebaseMessaging.class);
        Preconditions.checkNotNull(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    @NonNull
    private static synchronized Store getStore(Context context) {
        try {
            if (store == null) {
                store = new Store(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return store;
    }

    @Nullable
    public static TransportFactory getTransportFactory() {
        return transportFactory;
    }

    private static Task lambda$subscribeToTopic$7(String str, TopicsSubscriber topicsSubscriber) throws Exception {
        topicsSubscriber.getClass();
        zzw zzwVarScheduleTopicOperation = topicsSubscriber.scheduleTopicOperation(TopicOperation.subscribe(str));
        topicsSubscriber.startTopicsSyncIfNecessary();
        return zzwVarScheduleTopicOperation;
    }

    private static Task lambda$unsubscribeFromTopic$8(String str, TopicsSubscriber topicsSubscriber) throws Exception {
        topicsSubscriber.getClass();
        zzw zzwVarScheduleTopicOperation = topicsSubscriber.scheduleTopicOperation(TopicOperation.unsubscribe(str));
        topicsSubscriber.startTopicsSyncIfNecessary();
        return zzwVarScheduleTopicOperation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String blockingGetToken() throws IOException {
        Task taskContinueWithTask;
        FirebaseInstanceIdInternal firebaseInstanceIdInternal = this.iid;
        if (firebaseInstanceIdInternal != null) {
            try {
                return (String) Tasks.await(firebaseInstanceIdInternal.getTokenTask());
            } catch (InterruptedException | ExecutionException e2) {
                throw new IOException(e2);
            }
        }
        final Store.Token tokenWithoutTriggeringSync = getTokenWithoutTriggeringSync();
        if (tokenWithoutTriggeringSync != null && !tokenWithoutTriggeringSync.needsRefresh(this.metadata.getAppVersionCode())) {
            return tokenWithoutTriggeringSync.token;
        }
        final String defaultSenderId = Metadata.getDefaultSenderId(this.firebaseApp);
        RequestDeduplicator requestDeduplicator = this.requestDeduplicator;
        synchronized (requestDeduplicator) {
            taskContinueWithTask = (Task) requestDeduplicator.getTokenRequests.get(defaultSenderId);
            if (taskContinueWithTask != null) {
                Log.isLoggable("FirebaseMessaging", 3);
            } else {
                Log.isLoggable("FirebaseMessaging", 3);
                GmsRpc gmsRpc = this.gmsRpc;
                taskContinueWithTask = gmsRpc.extractResponseWhenComplete(gmsRpc.startRpc(Metadata.getDefaultSenderId(gmsRpc.f3331app), "*", new Bundle())).onSuccessTask(this.fileExecutor, new SuccessContinuation() { // from class: com.google.firebase.messaging.FirebaseMessaging$$ExternalSyntheticLambda4
                    @Override // com.google.android.gms.tasks.SuccessContinuation
                    public final Task then(Object obj) {
                        return FirebaseMessaging.$r8$lambda$iYz0ZfMWZsQuwME2NEL9R0ImLwk(this.f$0, defaultSenderId, tokenWithoutTriggeringSync, (String) obj);
                    }
                }).continueWithTask(requestDeduplicator.executor, new TextLinkScope$$ExternalSyntheticLambda12(requestDeduplicator, defaultSenderId));
                requestDeduplicator.getTokenRequests.put(defaultSenderId, taskContinueWithTask);
            }
        }
        try {
            return (String) Tasks.await(taskContinueWithTask);
        } catch (InterruptedException | ExecutionException e3) {
            throw new IOException(e3);
        }
    }

    @NonNull
    public final Task<String> getToken() {
        FirebaseInstanceIdInternal firebaseInstanceIdInternal = this.iid;
        if (firebaseInstanceIdInternal != null) {
            return firebaseInstanceIdInternal.getTokenTask();
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.initExecutor.execute(new FirebaseMessaging$$ExternalSyntheticLambda3(0, this, taskCompletionSource));
        return taskCompletionSource.zza;
    }

    @Nullable
    @VisibleForTesting
    public final Store.Token getTokenWithoutTriggeringSync() {
        Store.Token token;
        Store store2 = getStore(this.context);
        FirebaseApp firebaseApp = this.firebaseApp;
        firebaseApp.checkNotDeleted();
        String persistenceKey = FirebaseApp.DEFAULT_APP_NAME.equals(firebaseApp.name) ? "" : firebaseApp.getPersistenceKey();
        String defaultSenderId = Metadata.getDefaultSenderId(this.firebaseApp);
        synchronized (store2) {
            token = Store.Token.parse(store2.store.getString(persistenceKey + "|T|" + defaultSenderId + "|*", null));
        }
        return token;
    }

    public final void startSyncIfNecessary() {
        FirebaseInstanceIdInternal firebaseInstanceIdInternal = this.iid;
        if (firebaseInstanceIdInternal != null) {
            firebaseInstanceIdInternal.getToken();
            return;
        }
        Store.Token tokenWithoutTriggeringSync = getTokenWithoutTriggeringSync();
        if (tokenWithoutTriggeringSync == null || tokenWithoutTriggeringSync.needsRefresh(this.metadata.getAppVersionCode())) {
            synchronized (this) {
                if (!this.syncScheduledOrRunning) {
                    syncWithDelaySecondsInternal(0L);
                }
            }
        }
    }

    public final synchronized void syncWithDelaySecondsInternal(long j2) {
        enqueueTaskWithDelaySeconds(j2, new SyncTask(this, Math.min(Math.max(MIN_DELAY_SEC, 2 * j2), MAX_DELAY_SEC)));
        this.syncScheduledOrRunning = true;
    }
}

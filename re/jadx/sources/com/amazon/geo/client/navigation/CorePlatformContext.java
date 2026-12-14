package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class CorePlatformContext {

    public static final class CppProxy extends CorePlatformContext {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private CppProxy(long j2) {
            if (j2 == 0) {
                throw new RuntimeException("nativeRef is zero");
            }
            this.nativeRef = j2;
            NativeObjectManager.register(this, j2);
        }

        public static native void nativeDestroy(long j2);

        private native AuthProvider native_getAuthProvider(long j2);

        private native String native_getCacheDirectory(long j2);

        private native TargetEnvironment native_getEnvironment(long j2);

        private native String native_getExternalDirectory(long j2);

        private native FeatureTreatmentProvider native_getFeatureTreatmentProvider(long j2);

        private native Http native_getHttpClient(long j2);

        private native MessageBusAdapter native_getMessageBusAdapter(long j2);

        private native NavConfigManager native_getNavConfigManager(long j2);

        private native NetworkChangeListenersHolder native_getNetworkChangeListenersHolder(long j2);

        private native MapsRemoteConfigProvider native_getRemoteConfigProvider(long j2);

        private native TaskScheduler native_getTaskScheduler(long j2);

        private native Timer native_getTimer(long j2);

        private native UUID native_getUUIDGenerator(long j2);

        private native void native_setAuthProvider(long j2, AuthProvider authProvider);

        private native void native_setEnvironment(long j2, TargetEnvironment targetEnvironment);

        @Override // com.amazon.geo.client.navigation.CorePlatformContext
        public AuthProvider getAuthProvider() {
            return native_getAuthProvider(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.CorePlatformContext
        public String getCacheDirectory() {
            return native_getCacheDirectory(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.CorePlatformContext
        public TargetEnvironment getEnvironment() {
            return native_getEnvironment(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.CorePlatformContext
        public String getExternalDirectory() {
            return native_getExternalDirectory(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.CorePlatformContext
        public FeatureTreatmentProvider getFeatureTreatmentProvider() {
            return native_getFeatureTreatmentProvider(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.CorePlatformContext
        public Http getHttpClient() {
            return native_getHttpClient(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.CorePlatformContext
        public MessageBusAdapter getMessageBusAdapter() {
            return native_getMessageBusAdapter(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.CorePlatformContext
        public NavConfigManager getNavConfigManager() {
            return native_getNavConfigManager(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.CorePlatformContext
        public NetworkChangeListenersHolder getNetworkChangeListenersHolder() {
            return native_getNetworkChangeListenersHolder(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.CorePlatformContext
        public MapsRemoteConfigProvider getRemoteConfigProvider() {
            return native_getRemoteConfigProvider(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.CorePlatformContext
        public TaskScheduler getTaskScheduler() {
            return native_getTaskScheduler(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.CorePlatformContext
        public Timer getTimer() {
            return native_getTimer(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.CorePlatformContext
        public UUID getUUIDGenerator() {
            return native_getUUIDGenerator(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.CorePlatformContext
        public void setAuthProvider(AuthProvider authProvider) {
            native_setAuthProvider(this.nativeRef, authProvider);
        }

        @Override // com.amazon.geo.client.navigation.CorePlatformContext
        public void setEnvironment(TargetEnvironment targetEnvironment) {
            native_setEnvironment(this.nativeRef, targetEnvironment);
        }
    }

    public static native CorePlatformContext createCorePlatformContext(Http http, Timer timer, UUID uuid, TaskScheduler taskScheduler, AuthProvider authProvider, MessageBusAdapter messageBusAdapter, NavConfigManager navConfigManager, NetworkChangeListenersHolder networkChangeListenersHolder, FeatureTreatmentProvider featureTreatmentProvider, MapsRemoteConfigProvider mapsRemoteConfigProvider, String str, String str2, TargetEnvironment targetEnvironment);

    public abstract AuthProvider getAuthProvider();

    public abstract String getCacheDirectory();

    public abstract TargetEnvironment getEnvironment();

    public abstract String getExternalDirectory();

    public abstract FeatureTreatmentProvider getFeatureTreatmentProvider();

    public abstract Http getHttpClient();

    public abstract MessageBusAdapter getMessageBusAdapter();

    public abstract NavConfigManager getNavConfigManager();

    public abstract NetworkChangeListenersHolder getNetworkChangeListenersHolder();

    public abstract MapsRemoteConfigProvider getRemoteConfigProvider();

    public abstract TaskScheduler getTaskScheduler();

    public abstract Timer getTimer();

    public abstract UUID getUUIDGenerator();

    public abstract void setAuthProvider(AuthProvider authProvider);

    public abstract void setEnvironment(TargetEnvironment targetEnvironment);
}

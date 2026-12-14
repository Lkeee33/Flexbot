package com.amazon.weblab.mobile;

import android.content.Context;
import com.amazon.weblab.ApplicationAttributes;
import com.amazon.weblab.WeblabClient;
import com.amazon.weblab.WeblabClientBehavior;
import com.amazon.weblab.mobile.metrics.ApplicationContextHolder;
import com.amazon.weblab.mobile.migrationhelper.TreatmentConversionHelper;
import com.amazon.weblab.mobile.migrationhelper.WeblabDynamicConfigurationProvider;
import com.amazon.weblab.mobile.model.CustomerInfo;
import com.amazon.weblab.mobile.model.MobileWeblabException;
import com.amazon.weblab.mobile.model.SessionInfo;
import com.amazon.weblab.mobile.service.MobileWeblabDomain;
import com.amazon.weblab.mobile.settings.IMobileWeblabClientAttributes;
import com.amazon.weblab.mobile.settings.IMobileWeblabRuntimeConfiguration;
import com.amazon.weblab.mobile.util.DelayedExecutorService;
import com.amazon.weblab.util.AmazonWeblabDomain;
import com.amazon.weblab.util.AmazonWeblabResult;
import com.amazon.weblab.util.AmazonWeblabTreatmentNoTriggerResult;
import com.google.common.util.concurrent.Futures;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Pair;

/* JADX INFO: loaded from: classes18.dex */
public class WeblabClientV2 implements IMobileWeblabRustCoreClient, IMobileWeblabClient {
    private static final Future<Boolean> STATIC_FUTURE_TRUE = Futures.immediateFuture(Boolean.TRUE);
    protected static final ConcurrentLinkedQueue<FutureTask<Boolean>> mUpdateFutures = new ConcurrentLinkedQueue<>();
    private final IMobileWeblabClientAttributes mClientAttributes;
    private final IMobileWeblabRuntimeConfiguration mConfiguration;
    private final CustomerInfo mCustomerInfo;
    private final ReentrantReadWriteLock mReadWriteLock;
    private SessionInfo mSessionInfo;
    private final DelayedExecutorService mTriggerExecutor = new DelayedExecutorService();
    private WeblabClientBehavior mWeblabClient;
    private WeblabTreatmentFlatbufferCache mWeblabTreatmentCache;
    private final WeblabDynamicConfigurationProvider weblabDynamicConfigurationProvider;

    public WeblabClientV2(WeblabClientBehavior weblabClientBehavior, IMobileWeblabClientAttributes iMobileWeblabClientAttributes, IMobileWeblabRuntimeConfiguration iMobileWeblabRuntimeConfiguration, String str, String str2, String str3, Context context, WeblabDynamicConfigurationProvider weblabDynamicConfigurationProvider) {
        this.mSessionInfo = new SessionInfo(str, str2);
        this.mCustomerInfo = new CustomerInfo(str3);
        this.mClientAttributes = iMobileWeblabClientAttributes;
        this.weblabDynamicConfigurationProvider = weblabDynamicConfigurationProvider;
        this.mConfiguration = iMobileWeblabRuntimeConfiguration;
        ApplicationContextHolder.setApplicationContext(context);
        this.mReadWriteLock = new ReentrantReadWriteLock(true);
        this.mWeblabClient = weblabClientBehavior;
        this.mWeblabTreatmentCache = new WeblabTreatmentFlatbufferCache(iMobileWeblabRuntimeConfiguration.getDirectory(), iMobileWeblabClientAttributes, this, weblabDynamicConfigurationProvider);
        if (iMobileWeblabRuntimeConfiguration.isLoadCacheAtInitEnabled()) {
            this.mWeblabTreatmentCache.loadTreatmentsFromFlatbuffer();
        }
    }

    public static WeblabClientV2 createClient(IMobileWeblabClientAttributes iMobileWeblabClientAttributes, IMobileWeblabRuntimeConfiguration iMobileWeblabRuntimeConfiguration, String str, String str2, String str3, Context context) {
        if (iMobileWeblabClientAttributes == null) {
            throw new IllegalArgumentException("clientAttr can't be null");
        }
        if (iMobileWeblabRuntimeConfiguration == null) {
            throw new IllegalArgumentException("config can't be null");
        }
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("sessionId can't be null nor empty");
        }
        if (str2 == null || str2.isEmpty()) {
            throw new IllegalArgumentException("marketplaceId can't be null nor empty");
        }
        if (context == null) {
            throw new IllegalArgumentException("context can't be null");
        }
        WeblabClientV2 weblabClientV2 = new WeblabClientV2(null, iMobileWeblabClientAttributes, iMobileWeblabRuntimeConfiguration, str, str2, str3, context, new WeblabDynamicConfigurationProvider(str2, str3, str));
        if (!iMobileWeblabRuntimeConfiguration.isDeferRustCoreEnabled()) {
            weblabClientV2.initRustCore();
            weblabClientV2.mTriggerExecutor.start();
        }
        return weblabClientV2;
    }

    private static AmazonWeblabDomain domainFor(MobileWeblabDomain mobileWeblabDomain) {
        if (mobileWeblabDomain == MobileWeblabDomain.PILOT) {
            return AmazonWeblabDomain.PILOT;
        }
        return mobileWeblabDomain == MobileWeblabDomain.PROD ? AmazonWeblabDomain.PROD : AmazonWeblabDomain.TEST;
    }

    private boolean hasSessionFlip(SessionInfo sessionInfo) {
        return !this.mSessionInfo.equals(sessionInfo);
    }

    public static void onClientUpdateCallback() {
        for (FutureTask<Boolean> futureTaskPoll = mUpdateFutures.poll(); futureTaskPoll != null; futureTaskPoll = mUpdateFutures.poll()) {
            futureTaskPoll.run();
        }
    }

    private void resetWeblabTreatmentCache() {
        this.mWeblabTreatmentCache = new WeblabTreatmentFlatbufferCache(this.mConfiguration.getDirectory(), this.mClientAttributes, this, this.weblabDynamicConfigurationProvider);
    }

    private void setSessionInfo(SessionInfo sessionInfo) {
        this.mReadWriteLock.writeLock().lock();
        try {
            if (hasSessionFlip(sessionInfo)) {
                this.mSessionInfo = sessionInfo;
            }
        } finally {
            this.mReadWriteLock.writeLock().unlock();
        }
    }

    @Override // com.amazon.weblab.mobile.IMobileWeblabClient
    public void addWeblab(String str, String str2) throws TooManyRegisteredWeblabsException, IllegalArgumentException {
        this.mClientAttributes.addWeblab(str, str2);
    }

    @Override // com.amazon.weblab.mobile.IMobileWeblabClient
    @Deprecated
    public Future<Boolean> cleanUpUnregisteredWeblabs() throws RejectedExecutionException {
        return STATIC_FUTURE_TRUE;
    }

    @Override // com.amazon.weblab.mobile.IMobileWeblabClient
    public String getDirectedId() {
        return this.mCustomerInfo.getDirectedId();
    }

    @Override // com.amazon.weblab.mobile.IMobileWeblabClient
    public IMobileWeblabClientAttributes getIMobileWeblabClientAttributes() {
        return this.mClientAttributes;
    }

    @Override // com.amazon.weblab.mobile.IMobileWeblabClient
    public IMobileWeblabRuntimeConfiguration getIMobileWeblabRuntimeConfiguration() {
        return this.mConfiguration;
    }

    public WeblabClientBehavior getInternalClient() {
        return this.mWeblabClient;
    }

    @Override // com.amazon.weblab.mobile.IMobileWeblabClient
    public String getMarketplace() {
        return this.mSessionInfo.getMarketplaceId();
    }

    @Override // com.amazon.weblab.mobile.IMobileWeblabClient
    public String getSession() {
        return this.mSessionInfo.getSessionId();
    }

    public DelayedExecutorService getTriggerExecutor() {
        return this.mTriggerExecutor;
    }

    @Override // com.amazon.weblab.mobile.IMobileWeblabClient
    public IMobileWeblab getWeblab(String str) throws IllegalStateException, IllegalArgumentException {
        if (str == null) {
            throw new IllegalArgumentException("weblabName can't be null");
        }
        if (str.isEmpty()) {
            throw new IllegalArgumentException("weblabName can't be empty");
        }
        if (!this.mClientAttributes.hasWeblab(str)) {
            throw new IllegalStateException("No registered weblab for ".concat(str));
        }
        WeblabV2 cachedWeblab = this.mWeblabTreatmentCache.getCachedWeblab(str);
        if (cachedWeblab != null) {
            return cachedWeblab;
        }
        WeblabClientBehavior weblabClientBehavior = this.mWeblabClient;
        if (weblabClientBehavior == null) {
            return new WeblabV2(str, new Pair(null, new AmazonWeblabTreatmentNoTriggerResult(new AmazonWeblabResult(true, "Rust core not initialized", -1), -1, null)), this.mClientAttributes.getWeblabTreatment(str), this);
        }
        WeblabV2 weblabV2 = new WeblabV2(str, weblabClientBehavior.getTreatmentNoTrigger(str), this.mClientAttributes.getWeblabTreatment(str), this);
        this.mWeblabTreatmentCache.addWeblabToCache(weblabV2);
        return weblabV2;
    }

    @Override // com.amazon.weblab.mobile.IMobileWeblabRustCoreClient
    public boolean initRustCore() {
        return initRustCoreInternal();
    }

    public synchronized boolean initRustCoreInternal() {
        if (this.mWeblabClient != null) {
            return true;
        }
        try {
            WeblabClient weblabClient = new WeblabClient(new ApplicationAttributes(this.mClientAttributes.getApplicationName(), this.mClientAttributes.getApplicationVersion(), this.mClientAttributes.getOSName().name(), this.mClientAttributes.getOSVersion(), this.mClientAttributes.getIdentifier()), domainFor(this.mClientAttributes.getDomain()), this.mConfiguration.getDirectory(), ApplicationContextHolder.getApplicationContext(), this.weblabDynamicConfigurationProvider);
            this.mWeblabClient = weblabClient;
            weblabClient.addSubscriber(new WeblabClientV2$$ExternalSyntheticLambda1(this, 0));
            this.mWeblabClient.addSubscriber(new WeblabClientV2$$ExternalSyntheticLambda2());
            this.mTriggerExecutor.start();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.amazon.weblab.mobile.IMobileWeblabClient
    public boolean isWeblabLocked(String str) {
        WeblabClientBehavior weblabClientBehavior;
        if (str == null || str.isEmpty() || (weblabClientBehavior = this.mWeblabClient) == null) {
            return false;
        }
        return weblabClientBehavior.hasLocalOverride(str).getHasLocalOverride();
    }

    @Override // com.amazon.weblab.mobile.IMobileWeblabClient
    public void lockWeblab(String str, String str2) throws IllegalStateException, IllegalArgumentException {
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty() || this.mWeblabClient == null) {
            return;
        }
        int iNumericTreatment = TreatmentConversionHelper.numericTreatment(str2);
        AmazonWeblabResult localOverride = this.mWeblabClient.setLocalOverride(str, iNumericTreatment);
        if (localOverride.getHasError()) {
            return;
        }
        this.mWeblabTreatmentCache.addWeblabToCache(new WeblabV2(str, new Pair(str2, new AmazonWeblabTreatmentNoTriggerResult(localOverride, iNumericTreatment, null)), this.mClientAttributes.getWeblabTreatment(str), this));
    }

    public synchronized void reCalculateTreatmentCache() {
        try {
            if (this.mWeblabClient != null) {
                for (String str : this.mWeblabTreatmentCache.getCachedWeblabs()) {
                    if (this.mClientAttributes.hasWeblab(str)) {
                        this.mWeblabTreatmentCache.addWeblabToCache(new WeblabV2(str, this.mWeblabClient.getTreatmentNoTrigger(str), this.mClientAttributes.getWeblabTreatment(str), this));
                    }
                }
                this.mWeblabTreatmentCache.flushCacheToDisk();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.amazon.weblab.mobile.IMobileWeblabClient
    public void setDirectedId(String str) {
        if (Objects.equals(getDirectedId(), str)) {
            return;
        }
        this.mCustomerInfo.setDirectedId(str);
        this.weblabDynamicConfigurationProvider.setCurrentDirectedId(str);
        resetWeblabTreatmentCache();
    }

    @Override // com.amazon.weblab.mobile.IMobileWeblabClient
    public void setMarketplaceId(String str) throws IllegalArgumentException {
        if (str.equals(getMarketplace())) {
            return;
        }
        setSessionInfo(new SessionInfo(this.mSessionInfo.getSessionId(), str));
        this.weblabDynamicConfigurationProvider.setCurrentMarketplaceId(str);
        resetWeblabTreatmentCache();
    }

    @Override // com.amazon.weblab.mobile.IMobileWeblabClient
    public void setSessionAndMarketplaceId(String str, String str2) throws IllegalArgumentException {
        if (str.equals(getSession()) && str2.equals(getMarketplace())) {
            return;
        }
        setSessionInfo(new SessionInfo(str, str2));
        this.weblabDynamicConfigurationProvider.setCurrentSessionId(str);
        this.weblabDynamicConfigurationProvider.setCurrentMarketplaceId(str2);
        resetWeblabTreatmentCache();
    }

    @Override // com.amazon.weblab.mobile.IMobileWeblabClient
    public void setSessionId(String str) throws IllegalArgumentException {
        if (str.equals(getSession())) {
            return;
        }
        setSessionInfo(new SessionInfo(str, this.mSessionInfo.getMarketplaceId()));
        this.weblabDynamicConfigurationProvider.setCurrentSessionId(str);
        resetWeblabTreatmentCache();
    }

    @Override // com.amazon.weblab.mobile.IMobileWeblabClient
    public void unlockWeblab(String str) {
        WeblabClientBehavior weblabClientBehavior;
        if (str == null || str.isEmpty() || (weblabClientBehavior = this.mWeblabClient) == null || weblabClientBehavior.removeLocalOverride(str).getHasError()) {
            return;
        }
        this.mWeblabTreatmentCache.addWeblabToCache(new WeblabV2(str, this.mWeblabClient.getTreatmentNoTrigger(str), this.mClientAttributes.getWeblabTreatment(str), this));
    }

    @Override // com.amazon.weblab.mobile.IMobileWeblabClient
    @Deprecated
    public boolean update() throws MobileWeblabException {
        return true;
    }

    @Override // com.amazon.weblab.mobile.IMobileWeblabClient
    @Deprecated
    public Future<Boolean> updateAsync() throws RejectedExecutionException {
        FutureTask<Boolean> futureTask = new FutureTask<>(new WeblabClientV2$$ExternalSyntheticLambda0());
        mUpdateFutures.add(futureTask);
        return futureTask;
    }
}

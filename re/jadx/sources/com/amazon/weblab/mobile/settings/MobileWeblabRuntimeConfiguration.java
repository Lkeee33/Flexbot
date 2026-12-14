package com.amazon.weblab.mobile.settings;

import com.amazon.weblab.mobile.repository.RepositoryType;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes18.dex */
public final class MobileWeblabRuntimeConfiguration implements IMobileWeblabRuntimeConfiguration, ICacheConfiguration {
    private static final boolean DEFAULT_CLEAN_UP_AT_INIT = false;
    private static final boolean DEFAULT_DEFER_RUST_CORE_INIT = false;
    private static final boolean DEFAULT_LOAD_CACHE_AT_INIT = false;
    private static final int DEFAULT_MAX_THREADS = 4;
    private static final int DEFAULT_RETRIES = 1;
    private static final boolean DEFAULT_UPDATE_AT_INIT = true;
    private static final int MAX_NUMBER_OF_RETRIES = 10;
    private static final int MAX_NUMBER_OF_THREADS = 10;
    private boolean mCleanUpAtInit;
    private boolean mDeferRustCoreInit;
    private String mDirectory;
    private MobileWeblabServiceEndpoint mEndpoint;
    private boolean mLoadCacheAtInit;
    private int mMaxDegree;
    private RepositoryType mRepositoryType;
    private int mRetries;
    private Interval mTtl;
    private boolean mUpdateAtInit;
    private MobileWeblabCachePolicyType mUpdatePolicy;
    private static final Interval DEFAULT_TTL = new Interval(1440, TimeUnit.MINUTES);
    private static final MobileWeblabCachePolicyType DEFAULT_CACHE_POLICY = MobileWeblabCachePolicyType.AUTO;
    private static final MobileWeblabServiceEndpoint DEFAULT_ENDPOINT = MobileWeblabServiceEndpoint.PROD;
    private static final RepositoryType DEFAULT_REPOSITORY_TYPE = RepositoryType.FILE;

    private MobileWeblabRuntimeConfiguration(Interval interval, int i2, int i3, MobileWeblabCachePolicyType mobileWeblabCachePolicyType, MobileWeblabServiceEndpoint mobileWeblabServiceEndpoint, boolean z2, boolean z3, RepositoryType repositoryType, String str, boolean z4, boolean z5) {
        this.mTtl = interval;
        this.mRetries = i2;
        this.mMaxDegree = i3;
        this.mUpdatePolicy = mobileWeblabCachePolicyType;
        this.mEndpoint = mobileWeblabServiceEndpoint;
        this.mCleanUpAtInit = z2;
        this.mUpdateAtInit = z3;
        this.mRepositoryType = repositoryType;
        this.mDeferRustCoreInit = z4;
        this.mLoadCacheAtInit = z5;
        setDirectory(str);
    }

    public MobileWeblabRuntimeConfiguration(MobileWeblabRuntimeConfiguration mobileWeblabRuntimeConfiguration) {
        this(mobileWeblabRuntimeConfiguration.mTtl, mobileWeblabRuntimeConfiguration.mRetries, mobileWeblabRuntimeConfiguration.mMaxDegree, mobileWeblabRuntimeConfiguration.mUpdatePolicy, mobileWeblabRuntimeConfiguration.mEndpoint, mobileWeblabRuntimeConfiguration.mCleanUpAtInit, mobileWeblabRuntimeConfiguration.mUpdateAtInit, mobileWeblabRuntimeConfiguration.getRepositoryType(), mobileWeblabRuntimeConfiguration.mDirectory, mobileWeblabRuntimeConfiguration.mDeferRustCoreInit, mobileWeblabRuntimeConfiguration.mLoadCacheAtInit);
    }

    public MobileWeblabRuntimeConfiguration(String str) {
        this(DEFAULT_TTL, 1, 4, DEFAULT_CACHE_POLICY, DEFAULT_ENDPOINT, false, true, DEFAULT_REPOSITORY_TYPE, str, false, false);
    }

    public boolean equals(Object obj) {
        if (obj instanceof MobileWeblabRuntimeConfiguration) {
            MobileWeblabRuntimeConfiguration mobileWeblabRuntimeConfiguration = (MobileWeblabRuntimeConfiguration) obj;
            if (mobileWeblabRuntimeConfiguration.mDirectory.equals(this.mDirectory) && mobileWeblabRuntimeConfiguration.mEndpoint.equals(this.mEndpoint) && mobileWeblabRuntimeConfiguration.mMaxDegree == this.mMaxDegree && mobileWeblabRuntimeConfiguration.mRetries == this.mRetries && mobileWeblabRuntimeConfiguration.mTtl.equals(this.mTtl) && mobileWeblabRuntimeConfiguration.mUpdatePolicy.equals(this.mUpdatePolicy) && mobileWeblabRuntimeConfiguration.mCleanUpAtInit == this.mCleanUpAtInit && mobileWeblabRuntimeConfiguration.mUpdateAtInit == this.mUpdateAtInit && mobileWeblabRuntimeConfiguration.mRepositoryType == this.mRepositoryType) {
                return true;
            }
        }
        return false;
    }

    @Override // com.amazon.weblab.mobile.settings.IMobileWeblabRuntimeConfiguration
    public MobileWeblabCachePolicyType getCachePolicy() {
        return this.mUpdatePolicy;
    }

    @Override // com.amazon.weblab.mobile.settings.IMobileWeblabRuntimeConfiguration
    public String getDirectory() {
        return this.mDirectory;
    }

    @Override // com.amazon.weblab.mobile.settings.IMobileWeblabRuntimeConfiguration
    public MobileWeblabServiceEndpoint getEndpoint() {
        return this.mEndpoint;
    }

    @Override // com.amazon.weblab.mobile.settings.IMobileWeblabRuntimeConfiguration
    public int getMaxDegreeOfParallelism() {
        return this.mMaxDegree;
    }

    @Override // com.amazon.weblab.mobile.settings.IMobileWeblabRuntimeConfiguration
    public int getNetworkRetries() {
        return this.mRetries;
    }

    @Override // com.amazon.weblab.mobile.settings.ICacheConfiguration
    public RepositoryType getRepositoryType() {
        return this.mRepositoryType;
    }

    @Override // com.amazon.weblab.mobile.settings.IMobileWeblabRuntimeConfiguration
    public Interval getTtl() {
        return this.mTtl;
    }

    public int hashCode() {
        int i2 = ((this.mCleanUpAtInit ? 1231 : 1237) + 31) * 31;
        String str = this.mDirectory;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        MobileWeblabServiceEndpoint mobileWeblabServiceEndpoint = this.mEndpoint;
        int iHashCode2 = (((((iHashCode + (mobileWeblabServiceEndpoint == null ? 0 : mobileWeblabServiceEndpoint.hashCode())) * 31) + this.mMaxDegree) * 31) + this.mRetries) * 31;
        Interval interval = this.mTtl;
        int iHashCode3 = (((iHashCode2 + (interval == null ? 0 : interval.hashCode())) * 31) + (this.mUpdateAtInit ? 1231 : 1237)) * 31;
        MobileWeblabCachePolicyType mobileWeblabCachePolicyType = this.mUpdatePolicy;
        return iHashCode3 + (mobileWeblabCachePolicyType != null ? mobileWeblabCachePolicyType.hashCode() : 0);
    }

    @Override // com.amazon.weblab.mobile.settings.IMobileWeblabRuntimeConfiguration
    public boolean isCleanUpAtInitEnabled() {
        return this.mCleanUpAtInit;
    }

    @Override // com.amazon.weblab.mobile.settings.IMobileWeblabRuntimeConfiguration
    public boolean isDeferRustCoreEnabled() {
        return this.mDeferRustCoreInit;
    }

    @Override // com.amazon.weblab.mobile.settings.IMobileWeblabRuntimeConfiguration
    public boolean isLoadCacheAtInitEnabled() {
        return this.mDeferRustCoreInit || this.mLoadCacheAtInit;
    }

    @Override // com.amazon.weblab.mobile.settings.IMobileWeblabRuntimeConfiguration
    public boolean isUpdateAtInitEnabled() {
        return this.mUpdateAtInit;
    }

    public void setCachePolicy(MobileWeblabCachePolicyType mobileWeblabCachePolicyType) throws IllegalArgumentException {
        if (mobileWeblabCachePolicyType == null) {
            throw new IllegalArgumentException("updatePolicy can't be null");
        }
        this.mUpdatePolicy = mobileWeblabCachePolicyType;
    }

    public void setCleanUpAtInitEnabled(boolean z2) {
        this.mCleanUpAtInit = z2;
    }

    public void setDeferRustCoreInit(boolean z2) {
        this.mDeferRustCoreInit = z2;
    }

    public void setDirectory(String str) throws IllegalArgumentException {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("directory cannot be null or empty");
        }
        File file = new File(str);
        if (!file.exists()) {
            throw new IllegalArgumentException(str.concat(" doesn't exist"));
        }
        if (!file.isDirectory()) {
            throw new IllegalArgumentException(str.concat(" is not a directory"));
        }
        if (!file.canRead() || !file.canWrite()) {
            throw new IllegalArgumentException("Application needs read and write access to ".concat(str));
        }
        this.mDirectory = str;
    }

    public void setEndpoint(MobileWeblabServiceEndpoint mobileWeblabServiceEndpoint) {
        if (mobileWeblabServiceEndpoint == null) {
            throw new IllegalArgumentException("endpoint cannot be null.");
        }
        this.mEndpoint = mobileWeblabServiceEndpoint;
    }

    public void setLoadCacheAtInit(boolean z2) {
        this.mLoadCacheAtInit = z2;
    }

    public void setMaxDegreeOfParallelism(int i2) throws IllegalArgumentException {
        if (i2 > 10) {
            throw new IllegalArgumentException("max degree can't be greater than 10");
        }
        if (i2 < 1) {
            throw new IllegalArgumentException("max must be greater than 0");
        }
        this.mMaxDegree = i2;
    }

    public void setNetworkRetries(int i2) throws IllegalArgumentException {
        if (i2 < 0) {
            throw new IllegalArgumentException("networkRetries must be greater than or equal to 0");
        }
        if (i2 > 10) {
            throw new IllegalArgumentException("networkRetries can't be greater than 10");
        }
        this.mRetries = i2;
    }

    @Override // com.amazon.weblab.mobile.settings.ICacheConfiguration
    public void setRepositoryType(RepositoryType repositoryType) {
        this.mRepositoryType = repositoryType;
    }

    public void setTtl(Interval interval) throws IllegalArgumentException {
        if (interval == null) {
            throw new IllegalArgumentException("ttl can't be null");
        }
        this.mTtl = interval;
    }

    public void setUpdateAtInitEnabled(boolean z2) {
        this.mUpdateAtInit = z2;
    }
}

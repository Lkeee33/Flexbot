package com.amazon.weblab.mobile.service;

import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.weblab.mobile.settings.MobileWeblabServiceEndpoint;

/* JADX INFO: loaded from: classes18.dex */
public class BasePathProvider {
    private static final String BETA = "mobileweblab-dev-beta.corp.amazon.com/mwl";
    private static final String CN_GAMMA = "shm.amazon.cn/mwl";
    private static final String CN_PROD = "msh.amazon.cn/mwl";
    private static final String EU_GAMMA = "shm.amazon.co.uk/mwl";
    private static final String EU_PROD = "msh.amazon.co.uk/mwl";
    private static final String FE_GAMMA = "shm.amazon.co.jp/mwl";
    private static final String FE_PROD = "msh.amazon.co.jp/mwl";
    private static final String NA_GAMMA = "shm.amazon.com/mwl";
    private static final String NA_PROD = "msh.amazon.com/mwl";
    private Marketplaces mMarketplaces = new Marketplaces();

    /* JADX INFO: renamed from: com.amazon.weblab.mobile.service.BasePathProvider$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$weblab$mobile$settings$MobileWeblabServiceEndpoint;

        static {
            int[] iArr = new int[MobileWeblabServiceEndpoint.values().length];
            $SwitchMap$com$amazon$weblab$mobile$settings$MobileWeblabServiceEndpoint = iArr;
            try {
                iArr[MobileWeblabServiceEndpoint.PROD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$weblab$mobile$settings$MobileWeblabServiceEndpoint[MobileWeblabServiceEndpoint.GAMMA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazon$weblab$mobile$settings$MobileWeblabServiceEndpoint[MobileWeblabServiceEndpoint.BETA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum BasePath {
        NA(BasePathProvider.NA_PROD, BasePathProvider.NA_GAMMA, BasePathProvider.BETA),
        EU(BasePathProvider.EU_PROD, BasePathProvider.EU_GAMMA, BasePathProvider.BETA),
        FE(BasePathProvider.FE_PROD, BasePathProvider.FE_GAMMA, BasePathProvider.BETA),
        CN(BasePathProvider.CN_PROD, BasePathProvider.CN_GAMMA, BasePathProvider.BETA);

        private String mExternalGammaBasePath;
        private String mExternalProdBasePath;
        private String mInternalBetaBasePath;

        BasePath(String str, String str2, String str3) {
            this.mExternalProdBasePath = str;
            this.mExternalGammaBasePath = str2;
            this.mInternalBetaBasePath = str3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String getBasePath(MobileWeblabServiceEndpoint mobileWeblabServiceEndpoint) {
            int i2 = AnonymousClass1.$SwitchMap$com$amazon$weblab$mobile$settings$MobileWeblabServiceEndpoint[mobileWeblabServiceEndpoint.ordinal()];
            if (i2 == 1) {
                return this.mExternalProdBasePath;
            }
            if (i2 == 2) {
                return this.mExternalGammaBasePath;
            }
            if (i2 == 3) {
                return this.mInternalBetaBasePath;
            }
            throw new IllegalArgumentException(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(mobileWeblabServiceEndpoint.name(), " is not a supported endpoint."));
        }
    }

    private BasePath getBasePath(String str) {
        String region = this.mMarketplaces.getRegion(str);
        if (region != null) {
            return BasePath.valueOf(region);
        }
        throw new IllegalStateException("obfuscatedMarketplaceId is not supported.");
    }

    public String getBasePath(String str, MobileWeblabServiceEndpoint mobileWeblabServiceEndpoint) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("obfuscatedMarketplaceId cannot be null.");
        }
        if (mobileWeblabServiceEndpoint != null) {
            return getBasePath(str).getBasePath(mobileWeblabServiceEndpoint);
        }
        throw new IllegalArgumentException("endpointType cannot be null.");
    }

    public String getRegion(String str) {
        String region = this.mMarketplaces.getRegion(str);
        return region == null ? "xx" : region;
    }
}

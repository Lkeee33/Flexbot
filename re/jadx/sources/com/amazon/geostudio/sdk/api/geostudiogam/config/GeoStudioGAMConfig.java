package com.amazon.geostudio.sdk.api.geostudiogam.config;

import com.amazon.majixplatform.featureflag.FeatureFlaggingImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto.TakePhotoTaskHandlerContractKt;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeoStudioGAMConfig.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/geostudio/sdk/api/geostudiogam/config/GeoStudioGAMConfig;", "", "baseUrl", "", "<init>", "(Ljava/lang/String;)V", "getBaseUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GeoStudioGAMConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final GeoStudioGAMConfig DEFAULT;
    private static final GeoStudioGAMConfig GAMMA;
    private static final GeoStudioGAMConfig PROD;
    private final String baseUrl;

    /* JADX INFO: compiled from: GeoStudioGAMConfig.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/amazon/geostudio/sdk/api/geostudiogam/config/GeoStudioGAMConfig$Companion;", "", "<init>", "()V", FeatureFlaggingImpl.GAMMA_ENVIRONMENT, "Lcom/amazon/geostudio/sdk/api/geostudiogam/config/GeoStudioGAMConfig;", "getGAMMA", "()Lcom/amazon/geostudio/sdk/api/geostudiogam/config/GeoStudioGAMConfig;", "PROD", "getPROD", TakePhotoTaskHandlerContractKt.DEFAULT, "getDEFAULT", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GeoStudioGAMConfig getDEFAULT() {
            return GeoStudioGAMConfig.DEFAULT;
        }

        public final GeoStudioGAMConfig getGAMMA() {
            return GeoStudioGAMConfig.GAMMA;
        }

        public final GeoStudioGAMConfig getPROD() {
            return GeoStudioGAMConfig.PROD;
        }
    }

    static {
        GeoStudioGAMConfig geoStudioGAMConfig = new GeoStudioGAMConfig("https://api-gam.na-gamma.geostudio.last-mile.amazon.dev/api");
        GAMMA = geoStudioGAMConfig;
        PROD = new GeoStudioGAMConfig("https://api-gam.na.prod.geostudio.last-mile.amazon.dev/api");
        DEFAULT = geoStudioGAMConfig;
    }

    public GeoStudioGAMConfig(String baseUrl) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        this.baseUrl = baseUrl;
    }

    public static /* synthetic */ GeoStudioGAMConfig copy$default(GeoStudioGAMConfig geoStudioGAMConfig, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = geoStudioGAMConfig.baseUrl;
        }
        return geoStudioGAMConfig.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final GeoStudioGAMConfig copy(String baseUrl) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        return new GeoStudioGAMConfig(baseUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GeoStudioGAMConfig) && Intrinsics.areEqual(this.baseUrl, ((GeoStudioGAMConfig) other).baseUrl);
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public int hashCode() {
        return this.baseUrl.hashCode();
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("GeoStudioGAMConfig(baseUrl=", this.baseUrl, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

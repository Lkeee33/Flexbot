package com.amazon.geostudio.sdk.renderer;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import androidx.annotation.DrawableRes;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.internal.Constants;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: GeoStudioRendererConfig.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 *2\u00020\u0001:\u0001*BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J^\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010$J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010¨\u0006+"}, d2 = {"Lcom/amazon/geostudio/sdk/renderer/GeoStudioRendererConfig;", "", "baseUrl", "", "screenOrientation", "", "additionalTrustedOrigins", "", "minChromeVersion", "rendererType", "Lcom/amazon/geostudio/sdk/renderer/RendererType;", "splashDrawableId", "splashFileProviderAuthority", "<init>", "(Ljava/lang/String;ILjava/util/List;ILcom/amazon/geostudio/sdk/renderer/RendererType;Ljava/lang/Integer;Ljava/lang/String;)V", "getBaseUrl", "()Ljava/lang/String;", "getScreenOrientation", "()I", "getAdditionalTrustedOrigins", "()Ljava/util/List;", "getMinChromeVersion", "getRendererType", "()Lcom/amazon/geostudio/sdk/renderer/RendererType;", "getSplashDrawableId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSplashFileProviderAuthority", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;ILjava/util/List;ILcom/amazon/geostudio/sdk/renderer/RendererType;Ljava/lang/Integer;Ljava/lang/String;)Lcom/amazon/geostudio/sdk/renderer/GeoStudioRendererConfig;", "equals", "", "other", "hashCode", "toString", "Companion", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GeoStudioRendererConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int MIN_CHROME_VERSION = 72;
    private final List<String> additionalTrustedOrigins;
    private final String baseUrl;
    private final int minChromeVersion;
    private final RendererType rendererType;
    private final int screenOrientation;
    private final Integer splashDrawableId;
    private final String splashFileProviderAuthority;

    /* JADX INFO: compiled from: GeoStudioRendererConfig.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/geostudio/sdk/renderer/GeoStudioRendererConfig$Companion;", "", "<init>", "()V", "MIN_CHROME_VERSION", "", "validateHttpsUrl", "", Constants.URL_ENCODING, "", "fieldName", "validateOrigin", "origin", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void validateHttpsUrl(String url, String fieldName) {
            String host;
            try {
                URI uri = new URI(url);
                if (!Intrinsics.areEqual(uri.getScheme(), "https") || (host = uri.getHost()) == null || StringsKt__StringsKt.isBlank(host)) {
                    throw new IllegalArgumentException((fieldName + " must be a valid https URL").toString());
                }
                if (uri.getQuery() == null && uri.getFragment() == null) {
                    return;
                }
                throw new IllegalArgumentException((fieldName + " must not contain query parameters or a fragment").toString());
            } catch (URISyntaxException e2) {
                throw new IllegalArgumentException(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(fieldName, " must be a valid https URL"), e2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void validateOrigin(String origin, String fieldName) {
            String host;
            try {
                URI uri = new URI(origin);
                if (!Intrinsics.areEqual(uri.getScheme(), "https") || (host = uri.getHost()) == null || StringsKt__StringsKt.isBlank(host)) {
                    throw new IllegalArgumentException((fieldName + " must be a valid https origin").toString());
                }
                String path = uri.getPath();
                if (path == null || path.length() == 0 || Intrinsics.areEqual(uri.getPath(), "/")) {
                    if (uri.getQuery() == null && uri.getFragment() == null) {
                        return;
                    }
                }
                throw new IllegalArgumentException((fieldName + " must be an origin (scheme://host[:port]) without path, query, or fragment").toString());
            } catch (URISyntaxException e2) {
                throw new IllegalArgumentException(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(fieldName, " must be a valid https origin"), e2);
            }
        }
    }

    public GeoStudioRendererConfig(String baseUrl, int i2, List<String> additionalTrustedOrigins, int i3, RendererType rendererType, @DrawableRes Integer num, String str) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(additionalTrustedOrigins, "additionalTrustedOrigins");
        Intrinsics.checkNotNullParameter(rendererType, "rendererType");
        this.baseUrl = baseUrl;
        this.screenOrientation = i2;
        this.additionalTrustedOrigins = additionalTrustedOrigins;
        this.minChromeVersion = i3;
        this.rendererType = rendererType;
        this.splashDrawableId = num;
        this.splashFileProviderAuthority = str;
        INSTANCE.validateHttpsUrl(baseUrl, "baseUrl");
        Iterator<T> it = additionalTrustedOrigins.iterator();
        while (it.hasNext()) {
            INSTANCE.validateOrigin((String) it.next(), "additionalTrustedOrigins entry");
        }
    }

    public /* synthetic */ GeoStudioRendererConfig(String str, int i2, List list, int i3, RendererType rendererType, Integer num, String str2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i4 & 2) != 0 ? 1 : i2, (i4 & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i4 & 8) != 0 ? 72 : i3, (i4 & 16) != 0 ? RendererType.TWA : rendererType, (i4 & 32) != 0 ? null : num, (i4 & 64) != 0 ? null : str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GeoStudioRendererConfig copy$default(GeoStudioRendererConfig geoStudioRendererConfig, String str, int i2, List list, int i3, RendererType rendererType, Integer num, String str2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = geoStudioRendererConfig.baseUrl;
        }
        if ((i4 & 2) != 0) {
            i2 = geoStudioRendererConfig.screenOrientation;
        }
        if ((i4 & 4) != 0) {
            list = geoStudioRendererConfig.additionalTrustedOrigins;
        }
        if ((i4 & 8) != 0) {
            i3 = geoStudioRendererConfig.minChromeVersion;
        }
        if ((i4 & 16) != 0) {
            rendererType = geoStudioRendererConfig.rendererType;
        }
        if ((i4 & 32) != 0) {
            num = geoStudioRendererConfig.splashDrawableId;
        }
        if ((i4 & 64) != 0) {
            str2 = geoStudioRendererConfig.splashFileProviderAuthority;
        }
        Integer num2 = num;
        String str3 = str2;
        RendererType rendererType2 = rendererType;
        List list2 = list;
        return geoStudioRendererConfig.copy(str, i2, list2, i3, rendererType2, num2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getScreenOrientation() {
        return this.screenOrientation;
    }

    public final List<String> component3() {
        return this.additionalTrustedOrigins;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMinChromeVersion() {
        return this.minChromeVersion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RendererType getRendererType() {
        return this.rendererType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getSplashDrawableId() {
        return this.splashDrawableId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSplashFileProviderAuthority() {
        return this.splashFileProviderAuthority;
    }

    public final GeoStudioRendererConfig copy(String baseUrl, int screenOrientation, List<String> additionalTrustedOrigins, int minChromeVersion, RendererType rendererType, @DrawableRes Integer splashDrawableId, String splashFileProviderAuthority) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(additionalTrustedOrigins, "additionalTrustedOrigins");
        Intrinsics.checkNotNullParameter(rendererType, "rendererType");
        return new GeoStudioRendererConfig(baseUrl, screenOrientation, additionalTrustedOrigins, minChromeVersion, rendererType, splashDrawableId, splashFileProviderAuthority);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeoStudioRendererConfig)) {
            return false;
        }
        GeoStudioRendererConfig geoStudioRendererConfig = (GeoStudioRendererConfig) other;
        return Intrinsics.areEqual(this.baseUrl, geoStudioRendererConfig.baseUrl) && this.screenOrientation == geoStudioRendererConfig.screenOrientation && Intrinsics.areEqual(this.additionalTrustedOrigins, geoStudioRendererConfig.additionalTrustedOrigins) && this.minChromeVersion == geoStudioRendererConfig.minChromeVersion && this.rendererType == geoStudioRendererConfig.rendererType && Intrinsics.areEqual(this.splashDrawableId, geoStudioRendererConfig.splashDrawableId) && Intrinsics.areEqual(this.splashFileProviderAuthority, geoStudioRendererConfig.splashFileProviderAuthority);
    }

    public final List<String> getAdditionalTrustedOrigins() {
        return this.additionalTrustedOrigins;
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final int getMinChromeVersion() {
        return this.minChromeVersion;
    }

    public final RendererType getRendererType() {
        return this.rendererType;
    }

    public final int getScreenOrientation() {
        return this.screenOrientation;
    }

    public final Integer getSplashDrawableId() {
        return this.splashDrawableId;
    }

    public final String getSplashFileProviderAuthority() {
        return this.splashFileProviderAuthority;
    }

    public int hashCode() {
        int iHashCode = (this.rendererType.hashCode() + F$$ExternalSyntheticOutline0.m(this.minChromeVersion, B$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.screenOrientation, this.baseUrl.hashCode() * 31, 31), 31, this.additionalTrustedOrigins), 31)) * 31;
        Integer num = this.splashDrawableId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.splashFileProviderAuthority;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        String str = this.baseUrl;
        int i2 = this.screenOrientation;
        List<String> list = this.additionalTrustedOrigins;
        int i3 = this.minChromeVersion;
        RendererType rendererType = this.rendererType;
        Integer num = this.splashDrawableId;
        String str2 = this.splashFileProviderAuthority;
        StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "GeoStudioRendererConfig(baseUrl=", str, ", screenOrientation=", ", additionalTrustedOrigins=");
        sbM.append(list);
        sbM.append(", minChromeVersion=");
        sbM.append(i3);
        sbM.append(", rendererType=");
        sbM.append(rendererType);
        sbM.append(", splashDrawableId=");
        sbM.append(num);
        sbM.append(", splashFileProviderAuthority=");
        return G$$ExternalSyntheticOutline0.m(sbM, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

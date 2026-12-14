package com.amazon.rabbit.activityhub.network;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.motivation.download.imagecaching.CachedImageProvider;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DynamicContentUrlProviderImplementation.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/activityhub/network/DynamicContentUrlProviderImplementation;", "Lcom/amazon/rabbit/activityhub/network/DynamicContentUrlProvider;", "<init>", "()V", "baseUrl", "", "getBaseUrl", "()Ljava/lang/String;", "setBaseUrl", "(Ljava/lang/String;)V", "getImageUrl", "countryCode", "section", "imageName", "isCountrySpecific", "", "getAssetExtension", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class DynamicContentUrlProviderImplementation implements DynamicContentUrlProvider {
    public static final int $stable = 8;
    public String baseUrl;

    private final String getAssetExtension(String section) {
        int iHashCode = section.hashCode();
        if (iHashCode == -1658366172) {
            return !section.equals(ImageSections.ACHIEVEMENTS) ? "" : CachedImageProvider.IMAGE_FORMAT;
        }
        if (iHashCode != 994220080) {
            return (iHashCode == 2037009831 && section.equals("standings")) ? CachedImageProvider.IMAGE_FORMAT : "";
        }
        return !section.equals(ImageSections.PROMOTIONS) ? "" : CachedImageProvider.IMAGE_FORMAT;
    }

    @Override // com.amazon.rabbit.activityhub.network.DynamicContentUrlProvider
    public String getBaseUrl() {
        String str = this.baseUrl;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("baseUrl");
        return null;
    }

    @Override // com.amazon.rabbit.activityhub.network.DynamicContentUrlProvider
    public String getImageUrl(String countryCode, String section, String imageName, boolean isCountrySpecific) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(imageName, "imageName");
        String upperCase = countryCode.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (!isCountrySpecific) {
            upperCase = "ALL";
        }
        return MetricSchema$$ExternalSyntheticOutline1.m(FontRequest$$ExternalSyntheticOutline0.m(getBaseUrl(), "/images/", upperCase, "/", section), "/", imageName, getAssetExtension(section));
    }

    @Override // com.amazon.rabbit.activityhub.network.DynamicContentUrlProvider
    public void setBaseUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.baseUrl = str;
    }
}

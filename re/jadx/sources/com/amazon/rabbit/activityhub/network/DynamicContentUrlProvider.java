package com.amazon.rabbit.activityhub.network;

import kotlin.Metadata;

/* JADX INFO: compiled from: DynamicContentUrlProvider.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J*\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\rH&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/activityhub/network/DynamicContentUrlProvider;", "", "baseUrl", "", "getBaseUrl", "()Ljava/lang/String;", "setBaseUrl", "(Ljava/lang/String;)V", "getImageUrl", "countryCode", "section", "imageName", "isCountrySpecific", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DynamicContentUrlProvider {

    /* JADX INFO: compiled from: DynamicContentUrlProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ String getImageUrl$default(DynamicContentUrlProvider dynamicContentUrlProvider, String str, String str2, String str3, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getImageUrl");
        }
        if ((i2 & 8) != 0) {
            z2 = true;
        }
        return dynamicContentUrlProvider.getImageUrl(str, str2, str3, z2);
    }

    String getBaseUrl();

    String getImageUrl(String countryCode, String section, String imageName, boolean isCountrySpecific);

    void setBaseUrl(String str);
}

package com.amazon.android.yatagarasu;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Endpoint.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\b\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\u000bB\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\fJ\u0006\u0010\r\u001a\u00020\tJ\u0006\u0010\u000e\u001a\u00020\tJ\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0082\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u0096\u0080\u0004J\n\u0010\u0015\u001a\u00020\tH\u0096\u0080\u0004R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/android/yatagarasu/Endpoint;", "Lcom/amazon/android/yatagarasu/BaseConfigurationScope;", "parentConf", "Lcom/amazon/android/yatagarasu/OverridableConf;", "endpointData", "Lcom/amazon/android/yatagarasu/EndpointData;", "<init>", "(Lcom/amazon/android/yatagarasu/OverridableConf;Lcom/amazon/android/yatagarasu/EndpointData;)V", "name", "", "baseUrl", "(Lcom/amazon/android/yatagarasu/OverridableConf;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "getBaseUrl", "equals", "", "other", "", "hashCode", "", "toString", "AndroidYatagarasu_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Endpoint extends BaseConfigurationScope {
    private final EndpointData endpointData;

    private Endpoint(OverridableConf overridableConf, EndpointData endpointData) {
        super(overridableConf, null, 0, 0, 0, 30, null);
        this.endpointData = endpointData;
    }

    public /* synthetic */ Endpoint(OverridableConf overridableConf, EndpointData endpointData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : overridableConf, endpointData);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Endpoint(OverridableConf parentConf, String name, String baseUrl) {
        this(parentConf, new EndpointData(name, baseUrl));
        Intrinsics.checkNotNullParameter(parentConf, "parentConf");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Endpoint(String name, String baseUrl) {
        this((OverridableConf) null, new EndpointData(name, baseUrl));
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
    }

    public boolean equals(Object other) {
        return (other instanceof Endpoint) && Intrinsics.areEqual(((Endpoint) other).endpointData, this.endpointData);
    }

    public final String getBaseUrl() {
        return this.endpointData.getBaseUrl();
    }

    public final String getName() {
        return this.endpointData.getName();
    }

    public int hashCode() {
        return this.endpointData.hashCode();
    }

    public String toString() {
        return this.endpointData.toString();
    }
}

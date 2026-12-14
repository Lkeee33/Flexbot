package com.amazon.android.yatagarasu;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: BaseConfigurationScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001BI\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0014\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\b\u0010\u000f\u001a\u00020\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u0007H\u0016J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0016J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014H\u0016J\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0007H\u0002J\u0018\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0001R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/amazon/android/yatagarasu/BaseConfigurationScope;", "Lcom/amazon/android/yatagarasu/OverridableConf;", "parentConf", "tagProperties", "", "", "readTimeout", "", "writeTimeout", "connectTimeout", "<init>", "(Lcom/amazon/android/yatagarasu/OverridableConf;Ljava/util/Map;III)V", "setTimeouts", "", "getReadTimeout", "getWriteTimeout", "getConnectTimeout", "getProperty", "key", "getPropertyKeySet", "", "hasParentConf", "", "getParentConf", "delegateToParent", "timeout", "putProperty", "value", "AndroidYatagarasu_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseConfigurationScope implements OverridableConf {
    private int connectTimeout;
    private final OverridableConf parentConf;
    private int readTimeout;
    private final Map<String, String> tagProperties;
    private int writeTimeout;

    public BaseConfigurationScope() {
        this(null, null, 0, 0, 0, 31, null);
    }

    public BaseConfigurationScope(OverridableConf overridableConf) {
        this(overridableConf, null, 0, 0, 0, 30, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseConfigurationScope(OverridableConf overridableConf, Map<String, String> tagProperties) {
        this(overridableConf, tagProperties, 0, 0, 0, 28, null);
        Intrinsics.checkNotNullParameter(tagProperties, "tagProperties");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseConfigurationScope(OverridableConf overridableConf, Map<String, String> tagProperties, int i2) {
        this(overridableConf, tagProperties, i2, 0, 0, 24, null);
        Intrinsics.checkNotNullParameter(tagProperties, "tagProperties");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseConfigurationScope(OverridableConf overridableConf, Map<String, String> tagProperties, int i2, int i3) {
        this(overridableConf, tagProperties, i2, i3, 0, 16, null);
        Intrinsics.checkNotNullParameter(tagProperties, "tagProperties");
    }

    public BaseConfigurationScope(OverridableConf overridableConf, Map<String, String> tagProperties, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(tagProperties, "tagProperties");
        this.parentConf = overridableConf;
        this.tagProperties = tagProperties;
        this.readTimeout = i2;
        this.writeTimeout = i3;
        this.connectTimeout = i4;
        setTimeouts(i2, i3, i4);
    }

    public /* synthetic */ BaseConfigurationScope(OverridableConf overridableConf, Map map, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? null : overridableConf, (i5 & 2) != 0 ? new LinkedHashMap() : map, (i5 & 4) != 0 ? 0 : i2, (i5 & 8) != 0 ? 0 : i3, (i5 & 16) != 0 ? 0 : i4);
    }

    private final boolean delegateToParent(int timeout) {
        return timeout <= 0 && hasParentConf();
    }

    @Override // com.amazon.android.yatagarasu.OverridableConf
    public int getConnectTimeout() {
        if (!delegateToParent(this.connectTimeout)) {
            return this.connectTimeout;
        }
        OverridableConf overridableConf = this.parentConf;
        Intrinsics.checkNotNull(overridableConf);
        return overridableConf.getConnectTimeout();
    }

    @Override // com.amazon.android.yatagarasu.OverridableConf
    public final OverridableConf getParentConf() {
        return this.parentConf;
    }

    @Override // com.amazon.android.yatagarasu.OverridableConf
    public String getProperty(String key) {
        OverridableConf overridableConf;
        Intrinsics.checkNotNullParameter(key, "key");
        String str = this.tagProperties.get(key);
        return (str != null || (overridableConf = this.parentConf) == null) ? str : overridableConf.getProperty(key);
    }

    @Override // com.amazon.android.yatagarasu.OverridableConf
    public Set<String> getPropertyKeySet() {
        Set setCreateSetBuilder = SetsKt__SetsJVMKt.createSetBuilder();
        setCreateSetBuilder.addAll(this.tagProperties.keySet());
        OverridableConf overridableConf = this.parentConf;
        if (overridableConf != null) {
            setCreateSetBuilder.addAll(overridableConf.getPropertyKeySet());
        }
        return SetsKt__SetsJVMKt.build(setCreateSetBuilder);
    }

    @Override // com.amazon.android.yatagarasu.OverridableConf
    public int getReadTimeout() {
        if (!delegateToParent(this.readTimeout)) {
            return this.readTimeout;
        }
        OverridableConf overridableConf = this.parentConf;
        Intrinsics.checkNotNull(overridableConf);
        return overridableConf.getReadTimeout();
    }

    @Override // com.amazon.android.yatagarasu.OverridableConf
    public int getWriteTimeout() {
        if (!delegateToParent(this.writeTimeout)) {
            return this.writeTimeout;
        }
        OverridableConf overridableConf = this.parentConf;
        Intrinsics.checkNotNull(overridableConf);
        return overridableConf.getWriteTimeout();
    }

    @Override // com.amazon.android.yatagarasu.OverridableConf
    public final boolean hasParentConf() {
        return this.parentConf != null;
    }

    public final void putProperty(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.tagProperties.put(key, value);
    }

    @Override // com.amazon.android.yatagarasu.OverridableConf
    public final void setTimeouts(int readTimeout, int writeTimeout, int connectTimeout) {
        this.readTimeout = RangesKt___RangesKt.coerceAtLeast(readTimeout, 0);
        this.writeTimeout = RangesKt___RangesKt.coerceAtLeast(writeTimeout, 0);
        this.connectTimeout = RangesKt___RangesKt.coerceAtLeast(connectTimeout, 0);
    }
}

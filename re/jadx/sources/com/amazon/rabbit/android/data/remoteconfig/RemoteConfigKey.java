package com.amazon.rabbit.android.data.remoteconfig;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteConfigKey.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J\u0014\u0010\r\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0082\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u0096\u0080\u0004J\t\u0010\u0012\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÂ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÂ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigKey;", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "name", "", "valueType", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigValueType;", "recordMetric", "", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigValueType;Z)V", "getName", "getValueType", "getRecordMetric", "equals", "other", "", "hashCode", "", "component1", "component2", "component3", "copy", "toString", "RabbitAndroidRemoteConfig-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RemoteConfigKey implements RemoteConfigId {
    private final String name;
    private final boolean recordMetric;
    private final RemoteConfigValueType valueType;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RemoteConfigKey(String name) {
        this(name, null, false, 6, null);
        Intrinsics.checkNotNullParameter(name, "name");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RemoteConfigKey(String name, RemoteConfigValueType valueType) {
        this(name, valueType, false, 4, null);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
    }

    public RemoteConfigKey(String name, RemoteConfigValueType valueType, boolean z2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        this.name = name;
        this.valueType = valueType;
        this.recordMetric = z2;
    }

    public /* synthetic */ RemoteConfigKey(String str, RemoteConfigValueType remoteConfigValueType, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? RemoteConfigValueType.BOOLEAN : remoteConfigValueType, (i2 & 4) != 0 ? false : z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final RemoteConfigValueType getValueType() {
        return this.valueType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final boolean getRecordMetric() {
        return this.recordMetric;
    }

    public static /* synthetic */ RemoteConfigKey copy$default(RemoteConfigKey remoteConfigKey, String str, RemoteConfigValueType remoteConfigValueType, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = remoteConfigKey.name;
        }
        if ((i2 & 2) != 0) {
            remoteConfigValueType = remoteConfigKey.valueType;
        }
        if ((i2 & 4) != 0) {
            z2 = remoteConfigKey.recordMetric;
        }
        return remoteConfigKey.copy(str, remoteConfigValueType, z2);
    }

    public final RemoteConfigKey copy(String name, RemoteConfigValueType valueType, boolean recordMetric) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        return new RemoteConfigKey(name, valueType, recordMetric);
    }

    public boolean equals(Object other) {
        return (other instanceof RemoteConfigId) && Intrinsics.areEqual(((RemoteConfigId) other).getConfigName(), this.name);
    }

    @Override // com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId
    /* JADX INFO: renamed from: getName */
    public String getConfigName() {
        return this.name;
    }

    @Override // com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId
    public boolean getRecordMetric() {
        return this.recordMetric;
    }

    @Override // com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId
    public RemoteConfigValueType getValueType() {
        return this.valueType;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    public String toString() {
        String str = this.name;
        RemoteConfigValueType remoteConfigValueType = this.valueType;
        boolean z2 = this.recordMetric;
        StringBuilder sb = new StringBuilder("RemoteConfigKey(name=");
        sb.append(str);
        sb.append(", valueType=");
        sb.append(remoteConfigValueType);
        sb.append(", recordMetric=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

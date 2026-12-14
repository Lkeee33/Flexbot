package com.amazon.rabbit.android.business.maps;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigValueType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MapsRemoteConfig.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000b\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\tj\u0002\b\n¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/business/maps/MapsRemoteConfig;", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "", "id", "", "valueType", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigValueType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigValueType;)V", "CELL_BASED_MAPS", "CELL_BASED_ITINERARY_MAPS", "getName", "getValueType", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum MapsRemoteConfig implements RemoteConfigId {
    CELL_BASED_MAPS("CELL_BASED_MAPS", null, 2, null),
    CELL_BASED_ITINERARY_MAPS("CELL_BASED_ITINERARY_MAPS", null, 2, null);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String id;
    private final RemoteConfigValueType valueType;

    MapsRemoteConfig(String str, RemoteConfigValueType remoteConfigValueType) {
        this.id = str;
        this.valueType = remoteConfigValueType;
    }

    /* synthetic */ MapsRemoteConfig(String str, RemoteConfigValueType remoteConfigValueType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? RemoteConfigValueType.BOOLEAN : remoteConfigValueType);
    }

    public static EnumEntries<MapsRemoteConfig> getEntries() {
        return $ENTRIES;
    }

    @Override // com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId
    /* JADX INFO: renamed from: getName, reason: from getter */
    public String getId() {
        return this.id;
    }

    @Override // com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId
    public RemoteConfigValueType getValueType() {
        return this.valueType;
    }
}

package com.amazon.majixplatform.remoteconfig;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapsRemoteConfig.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0017\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\nJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\fJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u000fJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u0012J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00172\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/amazon/majixplatform/remoteconfig/MapsRemoteConfig;", "", "isFeatureEnabled", "", "mapsRemoteFeature", "Lcom/amazon/majixplatform/remoteconfig/MapsRemoteFeature;", "getDataValueString", "", "getDataValueAsDouble", "", "(Lcom/amazon/majixplatform/remoteconfig/MapsRemoteFeature;)Ljava/lang/Double;", "getDataValueAsBoolean", "(Lcom/amazon/majixplatform/remoteconfig/MapsRemoteFeature;)Ljava/lang/Boolean;", "getDataValueAsInt", "", "(Lcom/amazon/majixplatform/remoteconfig/MapsRemoteFeature;)Ljava/lang/Integer;", "getDataValueAsLong", "", "(Lcom/amazon/majixplatform/remoteconfig/MapsRemoteFeature;)Ljava/lang/Long;", "getDataValueAsFloat", "", "(Lcom/amazon/majixplatform/remoteconfig/MapsRemoteFeature;)Ljava/lang/Float;", "getDataValueAsIntList", "", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MapsRemoteConfig {

    /* JADX INFO: compiled from: MapsRemoteConfig.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static List<Integer> getDataValueAsIntList(MapsRemoteConfig mapsRemoteConfig, MapsRemoteFeature mapsRemoteFeature) {
            Intrinsics.checkNotNullParameter(mapsRemoteFeature, "mapsRemoteFeature");
            return MapsRemoteConfig.super.getDataValueAsIntList(mapsRemoteFeature);
        }
    }

    Boolean getDataValueAsBoolean(MapsRemoteFeature mapsRemoteFeature);

    Double getDataValueAsDouble(MapsRemoteFeature mapsRemoteFeature);

    Float getDataValueAsFloat(MapsRemoteFeature mapsRemoteFeature);

    Integer getDataValueAsInt(MapsRemoteFeature mapsRemoteFeature);

    default List<Integer> getDataValueAsIntList(MapsRemoteFeature mapsRemoteFeature) {
        Intrinsics.checkNotNullParameter(mapsRemoteFeature, "mapsRemoteFeature");
        return null;
    }

    Long getDataValueAsLong(MapsRemoteFeature mapsRemoteFeature);

    String getDataValueString(MapsRemoteFeature mapsRemoteFeature);

    boolean isFeatureEnabled(MapsRemoteFeature mapsRemoteFeature);
}

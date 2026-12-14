package com.amazon.geo.mapsv2.texmex;

import com.amazon.texmexconfig.managers.ClientUpdateListener;
import com.amazon.texmexconfig.models.Config;
import com.amazon.texmexconfig.models.ConfigData;
import com.amazon.texmexconfig.models.Treatment;
import com.citibox.devices.domain.models.BleState;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: IConfigManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\b\u0010\u000f\u001a\u00020\fH&J\b\u0010\u0010\u001a\u00020\fH&J\b\u0010\u0011\u001a\u00020\fH&J&\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004H&J+\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\bH&¢\u0006\u0002\u0010\u0017J+\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0002\u0010\u001aJ+\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u001cH&¢\u0006\u0002\u0010\u001dJ+\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u001fH&¢\u0006\u0002\u0010 J+\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\"H&¢\u0006\u0002\u0010#J\u001a\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\bH&J\u0012\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010\u0013\u001a\u00020\u0004H&J\n\u0010&\u001a\u0004\u0018\u00010(H&J\u001a\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H&J\n\u0010+\u001a\u0004\u0018\u00010\u0004H&J\u0010\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020.H&J\u0010\u0010/\u001a\u00020\f2\u0006\u0010-\u001a\u00020.H&R\u001e\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u00060À\u0006\u0003"}, d2 = {"Lcom/amazon/geo/mapsv2/texmex/IConfigManager;", "", "metadata", "", "", "getMetadata", "()Ljava/util/Map;", BleState.INITIALIZED, "", "getInitialized", "()Z", "initialize", "", "initializeCallback", "Lcom/amazon/texmexconfig/managers/ClientUpdateListener;", "update", "forceUpdate", "clearConfigs", "getDataValue", "configName", "configDataName", "default", "getDataValueAsBoolean", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Boolean;", "getDataValueAsInt", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/Integer;", "getDataValueAsLong", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Ljava/lang/Long;", "getDataValueAsFloat", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)Ljava/lang/Float;", "getDataValueAsDouble", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Ljava/lang/Double;", "getClientConfigFeatureFlag", "configKey", "getConfig", "Lcom/amazon/texmexconfig/models/ConfigData;", "Lcom/amazon/texmexconfig/models/Config;", "getTreatment", "Lcom/amazon/texmexconfig/models/Treatment;", "getInfo", "addListener", "listener", "Lcom/amazon/geo/mapsv2/texmex/IConfigManagerListener;", "removeListener", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IConfigManager {

    /* JADX INFO: compiled from: IConfigManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ boolean getClientConfigFeatureFlag$default(IConfigManager iConfigManager, String str, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getClientConfigFeatureFlag");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        return iConfigManager.getClientConfigFeatureFlag(str, z2);
    }

    static /* synthetic */ String getDataValue$default(IConfigManager iConfigManager, String str, String str2, String str3, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDataValue");
        }
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        return iConfigManager.getDataValue(str, str2, str3);
    }

    static /* synthetic */ Boolean getDataValueAsBoolean$default(IConfigManager iConfigManager, String str, String str2, Boolean bool, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDataValueAsBoolean");
        }
        if ((i2 & 4) != 0) {
            bool = null;
        }
        return iConfigManager.getDataValueAsBoolean(str, str2, bool);
    }

    static /* synthetic */ Double getDataValueAsDouble$default(IConfigManager iConfigManager, String str, String str2, Double d2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDataValueAsDouble");
        }
        if ((i2 & 4) != 0) {
            d2 = null;
        }
        return iConfigManager.getDataValueAsDouble(str, str2, d2);
    }

    static /* synthetic */ Float getDataValueAsFloat$default(IConfigManager iConfigManager, String str, String str2, Float f2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDataValueAsFloat");
        }
        if ((i2 & 4) != 0) {
            f2 = null;
        }
        return iConfigManager.getDataValueAsFloat(str, str2, f2);
    }

    static /* synthetic */ Integer getDataValueAsInt$default(IConfigManager iConfigManager, String str, String str2, Integer num, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDataValueAsInt");
        }
        if ((i2 & 4) != 0) {
            num = null;
        }
        return iConfigManager.getDataValueAsInt(str, str2, num);
    }

    static /* synthetic */ Long getDataValueAsLong$default(IConfigManager iConfigManager, String str, String str2, Long l2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDataValueAsLong");
        }
        if ((i2 & 4) != 0) {
            l2 = null;
        }
        return iConfigManager.getDataValueAsLong(str, str2, l2);
    }

    static /* synthetic */ void initialize$default(IConfigManager iConfigManager, ClientUpdateListener clientUpdateListener, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initialize");
        }
        if ((i2 & 1) != 0) {
            clientUpdateListener = null;
        }
        iConfigManager.initialize(clientUpdateListener);
    }

    void addListener(IConfigManagerListener listener);

    void clearConfigs();

    void forceUpdate();

    boolean getClientConfigFeatureFlag(String configKey, boolean z2);

    Config getConfig();

    ConfigData getConfig(String configName);

    String getDataValue(String configName, String configDataName, String str);

    Boolean getDataValueAsBoolean(String configName, String configDataName, Boolean bool);

    Double getDataValueAsDouble(String configName, String configDataName, Double d2);

    Float getDataValueAsFloat(String configName, String configDataName, Float f2);

    Integer getDataValueAsInt(String configName, String configDataName, Integer num);

    Long getDataValueAsLong(String configName, String configDataName, Long l2);

    String getInfo();

    boolean getInitialized();

    Map<String, String> getMetadata();

    Treatment getTreatment(String configName, String configDataName);

    void initialize(ClientUpdateListener initializeCallback);

    void removeListener(IConfigManagerListener listener);

    void update();
}

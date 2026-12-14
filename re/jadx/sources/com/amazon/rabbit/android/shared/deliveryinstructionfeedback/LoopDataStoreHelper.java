package com.amazon.rabbit.android.shared.deliveryinstructionfeedback;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.platform.MessageBusConstant;
import java.util.HashMap;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoopDataStoreHelper.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\fH\u0016J\u0018\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000fH\u0016J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u0005H\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0005H\u0016J\b\u0010\u0018\u001a\u00020\u0011H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f`\rX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u000bj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f`\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/shared/deliveryinstructionfeedback/LoopDataStoreHelper;", "", "<init>", "()V", "stopId", "", "getStopId", "()Ljava/lang/String;", "setStopId", "(Ljava/lang/String;)V", "substopLoopAttributesMap", "Ljava/util/HashMap;", "Lcom/amazon/rabbit/android/shared/deliveryinstructionfeedback/LoopAttributes;", "Lkotlin/collections/HashMap;", "substopLoopSpecificDataMap", "Lcom/amazon/rabbit/android/shared/deliveryinstructionfeedback/LoopSpecificData;", "addLoopAttributes", "", "substopId", MessageBusConstant.ATTRIBUTES, "addLoopSpecificData", "specificData", "getLoopAttributes", "getLoopSpecificData", "clear", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class LoopDataStoreHelper {
    public static final int $stable = 8;
    private String stopId;
    private final HashMap<String, LoopAttributes> substopLoopAttributesMap = new HashMap<>();
    private final HashMap<String, LoopSpecificData> substopLoopSpecificDataMap = new HashMap<>();

    public void addLoopAttributes(String substopId, LoopAttributes attributes) {
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.substopLoopAttributesMap.put(substopId, attributes);
    }

    public void addLoopSpecificData(String substopId, LoopSpecificData specificData) {
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        Intrinsics.checkNotNullParameter(specificData, "specificData");
        this.substopLoopSpecificDataMap.put(substopId, specificData);
    }

    public void clear() {
        setStopId(null);
        this.substopLoopAttributesMap.clear();
        this.substopLoopSpecificDataMap.clear();
    }

    public LoopAttributes getLoopAttributes(String substopId) {
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        return this.substopLoopAttributesMap.get(substopId);
    }

    public LoopSpecificData getLoopSpecificData(String substopId) {
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        return this.substopLoopSpecificDataMap.get(substopId);
    }

    public String getStopId() {
        return this.stopId;
    }

    public void setStopId(String str) {
        this.stopId = str;
    }
}

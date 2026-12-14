package com.amazon.rabbit.android.presentation.reason;

import a.C0742g$$ExternalSyntheticOutline0;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.collection.ArrayMap;
import com.amazon.rabbit.android.data.unifieddeliveryservices.ServicesCanceledReason;
import com.amazon.rabbit.android.onroad.core.securedelivery.DeliveryMethod;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectReason;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class ReasonStringMap {
    public static final int UNDEFINED_STR = -1;
    private final Map<String, Map<TransportObjectReason, Integer>> mReasonStringMap = new ArrayMap();
    private final Map<TransportObjectReason, Integer> defaultMap = new ArrayMap();
    private final Map<String, Map<ReturnMenuReason, Integer>> mReturnReasonStringMap = new ArrayMap();
    private final Map<ReturnMenuReason, Integer> defaultReturnReasonMap = new ArrayMap();
    private final Map<ServicesCanceledReason, Integer> defaultServicesCanceledReasonMap = new ArrayMap();
    private final Map<FallbackReasonCode, Integer> defaultFallbackReasonMap = new ArrayMap();
    private final Map<DeliveryMethod, Integer> secureDeliveryReasonStringMap = new ArrayMap();

    private String generateMapKey(String str, OperationLevel operationLevel, StopStringType stopStringType) {
        StringBuilder sbM = C0742g$$ExternalSyntheticOutline0.m(str, "_");
        sbM.append(operationLevel.name());
        sbM.append("_");
        sbM.append(stopStringType.name());
        return sbM.toString();
    }

    public void addDefaultReasonStringPair(@NonNull ServicesCanceledReason servicesCanceledReason, @StringRes int i2) {
        this.defaultServicesCanceledReasonMap.put(servicesCanceledReason, Integer.valueOf(i2));
    }

    public void addDefaultReasonStringPair(@NonNull FallbackReasonCode fallbackReasonCode, @StringRes int i2) {
        this.defaultFallbackReasonMap.put(fallbackReasonCode, Integer.valueOf(i2));
    }

    public void addDefaultReasonStringPair(ReturnMenuReason returnMenuReason, int i2) {
        this.defaultReturnReasonMap.put(returnMenuReason, Integer.valueOf(i2));
    }

    public void addDefaultReasonStringPair(TransportObjectReason transportObjectReason, int i2) {
        this.defaultMap.put(transportObjectReason, Integer.valueOf(i2));
    }

    public void addReasonStringPair(Map<TransportObjectReason, Integer> map, TransportObjectReason transportObjectReason, int i2) {
        if (map != null) {
            map.put(transportObjectReason, Integer.valueOf(i2));
        }
    }

    public Map<TransportObjectReason, Integer> createNewMap(OperationAttribute operationAttribute) {
        if (this.mReasonStringMap.containsKey(operationAttribute.name())) {
            return this.mReasonStringMap.get(operationAttribute.name());
        }
        ArrayMap arrayMap = new ArrayMap();
        this.mReasonStringMap.put(operationAttribute.name(), arrayMap);
        return arrayMap;
    }

    public Map<TransportObjectReason, Integer> createNewMap(String str, OperationLevel operationLevel, StopStringType stopStringType) {
        String strGenerateMapKey = generateMapKey(str, operationLevel, stopStringType);
        if (this.mReasonStringMap.containsKey(strGenerateMapKey)) {
            return this.mReasonStringMap.get(strGenerateMapKey);
        }
        ArrayMap arrayMap = new ArrayMap();
        this.mReasonStringMap.put(strGenerateMapKey, arrayMap);
        return arrayMap;
    }

    public int getStringRef(ServicesCanceledReason servicesCanceledReason) {
        if (this.defaultServicesCanceledReasonMap.containsKey(servicesCanceledReason)) {
            return this.defaultServicesCanceledReasonMap.get(servicesCanceledReason).intValue();
        }
        return -1;
    }

    public int getStringRef(FallbackReasonCode fallbackReasonCode) {
        if (this.defaultFallbackReasonMap.containsKey(fallbackReasonCode)) {
            return this.defaultFallbackReasonMap.get(fallbackReasonCode).intValue();
        }
        return -1;
    }

    public int getStringRef(OperationAttribute operationAttribute, TransportObjectReason transportObjectReason) {
        if (this.mReasonStringMap.containsKey(operationAttribute.name()) && this.mReasonStringMap.get(operationAttribute.name()).containsKey(transportObjectReason)) {
            return this.mReasonStringMap.get(operationAttribute.name()).get(transportObjectReason).intValue();
        }
        if (this.defaultMap.containsKey(transportObjectReason)) {
            return this.defaultMap.get(transportObjectReason).intValue();
        }
        return -1;
    }

    public int getStringRef(ReturnMenuReason returnMenuReason, String str, OperationLevel operationLevel, StopStringType stopStringType) {
        String strGenerateMapKey = generateMapKey(str, operationLevel, stopStringType);
        if (this.mReturnReasonStringMap.containsKey(strGenerateMapKey) && this.mReturnReasonStringMap.get(strGenerateMapKey).containsKey(returnMenuReason)) {
            return this.mReturnReasonStringMap.get(strGenerateMapKey).get(returnMenuReason).intValue();
        }
        if (this.defaultReturnReasonMap.containsKey(returnMenuReason)) {
            return this.defaultReturnReasonMap.get(returnMenuReason).intValue();
        }
        return -1;
    }

    public int getStringRef(TransportObjectReason transportObjectReason, String str, OperationLevel operationLevel, StopStringType stopStringType) {
        String strGenerateMapKey = generateMapKey(str, operationLevel, stopStringType);
        if (this.mReasonStringMap.containsKey(strGenerateMapKey) && this.mReasonStringMap.get(strGenerateMapKey).containsKey(transportObjectReason)) {
            return this.mReasonStringMap.get(strGenerateMapKey).get(transportObjectReason).intValue();
        }
        if (this.defaultMap.containsKey(transportObjectReason)) {
            return this.defaultMap.get(transportObjectReason).intValue();
        }
        return -1;
    }
}

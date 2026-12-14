package com.amazon.rabbit.android.accesspoints.business.counters;

import com.amazon.lastmile.itinerary.models.FulfillmentType;
import com.amazon.lastmile.itinerary.models.WorkflowConstructType;
import com.amazon.lastmile.itinerary.models.bundles.FulfillmentBundle;
import com.amazon.rabbit.android.accesspoints.business.counters.selectfulfillmentforupdate.SelectFulfillmentForUpdateResult;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.onroad.core.fulfillmenttypedatahandler.FulfillmentDataMapKey;
import com.amazon.rabbit.android.onroad.core.fulfillmenttypedatahandler.FulfillmentTypeDataHandler;
import com.amazon.rabbit.android.onroad.core.fulfillmenttypedatahandler.WorkflowDataMapKey;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CounterReturnFulfillmentDataHandler.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0006\u001a\u00060\u0007j\u0002`\bH\u0016J<\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\u0010\u0010\f\u001a\f\u0012\b\u0012\u00060\u000ej\u0002`\u000f0\r2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\nH\u0016JL\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0014\u0012\u0012\u0012\b\u0012\u00060\u0014j\u0002`\u0015\u0012\u0004\u0012\u00020\u000b0\n0\n2\u0010\u0010\f\u001a\f\u0012\b\u0012\u00060\u000ej\u0002`\u000f0\r2\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0012\u0018\u00010\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/counters/CounterReturnFulfillmentDataHandler;", "Lcom/amazon/rabbit/android/onroad/core/fulfillmenttypedatahandler/FulfillmentTypeDataHandler;", "<init>", "()V", "gson", "Lcom/google/gson/Gson;", "getFulfillmentType", "Lcom/amazon/lastmile/itinerary/models/FulfillmentType;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentType;", "getTypeData", "", "", "fulfillmentBundles", "", "Lcom/amazon/lastmile/itinerary/models/bundles/FulfillmentBundle;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentBundle;", "fulfillmentDataMap", "Lcom/amazon/rabbit/android/onroad/core/fulfillmenttypedatahandler/FulfillmentDataMapKey;", "Lcom/google/gson/JsonElement;", "getWorkflowConstructTypeData", "Lcom/amazon/lastmile/itinerary/models/WorkflowConstructType;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/WorkflowConstructType;", "workflowDataMap", "Lcom/amazon/rabbit/android/onroad/core/fulfillmenttypedatahandler/WorkflowDataMapKey;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class CounterReturnFulfillmentDataHandler implements FulfillmentTypeDataHandler {
    private final Gson gson = new Gson();

    @Override // com.amazon.rabbit.android.onroad.core.fulfillmenttypedatahandler.FulfillmentTypeDataHandler
    public FulfillmentType getFulfillmentType() {
        return FulfillmentType.COUNTER_RETURN;
    }

    @Override // com.amazon.rabbit.android.onroad.core.fulfillmenttypedatahandler.FulfillmentTypeDataHandler
    public Map<String, String> getTypeData(Collection<FulfillmentBundle> fulfillmentBundles, Map<FulfillmentDataMapKey, ? extends JsonElement> fulfillmentDataMap) {
        Intrinsics.checkNotNullParameter(fulfillmentBundles, "fulfillmentBundles");
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.amazon.rabbit.android.onroad.core.fulfillmenttypedatahandler.FulfillmentTypeDataHandler
    public Map<String, Map<WorkflowConstructType, String>> getWorkflowConstructTypeData(Collection<FulfillmentBundle> fulfillmentBundles, Map<WorkflowDataMapKey, ? extends JsonElement> workflowDataMap) {
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(fulfillmentBundles, "fulfillmentBundles");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (workflowDataMap == null || (jsonElement = workflowDataMap.get(WorkflowDataMapKey.EXTRA_HAUL_PICKUP_WORKFLOW_KEY)) == null) {
            RLog.w("CounterReturnFulfillmentDataHandler", "No workflow data found for " + WorkflowDataMapKey.EXTRA_HAUL_PICKUP_WORKFLOW_KEY + ", returning empty map", (Throwable) null);
            return MapsKt__MapsKt.emptyMap();
        }
        try {
            SelectFulfillmentForUpdateResult selectFulfillmentForUpdateResult = (SelectFulfillmentForUpdateResult) this.gson.fromJson(jsonElement, SelectFulfillmentForUpdateResult.class);
            String fulfillmentId = selectFulfillmentForUpdateResult.getFulfillmentId();
            Collection<FulfillmentBundle> collection = fulfillmentBundles;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(((FulfillmentBundle) it.next()).getFulfillment().getId());
            }
            if (arrayList.contains(fulfillmentId)) {
                linkedHashMap.put(fulfillmentId, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(WorkflowConstructType.EXTRA_HAUL_PICKUP, this.gson.toJson(selectFulfillmentForUpdateResult.getExtraHaulPickupWorkflowConstruct()))));
            }
            return linkedHashMap;
        } catch (JsonSyntaxException e2) {
            RLog.e("CounterReturnFulfillmentDataHandler", "Unable to parse into SelectFulfillmentForUpdateResult: " + jsonElement, e2);
            return MapsKt__MapsKt.emptyMap();
        }
    }
}

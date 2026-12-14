package com.amazon.transportstops.model;

import com.amazon.transportstops.business.ActivityAggregationContext;
import com.amazon.transportstops.business.LocationWindowAggregationContext;
import com.amazon.transportstops.business.OperationGroupAggregationContext;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes18.dex */
public class StopContext {
    private ActivityAggregationContext activityContext = new ActivityAggregationContext();
    private LocationWindowAggregationContext locationWindowAggregationContext = new LocationWindowAggregationContext();
    private List<TransportVectorGroup> groups = new ArrayList();
    private List<String> trIds = new ArrayList();
    private List<String> taskConvertedTrIds = new ArrayList();

    private void updateLocationAndTimeWindow(OperationGroupAggregationContext operationGroupAggregationContext) {
        String stopType = operationGroupAggregationContext.getStopType();
        stopType.getClass();
        switch (stopType) {
            case "PICKUP":
                this.locationWindowAggregationContext.add(operationGroupAggregationContext.getPickupLocation(), operationGroupAggregationContext.getPickupWindow());
                return;
            case "RETURN":
                this.locationWindowAggregationContext.add(operationGroupAggregationContext.getDeliveryLocation(), operationGroupAggregationContext.getDeliveryWindow());
                return;
            case "EXCHANGE":
                this.locationWindowAggregationContext.add(operationGroupAggregationContext.getExchangeLocation(), operationGroupAggregationContext.getExchangeWindow());
                return;
            case "DELIVERY":
                this.locationWindowAggregationContext.add(operationGroupAggregationContext.getDeliveryLocation(), operationGroupAggregationContext.getDeliveryWindow());
                return;
            default:
                throw new IllegalArgumentException(operationGroupAggregationContext.getStopType() + " is not a stopType!");
        }
    }

    public void add(OperationGroupAggregationContext operationGroupAggregationContext) {
        this.activityContext.add(operationGroupAggregationContext);
        updateLocationAndTimeWindow(operationGroupAggregationContext);
        this.trIds.addAll(operationGroupAggregationContext.getTrIds());
        this.groups.add(operationGroupAggregationContext.getTransportVectorGroup());
        this.taskConvertedTrIds.addAll(operationGroupAggregationContext.getTaskConvertedTrIds());
    }

    public ActivityAggregationContext getActivityContext() {
        return this.activityContext;
    }

    public List<TransportVectorGroup> getGroups() {
        return this.groups;
    }

    public LocationWindowAggregationContext getLocationWindowAggregationContext() {
        return this.locationWindowAggregationContext;
    }

    public List<String> getTaskConvertedTrIds() {
        return this.taskConvertedTrIds;
    }

    public List<String> getTrIds() {
        return this.trIds;
    }
}

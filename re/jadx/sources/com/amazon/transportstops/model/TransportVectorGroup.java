package com.amazon.transportstops.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;

/* JADX INFO: loaded from: classes18.dex */
public class TransportVectorGroup {
    private final boolean containsPlaceHolders;
    private final BusinessHours deliveryBusinessHours;
    private final StopLocation deliveryLocation;
    private final StopWindow deliveryWindow;
    private final BusinessHours divertBusinessHours;
    private final BusinessHours exchangeBusinessHours;
    private final StopLocation exchangeLocation;
    private final StopWindow exchangeWindow;
    private final String groupExecutionException;
    private final String groupId;
    private final List<String> instructions;
    private final Integer maxMinAge;
    private final BusinessHours pickupBusinessHours;
    private final List<String> pickupInstructions;
    private final StopLocation pickupLocation;
    private final StopWindow pickupWindow;
    private final List<String> scannableIds;
    private final List<String> taskConvertedTrIds;
    private final Long timeOfDelivery;
    private final Long timeOfPickup;
    private final List<String> trIds;
    private final List<String> trPromiseTypes;
    private final List<String> trReasonCodes;
    private final List<String> trStatusCodes;

    public TransportVectorGroup(String str, List<String> list, List<String> list2, Long l2, Long l3, List<String> list3, List<String> list4, List<String> list5, List<String> list6, boolean z2, Integer num, String str2, StopLocation stopLocation, StopLocation stopLocation2, StopLocation stopLocation3, StopWindow stopWindow, StopWindow stopWindow2, StopWindow stopWindow3, BusinessHours businessHours, BusinessHours businessHours2, BusinessHours businessHours3, BusinessHours businessHours4, List<String> list7, List<String> list8) {
        this.groupId = str;
        this.trIds = list;
        this.scannableIds = list2;
        this.timeOfPickup = l2;
        this.timeOfDelivery = l3;
        this.instructions = list3;
        this.pickupInstructions = list4;
        this.trStatusCodes = list5;
        this.trReasonCodes = list6;
        this.containsPlaceHolders = z2;
        this.maxMinAge = num;
        this.groupExecutionException = str2;
        this.pickupLocation = stopLocation;
        this.deliveryLocation = stopLocation2;
        this.exchangeLocation = stopLocation3;
        this.pickupWindow = stopWindow;
        this.deliveryWindow = stopWindow2;
        this.exchangeWindow = stopWindow3;
        this.pickupBusinessHours = businessHours;
        this.deliveryBusinessHours = businessHours2;
        this.exchangeBusinessHours = businessHours3;
        this.divertBusinessHours = businessHours4;
        this.trPromiseTypes = list7;
        this.taskConvertedTrIds = list8;
    }

    public BusinessHours getDeliveryBusinessHours() {
        return this.deliveryBusinessHours;
    }

    public StopLocation getDeliveryLocation() {
        return this.deliveryLocation;
    }

    public StopWindow getDeliveryWindow() {
        return this.deliveryWindow;
    }

    public BusinessHours getDivertBusinessHours() {
        return this.divertBusinessHours;
    }

    public BusinessHours getExchangeBusinessHours() {
        return this.exchangeBusinessHours;
    }

    public StopLocation getExchangeLocation() {
        return this.exchangeLocation;
    }

    public StopWindow getExchangeWindow() {
        return this.exchangeWindow;
    }

    public String getGroupExecutionException() {
        return this.groupExecutionException;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public List<String> getInstructions() {
        return this.instructions;
    }

    public Integer getMaxMinAge() {
        return this.maxMinAge;
    }

    public BusinessHours getPickupBusinessHours() {
        return this.pickupBusinessHours;
    }

    public List<String> getPickupInstructions() {
        return this.pickupInstructions;
    }

    public StopLocation getPickupLocation() {
        return this.pickupLocation;
    }

    public StopWindow getPickupWindow() {
        return this.pickupWindow;
    }

    public List<String> getScannableIds() {
        return this.scannableIds;
    }

    public List<String> getTaskConvertedTrIds() {
        return this.taskConvertedTrIds;
    }

    public Long getTimeOfDelivery() {
        return this.timeOfDelivery;
    }

    public Long getTimeOfPickup() {
        return this.timeOfPickup;
    }

    public List<String> getTrIds() {
        return this.trIds;
    }

    public List<String> getTrPromiseTypes() {
        return this.trPromiseTypes;
    }

    public List<String> getTrReasonCodes() {
        return this.trReasonCodes;
    }

    public List<String> getTrStatusCodes() {
        return this.trStatusCodes;
    }

    public boolean isContainsPlaceHolders() {
        return this.containsPlaceHolders;
    }

    public String toString() {
        return "TransportVectorGroup(groupId=" + getGroupId() + ", trIds=" + getTrIds() + ", scannableIds=" + getScannableIds() + ", timeOfPickup=" + getTimeOfPickup() + ", timeOfDelivery=" + getTimeOfDelivery() + ", instructions=" + getInstructions() + ", pickupInstructions=" + getPickupInstructions() + ", trStatusCodes=" + getTrStatusCodes() + ", trReasonCodes=" + getTrReasonCodes() + ", containsPlaceHolders=" + isContainsPlaceHolders() + ", maxMinAge=" + getMaxMinAge() + ", groupExecutionException=" + getGroupExecutionException() + ", pickupLocation=" + getPickupLocation() + ", deliveryLocation=" + getDeliveryLocation() + ", exchangeLocation=" + getExchangeLocation() + ", pickupWindow=" + getPickupWindow() + ", deliveryWindow=" + getDeliveryWindow() + ", exchangeWindow=" + getExchangeWindow() + ", pickupBusinessHours=" + getPickupBusinessHours() + ", deliveryBusinessHours=" + getDeliveryBusinessHours() + ", exchangeBusinessHours=" + getExchangeBusinessHours() + ", divertBusinessHours=" + getDivertBusinessHours() + ", trPromiseTypes=" + getTrPromiseTypes() + ", taskConvertedTrIds=" + getTaskConvertedTrIds() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

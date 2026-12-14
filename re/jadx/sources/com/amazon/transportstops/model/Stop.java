package com.amazon.transportstops.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;

/* JADX INFO: loaded from: classes18.dex */
public class Stop {
    private final List<String> TRIdList;
    private final boolean allowAdditionalPackagePickup;
    private final String beaconConfig;
    private BusinessHours businessHours;
    private String displayLabel;
    private final List<TransportVectorGroup> groupList;
    private final boolean isDiverted;
    private boolean isOfflineId = true;
    private final StopLocation location;
    private final String routeId;
    private final String stopExceptionState;
    private final String stopExecutionStatus;
    private final String stopKey;
    private final String stopRiskStatus;
    private final String stopType;
    private final StopWindow window;

    public Stop(List<String> list, StopLocation stopLocation, StopWindow stopWindow, String str, String str2, List<TransportVectorGroup> list2, String str3, String str4, String str5, BusinessHours businessHours, String str6, boolean z2, boolean z3, String str7) {
        this.TRIdList = list;
        this.location = stopLocation;
        this.window = stopWindow;
        this.stopType = str;
        this.stopExecutionStatus = str2;
        this.groupList = list2;
        this.stopRiskStatus = str3;
        this.stopKey = str4;
        this.stopExceptionState = str5;
        this.businessHours = businessHours;
        this.beaconConfig = str6;
        this.isDiverted = z2;
        this.allowAdditionalPackagePickup = z3;
        this.routeId = str7;
    }

    public boolean canEqual(Object obj) {
        return obj instanceof Stop;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Stop)) {
            return false;
        }
        Stop stop = (Stop) obj;
        if (!stop.canEqual(this)) {
            return false;
        }
        List<String> tRIdList = getTRIdList();
        List<String> tRIdList2 = stop.getTRIdList();
        if (tRIdList != null ? !tRIdList.equals(tRIdList2) : tRIdList2 != null) {
            return false;
        }
        StopLocation location = getLocation();
        StopLocation location2 = stop.getLocation();
        if (location != null ? !location.equals(location2) : location2 != null) {
            return false;
        }
        StopWindow window = getWindow();
        StopWindow window2 = stop.getWindow();
        if (window != null ? !window.equals(window2) : window2 != null) {
            return false;
        }
        String stopType = getStopType();
        String stopType2 = stop.getStopType();
        if (stopType != null ? !stopType.equals(stopType2) : stopType2 != null) {
            return false;
        }
        String stopExecutionStatus = getStopExecutionStatus();
        String stopExecutionStatus2 = stop.getStopExecutionStatus();
        if (stopExecutionStatus != null ? !stopExecutionStatus.equals(stopExecutionStatus2) : stopExecutionStatus2 != null) {
            return false;
        }
        List<TransportVectorGroup> groupList = getGroupList();
        List<TransportVectorGroup> groupList2 = stop.getGroupList();
        if (groupList != null ? !groupList.equals(groupList2) : groupList2 != null) {
            return false;
        }
        String stopRiskStatus = getStopRiskStatus();
        String stopRiskStatus2 = stop.getStopRiskStatus();
        if (stopRiskStatus != null ? !stopRiskStatus.equals(stopRiskStatus2) : stopRiskStatus2 != null) {
            return false;
        }
        String stopKey = getStopKey();
        String stopKey2 = stop.getStopKey();
        if (stopKey != null ? !stopKey.equals(stopKey2) : stopKey2 != null) {
            return false;
        }
        String beaconConfig = getBeaconConfig();
        String beaconConfig2 = stop.getBeaconConfig();
        if (beaconConfig != null ? !beaconConfig.equals(beaconConfig2) : beaconConfig2 != null) {
            return false;
        }
        String stopExceptionState = getStopExceptionState();
        String stopExceptionState2 = stop.getStopExceptionState();
        if (stopExceptionState != null ? !stopExceptionState.equals(stopExceptionState2) : stopExceptionState2 != null) {
            return false;
        }
        if (isOfflineId() != stop.isOfflineId()) {
            return false;
        }
        String displayLabel = getDisplayLabel();
        String displayLabel2 = stop.getDisplayLabel();
        if (displayLabel != null ? !displayLabel.equals(displayLabel2) : displayLabel2 != null) {
            return false;
        }
        BusinessHours businessHours = getBusinessHours();
        BusinessHours businessHours2 = stop.getBusinessHours();
        if (businessHours != null ? !businessHours.equals(businessHours2) : businessHours2 != null) {
            return false;
        }
        if (isDiverted() != stop.isDiverted() || isAllowAdditionalPackagePickup() != stop.isAllowAdditionalPackagePickup()) {
            return false;
        }
        String routeId = getRouteId();
        String routeId2 = stop.getRouteId();
        return routeId != null ? routeId.equals(routeId2) : routeId2 == null;
    }

    public String getBeaconConfig() {
        return this.beaconConfig;
    }

    public BusinessHours getBusinessHours() {
        return this.businessHours;
    }

    public String getDisplayLabel() {
        return this.displayLabel;
    }

    public List<TransportVectorGroup> getGroupList() {
        return this.groupList;
    }

    public StopLocation getLocation() {
        return this.location;
    }

    public String getRouteId() {
        return this.routeId;
    }

    public String getStopExceptionState() {
        return this.stopExceptionState;
    }

    public String getStopExecutionStatus() {
        return this.stopExecutionStatus;
    }

    public String getStopKey() {
        return this.stopKey;
    }

    public String getStopRiskStatus() {
        return this.stopRiskStatus;
    }

    public String getStopType() {
        return this.stopType;
    }

    public List<String> getTRIdList() {
        return this.TRIdList;
    }

    public StopWindow getWindow() {
        return this.window;
    }

    public int hashCode() {
        List<String> tRIdList = getTRIdList();
        int iHashCode = tRIdList == null ? 0 : tRIdList.hashCode();
        StopLocation location = getLocation();
        int iHashCode2 = ((iHashCode + 59) * 59) + (location == null ? 0 : location.hashCode());
        StopWindow window = getWindow();
        int iHashCode3 = (iHashCode2 * 59) + (window == null ? 0 : window.hashCode());
        String stopType = getStopType();
        int iHashCode4 = (iHashCode3 * 59) + (stopType == null ? 0 : stopType.hashCode());
        String stopExecutionStatus = getStopExecutionStatus();
        int iHashCode5 = (iHashCode4 * 59) + (stopExecutionStatus == null ? 0 : stopExecutionStatus.hashCode());
        List<TransportVectorGroup> groupList = getGroupList();
        int iHashCode6 = (iHashCode5 * 59) + (groupList == null ? 0 : groupList.hashCode());
        String stopRiskStatus = getStopRiskStatus();
        int iHashCode7 = (iHashCode6 * 59) + (stopRiskStatus == null ? 0 : stopRiskStatus.hashCode());
        String stopKey = getStopKey();
        int iHashCode8 = (iHashCode7 * 59) + (stopKey == null ? 0 : stopKey.hashCode());
        String beaconConfig = getBeaconConfig();
        int iHashCode9 = (iHashCode8 * 59) + (beaconConfig == null ? 0 : beaconConfig.hashCode());
        String stopExceptionState = getStopExceptionState();
        int iHashCode10 = (((iHashCode9 * 59) + (stopExceptionState == null ? 0 : stopExceptionState.hashCode())) * 59) + (isOfflineId() ? 79 : 97);
        String displayLabel = getDisplayLabel();
        int iHashCode11 = (iHashCode10 * 59) + (displayLabel == null ? 0 : displayLabel.hashCode());
        BusinessHours businessHours = getBusinessHours();
        int iHashCode12 = ((((iHashCode11 * 59) + (businessHours == null ? 0 : businessHours.hashCode())) * 59) + (isDiverted() ? 79 : 97)) * 59;
        int i2 = isAllowAdditionalPackagePickup() ? 79 : 97;
        String routeId = getRouteId();
        return ((iHashCode12 + i2) * 59) + (routeId != null ? routeId.hashCode() : 0);
    }

    public boolean isAllowAdditionalPackagePickup() {
        return this.allowAdditionalPackagePickup;
    }

    public boolean isDiverted() {
        return this.isDiverted;
    }

    public boolean isOfflineId() {
        return this.isOfflineId;
    }

    public void setBusinessHours(BusinessHours businessHours) {
        this.businessHours = businessHours;
    }

    public void setDisplayLabel(String str) {
        this.displayLabel = str;
    }

    public void setOfflineId(boolean z2) {
        this.isOfflineId = z2;
    }

    public String toString() {
        return "Stop(TRIdList=" + getTRIdList() + ", location=" + getLocation() + ", window=" + getWindow() + ", stopType=" + getStopType() + ", stopExecutionStatus=" + getStopExecutionStatus() + ", groupList=" + getGroupList() + ", stopRiskStatus=" + getStopRiskStatus() + ", stopKey=" + getStopKey() + ", beaconConfig=" + getBeaconConfig() + ", stopExceptionState=" + getStopExceptionState() + ", isOfflineId=" + isOfflineId() + ", displayLabel=" + getDisplayLabel() + ", businessHours=" + getBusinessHours() + ", isDiverted=" + isDiverted() + ", allowAdditionalPackagePickup=" + isAllowAdditionalPackagePickup() + ", routeId=" + getRouteId() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

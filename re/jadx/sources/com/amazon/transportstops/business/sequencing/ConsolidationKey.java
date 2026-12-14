package com.amazon.transportstops.business.sequencing;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.transportstops.model.StopWindow;

/* JADX INFO: loaded from: classes18.dex */
public class ConsolidationKey {
    private final String addressId;
    private final String consolidationExecutionStatus;
    private final String stopType;
    private final StopWindow window;

    public ConsolidationKey(String str, StopWindow stopWindow, String str2, String str3) {
        this.stopType = str;
        this.window = stopWindow;
        this.addressId = str2;
        this.consolidationExecutionStatus = str3;
    }

    public boolean canEqual(Object obj) {
        return obj instanceof ConsolidationKey;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConsolidationKey)) {
            return false;
        }
        ConsolidationKey consolidationKey = (ConsolidationKey) obj;
        if (!consolidationKey.canEqual(this)) {
            return false;
        }
        String stopType = getStopType();
        String stopType2 = consolidationKey.getStopType();
        if (stopType != null ? !stopType.equals(stopType2) : stopType2 != null) {
            return false;
        }
        StopWindow window = getWindow();
        StopWindow window2 = consolidationKey.getWindow();
        if (window != null ? !window.equals(window2) : window2 != null) {
            return false;
        }
        String addressId = getAddressId();
        String addressId2 = consolidationKey.getAddressId();
        if (addressId != null ? !addressId.equals(addressId2) : addressId2 != null) {
            return false;
        }
        String consolidationExecutionStatus = getConsolidationExecutionStatus();
        String consolidationExecutionStatus2 = consolidationKey.getConsolidationExecutionStatus();
        return consolidationExecutionStatus != null ? consolidationExecutionStatus.equals(consolidationExecutionStatus2) : consolidationExecutionStatus2 == null;
    }

    public String getAddressId() {
        return this.addressId;
    }

    public String getConsolidationExecutionStatus() {
        return this.consolidationExecutionStatus;
    }

    public String getStopType() {
        return this.stopType;
    }

    public StopWindow getWindow() {
        return this.window;
    }

    public int hashCode() {
        String stopType = getStopType();
        int iHashCode = stopType == null ? 0 : stopType.hashCode();
        StopWindow window = getWindow();
        int iHashCode2 = ((iHashCode + 59) * 59) + (window == null ? 0 : window.hashCode());
        String addressId = getAddressId();
        int i2 = iHashCode2 * 59;
        int iHashCode3 = addressId == null ? 0 : addressId.hashCode();
        String consolidationExecutionStatus = getConsolidationExecutionStatus();
        return ((i2 + iHashCode3) * 59) + (consolidationExecutionStatus != null ? consolidationExecutionStatus.hashCode() : 0);
    }

    public String toString() {
        return "ConsolidationKey(stopType=" + getStopType() + ", window=" + getWindow() + ", addressId=" + getAddressId() + ", consolidationExecutionStatus=" + getConsolidationExecutionStatus() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

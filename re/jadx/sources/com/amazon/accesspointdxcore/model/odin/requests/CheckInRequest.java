package com.amazon.accesspointdxcore.model.odin.requests;

import com.amazon.accesspointdxcore.model.common.ItineraryPackage;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public class CheckInRequest implements OdinRequest {
    private String accessPointId;
    private InputStream checkInData;
    private Boolean isPickupFirstIfLowCapacity;
    private List<ItineraryPackage> packages;

    public CheckInRequest(String str, List<ItineraryPackage> list, InputStream inputStream, Boolean bool) {
        if (str == null) {
            throw new NullPointerException("accessPointId is marked non-null but is null");
        }
        if (list == null) {
            throw new NullPointerException("packages is marked non-null but is null");
        }
        if (inputStream == null) {
            throw new NullPointerException("checkInData is marked non-null but is null");
        }
        if (bool == null) {
            throw new NullPointerException("isPickupFirstIfLowCapacity is marked non-null but is null");
        }
        this.accessPointId = str;
        this.packages = list;
        this.checkInData = inputStream;
        this.isPickupFirstIfLowCapacity = bool;
    }

    public String getAccessPointId() {
        return this.accessPointId;
    }

    public InputStream getCheckInData() {
        return this.checkInData;
    }

    public Boolean getIsPickupFirstIfLowCapacity() {
        return this.isPickupFirstIfLowCapacity;
    }

    public List<ItineraryPackage> getPackages() {
        return this.packages;
    }

    public String toString() {
        return "CheckInRequest(accessPointId=" + getAccessPointId() + ", packages=" + getPackages() + ", isPickupFirstIfLowCapacity=" + getIsPickupFirstIfLowCapacity() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

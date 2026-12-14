package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class OnRoadEventsError {
    final GPSLocation mLocation;
    final String mMessage;
    final OnRoadEventsErrorType mType;

    public OnRoadEventsError(OnRoadEventsErrorType onRoadEventsErrorType, GPSLocation gPSLocation, String str) {
        this.mType = onRoadEventsErrorType;
        this.mLocation = gPSLocation;
        this.mMessage = str;
    }

    public boolean equals(Object obj) {
        GPSLocation gPSLocation;
        if (!(obj instanceof OnRoadEventsError)) {
            return false;
        }
        OnRoadEventsError onRoadEventsError = (OnRoadEventsError) obj;
        return this.mType == onRoadEventsError.mType && (((gPSLocation = this.mLocation) == null && onRoadEventsError.mLocation == null) || (gPSLocation != null && gPSLocation.equals(onRoadEventsError.mLocation))) && this.mMessage.equals(onRoadEventsError.mMessage);
    }

    public GPSLocation getLocation() {
        return this.mLocation;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public OnRoadEventsErrorType getType() {
        return this.mType;
    }

    public int hashCode() {
        int iHashCode = (this.mType.hashCode() + ErrorCode.SYNC_EES) * 31;
        GPSLocation gPSLocation = this.mLocation;
        return this.mMessage.hashCode() + ((iHashCode + (gPSLocation == null ? 0 : gPSLocation.hashCode())) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("OnRoadEventsError{mType=");
        sb.append(this.mType);
        sb.append(",mLocation=");
        sb.append(this.mLocation);
        sb.append(",mMessage=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mMessage, VectorFormat.DEFAULT_SUFFIX);
    }
}

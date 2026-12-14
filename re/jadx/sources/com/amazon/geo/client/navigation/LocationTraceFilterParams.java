package com.amazon.geo.client.navigation;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import java.util.Date;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class LocationTraceFilterParams {
    final TransporterActivity mDesiredActivity;
    final Date mFromTime;
    final Integer mLocationLimit;
    final Date mToTime;
    final Integer mTraceLimit;

    public LocationTraceFilterParams(TransporterActivity transporterActivity, Date date, Date date2, Integer num, Integer num2) {
        this.mDesiredActivity = transporterActivity;
        this.mFromTime = date;
        this.mToTime = date2;
        this.mTraceLimit = num;
        this.mLocationLimit = num2;
    }

    public TransporterActivity getDesiredActivity() {
        return this.mDesiredActivity;
    }

    public Date getFromTime() {
        return this.mFromTime;
    }

    public Integer getLocationLimit() {
        return this.mLocationLimit;
    }

    public Date getToTime() {
        return this.mToTime;
    }

    public Integer getTraceLimit() {
        return this.mTraceLimit;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LocationTraceFilterParams{mDesiredActivity=");
        sb.append(this.mDesiredActivity);
        sb.append(",mFromTime=");
        sb.append(this.mFromTime);
        sb.append(",mToTime=");
        sb.append(this.mToTime);
        sb.append(",mTraceLimit=");
        sb.append(this.mTraceLimit);
        sb.append(",mLocationLimit=");
        return Transition$$ExternalSyntheticLambda2.m(sb, this.mLocationLimit, VectorFormat.DEFAULT_SUFFIX);
    }
}

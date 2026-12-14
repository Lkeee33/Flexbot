package com.amazon.geo.client.navigation;

import com.amazon.rabbit.android.error.ErrorCode;
import java.util.Date;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class TransporterActivityRange {
    final TransporterActivity mActivity;
    final Date mFromTime;
    final TransporterActivitySource mSource;
    final Date mToTime;

    public TransporterActivityRange(TransporterActivity transporterActivity, TransporterActivitySource transporterActivitySource, Date date, Date date2) {
        this.mActivity = transporterActivity;
        this.mSource = transporterActivitySource;
        this.mFromTime = date;
        this.mToTime = date2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TransporterActivityRange)) {
            return false;
        }
        TransporterActivityRange transporterActivityRange = (TransporterActivityRange) obj;
        return this.mActivity == transporterActivityRange.mActivity && this.mSource == transporterActivityRange.mSource && this.mFromTime.equals(transporterActivityRange.mFromTime) && this.mToTime.equals(transporterActivityRange.mToTime);
    }

    public TransporterActivity getActivity() {
        return this.mActivity;
    }

    public Date getFromTime() {
        return this.mFromTime;
    }

    public TransporterActivitySource getSource() {
        return this.mSource;
    }

    public Date getToTime() {
        return this.mToTime;
    }

    public int hashCode() {
        return this.mToTime.hashCode() + ((this.mFromTime.hashCode() + ((this.mSource.hashCode() + ((this.mActivity.hashCode() + ErrorCode.SYNC_EES) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "TransporterActivityRange{mActivity=" + this.mActivity + ",mSource=" + this.mSource + ",mFromTime=" + this.mFromTime + ",mToTime=" + this.mToTime + VectorFormat.DEFAULT_SUFFIX;
    }
}

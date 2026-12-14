package com.amazon.minerva.client.thirdparty.metric;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes26.dex */
public class DataPointEnvelope implements Parcelable {
    public static final Parcelable.Creator<DataPointEnvelope> CREATOR = new Parcelable.Creator<DataPointEnvelope>() { // from class: com.amazon.minerva.client.thirdparty.metric.DataPointEnvelope.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DataPointEnvelope createFromParcel(Parcel parcel) {
            return new DataPointEnvelope(new DataPoint(parcel.readString(), ValueType.fromInt(parcel.readInt()), parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DataPointEnvelope[] newArray(int i2) {
            return new DataPointEnvelope[i2];
        }
    };
    private DataPoint mDataPoint;

    public DataPointEnvelope(Parcel parcel) {
    }

    public DataPointEnvelope(DataPoint dataPoint) {
        this.mDataPoint = dataPoint;
    }

    public static List<DataPoint> convertFromEnvelopes(List<DataPointEnvelope> list) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(list.get(i2).toDataPoint());
        }
        return arrayList;
    }

    public static List<DataPointEnvelope> convertToEnvelopes(List<DataPoint> list) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new DataPointEnvelope(list.get(i2)));
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 1;
    }

    public DataPoint getDataPoint() {
        return this.mDataPoint;
    }

    public DataPoint toDataPoint() {
        DataPoint dataPoint = this.mDataPoint;
        this.mDataPoint = null;
        return dataPoint;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.mDataPoint.getName());
        parcel.writeInt(this.mDataPoint.getType().ordinal());
        parcel.writeString(this.mDataPoint.getValue());
    }
}

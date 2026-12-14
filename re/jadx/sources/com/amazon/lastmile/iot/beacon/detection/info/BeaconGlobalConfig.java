package com.amazon.lastmile.iot.beacon.detection.info;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes25.dex */
public final class BeaconGlobalConfig implements Parcelable {
    public static final Parcelable.Creator<BeaconGlobalConfig> CREATOR = new Parcelable.Creator<BeaconGlobalConfig>() { // from class: com.amazon.lastmile.iot.beacon.detection.info.BeaconGlobalConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BeaconGlobalConfig createFromParcel(Parcel parcel) {
            return new BeaconGlobalConfig(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BeaconGlobalConfig[] newArray(int i2) {
            return new BeaconGlobalConfig[i2];
        }
    };
    private static final int DATA_PROC_EVENT_INTERVAL = 60000;
    private static final int DATA_PROC_THREAD_TIMEOUT = 2000;
    private static final int MOVING_AVERAGE_SAMPLE_NUM = 5;
    private static final int OUTPUT_LOG_INTERVAL_IN_MS = 10000;
    private int mDataProcThreadEventInterval;
    private int mDataProcThreadTimeout;
    private int mMovingAverageSampleNum;
    private int mOutputLogInterval;
    private boolean mOutputToFile;

    public BeaconGlobalConfig() {
        this.mDataProcThreadTimeout = 2000;
        this.mDataProcThreadEventInterval = 60000;
        this.mOutputToFile = false;
        this.mOutputLogInterval = 10000;
        this.mMovingAverageSampleNum = 5;
    }

    public BeaconGlobalConfig(Parcel parcel) {
        this.mDataProcThreadTimeout = 2000;
        this.mDataProcThreadEventInterval = 60000;
        this.mOutputToFile = false;
        this.mOutputLogInterval = 10000;
        this.mMovingAverageSampleNum = 5;
        this.mDataProcThreadTimeout = parcel.readInt();
        this.mDataProcThreadEventInterval = parcel.readInt();
        this.mOutputToFile = 1 == parcel.readInt();
        this.mOutputLogInterval = parcel.readInt();
        this.mMovingAverageSampleNum = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getDataProcThreadEventInterval() {
        return this.mDataProcThreadEventInterval;
    }

    public int getDataProcThreadTimeout() {
        return this.mDataProcThreadTimeout;
    }

    public int getMovingAverageSampleNum() {
        return this.mMovingAverageSampleNum;
    }

    public int getOutputLogInterval() {
        return this.mOutputLogInterval;
    }

    public boolean isOutputToFile() {
        return this.mOutputToFile;
    }

    public void setDataProcThreadEventInterval(int i2) {
        this.mDataProcThreadEventInterval = i2;
    }

    public void setDataProcThreadTimeout(int i2) {
        this.mDataProcThreadTimeout = i2;
    }

    public void setMovingAverageSampleNum(int i2) {
        this.mMovingAverageSampleNum = i2;
    }

    public void setOutputLogInterval(int i2) {
        this.mOutputLogInterval = i2;
    }

    public void setOutputToFile(boolean z2) {
        this.mOutputToFile = z2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.mDataProcThreadTimeout);
        parcel.writeInt(this.mDataProcThreadEventInterval);
        parcel.writeInt(this.mOutputToFile ? 1 : 0);
        parcel.writeInt(this.mOutputLogInterval);
        parcel.writeInt(this.mMovingAverageSampleNum);
    }
}

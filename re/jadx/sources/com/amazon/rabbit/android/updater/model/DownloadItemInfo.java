package com.amazon.rabbit.android.updater.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes12.dex */
public class DownloadItemInfo implements Parcelable {
    public static final Parcelable.Creator<DownloadItemInfo> CREATOR = new Parcelable.Creator<DownloadItemInfo>() { // from class: com.amazon.rabbit.android.updater.model.DownloadItemInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DownloadItemInfo createFromParcel(Parcel parcel) {
            return new DownloadItemInfo(parcel, 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DownloadItemInfo[] newArray(int i2) {
            return new DownloadItemInfo[i2];
        }
    };
    private final boolean mCanSkipUpdate;
    private final String mName;
    private final String mUrl;
    private final String mVersion;

    private DownloadItemInfo(Parcel parcel) {
        this.mName = parcel.readString();
        this.mUrl = parcel.readString();
        this.mVersion = parcel.readString();
        this.mCanSkipUpdate = parcel.readByte() != 0;
    }

    public /* synthetic */ DownloadItemInfo(Parcel parcel, int i2) {
        this(parcel);
    }

    public DownloadItemInfo(String str, String str2, String str3, boolean z2) {
        this.mName = str;
        this.mUrl = str2.replaceAll("http:", "https:");
        this.mVersion = str3;
        this.mCanSkipUpdate = z2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getName() {
        return this.mName;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public String getVersion() {
        return this.mVersion;
    }

    public boolean isCanSkipUpdate() {
        return this.mCanSkipUpdate;
    }

    public String toString() {
        return "mName: " + this.mName + "mUrl: " + this.mUrl + "mVersion: " + this.mVersion + "mCanSkipUpdate: " + this.mCanSkipUpdate;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.mName);
        parcel.writeString(this.mUrl);
        parcel.writeString(this.mVersion);
        parcel.writeByte(this.mCanSkipUpdate ? (byte) 1 : (byte) 0);
    }
}

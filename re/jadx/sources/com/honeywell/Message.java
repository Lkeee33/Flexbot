package com.honeywell;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* JADX INFO: loaded from: classes15.dex */
public class Message implements Parcelable {
    public static Parcelable.Creator<Message> CREATOR = new Parcelable.Creator<Message>() { // from class: com.honeywell.Message.1
        @Override // android.os.Parcelable.Creator
        public final Message createFromParcel(Parcel parcel) {
            Message message = new Message();
            message.action = (String) parcel.readValue(AnonymousClass1.class.getClassLoader());
            message.extras = (Map) parcel.readValue(AnonymousClass1.class.getClassLoader());
            return message;
        }

        @Override // android.os.Parcelable.Creator
        public final Message[] newArray(int i2) {
            return new Message[i2];
        }
    };
    public String action;
    public Map<String, Object> extras;

    public Message() {
        this.action = null;
        this.extras = null;
    }

    public Message(String str) {
        this.extras = null;
        this.action = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeValue(this.action);
        parcel.writeValue(this.extras);
    }
}

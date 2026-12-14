package com.withpersona.sdk2.inquiry.inline_inquiry;

import a.Q$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.ExperimentalInlineApi;
import com.withpersona.sdk2.inquiry.ExperimentalInquiryApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InquiryEvent.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/inline_inquiry/InquiryEvent;", "Landroid/os/Parcelable;", "StartEvent", "PageChange", "MiscInquiryEvent", "Lcom/withpersona/sdk2/inquiry/inline_inquiry/InquiryEvent$MiscInquiryEvent;", "Lcom/withpersona/sdk2/inquiry/inline_inquiry/InquiryEvent$PageChange;", "Lcom/withpersona/sdk2/inquiry/inline_inquiry/InquiryEvent$StartEvent;", "inquiry-dynamic-feature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@ExperimentalInlineApi
public interface InquiryEvent extends Parcelable {

    /* JADX INFO: compiled from: InquiryEvent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/inline_inquiry/InquiryEvent$MiscInquiryEvent;", "Lcom/withpersona/sdk2/inquiry/inline_inquiry/InquiryEvent;", "VideoCaptureFallback", "SlowInquiryStart", "Lcom/withpersona/sdk2/inquiry/inline_inquiry/InquiryEvent$MiscInquiryEvent$SlowInquiryStart;", "Lcom/withpersona/sdk2/inquiry/inline_inquiry/InquiryEvent$MiscInquiryEvent$VideoCaptureFallback;", "inquiry-dynamic-feature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @ExperimentalInquiryApi
    public interface MiscInquiryEvent extends InquiryEvent {

        /* JADX INFO: compiled from: InquiryEvent.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/inline_inquiry/InquiryEvent$MiscInquiryEvent$SlowInquiryStart;", "Lcom/withpersona/sdk2/inquiry/inline_inquiry/InquiryEvent$MiscInquiryEvent;", "<init>", "()V", "inquiry-dynamic-feature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SlowInquiryStart implements MiscInquiryEvent {
            public static final SlowInquiryStart INSTANCE = new SlowInquiryStart();
            public static final Parcelable.Creator<SlowInquiryStart> CREATOR = new Creator();

            /* JADX INFO: compiled from: InquiryEvent.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<SlowInquiryStart> {
                @Override // android.os.Parcelable.Creator
                public final SlowInquiryStart createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return SlowInquiryStart.INSTANCE;
                }

                @Override // android.os.Parcelable.Creator
                public final SlowInquiryStart[] newArray(int i2) {
                    return new SlowInquiryStart[i2];
                }
            }

            private SlowInquiryStart() {
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof SlowInquiryStart);
            }

            public final int hashCode() {
                return 206919829;
            }

            public final String toString() {
                return "SlowInquiryStart";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int i2) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }
        }

        /* JADX INFO: compiled from: InquiryEvent.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/inline_inquiry/InquiryEvent$MiscInquiryEvent$VideoCaptureFallback;", "Lcom/withpersona/sdk2/inquiry/inline_inquiry/InquiryEvent$MiscInquiryEvent;", "<init>", "()V", "inquiry-dynamic-feature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class VideoCaptureFallback implements MiscInquiryEvent {
            public static final VideoCaptureFallback INSTANCE = new VideoCaptureFallback();
            public static final Parcelable.Creator<VideoCaptureFallback> CREATOR = new Creator();

            /* JADX INFO: compiled from: InquiryEvent.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<VideoCaptureFallback> {
                @Override // android.os.Parcelable.Creator
                public final VideoCaptureFallback createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return VideoCaptureFallback.INSTANCE;
                }

                @Override // android.os.Parcelable.Creator
                public final VideoCaptureFallback[] newArray(int i2) {
                    return new VideoCaptureFallback[i2];
                }
            }

            private VideoCaptureFallback() {
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VideoCaptureFallback);
            }

            public final int hashCode() {
                return -1537901850;
            }

            public final String toString() {
                return "VideoCaptureFallback";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int i2) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }
        }
    }

    /* JADX INFO: compiled from: InquiryEvent.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/inline_inquiry/InquiryEvent$PageChange;", "Lcom/withpersona/sdk2/inquiry/inline_inquiry/InquiryEvent;", "inquiry-dynamic-feature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PageChange implements InquiryEvent {
        public static final Parcelable.Creator<PageChange> CREATOR = new Creator();
        public final String name;
        public final String path;

        /* JADX INFO: compiled from: InquiryEvent.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PageChange> {
            @Override // android.os.Parcelable.Creator
            public final PageChange createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new PageChange(parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final PageChange[] newArray(int i2) {
                return new PageChange[i2];
            }
        }

        public PageChange(String name, String path) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(path, "path");
            this.name = name;
            this.path = path;
        }

        public static PageChange copy$default(PageChange pageChange, String name, String path, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                name = pageChange.name;
            }
            if ((i2 & 2) != 0) {
                path = pageChange.path;
            }
            pageChange.getClass();
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(path, "path");
            return new PageChange(name, path);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PageChange)) {
                return false;
            }
            PageChange pageChange = (PageChange) obj;
            return Intrinsics.areEqual(this.name, pageChange.name) && Intrinsics.areEqual(this.path, pageChange.path);
        }

        public final int hashCode() {
            return this.path.hashCode() + (this.name.hashCode() * 31);
        }

        public final String toString() {
            return Q$$ExternalSyntheticOutline0.m("PageChange(name=", this.name, ", path=", this.path, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.name);
            dest.writeString(this.path);
        }
    }

    /* JADX INFO: compiled from: InquiryEvent.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/inline_inquiry/InquiryEvent$StartEvent;", "Lcom/withpersona/sdk2/inquiry/inline_inquiry/InquiryEvent;", "inquiry-dynamic-feature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class StartEvent implements InquiryEvent {
        public static final Parcelable.Creator<StartEvent> CREATOR = new Creator();
        public final String inquiryId;
        public final String sessionToken;

        /* JADX INFO: compiled from: InquiryEvent.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<StartEvent> {
            @Override // android.os.Parcelable.Creator
            public final StartEvent createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new StartEvent(parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final StartEvent[] newArray(int i2) {
                return new StartEvent[i2];
            }
        }

        public StartEvent(String inquiryId, String sessionToken) {
            Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            this.inquiryId = inquiryId;
            this.sessionToken = sessionToken;
        }

        public static StartEvent copy$default(StartEvent startEvent, String inquiryId, String sessionToken, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                inquiryId = startEvent.inquiryId;
            }
            if ((i2 & 2) != 0) {
                sessionToken = startEvent.sessionToken;
            }
            startEvent.getClass();
            Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            return new StartEvent(inquiryId, sessionToken);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StartEvent)) {
                return false;
            }
            StartEvent startEvent = (StartEvent) obj;
            return Intrinsics.areEqual(this.inquiryId, startEvent.inquiryId) && Intrinsics.areEqual(this.sessionToken, startEvent.sessionToken);
        }

        public final int hashCode() {
            return this.sessionToken.hashCode() + (this.inquiryId.hashCode() * 31);
        }

        public final String toString() {
            return Q$$ExternalSyntheticOutline0.m("StartEvent(inquiryId=", this.inquiryId, ", sessionToken=", this.sessionToken, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.inquiryId);
            dest.writeString(this.sessionToken);
        }
    }
}

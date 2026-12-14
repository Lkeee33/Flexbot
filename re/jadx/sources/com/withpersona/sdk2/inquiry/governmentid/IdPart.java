package com.withpersona.sdk2.inquiry.governmentid;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdConfig.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/IdPart;", "Landroid/os/Parcelable;", "<init>", "()V", "SideIdPart", "Lcom/withpersona/sdk2/inquiry/governmentid/IdPart$SideIdPart;", "government-id_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class IdPart implements Parcelable {

    /* JADX INFO: compiled from: IdConfig.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/IdPart$SideIdPart;", "Lcom/withpersona/sdk2/inquiry/governmentid/IdPart;", "government-id_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SideIdPart extends IdPart {
        public static final Parcelable.Creator<SideIdPart> CREATOR = new Creator();
        public final IdConfig.Side side;

        /* JADX INFO: compiled from: IdConfig.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SideIdPart> {
            @Override // android.os.Parcelable.Creator
            public final SideIdPart createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new SideIdPart(IdConfig.Side.valueOf(parcel.readString()));
            }

            @Override // android.os.Parcelable.Creator
            public final SideIdPart[] newArray(int i2) {
                return new SideIdPart[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SideIdPart(IdConfig.Side side) {
            super(0);
            Intrinsics.checkNotNullParameter(side, "side");
            this.side = side;
        }

        public static SideIdPart copy$default(SideIdPart sideIdPart, IdConfig.Side side, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                side = sideIdPart.side;
            }
            sideIdPart.getClass();
            Intrinsics.checkNotNullParameter(side, "side");
            return new SideIdPart(side);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SideIdPart) && this.side == ((SideIdPart) obj).side;
        }

        public final int hashCode() {
            return this.side.hashCode();
        }

        public final String toString() {
            return "SideIdPart(side=" + this.side + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.side.name());
        }
    }

    private IdPart() {
    }

    public /* synthetic */ IdPart(int i2) {
        this();
    }
}

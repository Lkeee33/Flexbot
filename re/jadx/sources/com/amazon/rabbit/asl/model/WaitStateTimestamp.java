package com.amazon.rabbit.asl.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.google.gson.annotations.SerializedName;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: States.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/asl/model/WaitStateTimestamp;", "Lcom/amazon/rabbit/asl/model/WaitState;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "Ljava/util/Date;", "<init>", "(Ljava/util/Date;)V", "getTimestamp", "()Ljava/util/Date;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WaitStateTimestamp extends WaitState {

    @SerializedName("Timestamp")
    private final Date timestamp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaitStateTimestamp(Date timestamp) {
        super(null, null, 3, null);
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.timestamp = timestamp;
    }

    public static /* synthetic */ WaitStateTimestamp copy$default(WaitStateTimestamp waitStateTimestamp, Date date, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            date = waitStateTimestamp.timestamp;
        }
        return waitStateTimestamp.copy(date);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Date getTimestamp() {
        return this.timestamp;
    }

    public final WaitStateTimestamp copy(Date timestamp) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        return new WaitStateTimestamp(timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof WaitStateTimestamp) && Intrinsics.areEqual(this.timestamp, ((WaitStateTimestamp) other).timestamp);
    }

    public final Date getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return this.timestamp.hashCode();
    }

    public String toString() {
        return "WaitStateTimestamp(timestamp=" + this.timestamp + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

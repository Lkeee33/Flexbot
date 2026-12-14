package com.amazon.rabbit.asl.model;

import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: compiled from: States.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/asl/model/WaitStateSeconds;", "Lcom/amazon/rabbit/asl/model/WaitState;", "seconds", "", "<init>", "(J)V", "getSeconds", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WaitStateSeconds extends WaitState {

    @SerializedName("Seconds")
    private final long seconds;

    public WaitStateSeconds(long j2) {
        super(null, null, 3, null);
        this.seconds = j2;
    }

    public static /* synthetic */ WaitStateSeconds copy$default(WaitStateSeconds waitStateSeconds, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = waitStateSeconds.seconds;
        }
        return waitStateSeconds.copy(j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getSeconds() {
        return this.seconds;
    }

    public final WaitStateSeconds copy(long seconds) {
        return new WaitStateSeconds(seconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof WaitStateSeconds) && this.seconds == ((WaitStateSeconds) other).seconds;
    }

    public final long getSeconds() {
        return this.seconds;
    }

    public int hashCode() {
        return Long.hashCode(this.seconds);
    }

    public String toString() {
        return MuxerUtil$$ExternalSyntheticOutline0.m(this.seconds, "WaitStateSeconds(seconds=", CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

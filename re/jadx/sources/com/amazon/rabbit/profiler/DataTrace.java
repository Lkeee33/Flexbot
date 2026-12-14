package com.amazon.rabbit.profiler;

import android.net.TrafficStats;
import androidx.compose.material3.DatePickerDefaults$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: Trace.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0010J\n\u0010\u0012\u001a\u00020\u0013H\u0096\u0080\u0004R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/profiler/DataTrace;", "", "<init>", "()V", "beginRxBytes", "", "beginTxBytes", "deltaRxBytes", "getDeltaRxBytes", "()J", "setDeltaRxBytes", "(J)V", "deltaTxBytes", "getDeltaTxBytes", "setDeltaTxBytes", "begin", "", "end", "toString", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class DataTrace {
    private long beginRxBytes;
    private long beginTxBytes;
    private long deltaRxBytes = -1;
    private long deltaTxBytes = -1;

    public final void begin() {
        this.beginRxBytes = TrafficStats.getTotalRxBytes();
        this.beginTxBytes = TrafficStats.getTotalTxBytes();
    }

    public final void end() {
        if (this.beginRxBytes != -1) {
            this.deltaRxBytes = TrafficStats.getTotalRxBytes() - this.beginRxBytes;
            this.deltaTxBytes = TrafficStats.getTotalTxBytes() - this.beginTxBytes;
        }
    }

    public final long getDeltaRxBytes() {
        return this.deltaRxBytes;
    }

    public final long getDeltaTxBytes() {
        return this.deltaTxBytes;
    }

    public final void setDeltaRxBytes(long j2) {
        this.deltaRxBytes = j2;
    }

    public final void setDeltaTxBytes(long j2) {
        this.deltaTxBytes = j2;
    }

    public String toString() {
        if (this.beginRxBytes == -1) {
            return "unsupported";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        return DatePickerDefaults$$ExternalSyntheticOutline0.m("[Rx=%s, Tx=%s]", "format(...)", 2, new Object[]{Long.valueOf(this.deltaRxBytes), Long.valueOf(this.deltaTxBytes)});
    }
}

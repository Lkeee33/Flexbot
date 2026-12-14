package com.amazon.rabbit.profiler;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.parser.CLElement$$ExternalSyntheticOutline0;
import com.amazon.geo.mapsv2.internal.ActionJournalCrashListener;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoryMarker.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/profiler/MemoryMarker;", "", "usedMemory", "", ActionJournalCrashListener.ACTION_JOURNAL_LOG_TIME, "", "<init>", "(IJ)V", "getUsedMemory", "()I", "setUsedMemory", "(I)V", "getTime", "()J", "setTime", "(J)V", "toCsv", "", "builder", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MemoryMarker {
    public static final int $stable = 8;
    private long time;
    private int usedMemory;

    public MemoryMarker() {
        this(0, 0L, 3, null);
    }

    public MemoryMarker(int i2, long j2) {
        this.usedMemory = i2;
        this.time = j2;
    }

    public /* synthetic */ MemoryMarker(int i2, long j2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? 0L : j2);
    }

    public final long getTime() {
        return this.time;
    }

    public final int getUsedMemory() {
        return this.usedMemory;
    }

    public final void setTime(long j2) {
        this.time = j2;
    }

    public final void setUsedMemory(int i2) {
        this.usedMemory = i2;
    }

    public final String toCsv(StringBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.append("memoryMetric");
        builder.append(",");
        builder.append(this.usedMemory);
        builder.append(",");
        CLElement$$ExternalSyntheticOutline0.m(this.time, ",", "1", builder);
        builder.append("\n");
        String string = builder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}

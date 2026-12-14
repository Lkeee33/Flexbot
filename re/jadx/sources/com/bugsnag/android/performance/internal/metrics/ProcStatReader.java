package com.bugsnag.android.performance.internal.metrics;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProcStatReader.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class ProcStatReader {
    public static final int BUFFER_SIZE = 256;
    public static final int BYTE_MASK = 255;
    public static final Companion Companion = new Companion(0);
    public static final int FIELDS_TO_SKIP = 10;
    public static final int NINE_CODE = 57;
    public static final int ZERO_CODE = 48;
    public final ByteBuffer buffer;
    public final String path;

    /* JADX INFO: compiled from: ProcStatReader.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bugsnag/android/performance/internal/metrics/ProcStatReader$Companion;", "", "()V", "BUFFER_SIZE", "", "BYTE_MASK", "FIELDS_TO_SKIP", "NINE_CODE", "ZERO_CODE", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: ProcStatReader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/bugsnag/android/performance/internal/metrics/ProcStatReader$Stat;", "", "<init>", "()V", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Stat {
        public int counter;
        public long cstime;
        public long cutime;
        public long itrealvalue;
        public int priority;
        public long rss;
        public long starttime;
        public char state;
        public long stime;
        public long timeout;
        public long utime;
        public long vsize;

        public Stat() {
            this(' ', 0L, 0L, 0L, 0L, 0, 0, 0L, 0L, 0L, 0L, 0L);
        }

        public Stat(char c2, long j2, long j3, long j4, long j5, int i2, int i3, long j6, long j7, long j8, long j9, long j10) {
            this.state = c2;
            this.utime = j2;
            this.stime = j3;
            this.cutime = j4;
            this.cstime = j5;
            this.counter = i2;
            this.priority = i3;
            this.timeout = j6;
            this.itrealvalue = j7;
            this.starttime = j8;
            this.vsize = j9;
            this.rss = j10;
        }

        public static Stat copy$default(Stat stat, char c2, long j2, long j3, long j4, long j5, int i2, int i3, long j6, long j7, long j8, long j9, long j10, int i4, Object obj) {
            char c3 = (i4 & 1) != 0 ? stat.state : c2;
            long j11 = (i4 & 2) != 0 ? stat.utime : j2;
            long j12 = (i4 & 4) != 0 ? stat.stime : j3;
            long j13 = (i4 & 8) != 0 ? stat.cutime : j4;
            long j14 = (i4 & 16) != 0 ? stat.cstime : j5;
            int i5 = (i4 & 32) != 0 ? stat.counter : i2;
            int i6 = (i4 & 64) != 0 ? stat.priority : i3;
            long j15 = (i4 & 128) != 0 ? stat.timeout : j6;
            char c4 = c3;
            long j16 = j11;
            long j17 = (i4 & 256) != 0 ? stat.itrealvalue : j7;
            long j18 = (i4 & 512) != 0 ? stat.starttime : j8;
            long j19 = (i4 & 1024) != 0 ? stat.vsize : j9;
            long j20 = (i4 & 2048) != 0 ? stat.rss : j10;
            stat.getClass();
            return new Stat(c4, j16, j12, j13, j14, i5, i6, j15, j17, j18, j19, j20);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Stat)) {
                return false;
            }
            Stat stat = (Stat) obj;
            return this.state == stat.state && this.utime == stat.utime && this.stime == stat.stime && this.cutime == stat.cutime && this.cstime == stat.cstime && this.counter == stat.counter && this.priority == stat.priority && this.timeout == stat.timeout && this.itrealvalue == stat.itrealvalue && this.starttime == stat.starttime && this.vsize == stat.vsize && this.rss == stat.rss;
        }

        public final int hashCode() {
            return Long.hashCode(this.rss) + F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline0.m(this.priority, F$$ExternalSyntheticOutline0.m(this.counter, F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(Character.hashCode(this.state) * 31, 31, this.utime), 31, this.stime), 31, this.cutime), 31, this.cstime), 31), 31), 31, this.timeout), 31, this.itrealvalue), 31, this.starttime), 31, this.vsize);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Stat(state=");
            sb.append(this.state);
            sb.append(", utime=");
            sb.append(this.utime);
            sb.append(", stime=");
            sb.append(this.stime);
            sb.append(", cutime=");
            sb.append(this.cutime);
            sb.append(", cstime=");
            sb.append(this.cstime);
            sb.append(", counter=");
            sb.append(this.counter);
            sb.append(", priority=");
            sb.append(this.priority);
            sb.append(", timeout=");
            sb.append(this.timeout);
            sb.append(", itrealvalue=");
            sb.append(this.itrealvalue);
            sb.append(", starttime=");
            sb.append(this.starttime);
            sb.append(", vsize=");
            sb.append(this.vsize);
            sb.append(", rss=");
            return BackEventCompat$$ExternalSyntheticOutline3.m(sb, this.rss, ')');
        }
    }

    public ProcStatReader(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(256);
        byteBufferAllocateDirect.order(ByteOrder.BIG_ENDIAN);
        this.buffer = byteBufferAllocateDirect;
    }

    public final long parseLong() {
        ByteBuffer buffer = this.buffer;
        boolean z2 = (buffer.get(buffer.position()) & 255) == 45;
        if (z2) {
            buffer.get();
        }
        long j2 = 0;
        while (buffer.hasRemaining()) {
            Intrinsics.checkNotNullExpressionValue(buffer, "buffer");
            int i2 = buffer.get() & 255;
            if (i2 == 32) {
                break;
            }
            if (48 <= i2 && i2 < 58) {
                j2 = (j2 * 10) + ((long) (i2 - 48));
            }
        }
        return z2 ? -j2 : j2;
    }
}

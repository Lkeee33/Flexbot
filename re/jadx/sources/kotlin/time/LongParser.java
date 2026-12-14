package kotlin.time;

import kotlin.Metadata;

/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class LongParser {
    public final boolean allowSign;
    public final long lastDigitMax;
    public final long overflowLimit;
    public final long overflowThreshold;
    public static final Companion Companion = new Companion(0);
    private static final LongParser iso = new LongParser(4611686018427387903L, true);

    /* JADX INFO: renamed from: default, reason: not valid java name */
    private static final LongParser f163default = new LongParser(Long.MAX_VALUE, false);

    /* JADX INFO: compiled from: Duration.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/time/LongParser$Companion;", "", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public LongParser(long j2, boolean z2) {
        this.overflowLimit = j2;
        this.allowSign = z2;
        long j3 = 10;
        this.overflowThreshold = j2 / j3;
        this.lastDigitMax = j2 % j3;
    }
}

package com.withpersona.sdk2.jsonlogic.string;

import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import kotlin.Metadata;

/* JADX INFO: compiled from: Trim.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/string/TrimMode;", "", "<init>", "()V", PickupPreReqMetricsDelegateImpl.START, "End", "BothEnds", "Lcom/withpersona/sdk2/jsonlogic/string/TrimMode$BothEnds;", "Lcom/withpersona/sdk2/jsonlogic/string/TrimMode$End;", "Lcom/withpersona/sdk2/jsonlogic/string/TrimMode$Start;", "operations-stdlib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class TrimMode {

    /* JADX INFO: compiled from: Trim.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/string/TrimMode$BothEnds;", "Lcom/withpersona/sdk2/jsonlogic/string/TrimMode;", "<init>", "()V", "operations-stdlib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BothEnds extends TrimMode {
        public static final BothEnds INSTANCE = new BothEnds();

        private BothEnds() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: Trim.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/string/TrimMode$End;", "Lcom/withpersona/sdk2/jsonlogic/string/TrimMode;", "<init>", "()V", "operations-stdlib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class End extends TrimMode {
        public static final End INSTANCE = new End();

        private End() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: Trim.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/string/TrimMode$Start;", "Lcom/withpersona/sdk2/jsonlogic/string/TrimMode;", "<init>", "()V", "operations-stdlib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Start extends TrimMode {
        public static final Start INSTANCE = new Start();

        private Start() {
            super(0);
        }
    }

    private TrimMode() {
    }

    public /* synthetic */ TrimMode(int i2) {
        this();
    }
}

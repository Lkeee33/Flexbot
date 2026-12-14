package com.withpersona.sdk2.jsonlogic;

import kotlin.Metadata;

/* JADX INFO: compiled from: Drop.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/DropMode;", "", "<init>", "()V", "First", "Last", "Unknown", "Lcom/withpersona/sdk2/jsonlogic/DropMode$First;", "Lcom/withpersona/sdk2/jsonlogic/DropMode$Last;", "Lcom/withpersona/sdk2/jsonlogic/DropMode$Unknown;", "operations-stdlib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DropMode {

    /* JADX INFO: compiled from: Drop.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/DropMode$First;", "Lcom/withpersona/sdk2/jsonlogic/DropMode;", "<init>", "()V", "operations-stdlib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class First extends DropMode {
        public static final First INSTANCE = new First();

        private First() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: Drop.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/DropMode$Last;", "Lcom/withpersona/sdk2/jsonlogic/DropMode;", "<init>", "()V", "operations-stdlib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Last extends DropMode {
        public static final Last INSTANCE = new Last();

        private Last() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: Drop.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/DropMode$Unknown;", "Lcom/withpersona/sdk2/jsonlogic/DropMode;", "<init>", "()V", "operations-stdlib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Unknown extends DropMode {
        public static final Unknown INSTANCE = new Unknown();

        private Unknown() {
            super(0);
        }
    }

    private DropMode() {
    }

    public /* synthetic */ DropMode(int i2) {
        this();
    }
}

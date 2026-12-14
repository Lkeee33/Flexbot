package com.withpersona.sdk2.jsonlogic.array;

import kotlin.Metadata;

/* JADX INFO: compiled from: Sort.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/array/SortOrder;", "", "<init>", "()V", "Descending", "Ascending", "Unknown", "Lcom/withpersona/sdk2/jsonlogic/array/SortOrder$Ascending;", "Lcom/withpersona/sdk2/jsonlogic/array/SortOrder$Descending;", "Lcom/withpersona/sdk2/jsonlogic/array/SortOrder$Unknown;", "operations-stdlib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class SortOrder {

    /* JADX INFO: compiled from: Sort.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/array/SortOrder$Ascending;", "Lcom/withpersona/sdk2/jsonlogic/array/SortOrder;", "<init>", "()V", "operations-stdlib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Ascending extends SortOrder {
        public static final Ascending INSTANCE = new Ascending();

        private Ascending() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: Sort.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/array/SortOrder$Descending;", "Lcom/withpersona/sdk2/jsonlogic/array/SortOrder;", "<init>", "()V", "operations-stdlib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Descending extends SortOrder {
        public static final Descending INSTANCE = new Descending();

        private Descending() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: Sort.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/array/SortOrder$Unknown;", "Lcom/withpersona/sdk2/jsonlogic/array/SortOrder;", "<init>", "()V", "operations-stdlib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Unknown extends SortOrder {
        public static final Unknown INSTANCE = new Unknown();

        private Unknown() {
            super(0);
        }
    }

    private SortOrder() {
    }

    public /* synthetic */ SortOrder(int i2) {
        this();
    }
}

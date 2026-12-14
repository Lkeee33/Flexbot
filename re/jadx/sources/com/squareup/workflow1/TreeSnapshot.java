package com.squareup.workflow1;

import com.squareup.workflow1.internal.WorkflowNodeId;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.ByteString;

/* JADX INFO: compiled from: TreeSnapshot.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class TreeSnapshot {
    public static final Companion Companion = new Companion(0);
    public final Lazy childTreeSnapshots$delegate;
    public final Lazy workflowSnapshot$delegate;

    /* JADX INFO: compiled from: TreeSnapshot.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/squareup/workflow1/TreeSnapshot$Companion;", "", "<init>", "()V", "wf1-workflow-runtime"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static TreeSnapshot parse(ByteString bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            final Buffer buffer = new Buffer();
            buffer.m23041write(bytes);
            ByteString byteString = Snapshots.readByteStringWithLength(buffer);
            Snapshot.Companion.getClass();
            Intrinsics.checkNotNullParameter(byteString, "byteString");
            return new TreeSnapshot(new Snapshot(new Snapshot$Companion$of$2(byteString)), new Function0<Map<WorkflowNodeId, ? extends TreeSnapshot>>() { // from class: com.squareup.workflow1.TreeSnapshot$Companion$parse$1$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Map<WorkflowNodeId, ? extends TreeSnapshot> invoke() throws EOFException {
                    Buffer buffer2 = buffer;
                    int i2 = buffer2.readInt();
                    Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder(i2);
                    int i3 = 0;
                    while (i3 < i2) {
                        i3++;
                        ByteString bytes2 = Snapshots.readByteStringWithLength(buffer2);
                        WorkflowNodeId.Companion.getClass();
                        Intrinsics.checkNotNullParameter(bytes2, "bytes");
                        Buffer buffer3 = new Buffer();
                        buffer3.m23041write(bytes2);
                        ByteString byteStringWithLength = Snapshots.readByteStringWithLength(buffer3);
                        WorkflowIdentifier.Companion.getClass();
                        WorkflowNodeId workflowNodeId = new WorkflowNodeId(WorkflowIdentifier.Companion.parse(byteStringWithLength), Snapshots.readUtf8WithLength(buffer3));
                        ByteString byteStringWithLength2 = Snapshots.readByteStringWithLength(buffer2);
                        TreeSnapshot.Companion.getClass();
                        mapCreateMapBuilder.put(workflowNodeId, TreeSnapshot.Companion.parse(byteStringWithLength2));
                    }
                    return MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
                }
            });
        }
    }

    public TreeSnapshot(final Snapshot snapshot, Function0<? extends Map<WorkflowNodeId, TreeSnapshot>> childTreeSnapshots) {
        Intrinsics.checkNotNullParameter(childTreeSnapshots, "childTreeSnapshots");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.workflowSnapshot$delegate = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<Snapshot>() { // from class: com.squareup.workflow1.TreeSnapshot$workflowSnapshot$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Snapshot invoke() {
                Snapshot snapshot2 = snapshot;
                if (snapshot2 == null || snapshot2.bytes().getSize$okio() == 0) {
                    return null;
                }
                return snapshot2;
            }
        });
        this.childTreeSnapshots$delegate = LazyKt.lazy(lazyThreadSafetyMode, (Function0) childTreeSnapshots);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TreeSnapshot)) {
            return false;
        }
        TreeSnapshot treeSnapshot = (TreeSnapshot) obj;
        return Intrinsics.areEqual((Snapshot) treeSnapshot.workflowSnapshot$delegate.getValue(), (Snapshot) this.workflowSnapshot$delegate.getValue()) && Intrinsics.areEqual((Map) treeSnapshot.childTreeSnapshots$delegate.getValue(), (Map) this.childTreeSnapshots$delegate.getValue());
    }

    public final int hashCode() {
        Snapshot snapshot = (Snapshot) this.workflowSnapshot$delegate.getValue();
        return ((Map) this.childTreeSnapshots$delegate.getValue()).hashCode() + ((snapshot == null ? 0 : snapshot.hashCode()) * 31);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0069  */
    /* JADX WARN: Multi-variable type inference failed */
    public final ByteString toByteString() throws IOException {
        ByteString byteString;
        Pair pair;
        Buffer buffer = new Buffer();
        Snapshot snapshot = (Snapshot) this.workflowSnapshot$delegate.getValue();
        ByteString byteStringBytes = snapshot == null ? null : snapshot.bytes();
        if (byteStringBytes == null) {
            byteStringBytes = ByteString.EMPTY;
        }
        Snapshots.writeByteStringWithLength(buffer, byteStringBytes);
        Map map = (Map) this.childTreeSnapshots$delegate.getValue();
        ArrayList<Pair> arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            WorkflowNodeId workflowNodeId = (WorkflowNodeId) entry.getKey();
            TreeSnapshot treeSnapshot = (TreeSnapshot) entry.getValue();
            ByteString byteStringOrNull = workflowNodeId.identifier.toByteStringOrNull();
            if (byteStringOrNull == null) {
                byteString = null;
            } else {
                Buffer buffer2 = new Buffer();
                Snapshots.writeByteStringWithLength(buffer2, byteStringOrNull);
                Snapshots.writeUtf8WithLength(buffer2, workflowNodeId.name);
                byteString = buffer2.readByteString(buffer2.size);
            }
            if (byteString == null) {
                pair = null;
            } else {
                ByteString byteString2 = treeSnapshot.toByteString();
                if (byteString2.getSize$okio() == 0) {
                    byteString2 = null;
                }
                if (byteString2 == null) {
                    pair = null;
                } else {
                    pair = new Pair(byteString, byteString2);
                }
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        buffer.m23046writeInt(arrayList.size());
        for (Pair pair2 : arrayList) {
            ByteString byteString3 = (ByteString) pair2.first;
            ByteString byteString4 = (ByteString) pair2.second;
            Snapshots.writeByteStringWithLength(buffer, byteString3);
            Snapshots.writeByteStringWithLength(buffer, byteString4);
        }
        return buffer.readByteString(buffer.size);
    }
}

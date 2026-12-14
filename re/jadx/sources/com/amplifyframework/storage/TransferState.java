package com.amplifyframework.storage;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransferState.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/amplifyframework/storage/TransferState;", "", "<init>", "(Ljava/lang/String;I)V", "WAITING", "IN_PROGRESS", "PAUSED", "RESUMED_WAITING", "COMPLETED", "CANCELED", "PENDING_FAILED", "FAILED", "PART_COMPLETED", "PENDING_CANCEL", "PENDING_PAUSE", "UNKNOWN", "Companion", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum TransferState {
    WAITING,
    IN_PROGRESS,
    PAUSED,
    RESUMED_WAITING,
    COMPLETED,
    CANCELED,
    PENDING_FAILED,
    FAILED,
    PART_COMPLETED,
    PENDING_CANCEL,
    PENDING_PAUSE,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: TransferState.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0012\u0010\b\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010\u000b\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010\f\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¨\u0006\r"}, d2 = {"Lcom/amplifyframework/storage/TransferState$Companion;", "", "<init>", "()V", "getState", "Lcom/amplifyframework/storage/TransferState;", "state", "", "isStarted", "", "isInTerminalState", "isPaused", "isCancelled", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final TransferState getState(String state) {
            Intrinsics.checkNotNullParameter(state, "state");
            try {
                return TransferState.valueOf(state);
            } catch (IllegalArgumentException unused) {
                return TransferState.UNKNOWN;
            }
        }

        @JvmStatic
        public final boolean isCancelled(TransferState state) {
            return CollectionsKt___CollectionsKt.contains(SetsKt__SetsKt.setOf((Object[]) new TransferState[]{TransferState.PENDING_CANCEL, TransferState.CANCELED}), state);
        }

        @JvmStatic
        public final boolean isInTerminalState(TransferState state) {
            return CollectionsKt___CollectionsKt.contains(SetsKt__SetsKt.setOf((Object[]) new TransferState[]{TransferState.COMPLETED, TransferState.CANCELED, TransferState.FAILED, TransferState.PART_COMPLETED}), state);
        }

        @JvmStatic
        public final boolean isPaused(TransferState state) {
            return CollectionsKt___CollectionsKt.contains(SetsKt__SetsKt.setOf((Object[]) new TransferState[]{TransferState.PENDING_PAUSE, TransferState.PAUSED}), state);
        }

        @JvmStatic
        public final boolean isStarted(TransferState state) {
            return CollectionsKt___CollectionsKt.contains(SetsKt__SetsKt.setOf((Object[]) new TransferState[]{TransferState.WAITING, TransferState.IN_PROGRESS, TransferState.RESUMED_WAITING}), state);
        }
    }

    public static EnumEntries<TransferState> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final TransferState getState(String str) {
        return INSTANCE.getState(str);
    }

    @JvmStatic
    public static final boolean isCancelled(TransferState transferState) {
        return INSTANCE.isCancelled(transferState);
    }

    @JvmStatic
    public static final boolean isInTerminalState(TransferState transferState) {
        return INSTANCE.isInTerminalState(transferState);
    }

    @JvmStatic
    public static final boolean isPaused(TransferState transferState) {
        return INSTANCE.isPaused(transferState);
    }

    @JvmStatic
    public static final boolean isStarted(TransferState transferState) {
        return INSTANCE.isStarted(transferState);
    }
}

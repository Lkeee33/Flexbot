package com.amazon.rabbit.android.securedelivery.utils;

import com.amazon.ags.APStateEnum;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.messagebroker.GetUserDataMessageEmitterKt;
import com.amazon.rabbit.platform.metrics.StateEventScope;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GarageUnlockStateHolder.kt */
/* JADX INFO: loaded from: classes11.dex */
@Singleton
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0003$%&B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0014\u001a\u00020\bJ\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0011J \u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u000e\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0006J\u000e\u0010!\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0006J\u0010\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\fH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/utils/GarageUnlockStateHolder;", "", "<init>", "()V", "listeners", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/amazon/rabbit/android/securedelivery/utils/GarageUnlockStateHolder$Listener;", "currentAttempt", "", "openedDoor", "Lcom/amazon/rabbit/android/securedelivery/utils/GarageUnlockStateHolder$OpenedDoor;", "value", "Lcom/amazon/rabbit/android/securedelivery/utils/GarageUnlockStateHolder$State;", "state", "getState", "()Lcom/amazon/rabbit/android/securedelivery/utils/GarageUnlockStateHolder$State;", "unlockInProgress", "", "getUnlockInProgress", "()Z", "unlockStarted", "unlockFinished", "", "attempt", "unlocked", "doorOpened", "runId", "", "initialAccessPointState", "Lcom/amazon/ags/APStateEnum;", "openedDoorInitialState", GetUserDataMessageEmitterKt.SUBSCRIBE, "listener", "unsubscribe", "updateState", "newState", StateEventScope.eventScopeName, "Listener", "OpenedDoor", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GarageUnlockStateHolder {
    private int currentAttempt;
    private final CopyOnWriteArraySet<Listener> listeners = new CopyOnWriteArraySet<>();
    private OpenedDoor openedDoor;
    private State state;

    /* JADX INFO: compiled from: GarageUnlockStateHolder.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/utils/GarageUnlockStateHolder$Listener;", "", "onStateChanged", "", "state", "Lcom/amazon/rabbit/android/securedelivery/utils/GarageUnlockStateHolder$State;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Listener {
        void onStateChanged(State state);
    }

    /* JADX INFO: compiled from: GarageUnlockStateHolder.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/utils/GarageUnlockStateHolder$OpenedDoor;", "", "runId", "", "initialAccessPointState", "Lcom/amazon/ags/APStateEnum;", "<init>", "(Ljava/lang/String;Lcom/amazon/ags/APStateEnum;)V", "getRunId", "()Ljava/lang/String;", "getInitialAccessPointState", "()Lcom/amazon/ags/APStateEnum;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OpenedDoor {
        private final APStateEnum initialAccessPointState;
        private final String runId;

        public OpenedDoor(String str, APStateEnum initialAccessPointState) {
            Intrinsics.checkNotNullParameter(initialAccessPointState, "initialAccessPointState");
            this.runId = str;
            this.initialAccessPointState = initialAccessPointState;
        }

        public static /* synthetic */ OpenedDoor copy$default(OpenedDoor openedDoor, String str, APStateEnum aPStateEnum, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = openedDoor.runId;
            }
            if ((i2 & 2) != 0) {
                aPStateEnum = openedDoor.initialAccessPointState;
            }
            return openedDoor.copy(str, aPStateEnum);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRunId() {
            return this.runId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final APStateEnum getInitialAccessPointState() {
            return this.initialAccessPointState;
        }

        public final OpenedDoor copy(String runId, APStateEnum initialAccessPointState) {
            Intrinsics.checkNotNullParameter(initialAccessPointState, "initialAccessPointState");
            return new OpenedDoor(runId, initialAccessPointState);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenedDoor)) {
                return false;
            }
            OpenedDoor openedDoor = (OpenedDoor) other;
            return Intrinsics.areEqual(this.runId, openedDoor.runId) && this.initialAccessPointState == openedDoor.initialAccessPointState;
        }

        public final APStateEnum getInitialAccessPointState() {
            return this.initialAccessPointState;
        }

        public final String getRunId() {
            return this.runId;
        }

        public int hashCode() {
            String str = this.runId;
            return this.initialAccessPointState.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public String toString() {
            return "OpenedDoor(runId=" + this.runId + ", initialAccessPointState=" + this.initialAccessPointState + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: GarageUnlockStateHolder.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/utils/GarageUnlockStateHolder$State;", "", "<init>", "(Ljava/lang/String;I)V", "IN_PROGRESS", "UNLOCKED", "FAILED", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum State {
        IN_PROGRESS,
        UNLOCKED,
        FAILED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }
    }

    @Inject
    public GarageUnlockStateHolder() {
    }

    private final void updateState(State newState) {
        this.state = newState;
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((Listener) it.next()).onStateChanged(newState);
        }
    }

    public final synchronized void doorOpened(int attempt, String runId, APStateEnum initialAccessPointState) {
        Intrinsics.checkNotNullParameter(initialAccessPointState, "initialAccessPointState");
        if (attempt == this.currentAttempt && this.state == State.UNLOCKED) {
            this.openedDoor = new OpenedDoor(runId, initialAccessPointState);
        }
    }

    public final synchronized State getState() {
        return this.state;
    }

    public final synchronized boolean getUnlockInProgress() {
        return this.state == State.IN_PROGRESS;
    }

    public final synchronized APStateEnum openedDoorInitialState(String runId) {
        APStateEnum initialAccessPointState;
        initialAccessPointState = null;
        if (runId != null) {
            OpenedDoor openedDoor = this.openedDoor;
            if (openedDoor != null) {
                if (!Intrinsics.areEqual(openedDoor.getRunId(), runId)) {
                    openedDoor = null;
                }
                if (openedDoor != null) {
                    initialAccessPointState = openedDoor.getInitialAccessPointState();
                }
            }
        }
        return initialAccessPointState;
    }

    public final synchronized void subscribe(Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.add(listener);
        listener.onStateChanged(this.state);
    }

    public final synchronized void unlockFinished(int attempt, boolean unlocked) {
        try {
            if (attempt == this.currentAttempt && this.state == State.IN_PROGRESS) {
                updateState(unlocked ? State.UNLOCKED : State.FAILED);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized int unlockStarted() {
        this.currentAttempt++;
        updateState(State.IN_PROGRESS);
        return this.currentAttempt;
    }

    public final synchronized void unsubscribe(Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.remove(listener);
    }
}

package com.amazon.rabbit.doorstepservices.presentation.enterpassword;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: EnterPasswordInteractor.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/ResendState;", "", "<init>", "()V", "HIDDEN", "DISABLED", "ENABLED", "Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/ResendState$DISABLED;", "Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/ResendState$ENABLED;", "Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/ResendState$HIDDEN;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ResendState {

    /* JADX INFO: compiled from: EnterPasswordInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/ResendState$DISABLED;", "Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/ResendState;", "timerDuration", "", "disableOnFinish", "", "<init>", "(JZ)V", "getTimerDuration", "()J", "getDisableOnFinish", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DISABLED extends ResendState {
        private final boolean disableOnFinish;
        private final long timerDuration;

        public DISABLED() {
            this(0L, false, 3, null);
        }

        public DISABLED(long j2, boolean z2) {
            super(null);
            this.timerDuration = j2;
            this.disableOnFinish = z2;
        }

        public /* synthetic */ DISABLED(long j2, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? false : z2);
        }

        public static /* synthetic */ DISABLED copy$default(DISABLED disabled, long j2, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = disabled.timerDuration;
            }
            if ((i2 & 2) != 0) {
                z2 = disabled.disableOnFinish;
            }
            return disabled.copy(j2, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getTimerDuration() {
            return this.timerDuration;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getDisableOnFinish() {
            return this.disableOnFinish;
        }

        public final DISABLED copy(long timerDuration, boolean disableOnFinish) {
            return new DISABLED(timerDuration, disableOnFinish);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DISABLED)) {
                return false;
            }
            DISABLED disabled = (DISABLED) other;
            return this.timerDuration == disabled.timerDuration && this.disableOnFinish == disabled.disableOnFinish;
        }

        public final boolean getDisableOnFinish() {
            return this.disableOnFinish;
        }

        public final long getTimerDuration() {
            return this.timerDuration;
        }

        public int hashCode() {
            return Boolean.hashCode(this.disableOnFinish) + (Long.hashCode(this.timerDuration) * 31);
        }

        public String toString() {
            return "DISABLED(timerDuration=" + this.timerDuration + ", disableOnFinish=" + this.disableOnFinish + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: EnterPasswordInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/ResendState$ENABLED;", "Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/ResendState;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ENABLED extends ResendState {
        public static final ENABLED INSTANCE = new ENABLED();

        private ENABLED() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: EnterPasswordInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/ResendState$HIDDEN;", "Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/ResendState;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HIDDEN extends ResendState {
        public static final HIDDEN INSTANCE = new HIDDEN();

        private HIDDEN() {
            super(null);
        }
    }

    private ResendState() {
    }

    public /* synthetic */ ResendState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

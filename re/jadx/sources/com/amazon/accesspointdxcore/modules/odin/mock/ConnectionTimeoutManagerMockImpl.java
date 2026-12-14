package com.amazon.accesspointdxcore.modules.odin.mock;

import com.amazon.accesspointdxcore.interfaces.odin.listeners.ResetConnectionTimeoutListener;
import com.amazon.accesspointdxcore.model.common.enums.TimeoutType;
import com.amazon.accesspointdxcore.model.odin.enums.ResetConnectionTimeoutFailureReasonCode;
import com.amazon.accesspointdxcore.model.odin.failureReasons.ResetConnectionTimeoutFailureReason;
import com.amazon.accesspointdxcore.model.odin.requests.ResetConnectionTimeoutRequest;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes22.dex */
class ConnectionTimeoutManagerMockImpl {
    private Timer expiryTimer = new Timer();

    public class TimeoutTask extends TimerTask {
        private final Integer notifyBeforeTimeoutSeconds;
        private final ResetConnectionTimeoutListener timeoutListener;
        private TimeoutType timeoutType;

        public TimeoutTask(ResetConnectionTimeoutListener resetConnectionTimeoutListener, Integer num, TimeoutType timeoutType) {
            this.timeoutListener = resetConnectionTimeoutListener;
            this.notifyBeforeTimeoutSeconds = num;
            this.timeoutType = timeoutType;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                if (this.timeoutListener != null) {
                    TimeoutType timeoutType = TimeoutType.EXPIRY;
                    if (timeoutType.equals(this.timeoutType)) {
                        this.timeoutListener.onTimeout();
                        return;
                    }
                    this.timeoutListener.onAboutToTimeout(this.notifyBeforeTimeoutSeconds);
                    this.timeoutType = timeoutType;
                    ConnectionTimeoutManagerMockImpl.this.expiryTimer.schedule(ConnectionTimeoutManagerMockImpl.this.new TimeoutTask(this.timeoutListener, this.notifyBeforeTimeoutSeconds, timeoutType), this.notifyBeforeTimeoutSeconds.intValue() * 1000);
                }
            } catch (Exception unused) {
                this.timeoutListener.onFailure(((ResetConnectionTimeoutFailureReason.ResetConnectionTimeoutFailureReasonBuilder) ResetConnectionTimeoutFailureReason.builder().failureReasonCode(ResetConnectionTimeoutFailureReasonCode.ODIN_ERROR).failureMessage("DummyFailureMessage")).build());
            }
        }
    }

    public void removeTimer() {
        this.expiryTimer.cancel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void resetConnectionTimeout(ResetConnectionTimeoutRequest resetConnectionTimeoutRequest, ResetConnectionTimeoutListener resetConnectionTimeoutListener) {
        try {
            this.expiryTimer.schedule(new TimeoutTask(resetConnectionTimeoutListener, resetConnectionTimeoutRequest.getNotifyBeforeTimeout(), TimeoutType.ABOUT_TO_TIMEOUT), (resetConnectionTimeoutRequest.getIdleTimeout().intValue() - resetConnectionTimeoutRequest.getNotifyBeforeTimeout().intValue()) * 1000);
        } catch (Exception unused) {
            resetConnectionTimeoutListener.onFailure(((ResetConnectionTimeoutFailureReason.ResetConnectionTimeoutFailureReasonBuilder) ResetConnectionTimeoutFailureReason.builder().failureReasonCode(ResetConnectionTimeoutFailureReasonCode.ODIN_ERROR).failureMessage("DummyFailureMessage")).build());
        }
    }
}

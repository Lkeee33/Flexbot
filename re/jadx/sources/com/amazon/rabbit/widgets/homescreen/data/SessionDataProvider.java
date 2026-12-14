package com.amazon.rabbit.widgets.homescreen.data;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: SessionDataProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\tJ\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0004H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/widgets/homescreen/data/SessionDataProvider;", "", "sessionData", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/rabbit/widgets/homescreen/data/SessionDataProvider$SessionData;", "getSessionData", "()Lkotlinx/coroutines/flow/StateFlow;", "setSessionData", "", "SessionData", "widgets-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SessionDataProvider {

    /* JADX INFO: compiled from: SessionDataProvider.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000b\u001a\u00020\fHÖ\u0081\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/widgets/homescreen/data/SessionDataProvider$SessionData;", "", "isOnDuty", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "widgets-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SessionData {
        public static final int $stable = 0;
        private final boolean isOnDuty;

        public SessionData(boolean z2) {
            this.isOnDuty = z2;
        }

        public static /* synthetic */ SessionData copy$default(SessionData sessionData, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = sessionData.isOnDuty;
            }
            return sessionData.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsOnDuty() {
            return this.isOnDuty;
        }

        public final SessionData copy(boolean isOnDuty) {
            return new SessionData(isOnDuty);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SessionData) && this.isOnDuty == ((SessionData) other).isOnDuty;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isOnDuty);
        }

        public final boolean isOnDuty() {
            return this.isOnDuty;
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("SessionData(isOnDuty=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isOnDuty);
        }
    }

    StateFlow<SessionData> getSessionData();

    void setSessionData(SessionData sessionData);
}

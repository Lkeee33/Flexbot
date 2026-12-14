package com.amazon.rabbitjj.jackjack;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JJDriverSessionController.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bR\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/JJSessionState;", "", "info", "Lcom/amazon/rabbitjj/jackjack/JJSessionInfo;", "getInfo", "()Lcom/amazon/rabbitjj/jackjack/JJSessionInfo;", "NotStart", "Inactive", "Active", "Lcom/amazon/rabbitjj/jackjack/JJSessionState$Active;", "Lcom/amazon/rabbitjj/jackjack/JJSessionState$Inactive;", "Lcom/amazon/rabbitjj/jackjack/JJSessionState$NotStart;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface JJSessionState {

    /* JADX INFO: compiled from: JJDriverSessionController.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/JJSessionState$Active;", "Lcom/amazon/rabbitjj/jackjack/JJSessionState;", "info", "Lcom/amazon/rabbitjj/jackjack/JJSessionInfo;", "<init>", "(Lcom/amazon/rabbitjj/jackjack/JJSessionInfo;)V", "getInfo", "()Lcom/amazon/rabbitjj/jackjack/JJSessionInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Active implements JJSessionState {
        public static final int $stable = 0;
        private final JJSessionInfo info;

        public Active(JJSessionInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
            this.info = info;
        }

        public static /* synthetic */ Active copy$default(Active active, JJSessionInfo jJSessionInfo, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                jJSessionInfo = active.info;
            }
            return active.copy(jJSessionInfo);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final JJSessionInfo getInfo() {
            return this.info;
        }

        public final Active copy(JJSessionInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
            return new Active(info);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Active) && Intrinsics.areEqual(this.info, ((Active) other).info);
        }

        @Override // com.amazon.rabbitjj.jackjack.JJSessionState
        public JJSessionInfo getInfo() {
            return this.info;
        }

        public int hashCode() {
            return this.info.hashCode();
        }

        public String toString() {
            return "Active(info=" + this.info + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: JJDriverSessionController.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/JJSessionState$Inactive;", "Lcom/amazon/rabbitjj/jackjack/JJSessionState;", "info", "Lcom/amazon/rabbitjj/jackjack/JJSessionInfo;", "<init>", "(Lcom/amazon/rabbitjj/jackjack/JJSessionInfo;)V", "getInfo", "()Lcom/amazon/rabbitjj/jackjack/JJSessionInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Inactive implements JJSessionState {
        public static final int $stable = 0;
        private final JJSessionInfo info;

        public Inactive(JJSessionInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
            this.info = info;
        }

        public static /* synthetic */ Inactive copy$default(Inactive inactive, JJSessionInfo jJSessionInfo, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                jJSessionInfo = inactive.info;
            }
            return inactive.copy(jJSessionInfo);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final JJSessionInfo getInfo() {
            return this.info;
        }

        public final Inactive copy(JJSessionInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
            return new Inactive(info);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Inactive) && Intrinsics.areEqual(this.info, ((Inactive) other).info);
        }

        @Override // com.amazon.rabbitjj.jackjack.JJSessionState
        public JJSessionInfo getInfo() {
            return this.info;
        }

        public int hashCode() {
            return this.info.hashCode();
        }

        public String toString() {
            return "Inactive(info=" + this.info + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: JJDriverSessionController.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/JJSessionState$NotStart;", "Lcom/amazon/rabbitjj/jackjack/JJSessionState;", "<init>", "()V", "info", "Lcom/amazon/rabbitjj/jackjack/JJSessionInfo;", "getInfo", "()Lcom/amazon/rabbitjj/jackjack/JJSessionInfo;", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NotStart implements JJSessionState {
        public static final int $stable = 0;
        public static final NotStart INSTANCE = new NotStart();
        private static final JJSessionInfo info = null;

        private NotStart() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NotStart);
        }

        @Override // com.amazon.rabbitjj.jackjack.JJSessionState
        public JJSessionInfo getInfo() {
            return info;
        }

        public int hashCode() {
            return -1093085879;
        }

        public String toString() {
            return "NotStart";
        }
    }

    JJSessionInfo getInfo();
}

package com.amazon.flex.scheduling.dashboard;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.geospatial.offline.styles.OfflineStyleProviderImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InstantOffersAvailability.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/InstantOffersAvailability;", "", "settledOnline", "", "getSettledOnline", "()Ljava/lang/Boolean;", "Unavailable", OfflineStyleProviderImpl.OFFLINE_STATUS, "Online", "Failed", "Lcom/amazon/flex/scheduling/dashboard/InstantOffersAvailability$Failed;", "Lcom/amazon/flex/scheduling/dashboard/InstantOffersAvailability$Offline;", "Lcom/amazon/flex/scheduling/dashboard/InstantOffersAvailability$Online;", "Lcom/amazon/flex/scheduling/dashboard/InstantOffersAvailability$Unavailable;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface InstantOffersAvailability {

    /* JADX INFO: compiled from: InstantOffersAvailability.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Boolean getSettledOnline(InstantOffersAvailability instantOffersAvailability) {
            return InstantOffersAvailability.super.getSettledOnline();
        }
    }

    /* JADX INFO: compiled from: InstantOffersAvailability.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/InstantOffersAvailability$Failed;", "Lcom/amazon/flex/scheduling/dashboard/InstantOffersAvailability;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Failed implements InstantOffersAvailability {
        public static final int $stable = 0;
        public static final Failed INSTANCE = new Failed();

        private Failed() {
        }

        @Override // com.amazon.flex.scheduling.dashboard.InstantOffersAvailability
        public /* bridge */ Boolean getSettledOnline() {
            return super.getSettledOnline();
        }
    }

    /* JADX INFO: compiled from: InstantOffersAvailability.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/InstantOffersAvailability$Offline;", "Lcom/amazon/flex/scheduling/dashboard/InstantOffersAvailability;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Offline implements InstantOffersAvailability {
        public static final int $stable = 0;
        public static final Offline INSTANCE = new Offline();

        private Offline() {
        }

        @Override // com.amazon.flex.scheduling.dashboard.InstantOffersAvailability
        public /* bridge */ Boolean getSettledOnline() {
            return super.getSettledOnline();
        }
    }

    /* JADX INFO: compiled from: InstantOffersAvailability.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/InstantOffersAvailability$Online;", "Lcom/amazon/flex/scheduling/dashboard/InstantOffersAvailability;", "untilMillis", "", "untilText", "", "<init>", "(Ljava/lang/Long;Ljava/lang/String;)V", "getUntilMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getUntilText", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Long;Ljava/lang/String;)Lcom/amazon/flex/scheduling/dashboard/InstantOffersAvailability$Online;", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Online implements InstantOffersAvailability {
        public static final int $stable = 0;
        private final Long untilMillis;
        private final String untilText;

        /* JADX WARN: Multi-variable type inference failed */
        public Online() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public Online(Long l2, String str) {
            this.untilMillis = l2;
            this.untilText = str;
        }

        public /* synthetic */ Online(Long l2, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : l2, (i2 & 2) != 0 ? null : str);
        }

        public static /* synthetic */ Online copy$default(Online online, Long l2, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                l2 = online.untilMillis;
            }
            if ((i2 & 2) != 0) {
                str = online.untilText;
            }
            return online.copy(l2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Long getUntilMillis() {
            return this.untilMillis;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUntilText() {
            return this.untilText;
        }

        public final Online copy(Long untilMillis, String untilText) {
            return new Online(untilMillis, untilText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Online)) {
                return false;
            }
            Online online = (Online) other;
            return Intrinsics.areEqual(this.untilMillis, online.untilMillis) && Intrinsics.areEqual(this.untilText, online.untilText);
        }

        @Override // com.amazon.flex.scheduling.dashboard.InstantOffersAvailability
        public /* bridge */ Boolean getSettledOnline() {
            return super.getSettledOnline();
        }

        public final Long getUntilMillis() {
            return this.untilMillis;
        }

        public final String getUntilText() {
            return this.untilText;
        }

        public int hashCode() {
            Long l2 = this.untilMillis;
            int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
            String str = this.untilText;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "Online(untilMillis=" + this.untilMillis + ", untilText=" + this.untilText + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: InstantOffersAvailability.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/InstantOffersAvailability$Unavailable;", "Lcom/amazon/flex/scheduling/dashboard/InstantOffersAvailability;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Unavailable implements InstantOffersAvailability {
        public static final int $stable = 0;
        public static final Unavailable INSTANCE = new Unavailable();

        private Unavailable() {
        }

        @Override // com.amazon.flex.scheduling.dashboard.InstantOffersAvailability
        public /* bridge */ Boolean getSettledOnline() {
            return super.getSettledOnline();
        }
    }

    default Boolean getSettledOnline() {
        if (Intrinsics.areEqual(this, Offline.INSTANCE)) {
            return Boolean.FALSE;
        }
        if (this instanceof Online) {
            return Boolean.TRUE;
        }
        if (Intrinsics.areEqual(this, Unavailable.INSTANCE) || Intrinsics.areEqual(this, Failed.INSTANCE)) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }
}

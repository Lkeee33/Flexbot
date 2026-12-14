package com.amazon.flex.scheduling.dashboard.domain;

import androidx.browser.customtabs.CustomTabsCallback;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.dashboard.InstantOffersAvailability;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InstantOffersToggle.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0005\t\n\u000b\f\rR\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0005\u0082\u0001\u0005\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/domain/InstantOffersCardState;", "", "switchIsOn", "", "getSwitchIsOn", "()Z", "switchIsEnabled", "getSwitchIsEnabled", "isWorking", "Absent", "Settled", "Changing", "Checking", "Failed", "Lcom/amazon/flex/scheduling/dashboard/domain/InstantOffersCardState$Absent;", "Lcom/amazon/flex/scheduling/dashboard/domain/InstantOffersCardState$Changing;", "Lcom/amazon/flex/scheduling/dashboard/domain/InstantOffersCardState$Checking;", "Lcom/amazon/flex/scheduling/dashboard/domain/InstantOffersCardState$Failed;", "Lcom/amazon/flex/scheduling/dashboard/domain/InstantOffersCardState$Settled;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface InstantOffersCardState {

    /* JADX INFO: compiled from: InstantOffersToggle.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/domain/InstantOffersCardState$Absent;", "Lcom/amazon/flex/scheduling/dashboard/domain/InstantOffersCardState;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Absent implements InstantOffersCardState {
        public static final int $stable = 0;
        public static final Absent INSTANCE = new Absent();

        private Absent() {
        }

        @Override // com.amazon.flex.scheduling.dashboard.domain.InstantOffersCardState
        public /* bridge */ boolean getSwitchIsEnabled() {
            return super.getSwitchIsEnabled();
        }

        @Override // com.amazon.flex.scheduling.dashboard.domain.InstantOffersCardState
        public /* bridge */ boolean getSwitchIsOn() {
            return super.getSwitchIsOn();
        }

        @Override // com.amazon.flex.scheduling.dashboard.domain.InstantOffersCardState
        public /* bridge */ boolean isWorking() {
            return super.isWorking();
        }
    }

    /* JADX INFO: compiled from: InstantOffersToggle.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/domain/InstantOffersCardState$Changing;", "Lcom/amazon/flex/scheduling/dashboard/domain/InstantOffersCardState;", "toOnline", "", "<init>", "(Z)V", "getToOnline", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Changing implements InstantOffersCardState {
        public static final int $stable = 0;
        private final boolean toOnline;

        public Changing(boolean z2) {
            this.toOnline = z2;
        }

        public static /* synthetic */ Changing copy$default(Changing changing, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = changing.toOnline;
            }
            return changing.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getToOnline() {
            return this.toOnline;
        }

        public final Changing copy(boolean toOnline) {
            return new Changing(toOnline);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Changing) && this.toOnline == ((Changing) other).toOnline;
        }

        @Override // com.amazon.flex.scheduling.dashboard.domain.InstantOffersCardState
        public /* bridge */ boolean getSwitchIsEnabled() {
            return super.getSwitchIsEnabled();
        }

        @Override // com.amazon.flex.scheduling.dashboard.domain.InstantOffersCardState
        public /* bridge */ boolean getSwitchIsOn() {
            return super.getSwitchIsOn();
        }

        public final boolean getToOnline() {
            return this.toOnline;
        }

        public int hashCode() {
            return Boolean.hashCode(this.toOnline);
        }

        @Override // com.amazon.flex.scheduling.dashboard.domain.InstantOffersCardState
        public /* bridge */ boolean isWorking() {
            return super.isWorking();
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Changing(toOnline=", CrashDetailKeys.CLOSED_PARENTHESIS, this.toOnline);
        }
    }

    /* JADX INFO: compiled from: InstantOffersToggle.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/domain/InstantOffersCardState$Checking;", "Lcom/amazon/flex/scheduling/dashboard/domain/InstantOffersCardState;", CustomTabsCallback.ONLINE_EXTRAS_KEY, "", "<init>", "(Z)V", "getOnline", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Checking implements InstantOffersCardState {
        public static final int $stable = 0;
        private final boolean online;

        public Checking(boolean z2) {
            this.online = z2;
        }

        public static /* synthetic */ Checking copy$default(Checking checking, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = checking.online;
            }
            return checking.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getOnline() {
            return this.online;
        }

        public final Checking copy(boolean online) {
            return new Checking(online);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Checking) && this.online == ((Checking) other).online;
        }

        public final boolean getOnline() {
            return this.online;
        }

        @Override // com.amazon.flex.scheduling.dashboard.domain.InstantOffersCardState
        public /* bridge */ boolean getSwitchIsEnabled() {
            return super.getSwitchIsEnabled();
        }

        @Override // com.amazon.flex.scheduling.dashboard.domain.InstantOffersCardState
        public /* bridge */ boolean getSwitchIsOn() {
            return super.getSwitchIsOn();
        }

        public int hashCode() {
            return Boolean.hashCode(this.online);
        }

        @Override // com.amazon.flex.scheduling.dashboard.domain.InstantOffersCardState
        public /* bridge */ boolean isWorking() {
            return super.isWorking();
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Checking(online=", CrashDetailKeys.CLOSED_PARENTHESIS, this.online);
        }
    }

    /* JADX INFO: compiled from: InstantOffersToggle.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean getSwitchIsEnabled(InstantOffersCardState instantOffersCardState) {
            return InstantOffersCardState.super.getSwitchIsEnabled();
        }

        @Deprecated
        public static boolean getSwitchIsOn(InstantOffersCardState instantOffersCardState) {
            return InstantOffersCardState.super.getSwitchIsOn();
        }

        @Deprecated
        public static boolean isWorking(InstantOffersCardState instantOffersCardState) {
            return InstantOffersCardState.super.isWorking();
        }
    }

    /* JADX INFO: compiled from: InstantOffersToggle.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/domain/InstantOffersCardState$Failed;", "Lcom/amazon/flex/scheduling/dashboard/domain/InstantOffersCardState;", CustomTabsCallback.ONLINE_EXTRAS_KEY, "", "<init>", "(Z)V", "getOnline", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failed implements InstantOffersCardState {
        public static final int $stable = 0;
        private final boolean online;

        public Failed(boolean z2) {
            this.online = z2;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = failed.online;
            }
            return failed.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getOnline() {
            return this.online;
        }

        public final Failed copy(boolean online) {
            return new Failed(online);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && this.online == ((Failed) other).online;
        }

        public final boolean getOnline() {
            return this.online;
        }

        @Override // com.amazon.flex.scheduling.dashboard.domain.InstantOffersCardState
        public /* bridge */ boolean getSwitchIsEnabled() {
            return super.getSwitchIsEnabled();
        }

        @Override // com.amazon.flex.scheduling.dashboard.domain.InstantOffersCardState
        public /* bridge */ boolean getSwitchIsOn() {
            return super.getSwitchIsOn();
        }

        public int hashCode() {
            return Boolean.hashCode(this.online);
        }

        @Override // com.amazon.flex.scheduling.dashboard.domain.InstantOffersCardState
        public /* bridge */ boolean isWorking() {
            return super.isWorking();
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Failed(online=", CrashDetailKeys.CLOSED_PARENTHESIS, this.online);
        }
    }

    /* JADX INFO: compiled from: InstantOffersToggle.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/domain/InstantOffersCardState$Settled;", "Lcom/amazon/flex/scheduling/dashboard/domain/InstantOffersCardState;", CustomTabsCallback.ONLINE_EXTRAS_KEY, "", "until", "Lcom/amazon/flex/scheduling/dashboard/InstantOffersAvailability$Online;", "<init>", "(ZLcom/amazon/flex/scheduling/dashboard/InstantOffersAvailability$Online;)V", "getOnline", "()Z", "getUntil", "()Lcom/amazon/flex/scheduling/dashboard/InstantOffersAvailability$Online;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Settled implements InstantOffersCardState {
        public static final int $stable = 0;
        private final boolean online;
        private final InstantOffersAvailability.Online until;

        public Settled(boolean z2, InstantOffersAvailability.Online online) {
            this.online = z2;
            this.until = online;
        }

        public static /* synthetic */ Settled copy$default(Settled settled, boolean z2, InstantOffersAvailability.Online online, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = settled.online;
            }
            if ((i2 & 2) != 0) {
                online = settled.until;
            }
            return settled.copy(z2, online);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getOnline() {
            return this.online;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final InstantOffersAvailability.Online getUntil() {
            return this.until;
        }

        public final Settled copy(boolean online, InstantOffersAvailability.Online until) {
            return new Settled(online, until);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Settled)) {
                return false;
            }
            Settled settled = (Settled) other;
            return this.online == settled.online && Intrinsics.areEqual(this.until, settled.until);
        }

        public final boolean getOnline() {
            return this.online;
        }

        @Override // com.amazon.flex.scheduling.dashboard.domain.InstantOffersCardState
        public /* bridge */ boolean getSwitchIsEnabled() {
            return super.getSwitchIsEnabled();
        }

        @Override // com.amazon.flex.scheduling.dashboard.domain.InstantOffersCardState
        public /* bridge */ boolean getSwitchIsOn() {
            return super.getSwitchIsOn();
        }

        public final InstantOffersAvailability.Online getUntil() {
            return this.until;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.online) * 31;
            InstantOffersAvailability.Online online = this.until;
            return iHashCode + (online == null ? 0 : online.hashCode());
        }

        @Override // com.amazon.flex.scheduling.dashboard.domain.InstantOffersCardState
        public /* bridge */ boolean isWorking() {
            return super.isWorking();
        }

        public String toString() {
            return "Settled(online=" + this.online + ", until=" + this.until + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    default boolean getSwitchIsEnabled() {
        return (this instanceof Settled) || (this instanceof Failed);
    }

    default boolean getSwitchIsOn() {
        if (Intrinsics.areEqual(this, Absent.INSTANCE)) {
            return false;
        }
        if (this instanceof Settled) {
            return ((Settled) this).getOnline();
        }
        if (this instanceof Changing) {
            return ((Changing) this).getToOnline();
        }
        if (this instanceof Checking) {
            return ((Checking) this).getOnline();
        }
        if (this instanceof Failed) {
            return ((Failed) this).getOnline();
        }
        throw new NoWhenBranchMatchedException();
    }

    default boolean isWorking() {
        return (this instanceof Changing) || (this instanceof Checking);
    }
}

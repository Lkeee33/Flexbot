package com.amazon.rabbit.android.accessinformation.api.gate;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: BusinessHoursGuardrailGate.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/gate/BusinessHoursGuardrailResult;", "", "NotApplicable", "AllowedWithinHours", "AllowedNoSchedule", "BlockedClosedAllDay", "BlockedOutsideHours", "Lcom/amazon/rabbit/android/accessinformation/api/gate/BusinessHoursGuardrailResult$AllowedNoSchedule;", "Lcom/amazon/rabbit/android/accessinformation/api/gate/BusinessHoursGuardrailResult$AllowedWithinHours;", "Lcom/amazon/rabbit/android/accessinformation/api/gate/BusinessHoursGuardrailResult$BlockedClosedAllDay;", "Lcom/amazon/rabbit/android/accessinformation/api/gate/BusinessHoursGuardrailResult$BlockedOutsideHours;", "Lcom/amazon/rabbit/android/accessinformation/api/gate/BusinessHoursGuardrailResult$NotApplicable;", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BusinessHoursGuardrailResult {

    /* JADX INFO: compiled from: BusinessHoursGuardrailGate.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/gate/BusinessHoursGuardrailResult$AllowedNoSchedule;", "Lcom/amazon/rabbit/android/accessinformation/api/gate/BusinessHoursGuardrailResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AllowedNoSchedule implements BusinessHoursGuardrailResult {
        public static final AllowedNoSchedule INSTANCE = new AllowedNoSchedule();

        private AllowedNoSchedule() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof AllowedNoSchedule);
        }

        public int hashCode() {
            return -1593707830;
        }

        public String toString() {
            return "AllowedNoSchedule";
        }
    }

    /* JADX INFO: compiled from: BusinessHoursGuardrailGate.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/gate/BusinessHoursGuardrailResult$AllowedWithinHours;", "Lcom/amazon/rabbit/android/accessinformation/api/gate/BusinessHoursGuardrailResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AllowedWithinHours implements BusinessHoursGuardrailResult {
        public static final AllowedWithinHours INSTANCE = new AllowedWithinHours();

        private AllowedWithinHours() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof AllowedWithinHours);
        }

        public int hashCode() {
            return 1752885330;
        }

        public String toString() {
            return "AllowedWithinHours";
        }
    }

    /* JADX INFO: compiled from: BusinessHoursGuardrailGate.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/gate/BusinessHoursGuardrailResult$BlockedClosedAllDay;", "Lcom/amazon/rabbit/android/accessinformation/api/gate/BusinessHoursGuardrailResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BlockedClosedAllDay implements BusinessHoursGuardrailResult {
        public static final BlockedClosedAllDay INSTANCE = new BlockedClosedAllDay();

        private BlockedClosedAllDay() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof BlockedClosedAllDay);
        }

        public int hashCode() {
            return -1625981987;
        }

        public String toString() {
            return "BlockedClosedAllDay";
        }
    }

    /* JADX INFO: compiled from: BusinessHoursGuardrailGate.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/gate/BusinessHoursGuardrailResult$BlockedOutsideHours;", "Lcom/amazon/rabbit/android/accessinformation/api/gate/BusinessHoursGuardrailResult;", "openMinuteOfDay", "", "closeMinuteOfDay", "<init>", "(II)V", "getOpenMinuteOfDay", "()I", "getCloseMinuteOfDay", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BlockedOutsideHours implements BusinessHoursGuardrailResult {
        private final int closeMinuteOfDay;
        private final int openMinuteOfDay;

        public BlockedOutsideHours(int i2, int i3) {
            this.openMinuteOfDay = i2;
            this.closeMinuteOfDay = i3;
        }

        public static /* synthetic */ BlockedOutsideHours copy$default(BlockedOutsideHours blockedOutsideHours, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i2 = blockedOutsideHours.openMinuteOfDay;
            }
            if ((i4 & 2) != 0) {
                i3 = blockedOutsideHours.closeMinuteOfDay;
            }
            return blockedOutsideHours.copy(i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getOpenMinuteOfDay() {
            return this.openMinuteOfDay;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCloseMinuteOfDay() {
            return this.closeMinuteOfDay;
        }

        public final BlockedOutsideHours copy(int openMinuteOfDay, int closeMinuteOfDay) {
            return new BlockedOutsideHours(openMinuteOfDay, closeMinuteOfDay);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BlockedOutsideHours)) {
                return false;
            }
            BlockedOutsideHours blockedOutsideHours = (BlockedOutsideHours) other;
            return this.openMinuteOfDay == blockedOutsideHours.openMinuteOfDay && this.closeMinuteOfDay == blockedOutsideHours.closeMinuteOfDay;
        }

        public final int getCloseMinuteOfDay() {
            return this.closeMinuteOfDay;
        }

        public final int getOpenMinuteOfDay() {
            return this.openMinuteOfDay;
        }

        public int hashCode() {
            return Integer.hashCode(this.closeMinuteOfDay) + (Integer.hashCode(this.openMinuteOfDay) * 31);
        }

        public String toString() {
            return ExternalValue$$ExternalSyntheticOutline0.m("BlockedOutsideHours(openMinuteOfDay=", this.openMinuteOfDay, ", closeMinuteOfDay=", this.closeMinuteOfDay, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: BusinessHoursGuardrailGate.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/gate/BusinessHoursGuardrailResult$NotApplicable;", "Lcom/amazon/rabbit/android/accessinformation/api/gate/BusinessHoursGuardrailResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NotApplicable implements BusinessHoursGuardrailResult {
        public static final NotApplicable INSTANCE = new NotApplicable();

        private NotApplicable() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NotApplicable);
        }

        public int hashCode() {
            return 339122012;
        }

        public String toString() {
            return "NotApplicable";
        }
    }
}

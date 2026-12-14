package com.amazon.rabbit.android.thirdpartylockers.presentation.slotassigned;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SlotAssignedInteractor.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotassigned/SlotAssignedState;", "", "<init>", "()V", "Initial", "Showing", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotassigned/SlotAssignedState$Initial;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotassigned/SlotAssignedState$Showing;", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SlotAssignedState {

    /* JADX INFO: compiled from: SlotAssignedInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotassigned/SlotAssignedState$Initial;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotassigned/SlotAssignedState;", "<init>", "()V", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initial extends SlotAssignedState {
        public static final Initial INSTANCE = new Initial();

        private Initial() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SlotAssignedInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotassigned/SlotAssignedState$Showing;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotassigned/SlotAssignedState;", "prefix", "", "subtitle", "lockerNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPrefix", "()Ljava/lang/String;", "getSubtitle", "getLockerNumber", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Showing extends SlotAssignedState {
        private final String lockerNumber;
        private final String prefix;
        private final String subtitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Showing(String prefix, String subtitle, String lockerNumber) {
            super(null);
            Intrinsics.checkNotNullParameter(prefix, "prefix");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(lockerNumber, "lockerNumber");
            this.prefix = prefix;
            this.subtitle = subtitle;
            this.lockerNumber = lockerNumber;
        }

        public static /* synthetic */ Showing copy$default(Showing showing, String str, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = showing.prefix;
            }
            if ((i2 & 2) != 0) {
                str2 = showing.subtitle;
            }
            if ((i2 & 4) != 0) {
                str3 = showing.lockerNumber;
            }
            return showing.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPrefix() {
            return this.prefix;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLockerNumber() {
            return this.lockerNumber;
        }

        public final Showing copy(String prefix, String subtitle, String lockerNumber) {
            Intrinsics.checkNotNullParameter(prefix, "prefix");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(lockerNumber, "lockerNumber");
            return new Showing(prefix, subtitle, lockerNumber);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Showing)) {
                return false;
            }
            Showing showing = (Showing) other;
            return Intrinsics.areEqual(this.prefix, showing.prefix) && Intrinsics.areEqual(this.subtitle, showing.subtitle) && Intrinsics.areEqual(this.lockerNumber, showing.lockerNumber);
        }

        public final String getLockerNumber() {
            return this.lockerNumber;
        }

        public final String getPrefix() {
            return this.prefix;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public int hashCode() {
            return this.lockerNumber.hashCode() + c$$ExternalSyntheticOutline0.m(this.prefix.hashCode() * 31, 31, this.subtitle);
        }

        public String toString() {
            String str = this.prefix;
            String str2 = this.subtitle;
            return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("Showing(prefix=", str, ", subtitle=", str2, ", lockerNumber="), this.lockerNumber, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private SlotAssignedState() {
    }

    public /* synthetic */ SlotAssignedState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

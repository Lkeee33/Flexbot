package com.amazon.rabbit.lasthundredyards.models;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/DeliveryPreference;", "", "<init>", "()V", "SafePlace", "Neighbor", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryPreference$Neighbor;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryPreference$SafePlace;", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DeliveryPreference {

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/DeliveryPreference$Neighbor;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryPreference;", "name", "", "houseNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getHouseNumber", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Neighbor extends DeliveryPreference {
        private final String houseNumber;
        private final String name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Neighbor(String name, String houseNumber) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(houseNumber, "houseNumber");
            this.name = name;
            this.houseNumber = houseNumber;
        }

        public static /* synthetic */ Neighbor copy$default(Neighbor neighbor, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = neighbor.name;
            }
            if ((i2 & 2) != 0) {
                str2 = neighbor.houseNumber;
            }
            return neighbor.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHouseNumber() {
            return this.houseNumber;
        }

        public final Neighbor copy(String name, String houseNumber) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(houseNumber, "houseNumber");
            return new Neighbor(name, houseNumber);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Neighbor)) {
                return false;
            }
            Neighbor neighbor = (Neighbor) other;
            return Intrinsics.areEqual(this.name, neighbor.name) && Intrinsics.areEqual(this.houseNumber, neighbor.houseNumber);
        }

        public final String getHouseNumber() {
            return this.houseNumber;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return this.houseNumber.hashCode() + (this.name.hashCode() * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("Neighbor(name=", this.name, ", houseNumber=", this.houseNumber, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/DeliveryPreference$SafePlace;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryPreference;", "location", "", "translatedLocationText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLocation", "()Ljava/lang/String;", "getTranslatedLocationText", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SafePlace extends DeliveryPreference {
        private final String location;
        private final String translatedLocationText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SafePlace(String location, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(location, "location");
            this.location = location;
            this.translatedLocationText = str;
        }

        public /* synthetic */ SafePlace(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : str2);
        }

        public static /* synthetic */ SafePlace copy$default(SafePlace safePlace, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = safePlace.location;
            }
            if ((i2 & 2) != 0) {
                str2 = safePlace.translatedLocationText;
            }
            return safePlace.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLocation() {
            return this.location;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTranslatedLocationText() {
            return this.translatedLocationText;
        }

        public final SafePlace copy(String location, String translatedLocationText) {
            Intrinsics.checkNotNullParameter(location, "location");
            return new SafePlace(location, translatedLocationText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SafePlace)) {
                return false;
            }
            SafePlace safePlace = (SafePlace) other;
            return Intrinsics.areEqual(this.location, safePlace.location) && Intrinsics.areEqual(this.translatedLocationText, safePlace.translatedLocationText);
        }

        public final String getLocation() {
            return this.location;
        }

        public final String getTranslatedLocationText() {
            return this.translatedLocationText;
        }

        public int hashCode() {
            int iHashCode = this.location.hashCode() * 31;
            String str = this.translatedLocationText;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("SafePlace(location=", this.location, ", translatedLocationText=", this.translatedLocationText, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private DeliveryPreference() {
    }

    public /* synthetic */ DeliveryPreference(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

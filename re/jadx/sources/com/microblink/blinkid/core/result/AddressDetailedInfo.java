package com.microblink.blinkid.core.result;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import com.microblink.blinkid.core.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class AddressDetailedInfo {
    public static final Companion Companion = new Companion(0);
    public final String city;
    public final String jurisdiction;
    public final String postalCode;
    public final String street;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\t\u0010\bJ\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\n\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/microblink/blinkid/core/result/AddressDetailedInfo$Companion;", "", "<init>", "()V", "", "nativePointer", "", "nativeGetStreet", "(J)Ljava/lang/String;", "nativeGetPostalCode", "nativeGetCity", "nativeGetJurisdiction", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        private final native String nativeGetCity(long nativePointer);

        private final native String nativeGetJurisdiction(long nativePointer);

        private final native String nativeGetPostalCode(long nativePointer);

        private final native String nativeGetStreet(long nativePointer);

        public final AddressDetailedInfo fromAddressDetailedInfoPointer$blinkid_core_distribute(long j2) {
            return new AddressDetailedInfo(nativeGetStreet(j2), nativeGetPostalCode(j2), nativeGetCity(j2), nativeGetJurisdiction(j2));
        }
    }

    public AddressDetailedInfo(String street, String postalCode, String city, String jurisdiction) {
        Intrinsics.checkNotNullParameter(street, "street");
        Intrinsics.checkNotNullParameter(postalCode, "postalCode");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(jurisdiction, "jurisdiction");
        this.street = street;
        this.postalCode = postalCode;
        this.city = city;
        this.jurisdiction = jurisdiction;
    }

    public static AddressDetailedInfo copy$default(AddressDetailedInfo addressDetailedInfo, String street, String postalCode, String city, String jurisdiction, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            street = addressDetailedInfo.street;
        }
        if ((i2 & 2) != 0) {
            postalCode = addressDetailedInfo.postalCode;
        }
        if ((i2 & 4) != 0) {
            city = addressDetailedInfo.city;
        }
        if ((i2 & 8) != 0) {
            jurisdiction = addressDetailedInfo.jurisdiction;
        }
        addressDetailedInfo.getClass();
        Intrinsics.checkNotNullParameter(street, "street");
        Intrinsics.checkNotNullParameter(postalCode, "postalCode");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(jurisdiction, "jurisdiction");
        return new AddressDetailedInfo(street, postalCode, city, jurisdiction);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddressDetailedInfo)) {
            return false;
        }
        AddressDetailedInfo addressDetailedInfo = (AddressDetailedInfo) obj;
        return Intrinsics.areEqual(this.street, addressDetailedInfo.street) && Intrinsics.areEqual(this.postalCode, addressDetailedInfo.postalCode) && Intrinsics.areEqual(this.city, addressDetailedInfo.city) && Intrinsics.areEqual(this.jurisdiction, addressDetailedInfo.jurisdiction);
    }

    public final int hashCode() {
        return this.jurisdiction.hashCode() + a.a(this.city, a.a(this.postalCode, this.street.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AddressDetailedInfo(street=");
        sb.append(this.street);
        sb.append(", postalCode=");
        sb.append(this.postalCode);
        sb.append(", city=");
        sb.append(this.city);
        sb.append(", jurisdiction=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.jurisdiction, sb);
    }
}

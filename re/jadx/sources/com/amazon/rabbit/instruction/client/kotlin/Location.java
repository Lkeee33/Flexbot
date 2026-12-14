package com.amazon.rabbit.instruction.client.kotlin;

import androidx.autofill.HintConstants;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Location.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001%B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010#\u001a\u00020$H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\rR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\rR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\rR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\rR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\r¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/Location;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/Location$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/Location$Builder;)V", "geoCoordinates", "Lcom/amazon/rabbit/instruction/client/kotlin/GeoCoordinates;", "getGeoCoordinates", "()Lcom/amazon/rabbit/instruction/client/kotlin/GeoCoordinates;", "name", "", "getName", "()Ljava/lang/String;", "houseAddress", "Lcom/amazon/rabbit/instruction/client/kotlin/HouseAddress;", "getHouseAddress", "()Lcom/amazon/rabbit/instruction/client/kotlin/HouseAddress;", "addressLine1", "getAddressLine1", "addressLine2", "getAddressLine2", "addressLine3", "getAddressLine3", "city", "getCity", "state", "getState", HintConstants.AUTOFILL_HINT_POSTAL_CODE, "getPostalCode", "country", "getCountry", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Location {
    private final String addressLine1;
    private final String addressLine2;
    private final String addressLine3;
    private final String city;
    private final String country;
    private final GeoCoordinates geoCoordinates;
    private final HouseAddress houseAddress;
    private final String name;
    private final String postalCode;
    private final String state;

    /* JADX INFO: compiled from: Location.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010+\u001a\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010\u0005J\u0010\u0010,\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010-\u001a\u00020\u00002\b\u0010-\u001a\u0004\u0018\u00010\u0011J\u0010\u0010.\u001a\u00020\u00002\b\u0010.\u001a\u0004\u0018\u00010\u0005J\u0010\u0010/\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u0005J\u0010\u00100\u001a\u00020\u00002\b\u00100\u001a\u0004\u0018\u00010\u0005J\u0010\u00101\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010\u0005J\u0010\u00102\u001a\u00020\u00002\b\u00102\u001a\u0004\u0018\u00010\u0005J\u0010\u00103\u001a\u00020\u00002\b\u00103\u001a\u0004\u0018\u00010\u0005J\u0010\u00104\u001a\u00020\u00002\b\u00104\u001a\u0004\u0018\u00010\u0005J\u0006\u00105\u001a\u000206R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001c\u0010%\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001c\u0010(\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\t¨\u00067"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/Location$Builder;", "", "<init>", "()V", "internalname", "", "getInternalname$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalname$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalgeoCoordinates", "Lcom/amazon/rabbit/instruction/client/kotlin/GeoCoordinates;", "getInternalgeoCoordinates$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/GeoCoordinates;", "setInternalgeoCoordinates$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/GeoCoordinates;)V", "internalhouseAddress", "Lcom/amazon/rabbit/instruction/client/kotlin/HouseAddress;", "getInternalhouseAddress$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/HouseAddress;", "setInternalhouseAddress$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/HouseAddress;)V", "internaladdressLine1", "getInternaladdressLine1$RabbitInstructionServiceClient_Kotlin_release", "setInternaladdressLine1$RabbitInstructionServiceClient_Kotlin_release", "internaladdressLine2", "getInternaladdressLine2$RabbitInstructionServiceClient_Kotlin_release", "setInternaladdressLine2$RabbitInstructionServiceClient_Kotlin_release", "internaladdressLine3", "getInternaladdressLine3$RabbitInstructionServiceClient_Kotlin_release", "setInternaladdressLine3$RabbitInstructionServiceClient_Kotlin_release", "internalcity", "getInternalcity$RabbitInstructionServiceClient_Kotlin_release", "setInternalcity$RabbitInstructionServiceClient_Kotlin_release", "internalstate", "getInternalstate$RabbitInstructionServiceClient_Kotlin_release", "setInternalstate$RabbitInstructionServiceClient_Kotlin_release", "internalpostalCode", "getInternalpostalCode$RabbitInstructionServiceClient_Kotlin_release", "setInternalpostalCode$RabbitInstructionServiceClient_Kotlin_release", "internalcountry", "getInternalcountry$RabbitInstructionServiceClient_Kotlin_release", "setInternalcountry$RabbitInstructionServiceClient_Kotlin_release", "name", "geoCoordinates", "houseAddress", "addressLine1", "addressLine2", "addressLine3", "city", "state", HintConstants.AUTOFILL_HINT_POSTAL_CODE, "country", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/Location;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internaladdressLine1;
        private String internaladdressLine2;
        private String internaladdressLine3;
        private String internalcity;
        private String internalcountry;
        private GeoCoordinates internalgeoCoordinates;
        private HouseAddress internalhouseAddress;
        private String internalname;
        private String internalpostalCode;
        private String internalstate;

        public final Builder addressLine1(String addressLine1) {
            this.internaladdressLine1 = addressLine1;
            return this;
        }

        public final Builder addressLine2(String addressLine2) {
            this.internaladdressLine2 = addressLine2;
            return this;
        }

        public final Builder addressLine3(String addressLine3) {
            this.internaladdressLine3 = addressLine3;
            return this;
        }

        public final Location build() {
            return new Location(this, null);
        }

        public final Builder city(String city) {
            this.internalcity = city;
            return this;
        }

        public final Builder country(String country) {
            this.internalcountry = country;
            return this;
        }

        public final Builder geoCoordinates(GeoCoordinates geoCoordinates) {
            this.internalgeoCoordinates = geoCoordinates;
            return this;
        }

        /* JADX INFO: renamed from: getInternaladdressLine1$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaladdressLine1() {
            return this.internaladdressLine1;
        }

        /* JADX INFO: renamed from: getInternaladdressLine2$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaladdressLine2() {
            return this.internaladdressLine2;
        }

        /* JADX INFO: renamed from: getInternaladdressLine3$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaladdressLine3() {
            return this.internaladdressLine3;
        }

        /* JADX INFO: renamed from: getInternalcity$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalcity() {
            return this.internalcity;
        }

        /* JADX INFO: renamed from: getInternalcountry$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalcountry() {
            return this.internalcountry;
        }

        /* JADX INFO: renamed from: getInternalgeoCoordinates$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final GeoCoordinates getInternalgeoCoordinates() {
            return this.internalgeoCoordinates;
        }

        /* JADX INFO: renamed from: getInternalhouseAddress$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final HouseAddress getInternalhouseAddress() {
            return this.internalhouseAddress;
        }

        /* JADX INFO: renamed from: getInternalname$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalname() {
            return this.internalname;
        }

        /* JADX INFO: renamed from: getInternalpostalCode$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalpostalCode() {
            return this.internalpostalCode;
        }

        /* JADX INFO: renamed from: getInternalstate$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalstate() {
            return this.internalstate;
        }

        public final Builder houseAddress(HouseAddress houseAddress) {
            this.internalhouseAddress = houseAddress;
            return this;
        }

        public final Builder name(String name) {
            this.internalname = name;
            return this;
        }

        public final Builder postalCode(String postalCode) {
            this.internalpostalCode = postalCode;
            return this;
        }

        public final void setInternaladdressLine1$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaladdressLine1 = str;
        }

        public final void setInternaladdressLine2$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaladdressLine2 = str;
        }

        public final void setInternaladdressLine3$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaladdressLine3 = str;
        }

        public final void setInternalcity$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalcity = str;
        }

        public final void setInternalcountry$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalcountry = str;
        }

        public final void setInternalgeoCoordinates$RabbitInstructionServiceClient_Kotlin_release(GeoCoordinates geoCoordinates) {
            this.internalgeoCoordinates = geoCoordinates;
        }

        public final void setInternalhouseAddress$RabbitInstructionServiceClient_Kotlin_release(HouseAddress houseAddress) {
            this.internalhouseAddress = houseAddress;
        }

        public final void setInternalname$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalname = str;
        }

        public final void setInternalpostalCode$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalpostalCode = str;
        }

        public final void setInternalstate$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalstate = str;
        }

        public final Builder state(String state) {
            this.internalstate = state;
            return this;
        }
    }

    private Location(Builder builder) {
        GeoCoordinates internalgeoCoordinates = builder.getInternalgeoCoordinates();
        Intrinsics.checkNotNull(internalgeoCoordinates);
        this.geoCoordinates = internalgeoCoordinates;
        this.name = builder.getInternalname();
        this.houseAddress = builder.getInternalhouseAddress();
        this.addressLine1 = builder.getInternaladdressLine1();
        this.addressLine2 = builder.getInternaladdressLine2();
        this.addressLine3 = builder.getInternaladdressLine3();
        this.city = builder.getInternalcity();
        this.state = builder.getInternalstate();
        this.postalCode = builder.getInternalpostalCode();
        this.country = builder.getInternalcountry();
    }

    public /* synthetic */ Location(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, Location.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.Location");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((Location) other).hashCode()));
    }

    public final String getAddressLine1() {
        return this.addressLine1;
    }

    public final String getAddressLine2() {
        return this.addressLine2;
    }

    public final String getAddressLine3() {
        return this.addressLine3;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getCountry() {
        return this.country;
    }

    public final GeoCoordinates getGeoCoordinates() {
        return this.geoCoordinates;
    }

    public final HouseAddress getHouseAddress() {
        return this.houseAddress;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPostalCode() {
        return this.postalCode;
    }

    public final String getState() {
        return this.state;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (this.geoCoordinates.toString().hashCode() + ((str != null ? str.hashCode() : 0) * 31)) * 31;
        HouseAddress houseAddress = this.houseAddress;
        String string = houseAddress != null ? houseAddress.toString() : null;
        int iHashCode2 = (iHashCode + (string != null ? string.hashCode() : 0)) * 31;
        String str2 = this.addressLine1;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.addressLine2;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.addressLine3;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.city;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.state;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.postalCode;
        int iHashCode8 = (iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.country;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }
}

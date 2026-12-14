package com.amazon.geostudiogam.model;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeliveryPoint.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 $2\u00020\u0001:\u0002$%B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\bR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006&"}, d2 = {"Lcom/amazon/geostudiogam/model/DeliveryPoint;", "", "Lcom/amazon/geostudiogam/model/DeliveryPoint$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/DeliveryPoint$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/DeliveryPoint;", "addressId", "Ljava/lang/String;", "getAddressId", "Lcom/amazon/geostudiogam/model/GeoPoint;", "geocode", "Lcom/amazon/geostudiogam/model/GeoPoint;", "getGeocode", "()Lcom/amazon/geostudiogam/model/GeoPoint;", "id", "getId", "Lcom/amazon/geostudiogam/model/Address;", "mailingAddress", "Lcom/amazon/geostudiogam/model/Address;", "getMailingAddress", "()Lcom/amazon/geostudiogam/model/Address;", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeliveryPoint {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String addressId;
    private final GeoPoint geocode;
    private final String id;
    private final Address mailingAddress;

    /* JADX INFO: compiled from: DeliveryPoint.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\r\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010!\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0016\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010\u001aR$\u0010\u0010\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/amazon/geostudiogam/model/DeliveryPoint$Builder;", "", "<init>", "()V", "Lcom/amazon/geostudiogam/model/DeliveryPoint;", "x", "(Lcom/amazon/geostudiogam/model/DeliveryPoint;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/amazon/geostudiogam/model/DeliveryPoint;", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/GeoPoint$Builder;", "", "block", "geocode", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/amazon/geostudiogam/model/Address$Builder;", "mailingAddress", "correctErrors$GeoStudioGAMKotlinClient", "()Lcom/amazon/geostudiogam/model/DeliveryPoint$Builder;", "correctErrors", "", "addressId", "Ljava/lang/String;", "getAddressId", "()Ljava/lang/String;", "setAddressId", "(Ljava/lang/String;)V", "Lcom/amazon/geostudiogam/model/GeoPoint;", "Lcom/amazon/geostudiogam/model/GeoPoint;", "getGeocode", "()Lcom/amazon/geostudiogam/model/GeoPoint;", "setGeocode", "(Lcom/amazon/geostudiogam/model/GeoPoint;)V", "id", "getId", "setId", "Lcom/amazon/geostudiogam/model/Address;", "Lcom/amazon/geostudiogam/model/Address;", "getMailingAddress", "()Lcom/amazon/geostudiogam/model/Address;", "setMailingAddress", "(Lcom/amazon/geostudiogam/model/Address;)V", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String addressId;
        private GeoPoint geocode;
        private String id;
        private Address mailingAddress;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(DeliveryPoint x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.addressId = x2.getAddressId();
            this.geocode = x2.getGeocode();
            this.id = x2.getId();
            this.mailingAddress = x2.getMailingAddress();
        }

        public final DeliveryPoint build() {
            return new DeliveryPoint(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final void geocode(Function1<? super GeoPoint.Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            this.geocode = DeliveryPointKt.comAmazonGeostudiogamModelGeoPointDslBuilderRef.invoke(block);
        }

        public final String getAddressId() {
            return this.addressId;
        }

        public final GeoPoint getGeocode() {
            return this.geocode;
        }

        public final String getId() {
            return this.id;
        }

        public final Address getMailingAddress() {
            return this.mailingAddress;
        }

        public final void mailingAddress(Function1<? super Address.Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            this.mailingAddress = DeliveryPointKt.comAmazonGeostudiogamModelAddressDslBuilderRef.invoke(block);
        }

        public final void setAddressId(String str) {
            this.addressId = str;
        }

        public final void setGeocode(GeoPoint geoPoint) {
            this.geocode = geoPoint;
        }

        public final void setId(String str) {
            this.id = str;
        }

        public final void setMailingAddress(Address address) {
            this.mailingAddress = address;
        }
    }

    /* JADX INFO: compiled from: DeliveryPoint.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/DeliveryPoint$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/DeliveryPoint$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/DeliveryPoint;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/DeliveryPoint;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DeliveryPoint invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private DeliveryPoint(Builder builder) {
        this.addressId = builder.getAddressId();
        this.geocode = builder.getGeocode();
        this.id = builder.getId();
        this.mailingAddress = builder.getMailingAddress();
    }

    public /* synthetic */ DeliveryPoint(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ DeliveryPoint copy$default(DeliveryPoint deliveryPoint, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.DeliveryPoint.copy.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Builder builder) {
                    invoke2(builder);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(deliveryPoint);
        block.invoke(builder);
        return builder.build();
    }

    public final DeliveryPoint copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || DeliveryPoint.class != other.getClass()) {
            return false;
        }
        DeliveryPoint deliveryPoint = (DeliveryPoint) other;
        return Intrinsics.areEqual(this.addressId, deliveryPoint.addressId) && Intrinsics.areEqual(this.geocode, deliveryPoint.geocode) && Intrinsics.areEqual(this.id, deliveryPoint.id) && Intrinsics.areEqual(this.mailingAddress, deliveryPoint.mailingAddress);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final GeoPoint getGeocode() {
        return this.geocode;
    }

    public final String getId() {
        return this.id;
    }

    public final Address getMailingAddress() {
        return this.mailingAddress;
    }

    public int hashCode() {
        String str = this.addressId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        GeoPoint geoPoint = this.geocode;
        int iHashCode2 = (iHashCode + (geoPoint != null ? geoPoint.hashCode() : 0)) * 31;
        String str2 = this.id;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Address address = this.mailingAddress;
        return iHashCode3 + (address != null ? address.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DeliveryPoint(");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "addressId=", this.addressId, ",");
        sb.append("geocode=" + this.geocode + ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "id=", this.id, ",");
        sb.append("mailingAddress=" + this.mailingAddress);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

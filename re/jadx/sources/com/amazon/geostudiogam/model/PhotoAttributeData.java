package com.amazon.geostudiogam.model;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoAttributeData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001f\u0018\u0000 .2\u00020\u0001:\u0002./B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\bR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\bR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\bR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\bR\u0019\u0010 \u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\bR\u0019\u0010\"\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010\u0016\u001a\u0004\b#\u0010\bR\u0019\u0010$\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010\bR\u0019\u0010&\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b&\u0010\u0016\u001a\u0004\b'\u0010\bR\u0019\u0010(\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010\u0016\u001a\u0004\b)\u0010\bR\u0019\u0010*\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b*\u0010\u0016\u001a\u0004\b+\u0010\bR\u0019\u0010,\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b,\u0010\u0016\u001a\u0004\b-\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00060"}, d2 = {"Lcom/amazon/geostudiogam/model/PhotoAttributeData;", "", "Lcom/amazon/geostudiogam/model/PhotoAttributeData$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/PhotoAttributeData$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/PhotoAttributeData;", "buildingPhoto", "Ljava/lang/String;", "getBuildingPhoto", "deliveryHintPhoto", "getDeliveryHintPhoto", "frontDeskPhoto", "getFrontDeskPhoto", "frontDoorPhoto", "getFrontDoorPhoto", "loadingDockPhoto", "getLoadingDockPhoto", "lockerPhoto", "getLockerPhoto", "mailRoomPhoto", "getMailRoomPhoto", "managementOfficePhoto", "getManagementOfficePhoto", "mapPhoto", "getMapPhoto", "otherDeliveryLocationPhoto", "getOtherDeliveryLocationPhoto", "parkingPhoto", "getParkingPhoto", "streetViewPhoto", "getStreetViewPhoto", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoAttributeData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String buildingPhoto;
    private final String deliveryHintPhoto;
    private final String frontDeskPhoto;
    private final String frontDoorPhoto;
    private final String loadingDockPhoto;
    private final String lockerPhoto;
    private final String mailRoomPhoto;
    private final String managementOfficePhoto;
    private final String mapPhoto;
    private final String otherDeliveryLocationPhoto;
    private final String parkingPhoto;
    private final String streetViewPhoto;

    /* JADX INFO: compiled from: PhotoAttributeData.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b)\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010.\u001a\u00020\u0005H\u0001J\r\u0010/\u001a\u00020\u0000H\u0000¢\u0006\u0002\b0R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\n\"\u0004\b\u0018\u0010\fR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\fR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\fR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\n\"\u0004\b!\u0010\fR\u001c\u0010\"\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\n\"\u0004\b$\u0010\fR\u001c\u0010%\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\n\"\u0004\b'\u0010\fR\u001c\u0010(\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\n\"\u0004\b*\u0010\fR\u001c\u0010+\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\n\"\u0004\b-\u0010\f¨\u00061"}, d2 = {"Lcom/amazon/geostudiogam/model/PhotoAttributeData$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/PhotoAttributeData;", "(Lcom/amazon/geostudiogam/model/PhotoAttributeData;)V", "buildingPhoto", "", "getBuildingPhoto", "()Ljava/lang/String;", "setBuildingPhoto", "(Ljava/lang/String;)V", "deliveryHintPhoto", "getDeliveryHintPhoto", "setDeliveryHintPhoto", "frontDeskPhoto", "getFrontDeskPhoto", "setFrontDeskPhoto", "frontDoorPhoto", "getFrontDoorPhoto", "setFrontDoorPhoto", "loadingDockPhoto", "getLoadingDockPhoto", "setLoadingDockPhoto", "lockerPhoto", "getLockerPhoto", "setLockerPhoto", "mailRoomPhoto", "getMailRoomPhoto", "setMailRoomPhoto", "managementOfficePhoto", "getManagementOfficePhoto", "setManagementOfficePhoto", "mapPhoto", "getMapPhoto", "setMapPhoto", "otherDeliveryLocationPhoto", "getOtherDeliveryLocationPhoto", "setOtherDeliveryLocationPhoto", "parkingPhoto", "getParkingPhoto", "setParkingPhoto", "streetViewPhoto", "getStreetViewPhoto", "setStreetViewPhoto", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String buildingPhoto;
        private String deliveryHintPhoto;
        private String frontDeskPhoto;
        private String frontDoorPhoto;
        private String loadingDockPhoto;
        private String lockerPhoto;
        private String mailRoomPhoto;
        private String managementOfficePhoto;
        private String mapPhoto;
        private String otherDeliveryLocationPhoto;
        private String parkingPhoto;
        private String streetViewPhoto;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(PhotoAttributeData x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.buildingPhoto = x2.getBuildingPhoto();
            this.deliveryHintPhoto = x2.getDeliveryHintPhoto();
            this.frontDeskPhoto = x2.getFrontDeskPhoto();
            this.frontDoorPhoto = x2.getFrontDoorPhoto();
            this.loadingDockPhoto = x2.getLoadingDockPhoto();
            this.lockerPhoto = x2.getLockerPhoto();
            this.mailRoomPhoto = x2.getMailRoomPhoto();
            this.managementOfficePhoto = x2.getManagementOfficePhoto();
            this.mapPhoto = x2.getMapPhoto();
            this.otherDeliveryLocationPhoto = x2.getOtherDeliveryLocationPhoto();
            this.parkingPhoto = x2.getParkingPhoto();
            this.streetViewPhoto = x2.getStreetViewPhoto();
        }

        public final PhotoAttributeData build() {
            return new PhotoAttributeData(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final String getBuildingPhoto() {
            return this.buildingPhoto;
        }

        public final String getDeliveryHintPhoto() {
            return this.deliveryHintPhoto;
        }

        public final String getFrontDeskPhoto() {
            return this.frontDeskPhoto;
        }

        public final String getFrontDoorPhoto() {
            return this.frontDoorPhoto;
        }

        public final String getLoadingDockPhoto() {
            return this.loadingDockPhoto;
        }

        public final String getLockerPhoto() {
            return this.lockerPhoto;
        }

        public final String getMailRoomPhoto() {
            return this.mailRoomPhoto;
        }

        public final String getManagementOfficePhoto() {
            return this.managementOfficePhoto;
        }

        public final String getMapPhoto() {
            return this.mapPhoto;
        }

        public final String getOtherDeliveryLocationPhoto() {
            return this.otherDeliveryLocationPhoto;
        }

        public final String getParkingPhoto() {
            return this.parkingPhoto;
        }

        public final String getStreetViewPhoto() {
            return this.streetViewPhoto;
        }

        public final void setBuildingPhoto(String str) {
            this.buildingPhoto = str;
        }

        public final void setDeliveryHintPhoto(String str) {
            this.deliveryHintPhoto = str;
        }

        public final void setFrontDeskPhoto(String str) {
            this.frontDeskPhoto = str;
        }

        public final void setFrontDoorPhoto(String str) {
            this.frontDoorPhoto = str;
        }

        public final void setLoadingDockPhoto(String str) {
            this.loadingDockPhoto = str;
        }

        public final void setLockerPhoto(String str) {
            this.lockerPhoto = str;
        }

        public final void setMailRoomPhoto(String str) {
            this.mailRoomPhoto = str;
        }

        public final void setManagementOfficePhoto(String str) {
            this.managementOfficePhoto = str;
        }

        public final void setMapPhoto(String str) {
            this.mapPhoto = str;
        }

        public final void setOtherDeliveryLocationPhoto(String str) {
            this.otherDeliveryLocationPhoto = str;
        }

        public final void setParkingPhoto(String str) {
            this.parkingPhoto = str;
        }

        public final void setStreetViewPhoto(String str) {
            this.streetViewPhoto = str;
        }
    }

    /* JADX INFO: compiled from: PhotoAttributeData.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/PhotoAttributeData$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/PhotoAttributeData$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/PhotoAttributeData;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/PhotoAttributeData;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PhotoAttributeData invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private PhotoAttributeData(Builder builder) {
        this.buildingPhoto = builder.getBuildingPhoto();
        this.deliveryHintPhoto = builder.getDeliveryHintPhoto();
        this.frontDeskPhoto = builder.getFrontDeskPhoto();
        this.frontDoorPhoto = builder.getFrontDoorPhoto();
        this.loadingDockPhoto = builder.getLoadingDockPhoto();
        this.lockerPhoto = builder.getLockerPhoto();
        this.mailRoomPhoto = builder.getMailRoomPhoto();
        this.managementOfficePhoto = builder.getManagementOfficePhoto();
        this.mapPhoto = builder.getMapPhoto();
        this.otherDeliveryLocationPhoto = builder.getOtherDeliveryLocationPhoto();
        this.parkingPhoto = builder.getParkingPhoto();
        this.streetViewPhoto = builder.getStreetViewPhoto();
    }

    public /* synthetic */ PhotoAttributeData(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ PhotoAttributeData copy$default(PhotoAttributeData photoAttributeData, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.PhotoAttributeData.copy.1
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
        Builder builder = new Builder(photoAttributeData);
        block.invoke(builder);
        return builder.build();
    }

    public final PhotoAttributeData copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || PhotoAttributeData.class != other.getClass()) {
            return false;
        }
        PhotoAttributeData photoAttributeData = (PhotoAttributeData) other;
        return Intrinsics.areEqual(this.buildingPhoto, photoAttributeData.buildingPhoto) && Intrinsics.areEqual(this.deliveryHintPhoto, photoAttributeData.deliveryHintPhoto) && Intrinsics.areEqual(this.frontDeskPhoto, photoAttributeData.frontDeskPhoto) && Intrinsics.areEqual(this.frontDoorPhoto, photoAttributeData.frontDoorPhoto) && Intrinsics.areEqual(this.loadingDockPhoto, photoAttributeData.loadingDockPhoto) && Intrinsics.areEqual(this.lockerPhoto, photoAttributeData.lockerPhoto) && Intrinsics.areEqual(this.mailRoomPhoto, photoAttributeData.mailRoomPhoto) && Intrinsics.areEqual(this.managementOfficePhoto, photoAttributeData.managementOfficePhoto) && Intrinsics.areEqual(this.mapPhoto, photoAttributeData.mapPhoto) && Intrinsics.areEqual(this.otherDeliveryLocationPhoto, photoAttributeData.otherDeliveryLocationPhoto) && Intrinsics.areEqual(this.parkingPhoto, photoAttributeData.parkingPhoto) && Intrinsics.areEqual(this.streetViewPhoto, photoAttributeData.streetViewPhoto);
    }

    public final String getBuildingPhoto() {
        return this.buildingPhoto;
    }

    public final String getDeliveryHintPhoto() {
        return this.deliveryHintPhoto;
    }

    public final String getFrontDeskPhoto() {
        return this.frontDeskPhoto;
    }

    public final String getFrontDoorPhoto() {
        return this.frontDoorPhoto;
    }

    public final String getLoadingDockPhoto() {
        return this.loadingDockPhoto;
    }

    public final String getLockerPhoto() {
        return this.lockerPhoto;
    }

    public final String getMailRoomPhoto() {
        return this.mailRoomPhoto;
    }

    public final String getManagementOfficePhoto() {
        return this.managementOfficePhoto;
    }

    public final String getMapPhoto() {
        return this.mapPhoto;
    }

    public final String getOtherDeliveryLocationPhoto() {
        return this.otherDeliveryLocationPhoto;
    }

    public final String getParkingPhoto() {
        return this.parkingPhoto;
    }

    public final String getStreetViewPhoto() {
        return this.streetViewPhoto;
    }

    public int hashCode() {
        String str = this.buildingPhoto;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.deliveryHintPhoto;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.frontDeskPhoto;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.frontDoorPhoto;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.loadingDockPhoto;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.lockerPhoto;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.mailRoomPhoto;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.managementOfficePhoto;
        int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.mapPhoto;
        int iHashCode9 = (iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.otherDeliveryLocationPhoto;
        int iHashCode10 = (iHashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.parkingPhoto;
        int iHashCode11 = (iHashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.streetViewPhoto;
        return iHashCode11 + (str12 != null ? str12.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PhotoAttributeData(");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "buildingPhoto=", this.buildingPhoto, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "deliveryHintPhoto=", this.deliveryHintPhoto, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "frontDeskPhoto=", this.frontDeskPhoto, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "frontDoorPhoto=", this.frontDoorPhoto, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "loadingDockPhoto=", this.loadingDockPhoto, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "lockerPhoto=", this.lockerPhoto, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "mailRoomPhoto=", this.mailRoomPhoto, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "managementOfficePhoto=", this.managementOfficePhoto, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "mapPhoto=", this.mapPhoto, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "otherDeliveryLocationPhoto=", this.otherDeliveryLocationPhoto, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "parkingPhoto=", this.parkingPhoto, ",");
        return AccessAttributeData$$ExternalSyntheticOutline0.m(sb, "streetViewPhoto=", this.streetViewPhoto, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

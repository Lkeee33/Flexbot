package com.amazon.geostudiogam.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.notes.StructuredNoteExtensionsKt;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EditType.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 A2\u00020\u0001::\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?@AB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u00019BCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz¨\u0006{"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType;", "", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "AbsoluteFloor", "AccessBarrier", "AccessCodes", "AddressInstructions", "AddressType", "AmzlBulkDelivery", "AttachNodeKey", "BetweenStreets", "BlockedCarriers", "BusinessHrs", "BuzzerCodes", "CallBoxNumbers", "CandidateGatecodes", "CreateNode", "CreateNodeKey", "CustomerProvidedResCom", "DeliveryhintPhoto", "DeliveryDays", "DeliveryHint", "DeliveryPreferenceMandate", "DeprioritizedCarriers", "DetachNodeKey", "DogRiskLevel", "Dp", "EditNode", "ExceptionDates", "FreightForwarder", "Gatecode", "HasDog", "IsAccessRestricted", "IsPlaceBlocked", "Landmark", "LeoAccess", "LockboxCodes", "LockerCodes", "MappedAccessPointTypes", "MapPhoto", "MoveNode", "PalletDelivery", "Parking", "PhysicalKeyAccess", "PolymorphicGeofence", "PoBox", "PreferredDeliveryLocations", "PropertyDeliveryPreference", "PropertyPoc", "Re", "RelativeFloor", "RingDevices", "SafePlaceImage", "ScBulkDelivery", "SdppState", "SecurityStaffEntry", "SmartCard", "ThirdPartyLockerType", "VipEscalation", "SdkUnknown", "Companion", "Lcom/amazon/geostudiogam/model/EditType$AbsoluteFloor;", "Lcom/amazon/geostudiogam/model/EditType$AccessBarrier;", "Lcom/amazon/geostudiogam/model/EditType$AccessCodes;", "Lcom/amazon/geostudiogam/model/EditType$AddressInstructions;", "Lcom/amazon/geostudiogam/model/EditType$AddressType;", "Lcom/amazon/geostudiogam/model/EditType$AmzlBulkDelivery;", "Lcom/amazon/geostudiogam/model/EditType$AttachNodeKey;", "Lcom/amazon/geostudiogam/model/EditType$BetweenStreets;", "Lcom/amazon/geostudiogam/model/EditType$BlockedCarriers;", "Lcom/amazon/geostudiogam/model/EditType$BusinessHrs;", "Lcom/amazon/geostudiogam/model/EditType$BuzzerCodes;", "Lcom/amazon/geostudiogam/model/EditType$CallBoxNumbers;", "Lcom/amazon/geostudiogam/model/EditType$CandidateGatecodes;", "Lcom/amazon/geostudiogam/model/EditType$CreateNode;", "Lcom/amazon/geostudiogam/model/EditType$CreateNodeKey;", "Lcom/amazon/geostudiogam/model/EditType$CustomerProvidedResCom;", "Lcom/amazon/geostudiogam/model/EditType$DeliveryDays;", "Lcom/amazon/geostudiogam/model/EditType$DeliveryHint;", "Lcom/amazon/geostudiogam/model/EditType$DeliveryPreferenceMandate;", "Lcom/amazon/geostudiogam/model/EditType$DeliveryhintPhoto;", "Lcom/amazon/geostudiogam/model/EditType$DeprioritizedCarriers;", "Lcom/amazon/geostudiogam/model/EditType$DetachNodeKey;", "Lcom/amazon/geostudiogam/model/EditType$DogRiskLevel;", "Lcom/amazon/geostudiogam/model/EditType$Dp;", "Lcom/amazon/geostudiogam/model/EditType$EditNode;", "Lcom/amazon/geostudiogam/model/EditType$ExceptionDates;", "Lcom/amazon/geostudiogam/model/EditType$FreightForwarder;", "Lcom/amazon/geostudiogam/model/EditType$Gatecode;", "Lcom/amazon/geostudiogam/model/EditType$HasDog;", "Lcom/amazon/geostudiogam/model/EditType$IsAccessRestricted;", "Lcom/amazon/geostudiogam/model/EditType$IsPlaceBlocked;", "Lcom/amazon/geostudiogam/model/EditType$Landmark;", "Lcom/amazon/geostudiogam/model/EditType$LeoAccess;", "Lcom/amazon/geostudiogam/model/EditType$LockboxCodes;", "Lcom/amazon/geostudiogam/model/EditType$LockerCodes;", "Lcom/amazon/geostudiogam/model/EditType$MapPhoto;", "Lcom/amazon/geostudiogam/model/EditType$MappedAccessPointTypes;", "Lcom/amazon/geostudiogam/model/EditType$MoveNode;", "Lcom/amazon/geostudiogam/model/EditType$PalletDelivery;", "Lcom/amazon/geostudiogam/model/EditType$Parking;", "Lcom/amazon/geostudiogam/model/EditType$PhysicalKeyAccess;", "Lcom/amazon/geostudiogam/model/EditType$PoBox;", "Lcom/amazon/geostudiogam/model/EditType$PolymorphicGeofence;", "Lcom/amazon/geostudiogam/model/EditType$PreferredDeliveryLocations;", "Lcom/amazon/geostudiogam/model/EditType$PropertyDeliveryPreference;", "Lcom/amazon/geostudiogam/model/EditType$PropertyPoc;", "Lcom/amazon/geostudiogam/model/EditType$Re;", "Lcom/amazon/geostudiogam/model/EditType$RelativeFloor;", "Lcom/amazon/geostudiogam/model/EditType$RingDevices;", "Lcom/amazon/geostudiogam/model/EditType$SafePlaceImage;", "Lcom/amazon/geostudiogam/model/EditType$ScBulkDelivery;", "Lcom/amazon/geostudiogam/model/EditType$SdkUnknown;", "Lcom/amazon/geostudiogam/model/EditType$SdppState;", "Lcom/amazon/geostudiogam/model/EditType$SecurityStaffEntry;", "Lcom/amazon/geostudiogam/model/EditType$SmartCard;", "Lcom/amazon/geostudiogam/model/EditType$ThirdPartyLockerType;", "Lcom/amazon/geostudiogam/model/EditType$VipEscalation;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EditType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<EditType> values = CollectionsKt__CollectionsKt.listOf((Object[]) new EditType[]{AbsoluteFloor.INSTANCE, AccessBarrier.INSTANCE, AccessCodes.INSTANCE, AddressInstructions.INSTANCE, AddressType.INSTANCE, AmzlBulkDelivery.INSTANCE, AttachNodeKey.INSTANCE, BetweenStreets.INSTANCE, BlockedCarriers.INSTANCE, BusinessHrs.INSTANCE, BuzzerCodes.INSTANCE, CallBoxNumbers.INSTANCE, CandidateGatecodes.INSTANCE, CreateNode.INSTANCE, CreateNodeKey.INSTANCE, CustomerProvidedResCom.INSTANCE, DeliveryhintPhoto.INSTANCE, DeliveryDays.INSTANCE, DeliveryHint.INSTANCE, DeliveryPreferenceMandate.INSTANCE, DeprioritizedCarriers.INSTANCE, DetachNodeKey.INSTANCE, DogRiskLevel.INSTANCE, Dp.INSTANCE, EditNode.INSTANCE, ExceptionDates.INSTANCE, FreightForwarder.INSTANCE, Gatecode.INSTANCE, HasDog.INSTANCE, IsAccessRestricted.INSTANCE, IsPlaceBlocked.INSTANCE, Landmark.INSTANCE, LeoAccess.INSTANCE, LockboxCodes.INSTANCE, LockerCodes.INSTANCE, MappedAccessPointTypes.INSTANCE, MapPhoto.INSTANCE, MoveNode.INSTANCE, PalletDelivery.INSTANCE, Parking.INSTANCE, PhysicalKeyAccess.INSTANCE, PolymorphicGeofence.INSTANCE, PoBox.INSTANCE, PreferredDeliveryLocations.INSTANCE, PropertyDeliveryPreference.INSTANCE, PropertyPoc.INSTANCE, Re.INSTANCE, RelativeFloor.INSTANCE, RingDevices.INSTANCE, SafePlaceImage.INSTANCE, ScBulkDelivery.INSTANCE, SdppState.INSTANCE, SecurityStaffEntry.INSTANCE, SmartCard.INSTANCE, ThirdPartyLockerType.INSTANCE, VipEscalation.INSTANCE});

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$AbsoluteFloor;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AbsoluteFloor extends EditType {
        public static final AbsoluteFloor INSTANCE = new AbsoluteFloor();
        private static final String value = "ABSOLUTE_FLOOR";

        private AbsoluteFloor() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "AbsoluteFloor";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$AccessBarrier;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AccessBarrier extends EditType {
        public static final AccessBarrier INSTANCE = new AccessBarrier();
        private static final String value = "ACCESS_BARRIER";

        private AccessBarrier() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "AccessBarrier";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$AccessCodes;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AccessCodes extends EditType {
        public static final AccessCodes INSTANCE = new AccessCodes();
        private static final String value = "ACCESS_CODES";

        private AccessCodes() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "AccessCodes";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$AddressInstructions;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AddressInstructions extends EditType {
        public static final AddressInstructions INSTANCE = new AddressInstructions();
        private static final String value = "ADDRESS_INSTRUCTIONS";

        private AddressInstructions() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "AddressInstructions";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$AddressType;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AddressType extends EditType {
        public static final AddressType INSTANCE = new AddressType();
        private static final String value = "ADDRESS_TYPE";

        private AddressType() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "AddressType";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$AmzlBulkDelivery;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AmzlBulkDelivery extends EditType {
        public static final AmzlBulkDelivery INSTANCE = new AmzlBulkDelivery();
        private static final String value = "AMZL_BULK_DELIVERY";

        private AmzlBulkDelivery() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "AmzlBulkDelivery";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$AttachNodeKey;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AttachNodeKey extends EditType {
        public static final AttachNodeKey INSTANCE = new AttachNodeKey();
        private static final String value = "ATTACH_NODE_KEY";

        private AttachNodeKey() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "AttachNodeKey";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$BetweenStreets;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class BetweenStreets extends EditType {
        public static final BetweenStreets INSTANCE = new BetweenStreets();
        private static final String value = "BETWEEN_STREETS";

        private BetweenStreets() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "BetweenStreets";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$BlockedCarriers;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class BlockedCarriers extends EditType {
        public static final BlockedCarriers INSTANCE = new BlockedCarriers();
        private static final String value = "BLOCKED_CARRIERS";

        private BlockedCarriers() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "BlockedCarriers";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$BusinessHrs;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class BusinessHrs extends EditType {
        public static final BusinessHrs INSTANCE = new BusinessHrs();
        private static final String value = "BUSINESS_HRS";

        private BusinessHrs() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "BusinessHrs";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$BuzzerCodes;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class BuzzerCodes extends EditType {
        public static final BuzzerCodes INSTANCE = new BuzzerCodes();
        private static final String value = "BUZZER_CODES";

        private BuzzerCodes() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "BuzzerCodes";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$CallBoxNumbers;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CallBoxNumbers extends EditType {
        public static final CallBoxNumbers INSTANCE = new CallBoxNumbers();
        private static final String value = "CALL_BOX_NUMBERS";

        private CallBoxNumbers() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "CallBoxNumbers";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$CandidateGatecodes;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CandidateGatecodes extends EditType {
        public static final CandidateGatecodes INSTANCE = new CandidateGatecodes();
        private static final String value = "CANDIDATE_GATECODES";

        private CandidateGatecodes() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "CandidateGatecodes";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tR\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$Companion;", "", "<init>", "()V", "fromValue", "Lcom/amazon/geostudiogam/model/EditType;", "value", "", "values", "", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final EditType fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -2121750497:
                    if (value.equals("IS_PLACE_BLOCKED")) {
                        return IsPlaceBlocked.INSTANCE;
                    }
                    break;
                case -1928780949:
                    if (value.equals("PO_BOX")) {
                        return PoBox.INSTANCE;
                    }
                    break;
                case -1915940434:
                    if (value.equals("RING_DEVICES")) {
                        return RingDevices.INSTANCE;
                    }
                    break;
                case -1898898635:
                    if (value.equals("CALL_BOX_NUMBERS")) {
                        return CallBoxNumbers.INSTANCE;
                    }
                    break;
                case -1801721522:
                    if (value.equals("DELIVERYHINT_PHOTO")) {
                        return DeliveryhintPhoto.INSTANCE;
                    }
                    break;
                case -1710526441:
                    if (value.equals("VIP_ESCALATION")) {
                        return VipEscalation.INSTANCE;
                    }
                    break;
                case -1683825467:
                    if (value.equals("ADDRESS_TYPE")) {
                        return AddressType.INSTANCE;
                    }
                    break;
                case -1629028403:
                    if (value.equals("LEO_ACCESS")) {
                        return LeoAccess.INSTANCE;
                    }
                    break;
                case -1530227151:
                    if (value.equals("SAFE_PLACE_IMAGE")) {
                        return SafePlaceImage.INSTANCE;
                    }
                    break;
                case -1473450558:
                    if (value.equals("DELIVERY_DAYS")) {
                        return DeliveryDays.INSTANCE;
                    }
                    break;
                case -1473324046:
                    if (value.equals("DELIVERY_HINT")) {
                        return DeliveryHint.INSTANCE;
                    }
                    break;
                case -1370318638:
                    if (value.equals("SC_BULK_DELIVERY")) {
                        return ScBulkDelivery.INSTANCE;
                    }
                    break;
                case -1291735066:
                    if (value.equals("SMART_CARD")) {
                        return SmartCard.INSTANCE;
                    }
                    break;
                case -1267412836:
                    if (value.equals("PROPERTY_DELIVERY_PREFERENCE")) {
                        return PropertyDeliveryPreference.INSTANCE;
                    }
                    break;
                case -1032165381:
                    if (value.equals("MAPPED_ACCESS_POINT_TYPES")) {
                        return MappedAccessPointTypes.INSTANCE;
                    }
                    break;
                case -833971400:
                    if (value.equals("LANDMARK")) {
                        return Landmark.INSTANCE;
                    }
                    break;
                case -785674952:
                    if (value.equals("GATECODE")) {
                        return Gatecode.INSTANCE;
                    }
                    break;
                case -734209092:
                    if (value.equals("ACCESS_BARRIER")) {
                        return AccessBarrier.INSTANCE;
                    }
                    break;
                case -716295257:
                    if (value.equals("LOCKBOX_CODES")) {
                        return LockboxCodes.INSTANCE;
                    }
                    break;
                case -507369424:
                    if (value.equals("ADDRESS_INSTRUCTIONS")) {
                        return AddressInstructions.INSTANCE;
                    }
                    break;
                case -448205834:
                    if (value.equals("FREIGHT_FORWARDER")) {
                        return FreightForwarder.INSTANCE;
                    }
                    break;
                case -433250583:
                    if (value.equals("POLYMORPHIC_GEOFENCE")) {
                        return PolymorphicGeofence.INSTANCE;
                    }
                    break;
                case -410524240:
                    if (value.equals("MOVE_NODE")) {
                        return MoveNode.INSTANCE;
                    }
                    break;
                case -158060359:
                    if (value.equals("RELATIVE_FLOOR")) {
                        return RelativeFloor.INSTANCE;
                    }
                    break;
                case -75219048:
                    if (value.equals("PARKING")) {
                        return Parking.INSTANCE;
                    }
                    break;
                case 2188:
                    if (value.equals("DP")) {
                        return Dp.INSTANCE;
                    }
                    break;
                case 2611:
                    if (value.equals("RE")) {
                        return Re.INSTANCE;
                    }
                    break;
                case 83776967:
                    if (value.equals("BUZZER_CODES")) {
                        return BuzzerCodes.INSTANCE;
                    }
                    break;
                case 114644772:
                    if (value.equals("ABSOLUTE_FLOOR")) {
                        return AbsoluteFloor.INSTANCE;
                    }
                    break;
                case 207067711:
                    if (value.equals("CANDIDATE_GATECODES")) {
                        return CandidateGatecodes.INSTANCE;
                    }
                    break;
                case 226809519:
                    if (value.equals("DELIVERY_PREFERENCE_MANDATE")) {
                        return DeliveryPreferenceMandate.INSTANCE;
                    }
                    break;
                case 431661486:
                    if (value.equals("DETACH_NODE_KEY")) {
                        return DetachNodeKey.INSTANCE;
                    }
                    break;
                case 515314580:
                    if (value.equals("SECURITY_STAFF_ENTRY")) {
                        return SecurityStaffEntry.INSTANCE;
                    }
                    break;
                case 624833109:
                    if (value.equals("EXCEPTION_DATES")) {
                        return ExceptionDates.INSTANCE;
                    }
                    break;
                case 660206927:
                    if (value.equals("MAP_PHOTO")) {
                        return MapPhoto.INSTANCE;
                    }
                    break;
                case 774411872:
                    if (value.equals("AMZL_BULK_DELIVERY")) {
                        return AmzlBulkDelivery.INSTANCE;
                    }
                    break;
                case 838266911:
                    if (value.equals("LOCKER_CODES")) {
                        return LockerCodes.INSTANCE;
                    }
                    break;
                case 878835123:
                    if (value.equals("PALLET_DELIVERY")) {
                        return PalletDelivery.INSTANCE;
                    }
                    break;
                case 949956375:
                    if (value.equals("EDIT_NODE")) {
                        return EditNode.INSTANCE;
                    }
                    break;
                case 992142019:
                    if (value.equals("SDPP_STATE")) {
                        return SdppState.INSTANCE;
                    }
                    break;
                case 1028190545:
                    if (value.equals("PREFERRED_DELIVERY_LOCATIONS")) {
                        return PreferredDeliveryLocations.INSTANCE;
                    }
                    break;
                case 1146022166:
                    if (value.equals("DEPRIORITIZED_CARRIERS")) {
                        return DeprioritizedCarriers.INSTANCE;
                    }
                    break;
                case 1153998437:
                    if (value.equals("CREATE_NODE_KEY")) {
                        return CreateNodeKey.INSTANCE;
                    }
                    break;
                case 1210528572:
                    if (value.equals("ATTACH_NODE_KEY")) {
                        return AttachNodeKey.INSTANCE;
                    }
                    break;
                case 1250277324:
                    if (value.equals("PHYSICAL_KEY_ACCESS")) {
                        return PhysicalKeyAccess.INSTANCE;
                    }
                    break;
                case 1278773611:
                    if (value.equals("ACCESS_CODES")) {
                        return AccessCodes.INSTANCE;
                    }
                    break;
                case 1416200663:
                    if (value.equals("HAS_DOG")) {
                        return HasDog.INSTANCE;
                    }
                    break;
                case 1454063802:
                    if (value.equals("PROPERTY_POC")) {
                        return PropertyPoc.INSTANCE;
                    }
                    break;
                case 1466340599:
                    if (value.equals(StructuredNoteExtensionsKt.SAFETY_ATTRIBUTE_DOG_RISK_LEVEL)) {
                        return DogRiskLevel.INSTANCE;
                    }
                    break;
                case 1479582480:
                    if (value.equals("THIRD_PARTY_LOCKER_TYPE")) {
                        return ThirdPartyLockerType.INSTANCE;
                    }
                    break;
                case 1496281945:
                    if (value.equals("BETWEEN_STREETS")) {
                        return BetweenStreets.INSTANCE;
                    }
                    break;
                case 1645811594:
                    if (value.equals("BUSINESS_HRS")) {
                        return BusinessHrs.INSTANCE;
                    }
                    break;
                case 1688766309:
                    if (value.equals("CREATE_NODE")) {
                        return CreateNode.INSTANCE;
                    }
                    break;
                case 1697522951:
                    if (value.equals("CUSTOMER_PROVIDED_RES_COM")) {
                        return CustomerProvidedResCom.INSTANCE;
                    }
                    break;
                case 1862826382:
                    if (value.equals("BLOCKED_CARRIERS")) {
                        return BlockedCarriers.INSTANCE;
                    }
                    break;
                case 2056410689:
                    if (value.equals("IS_ACCESS_RESTRICTED")) {
                        return IsAccessRestricted.INSTANCE;
                    }
                    break;
            }
            return new SdkUnknown(value);
        }

        public final List<EditType> values() {
            return EditType.values;
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$CreateNode;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CreateNode extends EditType {
        public static final CreateNode INSTANCE = new CreateNode();
        private static final String value = "CREATE_NODE";

        private CreateNode() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "CreateNode";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$CreateNodeKey;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CreateNodeKey extends EditType {
        public static final CreateNodeKey INSTANCE = new CreateNodeKey();
        private static final String value = "CREATE_NODE_KEY";

        private CreateNodeKey() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "CreateNodeKey";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$CustomerProvidedResCom;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CustomerProvidedResCom extends EditType {
        public static final CustomerProvidedResCom INSTANCE = new CustomerProvidedResCom();
        private static final String value = "CUSTOMER_PROVIDED_RES_COM";

        private CustomerProvidedResCom() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "CustomerProvidedResCom";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$DeliveryDays;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DeliveryDays extends EditType {
        public static final DeliveryDays INSTANCE = new DeliveryDays();
        private static final String value = "DELIVERY_DAYS";

        private DeliveryDays() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "DeliveryDays";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$DeliveryHint;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DeliveryHint extends EditType {
        public static final DeliveryHint INSTANCE = new DeliveryHint();
        private static final String value = "DELIVERY_HINT";

        private DeliveryHint() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "DeliveryHint";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$DeliveryPreferenceMandate;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DeliveryPreferenceMandate extends EditType {
        public static final DeliveryPreferenceMandate INSTANCE = new DeliveryPreferenceMandate();
        private static final String value = "DELIVERY_PREFERENCE_MANDATE";

        private DeliveryPreferenceMandate() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "DeliveryPreferenceMandate";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$DeliveryhintPhoto;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DeliveryhintPhoto extends EditType {
        public static final DeliveryhintPhoto INSTANCE = new DeliveryhintPhoto();
        private static final String value = "DELIVERYHINT_PHOTO";

        private DeliveryhintPhoto() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "DeliveryhintPhoto";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$DeprioritizedCarriers;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DeprioritizedCarriers extends EditType {
        public static final DeprioritizedCarriers INSTANCE = new DeprioritizedCarriers();
        private static final String value = "DEPRIORITIZED_CARRIERS";

        private DeprioritizedCarriers() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "DeprioritizedCarriers";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$DetachNodeKey;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DetachNodeKey extends EditType {
        public static final DetachNodeKey INSTANCE = new DetachNodeKey();
        private static final String value = "DETACH_NODE_KEY";

        private DetachNodeKey() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "DetachNodeKey";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$DogRiskLevel;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DogRiskLevel extends EditType {
        public static final DogRiskLevel INSTANCE = new DogRiskLevel();
        private static final String value = StructuredNoteExtensionsKt.SAFETY_ATTRIBUTE_DOG_RISK_LEVEL;

        private DogRiskLevel() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "DogRiskLevel";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$Dp;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Dp extends EditType {
        public static final Dp INSTANCE = new Dp();
        private static final String value = "DP";

        private Dp() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "Dp";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$EditNode;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EditNode extends EditType {
        public static final EditNode INSTANCE = new EditNode();
        private static final String value = "EDIT_NODE";

        private EditNode() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "EditNode";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$ExceptionDates;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ExceptionDates extends EditType {
        public static final ExceptionDates INSTANCE = new ExceptionDates();
        private static final String value = "EXCEPTION_DATES";

        private ExceptionDates() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "ExceptionDates";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$FreightForwarder;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FreightForwarder extends EditType {
        public static final FreightForwarder INSTANCE = new FreightForwarder();
        private static final String value = "FREIGHT_FORWARDER";

        private FreightForwarder() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "FreightForwarder";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$Gatecode;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Gatecode extends EditType {
        public static final Gatecode INSTANCE = new Gatecode();
        private static final String value = "GATECODE";

        private Gatecode() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "Gatecode";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$HasDog;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HasDog extends EditType {
        public static final HasDog INSTANCE = new HasDog();
        private static final String value = "HAS_DOG";

        private HasDog() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "HasDog";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$IsAccessRestricted;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class IsAccessRestricted extends EditType {
        public static final IsAccessRestricted INSTANCE = new IsAccessRestricted();
        private static final String value = "IS_ACCESS_RESTRICTED";

        private IsAccessRestricted() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "IsAccessRestricted";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$IsPlaceBlocked;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class IsPlaceBlocked extends EditType {
        public static final IsPlaceBlocked INSTANCE = new IsPlaceBlocked();
        private static final String value = "IS_PLACE_BLOCKED";

        private IsPlaceBlocked() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "IsPlaceBlocked";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$Landmark;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Landmark extends EditType {
        public static final Landmark INSTANCE = new Landmark();
        private static final String value = "LANDMARK";

        private Landmark() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "Landmark";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$LeoAccess;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LeoAccess extends EditType {
        public static final LeoAccess INSTANCE = new LeoAccess();
        private static final String value = "LEO_ACCESS";

        private LeoAccess() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "LeoAccess";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$LockboxCodes;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LockboxCodes extends EditType {
        public static final LockboxCodes INSTANCE = new LockboxCodes();
        private static final String value = "LOCKBOX_CODES";

        private LockboxCodes() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "LockboxCodes";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$LockerCodes;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LockerCodes extends EditType {
        public static final LockerCodes INSTANCE = new LockerCodes();
        private static final String value = "LOCKER_CODES";

        private LockerCodes() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "LockerCodes";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$MapPhoto;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MapPhoto extends EditType {
        public static final MapPhoto INSTANCE = new MapPhoto();
        private static final String value = "MAP_PHOTO";

        private MapPhoto() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "MapPhoto";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$MappedAccessPointTypes;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MappedAccessPointTypes extends EditType {
        public static final MappedAccessPointTypes INSTANCE = new MappedAccessPointTypes();
        private static final String value = "MAPPED_ACCESS_POINT_TYPES";

        private MappedAccessPointTypes() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "MappedAccessPointTypes";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$MoveNode;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MoveNode extends EditType {
        public static final MoveNode INSTANCE = new MoveNode();
        private static final String value = "MOVE_NODE";

        private MoveNode() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "MoveNode";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$PalletDelivery;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PalletDelivery extends EditType {
        public static final PalletDelivery INSTANCE = new PalletDelivery();
        private static final String value = "PALLET_DELIVERY";

        private PalletDelivery() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "PalletDelivery";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$Parking;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Parking extends EditType {
        public static final Parking INSTANCE = new Parking();
        private static final String value = "PARKING";

        private Parking() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "Parking";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$PhysicalKeyAccess;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PhysicalKeyAccess extends EditType {
        public static final PhysicalKeyAccess INSTANCE = new PhysicalKeyAccess();
        private static final String value = "PHYSICAL_KEY_ACCESS";

        private PhysicalKeyAccess() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "PhysicalKeyAccess";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$PoBox;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PoBox extends EditType {
        public static final PoBox INSTANCE = new PoBox();
        private static final String value = "PO_BOX";

        private PoBox() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "PoBox";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$PolymorphicGeofence;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PolymorphicGeofence extends EditType {
        public static final PolymorphicGeofence INSTANCE = new PolymorphicGeofence();
        private static final String value = "POLYMORPHIC_GEOFENCE";

        private PolymorphicGeofence() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "PolymorphicGeofence";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$PreferredDeliveryLocations;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PreferredDeliveryLocations extends EditType {
        public static final PreferredDeliveryLocations INSTANCE = new PreferredDeliveryLocations();
        private static final String value = "PREFERRED_DELIVERY_LOCATIONS";

        private PreferredDeliveryLocations() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "PreferredDeliveryLocations";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$PropertyDeliveryPreference;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PropertyDeliveryPreference extends EditType {
        public static final PropertyDeliveryPreference INSTANCE = new PropertyDeliveryPreference();
        private static final String value = "PROPERTY_DELIVERY_PREFERENCE";

        private PropertyDeliveryPreference() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "PropertyDeliveryPreference";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$PropertyPoc;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PropertyPoc extends EditType {
        public static final PropertyPoc INSTANCE = new PropertyPoc();
        private static final String value = "PROPERTY_POC";

        private PropertyPoc() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "PropertyPoc";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$Re;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Re extends EditType {
        public static final Re INSTANCE = new Re();
        private static final String value = "RE";

        private Re() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "Re";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$RelativeFloor;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RelativeFloor extends EditType {
        public static final RelativeFloor INSTANCE = new RelativeFloor();
        private static final String value = "RELATIVE_FLOOR";

        private RelativeFloor() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "RelativeFloor";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$RingDevices;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RingDevices extends EditType {
        public static final RingDevices INSTANCE = new RingDevices();
        private static final String value = "RING_DEVICES";

        private RingDevices() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "RingDevices";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$SafePlaceImage;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SafePlaceImage extends EditType {
        public static final SafePlaceImage INSTANCE = new SafePlaceImage();
        private static final String value = "SAFE_PLACE_IMAGE";

        private SafePlaceImage() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "SafePlaceImage";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$ScBulkDelivery;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScBulkDelivery extends EditType {
        public static final ScBulkDelivery INSTANCE = new ScBulkDelivery();
        private static final String value = "SC_BULK_DELIVERY";

        private ScBulkDelivery() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "ScBulkDelivery";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\b\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$SdkUnknown;", "Lcom/amazon/geostudiogam/model/EditType;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "component1", "copy", "equals", "", "other", "", "hashCode", "", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SdkUnknown extends EditType {
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SdkUnknown(String value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static /* synthetic */ SdkUnknown copy$default(SdkUnknown sdkUnknown, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = sdkUnknown.value;
            }
            return sdkUnknown.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final SdkUnknown copy(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new SdkUnknown(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SdkUnknown) && Intrinsics.areEqual(this.value, ((SdkUnknown) other).value);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("SdkUnknown(", getValue(), CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$SdppState;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SdppState extends EditType {
        public static final SdppState INSTANCE = new SdppState();
        private static final String value = "SDPP_STATE";

        private SdppState() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "SdppState";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$SecurityStaffEntry;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SecurityStaffEntry extends EditType {
        public static final SecurityStaffEntry INSTANCE = new SecurityStaffEntry();
        private static final String value = "SECURITY_STAFF_ENTRY";

        private SecurityStaffEntry() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "SecurityStaffEntry";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$SmartCard;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SmartCard extends EditType {
        public static final SmartCard INSTANCE = new SmartCard();
        private static final String value = "SMART_CARD";

        private SmartCard() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "SmartCard";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$ThirdPartyLockerType;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ThirdPartyLockerType extends EditType {
        public static final ThirdPartyLockerType INSTANCE = new ThirdPartyLockerType();
        private static final String value = "THIRD_PARTY_LOCKER_TYPE";

        private ThirdPartyLockerType() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "ThirdPartyLockerType";
        }
    }

    /* JADX INFO: compiled from: EditType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/EditType$VipEscalation;", "Lcom/amazon/geostudiogam/model/EditType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class VipEscalation extends EditType {
        public static final VipEscalation INSTANCE = new VipEscalation();
        private static final String value = "VIP_ESCALATION";

        private VipEscalation() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.EditType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "VipEscalation";
        }
    }

    private EditType() {
    }

    public /* synthetic */ EditType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getValue();
}

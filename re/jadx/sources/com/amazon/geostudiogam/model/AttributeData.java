package com.amazon.geostudiogam.model;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import aws.smithy.kotlin.runtime.content.Document;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttributeData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 \u008a\u00012\u00020\u0001:\u0004\u008a\u0001\u008b\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\"\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010\u0016\u001a\u0004\b#\u0010\bR\u0019\u0010$\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010(\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b(\u0010\u001f\u001a\u0004\b)\u0010!R\u0019\u0010*\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010!R%\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.\u0018\u00010,8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0019\u00103\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b3\u0010\u001f\u001a\u0004\b4\u0010!R\u0019\u00105\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b5\u0010\u001f\u001a\u0004\b6\u0010!R\u0019\u00107\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b7\u0010\u001f\u001a\u0004\b8\u0010!R\u0019\u00109\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b9\u0010\u0016\u001a\u0004\b:\u0010\bR\u0019\u0010<\u001a\u0004\u0018\u00010;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001f\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010@8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0019\u0010F\u001a\u0004\u0018\u00010E8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR%\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020.\u0018\u00010,8\u0006¢\u0006\f\n\u0004\bJ\u00100\u001a\u0004\bK\u00102R\u0019\u0010L\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bL\u0010%\u001a\u0004\bM\u0010'R\u0019\u0010N\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bN\u0010%\u001a\u0004\bO\u0010'R\u0019\u0010P\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bP\u0010%\u001a\u0004\bP\u0010'R\u0019\u0010Q\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bQ\u0010%\u001a\u0004\bQ\u0010'R\u0019\u0010R\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bR\u0010\u001f\u001a\u0004\bS\u0010!R\u0019\u0010T\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bT\u0010%\u001a\u0004\bU\u0010'R\u001f\u0010W\u001a\n\u0012\u0004\u0012\u00020V\u0018\u00010@8\u0006¢\u0006\f\n\u0004\bW\u0010B\u001a\u0004\bX\u0010DR\u0019\u0010Z\u001a\u0004\u0018\u00010Y8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u0019\u0010_\u001a\u0004\u0018\u00010^8\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u0019\u0010c\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bc\u0010%\u001a\u0004\bd\u0010'R\u0019\u0010e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\be\u0010%\u001a\u0004\bf\u0010'R\u001f\u0010h\u001a\n\u0012\u0004\u0012\u00020g\u0018\u00010@8\u0006¢\u0006\f\n\u0004\bh\u0010B\u001a\u0004\bi\u0010DR\u001f\u0010k\u001a\n\u0012\u0004\u0012\u00020j\u0018\u00010@8\u0006¢\u0006\f\n\u0004\bk\u0010B\u001a\u0004\bl\u0010DR\u001f\u0010n\u001a\n\u0012\u0004\u0012\u00020m\u0018\u00010@8\u0006¢\u0006\f\n\u0004\bn\u0010B\u001a\u0004\bo\u0010DR\u0019\u0010q\u001a\u0004\u0018\u00010p8\u0006¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR\u0019\u0010u\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bu\u0010\u001f\u001a\u0004\bv\u0010!R\u0019\u0010w\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bw\u0010\u001f\u001a\u0004\bx\u0010!R\u0019\u0010y\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\by\u0010%\u001a\u0004\bz\u0010'R\u0019\u0010|\u001a\u0004\u0018\u00010{8\u0006¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR\u001c\u0010\u0080\u0001\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010%\u001a\u0005\b\u0081\u0001\u0010'R\u001c\u0010\u0082\u0001\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010%\u001a\u0005\b\u0083\u0001\u0010'R\u001c\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010\u0016\u001a\u0005\b\u0085\u0001\u0010\bR'\u0010\u0086\u0001\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0016\n\u0005\b\u0086\u0001\u0010%\u0012\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0005\b\u0087\u0001\u0010'\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u008c\u0001"}, d2 = {"Lcom/amazon/geostudiogam/model/AttributeData;", "", "Lcom/amazon/geostudiogam/model/AttributeData$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/AttributeData$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/AttributeData;", "absoluteFloor", "Ljava/lang/String;", "getAbsoluteFloor", "Lcom/amazon/geostudiogam/model/AccessAttributeData;", "accessRelatedAttributes", "Lcom/amazon/geostudiogam/model/AccessAttributeData;", "getAccessRelatedAttributes", "()Lcom/amazon/geostudiogam/model/AccessAttributeData;", "Laws/smithy/kotlin/runtime/content/Document;", "addressInstructions", "Laws/smithy/kotlin/runtime/content/Document;", "getAddressInstructions", "()Laws/smithy/kotlin/runtime/content/Document;", FeedbackDaoConstants.COL_ADDRESS_TYPE, "getAddressType", "amzlBulkDelivery", "Ljava/lang/Boolean;", "getAmzlBulkDelivery", "()Ljava/lang/Boolean;", "betweenStreets", "getBetweenStreets", "blockedCarriers", "getBlockedCarriers", "", "Lcom/amazon/geostudiogam/model/DayOfWeek;", "Lcom/amazon/geostudiogam/model/HoursOfOperation;", "businessHrs", "Ljava/util/Map;", "getBusinessHrs", "()Ljava/util/Map;", "candidateGatecodes", "getCandidateGatecodes", "customerProvidedResCom", "getCustomerProvidedResCom", "deliveryDays", "getDeliveryDays", "deliveryHint", "getDeliveryHint", "Lcom/amazon/geostudiogam/model/DeliveryPreferenceMandate;", "deliveryPreferenceMandate", "Lcom/amazon/geostudiogam/model/DeliveryPreferenceMandate;", "getDeliveryPreferenceMandate", "()Lcom/amazon/geostudiogam/model/DeliveryPreferenceMandate;", "", "deprioritizedCarriers", "Ljava/util/List;", "getDeprioritizedCarriers", "()Ljava/util/List;", "Lcom/amazon/geostudiogam/model/DogRiskLevel;", "dogRiskLevel", "Lcom/amazon/geostudiogam/model/DogRiskLevel;", "getDogRiskLevel", "()Lcom/amazon/geostudiogam/model/DogRiskLevel;", "exceptionDates", "getExceptionDates", "freightForwarder", "getFreightForwarder", "hasDog", "getHasDog", "isAccessRestricted", "isPlaceBlocked", "landmark", "getLandmark", "leoAccess", "getLeoAccess", "Lcom/amazon/geostudiogam/model/MappedAccessPoint;", "mappedAccessPointTypes", "getMappedAccessPointTypes", "Lcom/amazon/geostudiogam/model/PalletDelivery;", "palletDelivery", "Lcom/amazon/geostudiogam/model/PalletDelivery;", "getPalletDelivery", "()Lcom/amazon/geostudiogam/model/PalletDelivery;", "Lcom/amazon/geostudiogam/model/PhotoAttributeData;", "photoRelatedAttributes", "Lcom/amazon/geostudiogam/model/PhotoAttributeData;", "getPhotoRelatedAttributes", "()Lcom/amazon/geostudiogam/model/PhotoAttributeData;", "physicalKeyAccess", "getPhysicalKeyAccess", "poBox", "getPoBox", "Lcom/amazon/geostudiogam/model/SafePlace;", "preferredDeliveryLocations", "getPreferredDeliveryLocations", "Lcom/amazon/geostudiogam/model/PropertyDeliveryPreference;", "propertyDeliveryPreference", "getPropertyDeliveryPreference", "Lcom/amazon/geostudiogam/model/PropertyPoc;", "propertyPoc", "getPropertyPoc", "", "relativeFloor", "Ljava/lang/Long;", "getRelativeFloor", "()Ljava/lang/Long;", "ringDevices", "getRingDevices", "safePlaceImage", "getSafePlaceImage", "scBulkDelivery", "getScBulkDelivery", "Lcom/amazon/geostudiogam/model/SdppState;", "sdppState", "Lcom/amazon/geostudiogam/model/SdppState;", "getSdppState", "()Lcom/amazon/geostudiogam/model/SdppState;", "securityStaffEntry", "getSecurityStaffEntry", "smartCard", "getSmartCard", "thirdPartyLockerType", "getThirdPartyLockerType", "vipEscalation", "getVipEscalation", "getVipEscalation$annotations", "()V", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AttributeData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String absoluteFloor;
    private final AccessAttributeData accessRelatedAttributes;
    private final Document addressInstructions;
    private final String addressType;
    private final Boolean amzlBulkDelivery;
    private final Document betweenStreets;
    private final Document blockedCarriers;
    private final Map<DayOfWeek, HoursOfOperation> businessHrs;
    private final Document candidateGatecodes;
    private final Document customerProvidedResCom;
    private final Document deliveryDays;
    private final String deliveryHint;
    private final DeliveryPreferenceMandate deliveryPreferenceMandate;
    private final List<String> deprioritizedCarriers;
    private final DogRiskLevel dogRiskLevel;
    private final Map<String, HoursOfOperation> exceptionDates;
    private final Boolean freightForwarder;
    private final Boolean hasDog;
    private final Boolean isAccessRestricted;
    private final Boolean isPlaceBlocked;
    private final Document landmark;
    private final Boolean leoAccess;
    private final List<MappedAccessPoint> mappedAccessPointTypes;
    private final PalletDelivery palletDelivery;
    private final PhotoAttributeData photoRelatedAttributes;
    private final Boolean physicalKeyAccess;
    private final Boolean poBox;
    private final List<SafePlace> preferredDeliveryLocations;
    private final List<PropertyDeliveryPreference> propertyDeliveryPreference;
    private final List<PropertyPoc> propertyPoc;
    private final Long relativeFloor;
    private final Document ringDevices;
    private final Document safePlaceImage;
    private final Boolean scBulkDelivery;
    private final SdppState sdppState;
    private final Boolean securityStaffEntry;
    private final Boolean smartCard;
    private final String thirdPartyLockerType;
    private final Boolean vipEscalation;

    /* JADX INFO: compiled from: AttributeData.kt */
    @Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\r\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010(\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0016\u001a\u0004\b)\u0010\u0018\"\u0004\b*\u0010\u001aR$\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u00102\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010#\u001a\u0004\b3\u0010%\"\u0004\b4\u0010'R$\u00105\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010#\u001a\u0004\b6\u0010%\"\u0004\b7\u0010'R0\u0010;\u001a\u0010\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020:\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010A\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010#\u001a\u0004\bB\u0010%\"\u0004\bC\u0010'R$\u0010D\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010#\u001a\u0004\bE\u0010%\"\u0004\bF\u0010'R$\u0010G\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010#\u001a\u0004\bH\u0010%\"\u0004\bI\u0010'R$\u0010J\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010\u0016\u001a\u0004\bK\u0010\u0018\"\u0004\bL\u0010\u001aR$\u0010N\u001a\u0004\u0018\u00010M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR*\u0010U\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010T8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010\\\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR0\u0010b\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020:\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010<\u001a\u0004\bc\u0010>\"\u0004\bd\u0010@R$\u0010e\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010-\u001a\u0004\bf\u0010/\"\u0004\bg\u00101R$\u0010h\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010-\u001a\u0004\bi\u0010/\"\u0004\bj\u00101R$\u0010k\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010-\u001a\u0004\bk\u0010/\"\u0004\bl\u00101R$\u0010m\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010-\u001a\u0004\bm\u0010/\"\u0004\bn\u00101R$\u0010o\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010#\u001a\u0004\bp\u0010%\"\u0004\bq\u0010'R$\u0010r\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010-\u001a\u0004\bs\u0010/\"\u0004\bt\u00101R*\u0010v\u001a\n\u0012\u0004\u0012\u00020u\u0018\u00010T8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010V\u001a\u0004\bw\u0010X\"\u0004\bx\u0010ZR$\u0010z\u001a\u0004\u0018\u00010y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR*\u0010\u0010\u001a\u0005\u0018\u00010\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0010\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R(\u0010\u0086\u0001\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0086\u0001\u0010-\u001a\u0005\b\u0087\u0001\u0010/\"\u0005\b\u0088\u0001\u00101R(\u0010\u0089\u0001\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0089\u0001\u0010-\u001a\u0005\b\u008a\u0001\u0010/\"\u0005\b\u008b\u0001\u00101R/\u0010\u008d\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u008c\u0001\u0018\u00010T8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010V\u001a\u0005\b\u008e\u0001\u0010X\"\u0005\b\u008f\u0001\u0010ZR/\u0010\u0091\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0090\u0001\u0018\u00010T8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0091\u0001\u0010V\u001a\u0005\b\u0092\u0001\u0010X\"\u0005\b\u0093\u0001\u0010ZR/\u0010\u0095\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0094\u0001\u0018\u00010T8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0095\u0001\u0010V\u001a\u0005\b\u0096\u0001\u0010X\"\u0005\b\u0097\u0001\u0010ZR,\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R(\u0010\u009f\u0001\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009f\u0001\u0010#\u001a\u0005\b \u0001\u0010%\"\u0005\b¡\u0001\u0010'R(\u0010¢\u0001\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¢\u0001\u0010#\u001a\u0005\b£\u0001\u0010%\"\u0005\b¤\u0001\u0010'R(\u0010¥\u0001\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¥\u0001\u0010-\u001a\u0005\b¦\u0001\u0010/\"\u0005\b§\u0001\u00101R,\u0010©\u0001\u001a\u0005\u0018\u00010¨\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R(\u0010¯\u0001\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¯\u0001\u0010-\u001a\u0005\b°\u0001\u0010/\"\u0005\b±\u0001\u00101R(\u0010²\u0001\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b²\u0001\u0010-\u001a\u0005\b³\u0001\u0010/\"\u0005\b´\u0001\u00101R(\u0010µ\u0001\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bµ\u0001\u0010\u0016\u001a\u0005\b¶\u0001\u0010\u0018\"\u0005\b·\u0001\u0010\u001aR/\u0010¸\u0001\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b¸\u0001\u0010-\u0012\u0005\b»\u0001\u0010\u0003\u001a\u0005\b¹\u0001\u0010/\"\u0005\bº\u0001\u00101¨\u0006¼\u0001"}, d2 = {"Lcom/amazon/geostudiogam/model/AttributeData$Builder;", "", "<init>", "()V", "Lcom/amazon/geostudiogam/model/AttributeData;", "x", "(Lcom/amazon/geostudiogam/model/AttributeData;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/amazon/geostudiogam/model/AttributeData;", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/AccessAttributeData$Builder;", "", "block", "accessRelatedAttributes", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/amazon/geostudiogam/model/PhotoAttributeData$Builder;", "photoRelatedAttributes", "correctErrors$GeoStudioGAMKotlinClient", "()Lcom/amazon/geostudiogam/model/AttributeData$Builder;", "correctErrors", "", "absoluteFloor", "Ljava/lang/String;", "getAbsoluteFloor", "()Ljava/lang/String;", "setAbsoluteFloor", "(Ljava/lang/String;)V", "Lcom/amazon/geostudiogam/model/AccessAttributeData;", "Lcom/amazon/geostudiogam/model/AccessAttributeData;", "getAccessRelatedAttributes", "()Lcom/amazon/geostudiogam/model/AccessAttributeData;", "setAccessRelatedAttributes", "(Lcom/amazon/geostudiogam/model/AccessAttributeData;)V", "Laws/smithy/kotlin/runtime/content/Document;", "addressInstructions", "Laws/smithy/kotlin/runtime/content/Document;", "getAddressInstructions", "()Laws/smithy/kotlin/runtime/content/Document;", "setAddressInstructions", "(Laws/smithy/kotlin/runtime/content/Document;)V", FeedbackDaoConstants.COL_ADDRESS_TYPE, "getAddressType", "setAddressType", "", "amzlBulkDelivery", "Ljava/lang/Boolean;", "getAmzlBulkDelivery", "()Ljava/lang/Boolean;", "setAmzlBulkDelivery", "(Ljava/lang/Boolean;)V", "betweenStreets", "getBetweenStreets", "setBetweenStreets", "blockedCarriers", "getBlockedCarriers", "setBlockedCarriers", "", "Lcom/amazon/geostudiogam/model/DayOfWeek;", "Lcom/amazon/geostudiogam/model/HoursOfOperation;", "businessHrs", "Ljava/util/Map;", "getBusinessHrs", "()Ljava/util/Map;", "setBusinessHrs", "(Ljava/util/Map;)V", "candidateGatecodes", "getCandidateGatecodes", "setCandidateGatecodes", "customerProvidedResCom", "getCustomerProvidedResCom", "setCustomerProvidedResCom", "deliveryDays", "getDeliveryDays", "setDeliveryDays", "deliveryHint", "getDeliveryHint", "setDeliveryHint", "Lcom/amazon/geostudiogam/model/DeliveryPreferenceMandate;", "deliveryPreferenceMandate", "Lcom/amazon/geostudiogam/model/DeliveryPreferenceMandate;", "getDeliveryPreferenceMandate", "()Lcom/amazon/geostudiogam/model/DeliveryPreferenceMandate;", "setDeliveryPreferenceMandate", "(Lcom/amazon/geostudiogam/model/DeliveryPreferenceMandate;)V", "", "deprioritizedCarriers", "Ljava/util/List;", "getDeprioritizedCarriers", "()Ljava/util/List;", "setDeprioritizedCarriers", "(Ljava/util/List;)V", "Lcom/amazon/geostudiogam/model/DogRiskLevel;", "dogRiskLevel", "Lcom/amazon/geostudiogam/model/DogRiskLevel;", "getDogRiskLevel", "()Lcom/amazon/geostudiogam/model/DogRiskLevel;", "setDogRiskLevel", "(Lcom/amazon/geostudiogam/model/DogRiskLevel;)V", "exceptionDates", "getExceptionDates", "setExceptionDates", "freightForwarder", "getFreightForwarder", "setFreightForwarder", "hasDog", "getHasDog", "setHasDog", "isAccessRestricted", "setAccessRestricted", "isPlaceBlocked", "setPlaceBlocked", "landmark", "getLandmark", "setLandmark", "leoAccess", "getLeoAccess", "setLeoAccess", "Lcom/amazon/geostudiogam/model/MappedAccessPoint;", "mappedAccessPointTypes", "getMappedAccessPointTypes", "setMappedAccessPointTypes", "Lcom/amazon/geostudiogam/model/PalletDelivery;", "palletDelivery", "Lcom/amazon/geostudiogam/model/PalletDelivery;", "getPalletDelivery", "()Lcom/amazon/geostudiogam/model/PalletDelivery;", "setPalletDelivery", "(Lcom/amazon/geostudiogam/model/PalletDelivery;)V", "Lcom/amazon/geostudiogam/model/PhotoAttributeData;", "Lcom/amazon/geostudiogam/model/PhotoAttributeData;", "getPhotoRelatedAttributes", "()Lcom/amazon/geostudiogam/model/PhotoAttributeData;", "setPhotoRelatedAttributes", "(Lcom/amazon/geostudiogam/model/PhotoAttributeData;)V", "physicalKeyAccess", "getPhysicalKeyAccess", "setPhysicalKeyAccess", "poBox", "getPoBox", "setPoBox", "Lcom/amazon/geostudiogam/model/SafePlace;", "preferredDeliveryLocations", "getPreferredDeliveryLocations", "setPreferredDeliveryLocations", "Lcom/amazon/geostudiogam/model/PropertyDeliveryPreference;", "propertyDeliveryPreference", "getPropertyDeliveryPreference", "setPropertyDeliveryPreference", "Lcom/amazon/geostudiogam/model/PropertyPoc;", "propertyPoc", "getPropertyPoc", "setPropertyPoc", "", "relativeFloor", "Ljava/lang/Long;", "getRelativeFloor", "()Ljava/lang/Long;", "setRelativeFloor", "(Ljava/lang/Long;)V", "ringDevices", "getRingDevices", "setRingDevices", "safePlaceImage", "getSafePlaceImage", "setSafePlaceImage", "scBulkDelivery", "getScBulkDelivery", "setScBulkDelivery", "Lcom/amazon/geostudiogam/model/SdppState;", "sdppState", "Lcom/amazon/geostudiogam/model/SdppState;", "getSdppState", "()Lcom/amazon/geostudiogam/model/SdppState;", "setSdppState", "(Lcom/amazon/geostudiogam/model/SdppState;)V", "securityStaffEntry", "getSecurityStaffEntry", "setSecurityStaffEntry", "smartCard", "getSmartCard", "setSmartCard", "thirdPartyLockerType", "getThirdPartyLockerType", "setThirdPartyLockerType", "vipEscalation", "getVipEscalation", "setVipEscalation", "getVipEscalation$annotations", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String absoluteFloor;
        private AccessAttributeData accessRelatedAttributes;
        private Document addressInstructions;
        private String addressType;
        private Boolean amzlBulkDelivery;
        private Document betweenStreets;
        private Document blockedCarriers;
        private Map<DayOfWeek, HoursOfOperation> businessHrs;
        private Document candidateGatecodes;
        private Document customerProvidedResCom;
        private Document deliveryDays;
        private String deliveryHint;
        private DeliveryPreferenceMandate deliveryPreferenceMandate;
        private List<String> deprioritizedCarriers;
        private DogRiskLevel dogRiskLevel;
        private Map<String, HoursOfOperation> exceptionDates;
        private Boolean freightForwarder;
        private Boolean hasDog;
        private Boolean isAccessRestricted;
        private Boolean isPlaceBlocked;
        private Document landmark;
        private Boolean leoAccess;
        private List<? extends MappedAccessPoint> mappedAccessPointTypes;
        private PalletDelivery palletDelivery;
        private PhotoAttributeData photoRelatedAttributes;
        private Boolean physicalKeyAccess;
        private Boolean poBox;
        private List<? extends SafePlace> preferredDeliveryLocations;
        private List<? extends PropertyDeliveryPreference> propertyDeliveryPreference;
        private List<PropertyPoc> propertyPoc;
        private Long relativeFloor;
        private Document ringDevices;
        private Document safePlaceImage;
        private Boolean scBulkDelivery;
        private SdppState sdppState;
        private Boolean securityStaffEntry;
        private Boolean smartCard;
        private String thirdPartyLockerType;
        private Boolean vipEscalation;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(AttributeData x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.absoluteFloor = x2.getAbsoluteFloor();
            this.accessRelatedAttributes = x2.getAccessRelatedAttributes();
            this.addressInstructions = x2.getAddressInstructions();
            this.addressType = x2.getAddressType();
            this.amzlBulkDelivery = x2.getAmzlBulkDelivery();
            this.betweenStreets = x2.getBetweenStreets();
            this.blockedCarriers = x2.getBlockedCarriers();
            this.businessHrs = x2.getBusinessHrs();
            this.candidateGatecodes = x2.getCandidateGatecodes();
            this.customerProvidedResCom = x2.getCustomerProvidedResCom();
            this.deliveryDays = x2.getDeliveryDays();
            this.deliveryHint = x2.getDeliveryHint();
            this.deliveryPreferenceMandate = x2.getDeliveryPreferenceMandate();
            this.deprioritizedCarriers = x2.getDeprioritizedCarriers();
            this.dogRiskLevel = x2.getDogRiskLevel();
            this.exceptionDates = x2.getExceptionDates();
            this.freightForwarder = x2.getFreightForwarder();
            this.hasDog = x2.getHasDog();
            this.isAccessRestricted = x2.getIsAccessRestricted();
            this.isPlaceBlocked = x2.getIsPlaceBlocked();
            this.landmark = x2.getLandmark();
            this.leoAccess = x2.getLeoAccess();
            this.mappedAccessPointTypes = x2.getMappedAccessPointTypes();
            this.palletDelivery = x2.getPalletDelivery();
            this.photoRelatedAttributes = x2.getPhotoRelatedAttributes();
            this.physicalKeyAccess = x2.getPhysicalKeyAccess();
            this.poBox = x2.getPoBox();
            this.preferredDeliveryLocations = x2.getPreferredDeliveryLocations();
            this.propertyDeliveryPreference = x2.getPropertyDeliveryPreference();
            this.propertyPoc = x2.getPropertyPoc();
            this.relativeFloor = x2.getRelativeFloor();
            this.ringDevices = x2.getRingDevices();
            this.safePlaceImage = x2.getSafePlaceImage();
            this.scBulkDelivery = x2.getScBulkDelivery();
            this.sdppState = x2.getSdppState();
            this.securityStaffEntry = x2.getSecurityStaffEntry();
            this.smartCard = x2.getSmartCard();
            this.thirdPartyLockerType = x2.getThirdPartyLockerType();
            this.vipEscalation = x2.getVipEscalation();
        }

        @Deprecated
        public static /* synthetic */ void getVipEscalation$annotations() {
        }

        public final void accessRelatedAttributes(Function1<? super AccessAttributeData.Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            this.accessRelatedAttributes = AttributeDataKt.comAmazonGeostudiogamModelAccessAttributeDataDslBuilderRef.invoke(block);
        }

        public final AttributeData build() {
            return new AttributeData(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final String getAbsoluteFloor() {
            return this.absoluteFloor;
        }

        public final AccessAttributeData getAccessRelatedAttributes() {
            return this.accessRelatedAttributes;
        }

        public final Document getAddressInstructions() {
            return this.addressInstructions;
        }

        public final String getAddressType() {
            return this.addressType;
        }

        public final Boolean getAmzlBulkDelivery() {
            return this.amzlBulkDelivery;
        }

        public final Document getBetweenStreets() {
            return this.betweenStreets;
        }

        public final Document getBlockedCarriers() {
            return this.blockedCarriers;
        }

        public final Map<DayOfWeek, HoursOfOperation> getBusinessHrs() {
            return this.businessHrs;
        }

        public final Document getCandidateGatecodes() {
            return this.candidateGatecodes;
        }

        public final Document getCustomerProvidedResCom() {
            return this.customerProvidedResCom;
        }

        public final Document getDeliveryDays() {
            return this.deliveryDays;
        }

        public final String getDeliveryHint() {
            return this.deliveryHint;
        }

        public final DeliveryPreferenceMandate getDeliveryPreferenceMandate() {
            return this.deliveryPreferenceMandate;
        }

        public final List<String> getDeprioritizedCarriers() {
            return this.deprioritizedCarriers;
        }

        public final DogRiskLevel getDogRiskLevel() {
            return this.dogRiskLevel;
        }

        public final Map<String, HoursOfOperation> getExceptionDates() {
            return this.exceptionDates;
        }

        public final Boolean getFreightForwarder() {
            return this.freightForwarder;
        }

        public final Boolean getHasDog() {
            return this.hasDog;
        }

        public final Document getLandmark() {
            return this.landmark;
        }

        public final Boolean getLeoAccess() {
            return this.leoAccess;
        }

        public final List<MappedAccessPoint> getMappedAccessPointTypes() {
            return this.mappedAccessPointTypes;
        }

        public final PalletDelivery getPalletDelivery() {
            return this.palletDelivery;
        }

        public final PhotoAttributeData getPhotoRelatedAttributes() {
            return this.photoRelatedAttributes;
        }

        public final Boolean getPhysicalKeyAccess() {
            return this.physicalKeyAccess;
        }

        public final Boolean getPoBox() {
            return this.poBox;
        }

        public final List<SafePlace> getPreferredDeliveryLocations() {
            return this.preferredDeliveryLocations;
        }

        public final List<PropertyDeliveryPreference> getPropertyDeliveryPreference() {
            return this.propertyDeliveryPreference;
        }

        public final List<PropertyPoc> getPropertyPoc() {
            return this.propertyPoc;
        }

        public final Long getRelativeFloor() {
            return this.relativeFloor;
        }

        public final Document getRingDevices() {
            return this.ringDevices;
        }

        public final Document getSafePlaceImage() {
            return this.safePlaceImage;
        }

        public final Boolean getScBulkDelivery() {
            return this.scBulkDelivery;
        }

        public final SdppState getSdppState() {
            return this.sdppState;
        }

        public final Boolean getSecurityStaffEntry() {
            return this.securityStaffEntry;
        }

        public final Boolean getSmartCard() {
            return this.smartCard;
        }

        public final String getThirdPartyLockerType() {
            return this.thirdPartyLockerType;
        }

        public final Boolean getVipEscalation() {
            return this.vipEscalation;
        }

        /* JADX INFO: renamed from: isAccessRestricted, reason: from getter */
        public final Boolean getIsAccessRestricted() {
            return this.isAccessRestricted;
        }

        /* JADX INFO: renamed from: isPlaceBlocked, reason: from getter */
        public final Boolean getIsPlaceBlocked() {
            return this.isPlaceBlocked;
        }

        public final void photoRelatedAttributes(Function1<? super PhotoAttributeData.Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            this.photoRelatedAttributes = AttributeDataKt.comAmazonGeostudiogamModelPhotoAttributeDataDslBuilderRef.invoke(block);
        }

        public final void setAbsoluteFloor(String str) {
            this.absoluteFloor = str;
        }

        public final void setAccessRelatedAttributes(AccessAttributeData accessAttributeData) {
            this.accessRelatedAttributes = accessAttributeData;
        }

        public final void setAccessRestricted(Boolean bool) {
            this.isAccessRestricted = bool;
        }

        public final void setAddressInstructions(Document document) {
            this.addressInstructions = document;
        }

        public final void setAddressType(String str) {
            this.addressType = str;
        }

        public final void setAmzlBulkDelivery(Boolean bool) {
            this.amzlBulkDelivery = bool;
        }

        public final void setBetweenStreets(Document document) {
            this.betweenStreets = document;
        }

        public final void setBlockedCarriers(Document document) {
            this.blockedCarriers = document;
        }

        public final void setBusinessHrs(Map<DayOfWeek, HoursOfOperation> map) {
            this.businessHrs = map;
        }

        public final void setCandidateGatecodes(Document document) {
            this.candidateGatecodes = document;
        }

        public final void setCustomerProvidedResCom(Document document) {
            this.customerProvidedResCom = document;
        }

        public final void setDeliveryDays(Document document) {
            this.deliveryDays = document;
        }

        public final void setDeliveryHint(String str) {
            this.deliveryHint = str;
        }

        public final void setDeliveryPreferenceMandate(DeliveryPreferenceMandate deliveryPreferenceMandate) {
            this.deliveryPreferenceMandate = deliveryPreferenceMandate;
        }

        public final void setDeprioritizedCarriers(List<String> list) {
            this.deprioritizedCarriers = list;
        }

        public final void setDogRiskLevel(DogRiskLevel dogRiskLevel) {
            this.dogRiskLevel = dogRiskLevel;
        }

        public final void setExceptionDates(Map<String, HoursOfOperation> map) {
            this.exceptionDates = map;
        }

        public final void setFreightForwarder(Boolean bool) {
            this.freightForwarder = bool;
        }

        public final void setHasDog(Boolean bool) {
            this.hasDog = bool;
        }

        public final void setLandmark(Document document) {
            this.landmark = document;
        }

        public final void setLeoAccess(Boolean bool) {
            this.leoAccess = bool;
        }

        public final void setMappedAccessPointTypes(List<? extends MappedAccessPoint> list) {
            this.mappedAccessPointTypes = list;
        }

        public final void setPalletDelivery(PalletDelivery palletDelivery) {
            this.palletDelivery = palletDelivery;
        }

        public final void setPhotoRelatedAttributes(PhotoAttributeData photoAttributeData) {
            this.photoRelatedAttributes = photoAttributeData;
        }

        public final void setPhysicalKeyAccess(Boolean bool) {
            this.physicalKeyAccess = bool;
        }

        public final void setPlaceBlocked(Boolean bool) {
            this.isPlaceBlocked = bool;
        }

        public final void setPoBox(Boolean bool) {
            this.poBox = bool;
        }

        public final void setPreferredDeliveryLocations(List<? extends SafePlace> list) {
            this.preferredDeliveryLocations = list;
        }

        public final void setPropertyDeliveryPreference(List<? extends PropertyDeliveryPreference> list) {
            this.propertyDeliveryPreference = list;
        }

        public final void setPropertyPoc(List<PropertyPoc> list) {
            this.propertyPoc = list;
        }

        public final void setRelativeFloor(Long l2) {
            this.relativeFloor = l2;
        }

        public final void setRingDevices(Document document) {
            this.ringDevices = document;
        }

        public final void setSafePlaceImage(Document document) {
            this.safePlaceImage = document;
        }

        public final void setScBulkDelivery(Boolean bool) {
            this.scBulkDelivery = bool;
        }

        public final void setSdppState(SdppState sdppState) {
            this.sdppState = sdppState;
        }

        public final void setSecurityStaffEntry(Boolean bool) {
            this.securityStaffEntry = bool;
        }

        public final void setSmartCard(Boolean bool) {
            this.smartCard = bool;
        }

        public final void setThirdPartyLockerType(String str) {
            this.thirdPartyLockerType = str;
        }

        public final void setVipEscalation(Boolean bool) {
            this.vipEscalation = bool;
        }
    }

    /* JADX INFO: compiled from: AttributeData.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/AttributeData$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/AttributeData$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/AttributeData;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/AttributeData;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AttributeData invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private AttributeData(Builder builder) {
        this.absoluteFloor = builder.getAbsoluteFloor();
        this.accessRelatedAttributes = builder.getAccessRelatedAttributes();
        this.addressInstructions = builder.getAddressInstructions();
        this.addressType = builder.getAddressType();
        this.amzlBulkDelivery = builder.getAmzlBulkDelivery();
        this.betweenStreets = builder.getBetweenStreets();
        this.blockedCarriers = builder.getBlockedCarriers();
        this.businessHrs = builder.getBusinessHrs();
        this.candidateGatecodes = builder.getCandidateGatecodes();
        this.customerProvidedResCom = builder.getCustomerProvidedResCom();
        this.deliveryDays = builder.getDeliveryDays();
        this.deliveryHint = builder.getDeliveryHint();
        this.deliveryPreferenceMandate = builder.getDeliveryPreferenceMandate();
        this.deprioritizedCarriers = builder.getDeprioritizedCarriers();
        this.dogRiskLevel = builder.getDogRiskLevel();
        this.exceptionDates = builder.getExceptionDates();
        this.freightForwarder = builder.getFreightForwarder();
        this.hasDog = builder.getHasDog();
        this.isAccessRestricted = builder.getIsAccessRestricted();
        this.isPlaceBlocked = builder.getIsPlaceBlocked();
        this.landmark = builder.getLandmark();
        this.leoAccess = builder.getLeoAccess();
        this.mappedAccessPointTypes = builder.getMappedAccessPointTypes();
        this.palletDelivery = builder.getPalletDelivery();
        this.photoRelatedAttributes = builder.getPhotoRelatedAttributes();
        this.physicalKeyAccess = builder.getPhysicalKeyAccess();
        this.poBox = builder.getPoBox();
        this.preferredDeliveryLocations = builder.getPreferredDeliveryLocations();
        this.propertyDeliveryPreference = builder.getPropertyDeliveryPreference();
        this.propertyPoc = builder.getPropertyPoc();
        this.relativeFloor = builder.getRelativeFloor();
        this.ringDevices = builder.getRingDevices();
        this.safePlaceImage = builder.getSafePlaceImage();
        this.scBulkDelivery = builder.getScBulkDelivery();
        this.sdppState = builder.getSdppState();
        this.securityStaffEntry = builder.getSecurityStaffEntry();
        this.smartCard = builder.getSmartCard();
        this.thirdPartyLockerType = builder.getThirdPartyLockerType();
        this.vipEscalation = builder.getVipEscalation();
    }

    public /* synthetic */ AttributeData(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ AttributeData copy$default(AttributeData attributeData, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.AttributeData.copy.1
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
        Builder builder = new Builder(attributeData);
        block.invoke(builder);
        return builder.build();
    }

    @Deprecated
    public static /* synthetic */ void getVipEscalation$annotations() {
    }

    public final AttributeData copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || AttributeData.class != other.getClass()) {
            return false;
        }
        AttributeData attributeData = (AttributeData) other;
        return Intrinsics.areEqual(this.absoluteFloor, attributeData.absoluteFloor) && Intrinsics.areEqual(this.accessRelatedAttributes, attributeData.accessRelatedAttributes) && Intrinsics.areEqual(this.addressInstructions, attributeData.addressInstructions) && Intrinsics.areEqual(this.addressType, attributeData.addressType) && Intrinsics.areEqual(this.amzlBulkDelivery, attributeData.amzlBulkDelivery) && Intrinsics.areEqual(this.betweenStreets, attributeData.betweenStreets) && Intrinsics.areEqual(this.blockedCarriers, attributeData.blockedCarriers) && Intrinsics.areEqual(this.businessHrs, attributeData.businessHrs) && Intrinsics.areEqual(this.candidateGatecodes, attributeData.candidateGatecodes) && Intrinsics.areEqual(this.customerProvidedResCom, attributeData.customerProvidedResCom) && Intrinsics.areEqual(this.deliveryDays, attributeData.deliveryDays) && Intrinsics.areEqual(this.deliveryHint, attributeData.deliveryHint) && Intrinsics.areEqual(this.deliveryPreferenceMandate, attributeData.deliveryPreferenceMandate) && Intrinsics.areEqual(this.deprioritizedCarriers, attributeData.deprioritizedCarriers) && Intrinsics.areEqual(this.dogRiskLevel, attributeData.dogRiskLevel) && Intrinsics.areEqual(this.exceptionDates, attributeData.exceptionDates) && Intrinsics.areEqual(this.freightForwarder, attributeData.freightForwarder) && Intrinsics.areEqual(this.hasDog, attributeData.hasDog) && Intrinsics.areEqual(this.isAccessRestricted, attributeData.isAccessRestricted) && Intrinsics.areEqual(this.isPlaceBlocked, attributeData.isPlaceBlocked) && Intrinsics.areEqual(this.landmark, attributeData.landmark) && Intrinsics.areEqual(this.leoAccess, attributeData.leoAccess) && Intrinsics.areEqual(this.mappedAccessPointTypes, attributeData.mappedAccessPointTypes) && Intrinsics.areEqual(this.palletDelivery, attributeData.palletDelivery) && Intrinsics.areEqual(this.photoRelatedAttributes, attributeData.photoRelatedAttributes) && Intrinsics.areEqual(this.physicalKeyAccess, attributeData.physicalKeyAccess) && Intrinsics.areEqual(this.poBox, attributeData.poBox) && Intrinsics.areEqual(this.preferredDeliveryLocations, attributeData.preferredDeliveryLocations) && Intrinsics.areEqual(this.propertyDeliveryPreference, attributeData.propertyDeliveryPreference) && Intrinsics.areEqual(this.propertyPoc, attributeData.propertyPoc) && Intrinsics.areEqual(this.relativeFloor, attributeData.relativeFloor) && Intrinsics.areEqual(this.ringDevices, attributeData.ringDevices) && Intrinsics.areEqual(this.safePlaceImage, attributeData.safePlaceImage) && Intrinsics.areEqual(this.scBulkDelivery, attributeData.scBulkDelivery) && Intrinsics.areEqual(this.sdppState, attributeData.sdppState) && Intrinsics.areEqual(this.securityStaffEntry, attributeData.securityStaffEntry) && Intrinsics.areEqual(this.smartCard, attributeData.smartCard) && Intrinsics.areEqual(this.thirdPartyLockerType, attributeData.thirdPartyLockerType) && Intrinsics.areEqual(this.vipEscalation, attributeData.vipEscalation);
    }

    public final String getAbsoluteFloor() {
        return this.absoluteFloor;
    }

    public final AccessAttributeData getAccessRelatedAttributes() {
        return this.accessRelatedAttributes;
    }

    public final Document getAddressInstructions() {
        return this.addressInstructions;
    }

    public final String getAddressType() {
        return this.addressType;
    }

    public final Boolean getAmzlBulkDelivery() {
        return this.amzlBulkDelivery;
    }

    public final Document getBetweenStreets() {
        return this.betweenStreets;
    }

    public final Document getBlockedCarriers() {
        return this.blockedCarriers;
    }

    public final Map<DayOfWeek, HoursOfOperation> getBusinessHrs() {
        return this.businessHrs;
    }

    public final Document getCandidateGatecodes() {
        return this.candidateGatecodes;
    }

    public final Document getCustomerProvidedResCom() {
        return this.customerProvidedResCom;
    }

    public final Document getDeliveryDays() {
        return this.deliveryDays;
    }

    public final String getDeliveryHint() {
        return this.deliveryHint;
    }

    public final DeliveryPreferenceMandate getDeliveryPreferenceMandate() {
        return this.deliveryPreferenceMandate;
    }

    public final List<String> getDeprioritizedCarriers() {
        return this.deprioritizedCarriers;
    }

    public final DogRiskLevel getDogRiskLevel() {
        return this.dogRiskLevel;
    }

    public final Map<String, HoursOfOperation> getExceptionDates() {
        return this.exceptionDates;
    }

    public final Boolean getFreightForwarder() {
        return this.freightForwarder;
    }

    public final Boolean getHasDog() {
        return this.hasDog;
    }

    public final Document getLandmark() {
        return this.landmark;
    }

    public final Boolean getLeoAccess() {
        return this.leoAccess;
    }

    public final List<MappedAccessPoint> getMappedAccessPointTypes() {
        return this.mappedAccessPointTypes;
    }

    public final PalletDelivery getPalletDelivery() {
        return this.palletDelivery;
    }

    public final PhotoAttributeData getPhotoRelatedAttributes() {
        return this.photoRelatedAttributes;
    }

    public final Boolean getPhysicalKeyAccess() {
        return this.physicalKeyAccess;
    }

    public final Boolean getPoBox() {
        return this.poBox;
    }

    public final List<SafePlace> getPreferredDeliveryLocations() {
        return this.preferredDeliveryLocations;
    }

    public final List<PropertyDeliveryPreference> getPropertyDeliveryPreference() {
        return this.propertyDeliveryPreference;
    }

    public final List<PropertyPoc> getPropertyPoc() {
        return this.propertyPoc;
    }

    public final Long getRelativeFloor() {
        return this.relativeFloor;
    }

    public final Document getRingDevices() {
        return this.ringDevices;
    }

    public final Document getSafePlaceImage() {
        return this.safePlaceImage;
    }

    public final Boolean getScBulkDelivery() {
        return this.scBulkDelivery;
    }

    public final SdppState getSdppState() {
        return this.sdppState;
    }

    public final Boolean getSecurityStaffEntry() {
        return this.securityStaffEntry;
    }

    public final Boolean getSmartCard() {
        return this.smartCard;
    }

    public final String getThirdPartyLockerType() {
        return this.thirdPartyLockerType;
    }

    public final Boolean getVipEscalation() {
        return this.vipEscalation;
    }

    public int hashCode() {
        String str = this.absoluteFloor;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        AccessAttributeData accessAttributeData = this.accessRelatedAttributes;
        int iHashCode2 = (iHashCode + (accessAttributeData != null ? accessAttributeData.hashCode() : 0)) * 31;
        Document document = this.addressInstructions;
        int iHashCode3 = (iHashCode2 + (document != null ? document.hashCode() : 0)) * 31;
        String str2 = this.addressType;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Boolean bool = this.amzlBulkDelivery;
        int iHashCode5 = (iHashCode4 + (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0)) * 31;
        Document document2 = this.betweenStreets;
        int iHashCode6 = (iHashCode5 + (document2 != null ? document2.hashCode() : 0)) * 31;
        Document document3 = this.blockedCarriers;
        int iHashCode7 = (iHashCode6 + (document3 != null ? document3.hashCode() : 0)) * 31;
        Map<DayOfWeek, HoursOfOperation> map = this.businessHrs;
        int iHashCode8 = (iHashCode7 + (map != null ? map.hashCode() : 0)) * 31;
        Document document4 = this.candidateGatecodes;
        int iHashCode9 = (iHashCode8 + (document4 != null ? document4.hashCode() : 0)) * 31;
        Document document5 = this.customerProvidedResCom;
        int iHashCode10 = (iHashCode9 + (document5 != null ? document5.hashCode() : 0)) * 31;
        Document document6 = this.deliveryDays;
        int iHashCode11 = (iHashCode10 + (document6 != null ? document6.hashCode() : 0)) * 31;
        String str3 = this.deliveryHint;
        int iHashCode12 = (iHashCode11 + (str3 != null ? str3.hashCode() : 0)) * 31;
        DeliveryPreferenceMandate deliveryPreferenceMandate = this.deliveryPreferenceMandate;
        int iHashCode13 = (iHashCode12 + (deliveryPreferenceMandate != null ? deliveryPreferenceMandate.hashCode() : 0)) * 31;
        List<String> list = this.deprioritizedCarriers;
        int iHashCode14 = (iHashCode13 + (list != null ? list.hashCode() : 0)) * 31;
        DogRiskLevel dogRiskLevel = this.dogRiskLevel;
        int iHashCode15 = (iHashCode14 + (dogRiskLevel != null ? dogRiskLevel.hashCode() : 0)) * 31;
        Map<String, HoursOfOperation> map2 = this.exceptionDates;
        int iHashCode16 = (iHashCode15 + (map2 != null ? map2.hashCode() : 0)) * 31;
        Boolean bool2 = this.freightForwarder;
        int iHashCode17 = (iHashCode16 + (bool2 != null ? Boolean.hashCode(bool2.booleanValue()) : 0)) * 31;
        Boolean bool3 = this.hasDog;
        int iHashCode18 = (iHashCode17 + (bool3 != null ? Boolean.hashCode(bool3.booleanValue()) : 0)) * 31;
        Boolean bool4 = this.isAccessRestricted;
        int iHashCode19 = (iHashCode18 + (bool4 != null ? Boolean.hashCode(bool4.booleanValue()) : 0)) * 31;
        Boolean bool5 = this.isPlaceBlocked;
        int iHashCode20 = (iHashCode19 + (bool5 != null ? Boolean.hashCode(bool5.booleanValue()) : 0)) * 31;
        Document document7 = this.landmark;
        int iHashCode21 = (iHashCode20 + (document7 != null ? document7.hashCode() : 0)) * 31;
        Boolean bool6 = this.leoAccess;
        int iHashCode22 = (iHashCode21 + (bool6 != null ? Boolean.hashCode(bool6.booleanValue()) : 0)) * 31;
        List<MappedAccessPoint> list2 = this.mappedAccessPointTypes;
        int iHashCode23 = (iHashCode22 + (list2 != null ? list2.hashCode() : 0)) * 31;
        PalletDelivery palletDelivery = this.palletDelivery;
        int iHashCode24 = (iHashCode23 + (palletDelivery != null ? palletDelivery.hashCode() : 0)) * 31;
        PhotoAttributeData photoAttributeData = this.photoRelatedAttributes;
        int iHashCode25 = (iHashCode24 + (photoAttributeData != null ? photoAttributeData.hashCode() : 0)) * 31;
        Boolean bool7 = this.physicalKeyAccess;
        int iHashCode26 = (iHashCode25 + (bool7 != null ? Boolean.hashCode(bool7.booleanValue()) : 0)) * 31;
        Boolean bool8 = this.poBox;
        int iHashCode27 = (iHashCode26 + (bool8 != null ? Boolean.hashCode(bool8.booleanValue()) : 0)) * 31;
        List<SafePlace> list3 = this.preferredDeliveryLocations;
        int iHashCode28 = (iHashCode27 + (list3 != null ? list3.hashCode() : 0)) * 31;
        List<PropertyDeliveryPreference> list4 = this.propertyDeliveryPreference;
        int iHashCode29 = (iHashCode28 + (list4 != null ? list4.hashCode() : 0)) * 31;
        List<PropertyPoc> list5 = this.propertyPoc;
        int iHashCode30 = (iHashCode29 + (list5 != null ? list5.hashCode() : 0)) * 31;
        Long l2 = this.relativeFloor;
        int iHashCode31 = (iHashCode30 + (l2 != null ? Long.hashCode(l2.longValue()) : 0)) * 31;
        Document document8 = this.ringDevices;
        int iHashCode32 = (iHashCode31 + (document8 != null ? document8.hashCode() : 0)) * 31;
        Document document9 = this.safePlaceImage;
        int iHashCode33 = (iHashCode32 + (document9 != null ? document9.hashCode() : 0)) * 31;
        Boolean bool9 = this.scBulkDelivery;
        int iHashCode34 = (iHashCode33 + (bool9 != null ? Boolean.hashCode(bool9.booleanValue()) : 0)) * 31;
        SdppState sdppState = this.sdppState;
        int iHashCode35 = (iHashCode34 + (sdppState != null ? sdppState.hashCode() : 0)) * 31;
        Boolean bool10 = this.securityStaffEntry;
        int iHashCode36 = (iHashCode35 + (bool10 != null ? Boolean.hashCode(bool10.booleanValue()) : 0)) * 31;
        Boolean bool11 = this.smartCard;
        int iHashCode37 = (iHashCode36 + (bool11 != null ? Boolean.hashCode(bool11.booleanValue()) : 0)) * 31;
        String str4 = this.thirdPartyLockerType;
        int iHashCode38 = (iHashCode37 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Boolean bool12 = this.vipEscalation;
        return iHashCode38 + (bool12 != null ? Boolean.hashCode(bool12.booleanValue()) : 0);
    }

    /* JADX INFO: renamed from: isAccessRestricted, reason: from getter */
    public final Boolean getIsAccessRestricted() {
        return this.isAccessRestricted;
    }

    /* JADX INFO: renamed from: isPlaceBlocked, reason: from getter */
    public final Boolean getIsPlaceBlocked() {
        return this.isPlaceBlocked;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AttributeData(");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "absoluteFloor=", this.absoluteFloor, ",");
        sb.append("accessRelatedAttributes=" + this.accessRelatedAttributes + ",");
        sb.append("addressInstructions=" + this.addressInstructions + ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "addressType=", this.addressType, ",");
        AddressSuggestion$$ExternalSyntheticOutline0.m("amzlBulkDelivery=", this.amzlBulkDelivery, ",", sb);
        sb.append("betweenStreets=" + this.betweenStreets + ",");
        sb.append("blockedCarriers=" + this.blockedCarriers + ",");
        sb.append("businessHrs=" + this.businessHrs + ",");
        sb.append("candidateGatecodes=" + this.candidateGatecodes + ",");
        sb.append("customerProvidedResCom=" + this.customerProvidedResCom + ",");
        sb.append("deliveryDays=" + this.deliveryDays + ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "deliveryHint=", this.deliveryHint, ",");
        sb.append("deliveryPreferenceMandate=" + this.deliveryPreferenceMandate + ",");
        AttributeData$$ExternalSyntheticOutline0.m("deprioritizedCarriers=", ",", sb, this.deprioritizedCarriers);
        sb.append("dogRiskLevel=" + this.dogRiskLevel + ",");
        sb.append("exceptionDates=" + this.exceptionDates + ",");
        AddressSuggestion$$ExternalSyntheticOutline0.m("freightForwarder=", this.freightForwarder, ",", sb);
        AddressSuggestion$$ExternalSyntheticOutline0.m("hasDog=", this.hasDog, ",", sb);
        AddressSuggestion$$ExternalSyntheticOutline0.m("isAccessRestricted=", this.isAccessRestricted, ",", sb);
        AddressSuggestion$$ExternalSyntheticOutline0.m("isPlaceBlocked=", this.isPlaceBlocked, ",", sb);
        sb.append("landmark=" + this.landmark + ",");
        AddressSuggestion$$ExternalSyntheticOutline0.m("leoAccess=", this.leoAccess, ",", sb);
        AttributeData$$ExternalSyntheticOutline0.m("mappedAccessPointTypes=", ",", sb, this.mappedAccessPointTypes);
        sb.append("palletDelivery=" + this.palletDelivery + ",");
        sb.append("photoRelatedAttributes=" + this.photoRelatedAttributes + ",");
        AddressSuggestion$$ExternalSyntheticOutline0.m("physicalKeyAccess=", this.physicalKeyAccess, ",", sb);
        AddressSuggestion$$ExternalSyntheticOutline0.m("poBox=", this.poBox, ",", sb);
        AttributeData$$ExternalSyntheticOutline0.m("preferredDeliveryLocations=", ",", sb, this.preferredDeliveryLocations);
        AttributeData$$ExternalSyntheticOutline0.m("propertyDeliveryPreference=", ",", sb, this.propertyDeliveryPreference);
        AttributeData$$ExternalSyntheticOutline0.m("propertyPoc=", ",", sb, this.propertyPoc);
        sb.append("relativeFloor=" + this.relativeFloor + ",");
        sb.append("ringDevices=" + this.ringDevices + ",");
        sb.append("safePlaceImage=" + this.safePlaceImage + ",");
        AddressSuggestion$$ExternalSyntheticOutline0.m("scBulkDelivery=", this.scBulkDelivery, ",", sb);
        sb.append("sdppState=" + this.sdppState + ",");
        AddressSuggestion$$ExternalSyntheticOutline0.m("securityStaffEntry=", this.securityStaffEntry, ",", sb);
        AddressSuggestion$$ExternalSyntheticOutline0.m("smartCard=", this.smartCard, ",", sb);
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "thirdPartyLockerType=", this.thirdPartyLockerType, ",");
        sb.append("vipEscalation=" + this.vipEscalation);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

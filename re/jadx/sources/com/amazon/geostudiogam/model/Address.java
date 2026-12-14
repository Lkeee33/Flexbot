package com.amazon.geostudiogam.model;

import a.c$$ExternalSyntheticOutline0;
import androidx.autofill.HintConstants;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Address.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\bG\u0018\u0000 V2\u00020\u0001:\u0002VWB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\bR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\bR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\bR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\bR\u0019\u0010 \u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\bR\u0019\u0010\"\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010\u0016\u001a\u0004\b#\u0010\bR\u0019\u0010$\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010\bR\u0019\u0010&\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b&\u0010\u0016\u001a\u0004\b'\u0010\bR\u0017\u0010(\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010\u0016\u001a\u0004\b)\u0010\bR\u0019\u0010*\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b*\u0010\u0016\u001a\u0004\b+\u0010\bR\u0019\u0010,\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b,\u0010\u0016\u001a\u0004\b-\u0010\bR\u0019\u0010.\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b.\u0010\u0016\u001a\u0004\b/\u0010\bR\u0019\u00100\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b0\u0010\u0016\u001a\u0004\b1\u0010\bR\u0019\u00102\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b2\u0010\u0016\u001a\u0004\b3\u0010\bR\u0019\u00104\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b4\u0010\u0016\u001a\u0004\b5\u0010\bR\u0019\u00106\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b6\u0010\u0016\u001a\u0004\b7\u0010\bR\u0019\u00108\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b8\u0010\u0016\u001a\u0004\b9\u0010\bR\u0019\u0010:\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b:\u0010\u0016\u001a\u0004\b;\u0010\bR\u0019\u0010<\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b<\u0010\u0016\u001a\u0004\b=\u0010\bR\u0019\u0010>\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b>\u0010\u0016\u001a\u0004\b?\u0010\bR\u0019\u0010@\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b@\u0010\u0016\u001a\u0004\bA\u0010\bR\u0019\u0010B\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bB\u0010\u0016\u001a\u0004\bC\u0010\bR\u0019\u0010D\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bD\u0010\u0016\u001a\u0004\bE\u0010\bR\u0019\u0010F\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bF\u0010\u0016\u001a\u0004\bG\u0010\bR\u0019\u0010H\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bH\u0010\u0016\u001a\u0004\bI\u0010\bR\u0019\u0010J\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bJ\u0010\u0016\u001a\u0004\bK\u0010\bR\u0019\u0010L\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bL\u0010\u0016\u001a\u0004\bM\u0010\bR\u0019\u0010N\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bN\u0010\u0016\u001a\u0004\bO\u0010\bR\u0019\u0010P\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bP\u0010\u0016\u001a\u0004\bQ\u0010\bR\u0019\u0010R\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bR\u0010\u0016\u001a\u0004\bS\u0010\bR\u0019\u0010T\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bT\u0010\u0016\u001a\u0004\bU\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006X"}, d2 = {"Lcom/amazon/geostudiogam/model/Address;", "", "Lcom/amazon/geostudiogam/model/Address$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/Address$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/Address;", "addressId", "Ljava/lang/String;", "getAddressId", "addressLine1", "getAddressLine1", "addressLine2", "getAddressLine2", "addressLine3", "getAddressLine3", "buildingName", "getBuildingName", "buildingNumber", "getBuildingNumber", "campusName", "getCampusName", "campusNumber", "getCampusNumber", "city", "getCity", "countryCode", "getCountryCode", "dependentLocality", "getDependentLocality", "district", "getDistrict", "doubleDependentLocality", "getDoubleDependentLocality", "locality", "getLocality", "organizationName", "getOrganizationName", "organizationNumber", "getOrganizationNumber", "poBox", "getPoBox", HintConstants.AUTOFILL_HINT_POSTAL_CODE, "getPostalCode", "state", "getState", "street", "getStreet", "streetDependent", "getStreetDependent", "streetName", "getStreetName", "streetPostDirection", "getStreetPostDirection", "streetPreDirection", "getStreetPreDirection", "streetSuffix", "getStreetSuffix", "subBuildingName", "getSubBuildingName", "subBuildingNumber", "getSubBuildingNumber", "town", "getTown", "unitNumber", "getUnitNumber", "zip11", "getZip11", "zip5", "getZip5", "zip9", "getZip9", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Address {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String addressId;
    private final String addressLine1;
    private final String addressLine2;
    private final String addressLine3;
    private final String buildingName;
    private final String buildingNumber;
    private final String campusName;
    private final String campusNumber;
    private final String city;
    private final String countryCode;
    private final String dependentLocality;
    private final String district;
    private final String doubleDependentLocality;
    private final String locality;
    private final String organizationName;
    private final String organizationNumber;
    private final String poBox;
    private final String postalCode;
    private final String state;
    private final String street;
    private final String streetDependent;
    private final String streetName;
    private final String streetPostDirection;
    private final String streetPreDirection;
    private final String streetSuffix;
    private final String subBuildingName;
    private final String subBuildingNumber;
    private final String town;
    private final String unitNumber;
    private final String zip11;
    private final String zip5;
    private final String zip9;

    /* JADX INFO: compiled from: Address.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\be\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010j\u001a\u00020\u0005H\u0001J\r\u0010k\u001a\u00020\u0000H\u0000¢\u0006\u0002\blR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\n\"\u0004\b\u0018\u0010\fR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\fR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\fR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\n\"\u0004\b!\u0010\fR\u001c\u0010\"\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\n\"\u0004\b$\u0010\fR\u001c\u0010%\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\n\"\u0004\b'\u0010\fR\u001c\u0010(\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\n\"\u0004\b*\u0010\fR\u001c\u0010+\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\n\"\u0004\b-\u0010\fR\u001c\u0010.\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\n\"\u0004\b0\u0010\fR\u001c\u00101\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\n\"\u0004\b3\u0010\fR\u001c\u00104\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\n\"\u0004\b6\u0010\fR\u001c\u00107\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\n\"\u0004\b9\u0010\fR\u001c\u0010:\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\n\"\u0004\b<\u0010\fR\u001c\u0010=\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\n\"\u0004\b?\u0010\fR\u001c\u0010@\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\n\"\u0004\bB\u0010\fR\u001c\u0010C\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\n\"\u0004\bE\u0010\fR\u001c\u0010F\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\n\"\u0004\bH\u0010\fR\u001c\u0010I\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\n\"\u0004\bK\u0010\fR\u001c\u0010L\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\n\"\u0004\bN\u0010\fR\u001c\u0010O\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\n\"\u0004\bQ\u0010\fR\u001c\u0010R\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\n\"\u0004\bT\u0010\fR\u001c\u0010U\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\n\"\u0004\bW\u0010\fR\u001c\u0010X\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\n\"\u0004\bZ\u0010\fR\u001c\u0010[\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\n\"\u0004\b]\u0010\fR\u001c\u0010^\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\n\"\u0004\b`\u0010\fR\u001c\u0010a\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\n\"\u0004\bc\u0010\fR\u001c\u0010d\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\n\"\u0004\bf\u0010\fR\u001c\u0010g\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\n\"\u0004\bi\u0010\f¨\u0006m"}, d2 = {"Lcom/amazon/geostudiogam/model/Address$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/Address;", "(Lcom/amazon/geostudiogam/model/Address;)V", "addressId", "", "getAddressId", "()Ljava/lang/String;", "setAddressId", "(Ljava/lang/String;)V", "addressLine1", "getAddressLine1", "setAddressLine1", "addressLine2", "getAddressLine2", "setAddressLine2", "addressLine3", "getAddressLine3", "setAddressLine3", "buildingName", "getBuildingName", "setBuildingName", "buildingNumber", "getBuildingNumber", "setBuildingNumber", "campusName", "getCampusName", "setCampusName", "campusNumber", "getCampusNumber", "setCampusNumber", "city", "getCity", "setCity", "countryCode", "getCountryCode", "setCountryCode", "dependentLocality", "getDependentLocality", "setDependentLocality", "district", "getDistrict", "setDistrict", "doubleDependentLocality", "getDoubleDependentLocality", "setDoubleDependentLocality", "locality", "getLocality", "setLocality", "organizationName", "getOrganizationName", "setOrganizationName", "organizationNumber", "getOrganizationNumber", "setOrganizationNumber", "poBox", "getPoBox", "setPoBox", HintConstants.AUTOFILL_HINT_POSTAL_CODE, "getPostalCode", "setPostalCode", "state", "getState", "setState", "street", "getStreet", "setStreet", "streetDependent", "getStreetDependent", "setStreetDependent", "streetName", "getStreetName", "setStreetName", "streetPostDirection", "getStreetPostDirection", "setStreetPostDirection", "streetPreDirection", "getStreetPreDirection", "setStreetPreDirection", "streetSuffix", "getStreetSuffix", "setStreetSuffix", "subBuildingName", "getSubBuildingName", "setSubBuildingName", "subBuildingNumber", "getSubBuildingNumber", "setSubBuildingNumber", "town", "getTown", "setTown", "unitNumber", "getUnitNumber", "setUnitNumber", "zip11", "getZip11", "setZip11", "zip5", "getZip5", "setZip5", "zip9", "getZip9", "setZip9", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String addressId;
        private String addressLine1;
        private String addressLine2;
        private String addressLine3;
        private String buildingName;
        private String buildingNumber;
        private String campusName;
        private String campusNumber;
        private String city;
        private String countryCode;
        private String dependentLocality;
        private String district;
        private String doubleDependentLocality;
        private String locality;
        private String organizationName;
        private String organizationNumber;
        private String poBox;
        private String postalCode;
        private String state;
        private String street;
        private String streetDependent;
        private String streetName;
        private String streetPostDirection;
        private String streetPreDirection;
        private String streetSuffix;
        private String subBuildingName;
        private String subBuildingNumber;
        private String town;
        private String unitNumber;
        private String zip11;
        private String zip5;
        private String zip9;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(Address x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.addressId = x2.getAddressId();
            this.addressLine1 = x2.getAddressLine1();
            this.addressLine2 = x2.getAddressLine2();
            this.addressLine3 = x2.getAddressLine3();
            this.buildingName = x2.getBuildingName();
            this.buildingNumber = x2.getBuildingNumber();
            this.campusName = x2.getCampusName();
            this.campusNumber = x2.getCampusNumber();
            this.city = x2.getCity();
            this.countryCode = x2.getCountryCode();
            this.dependentLocality = x2.getDependentLocality();
            this.district = x2.getDistrict();
            this.doubleDependentLocality = x2.getDoubleDependentLocality();
            this.locality = x2.getLocality();
            this.organizationName = x2.getOrganizationName();
            this.organizationNumber = x2.getOrganizationNumber();
            this.poBox = x2.getPoBox();
            this.postalCode = x2.getPostalCode();
            this.state = x2.getState();
            this.street = x2.getStreet();
            this.streetDependent = x2.getStreetDependent();
            this.streetName = x2.getStreetName();
            this.streetPostDirection = x2.getStreetPostDirection();
            this.streetPreDirection = x2.getStreetPreDirection();
            this.streetSuffix = x2.getStreetSuffix();
            this.subBuildingName = x2.getSubBuildingName();
            this.subBuildingNumber = x2.getSubBuildingNumber();
            this.town = x2.getTown();
            this.unitNumber = x2.getUnitNumber();
            this.zip11 = x2.getZip11();
            this.zip5 = x2.getZip5();
            this.zip9 = x2.getZip9();
        }

        public final Address build() {
            return new Address(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            if (this.countryCode == null) {
                this.countryCode = "";
            }
            return this;
        }

        public final String getAddressId() {
            return this.addressId;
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

        public final String getBuildingName() {
            return this.buildingName;
        }

        public final String getBuildingNumber() {
            return this.buildingNumber;
        }

        public final String getCampusName() {
            return this.campusName;
        }

        public final String getCampusNumber() {
            return this.campusNumber;
        }

        public final String getCity() {
            return this.city;
        }

        public final String getCountryCode() {
            return this.countryCode;
        }

        public final String getDependentLocality() {
            return this.dependentLocality;
        }

        public final String getDistrict() {
            return this.district;
        }

        public final String getDoubleDependentLocality() {
            return this.doubleDependentLocality;
        }

        public final String getLocality() {
            return this.locality;
        }

        public final String getOrganizationName() {
            return this.organizationName;
        }

        public final String getOrganizationNumber() {
            return this.organizationNumber;
        }

        public final String getPoBox() {
            return this.poBox;
        }

        public final String getPostalCode() {
            return this.postalCode;
        }

        public final String getState() {
            return this.state;
        }

        public final String getStreet() {
            return this.street;
        }

        public final String getStreetDependent() {
            return this.streetDependent;
        }

        public final String getStreetName() {
            return this.streetName;
        }

        public final String getStreetPostDirection() {
            return this.streetPostDirection;
        }

        public final String getStreetPreDirection() {
            return this.streetPreDirection;
        }

        public final String getStreetSuffix() {
            return this.streetSuffix;
        }

        public final String getSubBuildingName() {
            return this.subBuildingName;
        }

        public final String getSubBuildingNumber() {
            return this.subBuildingNumber;
        }

        public final String getTown() {
            return this.town;
        }

        public final String getUnitNumber() {
            return this.unitNumber;
        }

        public final String getZip11() {
            return this.zip11;
        }

        public final String getZip5() {
            return this.zip5;
        }

        public final String getZip9() {
            return this.zip9;
        }

        public final void setAddressId(String str) {
            this.addressId = str;
        }

        public final void setAddressLine1(String str) {
            this.addressLine1 = str;
        }

        public final void setAddressLine2(String str) {
            this.addressLine2 = str;
        }

        public final void setAddressLine3(String str) {
            this.addressLine3 = str;
        }

        public final void setBuildingName(String str) {
            this.buildingName = str;
        }

        public final void setBuildingNumber(String str) {
            this.buildingNumber = str;
        }

        public final void setCampusName(String str) {
            this.campusName = str;
        }

        public final void setCampusNumber(String str) {
            this.campusNumber = str;
        }

        public final void setCity(String str) {
            this.city = str;
        }

        public final void setCountryCode(String str) {
            this.countryCode = str;
        }

        public final void setDependentLocality(String str) {
            this.dependentLocality = str;
        }

        public final void setDistrict(String str) {
            this.district = str;
        }

        public final void setDoubleDependentLocality(String str) {
            this.doubleDependentLocality = str;
        }

        public final void setLocality(String str) {
            this.locality = str;
        }

        public final void setOrganizationName(String str) {
            this.organizationName = str;
        }

        public final void setOrganizationNumber(String str) {
            this.organizationNumber = str;
        }

        public final void setPoBox(String str) {
            this.poBox = str;
        }

        public final void setPostalCode(String str) {
            this.postalCode = str;
        }

        public final void setState(String str) {
            this.state = str;
        }

        public final void setStreet(String str) {
            this.street = str;
        }

        public final void setStreetDependent(String str) {
            this.streetDependent = str;
        }

        public final void setStreetName(String str) {
            this.streetName = str;
        }

        public final void setStreetPostDirection(String str) {
            this.streetPostDirection = str;
        }

        public final void setStreetPreDirection(String str) {
            this.streetPreDirection = str;
        }

        public final void setStreetSuffix(String str) {
            this.streetSuffix = str;
        }

        public final void setSubBuildingName(String str) {
            this.subBuildingName = str;
        }

        public final void setSubBuildingNumber(String str) {
            this.subBuildingNumber = str;
        }

        public final void setTown(String str) {
            this.town = str;
        }

        public final void setUnitNumber(String str) {
            this.unitNumber = str;
        }

        public final void setZip11(String str) {
            this.zip11 = str;
        }

        public final void setZip5(String str) {
            this.zip5 = str;
        }

        public final void setZip9(String str) {
            this.zip9 = str;
        }
    }

    /* JADX INFO: compiled from: Address.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/Address$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/Address$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/Address;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/Address;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Address invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private Address(Builder builder) {
        this.addressId = builder.getAddressId();
        this.addressLine1 = builder.getAddressLine1();
        this.addressLine2 = builder.getAddressLine2();
        this.addressLine3 = builder.getAddressLine3();
        this.buildingName = builder.getBuildingName();
        this.buildingNumber = builder.getBuildingNumber();
        this.campusName = builder.getCampusName();
        this.campusNumber = builder.getCampusNumber();
        this.city = builder.getCity();
        String countryCode = builder.getCountryCode();
        if (countryCode == null) {
            throw new IllegalArgumentException("A non-null value must be provided for countryCode");
        }
        this.countryCode = countryCode;
        this.dependentLocality = builder.getDependentLocality();
        this.district = builder.getDistrict();
        this.doubleDependentLocality = builder.getDoubleDependentLocality();
        this.locality = builder.getLocality();
        this.organizationName = builder.getOrganizationName();
        this.organizationNumber = builder.getOrganizationNumber();
        this.poBox = builder.getPoBox();
        this.postalCode = builder.getPostalCode();
        this.state = builder.getState();
        this.street = builder.getStreet();
        this.streetDependent = builder.getStreetDependent();
        this.streetName = builder.getStreetName();
        this.streetPostDirection = builder.getStreetPostDirection();
        this.streetPreDirection = builder.getStreetPreDirection();
        this.streetSuffix = builder.getStreetSuffix();
        this.subBuildingName = builder.getSubBuildingName();
        this.subBuildingNumber = builder.getSubBuildingNumber();
        this.town = builder.getTown();
        this.unitNumber = builder.getUnitNumber();
        this.zip11 = builder.getZip11();
        this.zip5 = builder.getZip5();
        this.zip9 = builder.getZip9();
    }

    public /* synthetic */ Address(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ Address copy$default(Address address, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.Address.copy.1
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
        Builder builder = new Builder(address);
        block.invoke(builder);
        return builder.build();
    }

    public final Address copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || Address.class != other.getClass()) {
            return false;
        }
        Address address = (Address) other;
        return Intrinsics.areEqual(this.addressId, address.addressId) && Intrinsics.areEqual(this.addressLine1, address.addressLine1) && Intrinsics.areEqual(this.addressLine2, address.addressLine2) && Intrinsics.areEqual(this.addressLine3, address.addressLine3) && Intrinsics.areEqual(this.buildingName, address.buildingName) && Intrinsics.areEqual(this.buildingNumber, address.buildingNumber) && Intrinsics.areEqual(this.campusName, address.campusName) && Intrinsics.areEqual(this.campusNumber, address.campusNumber) && Intrinsics.areEqual(this.city, address.city) && Intrinsics.areEqual(this.countryCode, address.countryCode) && Intrinsics.areEqual(this.dependentLocality, address.dependentLocality) && Intrinsics.areEqual(this.district, address.district) && Intrinsics.areEqual(this.doubleDependentLocality, address.doubleDependentLocality) && Intrinsics.areEqual(this.locality, address.locality) && Intrinsics.areEqual(this.organizationName, address.organizationName) && Intrinsics.areEqual(this.organizationNumber, address.organizationNumber) && Intrinsics.areEqual(this.poBox, address.poBox) && Intrinsics.areEqual(this.postalCode, address.postalCode) && Intrinsics.areEqual(this.state, address.state) && Intrinsics.areEqual(this.street, address.street) && Intrinsics.areEqual(this.streetDependent, address.streetDependent) && Intrinsics.areEqual(this.streetName, address.streetName) && Intrinsics.areEqual(this.streetPostDirection, address.streetPostDirection) && Intrinsics.areEqual(this.streetPreDirection, address.streetPreDirection) && Intrinsics.areEqual(this.streetSuffix, address.streetSuffix) && Intrinsics.areEqual(this.subBuildingName, address.subBuildingName) && Intrinsics.areEqual(this.subBuildingNumber, address.subBuildingNumber) && Intrinsics.areEqual(this.town, address.town) && Intrinsics.areEqual(this.unitNumber, address.unitNumber) && Intrinsics.areEqual(this.zip11, address.zip11) && Intrinsics.areEqual(this.zip5, address.zip5) && Intrinsics.areEqual(this.zip9, address.zip9);
    }

    public final String getAddressId() {
        return this.addressId;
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

    public final String getBuildingName() {
        return this.buildingName;
    }

    public final String getBuildingNumber() {
        return this.buildingNumber;
    }

    public final String getCampusName() {
        return this.campusName;
    }

    public final String getCampusNumber() {
        return this.campusNumber;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getDependentLocality() {
        return this.dependentLocality;
    }

    public final String getDistrict() {
        return this.district;
    }

    public final String getDoubleDependentLocality() {
        return this.doubleDependentLocality;
    }

    public final String getLocality() {
        return this.locality;
    }

    public final String getOrganizationName() {
        return this.organizationName;
    }

    public final String getOrganizationNumber() {
        return this.organizationNumber;
    }

    public final String getPoBox() {
        return this.poBox;
    }

    public final String getPostalCode() {
        return this.postalCode;
    }

    public final String getState() {
        return this.state;
    }

    public final String getStreet() {
        return this.street;
    }

    public final String getStreetDependent() {
        return this.streetDependent;
    }

    public final String getStreetName() {
        return this.streetName;
    }

    public final String getStreetPostDirection() {
        return this.streetPostDirection;
    }

    public final String getStreetPreDirection() {
        return this.streetPreDirection;
    }

    public final String getStreetSuffix() {
        return this.streetSuffix;
    }

    public final String getSubBuildingName() {
        return this.subBuildingName;
    }

    public final String getSubBuildingNumber() {
        return this.subBuildingNumber;
    }

    public final String getTown() {
        return this.town;
    }

    public final String getUnitNumber() {
        return this.unitNumber;
    }

    public final String getZip11() {
        return this.zip11;
    }

    public final String getZip5() {
        return this.zip5;
    }

    public final String getZip9() {
        return this.zip9;
    }

    public int hashCode() {
        String str = this.addressId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.addressLine1;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.addressLine2;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.addressLine3;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.buildingName;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.buildingNumber;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.campusName;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.campusNumber;
        int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.city;
        int iM = c$$ExternalSyntheticOutline0.m((iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31, 31, this.countryCode);
        String str10 = this.dependentLocality;
        int iHashCode9 = (iM + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.district;
        int iHashCode10 = (iHashCode9 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.doubleDependentLocality;
        int iHashCode11 = (iHashCode10 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.locality;
        int iHashCode12 = (iHashCode11 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.organizationName;
        int iHashCode13 = (iHashCode12 + (str14 != null ? str14.hashCode() : 0)) * 31;
        String str15 = this.organizationNumber;
        int iHashCode14 = (iHashCode13 + (str15 != null ? str15.hashCode() : 0)) * 31;
        String str16 = this.poBox;
        int iHashCode15 = (iHashCode14 + (str16 != null ? str16.hashCode() : 0)) * 31;
        String str17 = this.postalCode;
        int iHashCode16 = (iHashCode15 + (str17 != null ? str17.hashCode() : 0)) * 31;
        String str18 = this.state;
        int iHashCode17 = (iHashCode16 + (str18 != null ? str18.hashCode() : 0)) * 31;
        String str19 = this.street;
        int iHashCode18 = (iHashCode17 + (str19 != null ? str19.hashCode() : 0)) * 31;
        String str20 = this.streetDependent;
        int iHashCode19 = (iHashCode18 + (str20 != null ? str20.hashCode() : 0)) * 31;
        String str21 = this.streetName;
        int iHashCode20 = (iHashCode19 + (str21 != null ? str21.hashCode() : 0)) * 31;
        String str22 = this.streetPostDirection;
        int iHashCode21 = (iHashCode20 + (str22 != null ? str22.hashCode() : 0)) * 31;
        String str23 = this.streetPreDirection;
        int iHashCode22 = (iHashCode21 + (str23 != null ? str23.hashCode() : 0)) * 31;
        String str24 = this.streetSuffix;
        int iHashCode23 = (iHashCode22 + (str24 != null ? str24.hashCode() : 0)) * 31;
        String str25 = this.subBuildingName;
        int iHashCode24 = (iHashCode23 + (str25 != null ? str25.hashCode() : 0)) * 31;
        String str26 = this.subBuildingNumber;
        int iHashCode25 = (iHashCode24 + (str26 != null ? str26.hashCode() : 0)) * 31;
        String str27 = this.town;
        int iHashCode26 = (iHashCode25 + (str27 != null ? str27.hashCode() : 0)) * 31;
        String str28 = this.unitNumber;
        int iHashCode27 = (iHashCode26 + (str28 != null ? str28.hashCode() : 0)) * 31;
        String str29 = this.zip11;
        int iHashCode28 = (iHashCode27 + (str29 != null ? str29.hashCode() : 0)) * 31;
        String str30 = this.zip5;
        int iHashCode29 = (iHashCode28 + (str30 != null ? str30.hashCode() : 0)) * 31;
        String str31 = this.zip9;
        return iHashCode29 + (str31 != null ? str31.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Address(");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "addressId=", this.addressId, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "addressLine1=", this.addressLine1, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "addressLine2=", this.addressLine2, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "addressLine3=", this.addressLine3, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "buildingName=", this.buildingName, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "buildingNumber=", this.buildingNumber, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "campusName=", this.campusName, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "campusNumber=", this.campusNumber, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "city=", this.city, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "countryCode=", this.countryCode, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "dependentLocality=", this.dependentLocality, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "district=", this.district, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "doubleDependentLocality=", this.doubleDependentLocality, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "locality=", this.locality, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "organizationName=", this.organizationName, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "organizationNumber=", this.organizationNumber, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "poBox=", this.poBox, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "postalCode=", this.postalCode, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "state=", this.state, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "street=", this.street, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "streetDependent=", this.streetDependent, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "streetName=", this.streetName, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "streetPostDirection=", this.streetPostDirection, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "streetPreDirection=", this.streetPreDirection, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "streetSuffix=", this.streetSuffix, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "subBuildingName=", this.subBuildingName, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "subBuildingNumber=", this.subBuildingNumber, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "town=", this.town, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "unitNumber=", this.unitNumber, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "zip11=", this.zip11, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "zip5=", this.zip5, ",");
        return AccessAttributeData$$ExternalSyntheticOutline0.m(sb, "zip9=", this.zip9, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

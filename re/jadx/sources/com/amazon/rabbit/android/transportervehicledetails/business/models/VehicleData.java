package com.amazon.rabbit.android.transportervehicledetails.business.models;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* JADX INFO: compiled from: VehicleData.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010 \u001a\u00020!J$\u0010\"\u001a\u00020!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\u00112\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\u001bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001d¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;", "", "vehicleLicensePlateNumber", "", "fuelType", "vehicleType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVehicleLicensePlateNumber", "()Ljava/lang/String;", "setVehicleLicensePlateNumber", "(Ljava/lang/String;)V", "getFuelType", "setFuelType", "getVehicleType", "setVehicleType", "REGEX_VEHICLE_NUMBER", "", "getREGEX_VEHICLE_NUMBER", "()Ljava/util/List;", "SPECIAL_CHARACTER_REGEX", "Lkotlin/text/Regex;", "getSPECIAL_CHARACTER_REGEX", "()Lkotlin/text/Regex;", "SPECIAL_VEHICLE_NUMBERS_PREFIX", "getSPECIAL_VEHICLE_NUMBERS_PREFIX", "VEHICLE_NUMBER_MAX_LENGTH", "", "getVEHICLE_NUMBER_MAX_LENGTH", "()I", "VEHICLE_NUMBER_MIN_LENGTH", "getVEHICLE_NUMBER_MIN_LENGTH", "isLicenseValid", "", "isFuelTypeAndVehicleTypeValid", "validVehicleTypes", "validFuelTypes", "RabbitTransporterVehicleDetails-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleData {
    private final List<String> REGEX_VEHICLE_NUMBER;
    private final Regex SPECIAL_CHARACTER_REGEX;
    private final List<String> SPECIAL_VEHICLE_NUMBERS_PREFIX;
    private final int VEHICLE_NUMBER_MAX_LENGTH;
    private final int VEHICLE_NUMBER_MIN_LENGTH;
    private String fuelType;
    private String vehicleLicensePlateNumber;
    private String vehicleType;

    public VehicleData(String vehicleLicensePlateNumber, String fuelType, String vehicleType) {
        Intrinsics.checkNotNullParameter(vehicleLicensePlateNumber, "vehicleLicensePlateNumber");
        Intrinsics.checkNotNullParameter(fuelType, "fuelType");
        Intrinsics.checkNotNullParameter(vehicleType, "vehicleType");
        this.REGEX_VEHICLE_NUMBER = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"[A-Za-z]{2}[0-9]{2}[A-Za-z]{0,2}[0-9]{4}", "[A-Za-z]{3}[0-9]{4}", "[A-Za-z]{2}[0-9]{3}[A-Za-z]{1}[0-9]{4}", "[A-Za-z]{2}[0-9]{2}[A-Za-z]{3}[0-9]{4}"});
        this.SPECIAL_CHARACTER_REGEX = new Regex("[^A-Za-z0-9]");
        this.SPECIAL_VEHICLE_NUMBERS_PREFIX = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"DF", "TR", "BP", "NP"});
        this.VEHICLE_NUMBER_MAX_LENGTH = 13;
        this.VEHICLE_NUMBER_MIN_LENGTH = 3;
        this.vehicleLicensePlateNumber = vehicleLicensePlateNumber;
        this.fuelType = fuelType;
        this.vehicleType = vehicleType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean isFuelTypeAndVehicleTypeValid$default(VehicleData vehicleData, List list, List list2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            list2 = CollectionsKt__CollectionsKt.emptyList();
        }
        return vehicleData.isFuelTypeAndVehicleTypeValid(list, list2);
    }

    public final String getFuelType() {
        return this.fuelType;
    }

    public final List<String> getREGEX_VEHICLE_NUMBER() {
        return this.REGEX_VEHICLE_NUMBER;
    }

    public final Regex getSPECIAL_CHARACTER_REGEX() {
        return this.SPECIAL_CHARACTER_REGEX;
    }

    public final List<String> getSPECIAL_VEHICLE_NUMBERS_PREFIX() {
        return this.SPECIAL_VEHICLE_NUMBERS_PREFIX;
    }

    public final int getVEHICLE_NUMBER_MAX_LENGTH() {
        return this.VEHICLE_NUMBER_MAX_LENGTH;
    }

    public final int getVEHICLE_NUMBER_MIN_LENGTH() {
        return this.VEHICLE_NUMBER_MIN_LENGTH;
    }

    public final String getVehicleLicensePlateNumber() {
        return this.vehicleLicensePlateNumber;
    }

    public final String getVehicleType() {
        return this.vehicleType;
    }

    public final boolean isFuelTypeAndVehicleTypeValid(List<String> validVehicleTypes, List<String> validFuelTypes) {
        Intrinsics.checkNotNullParameter(validVehicleTypes, "validVehicleTypes");
        Intrinsics.checkNotNullParameter(validFuelTypes, "validFuelTypes");
        if (StringsKt__StringsKt.isBlank(this.vehicleType) || !validVehicleTypes.contains(this.vehicleType)) {
            return false;
        }
        return StringsKt__StringsKt.isBlank(this.fuelType) || validFuelTypes.contains(this.fuelType);
    }

    public final boolean isLicenseValid() {
        String str = this.vehicleLicensePlateNumber;
        if (str == null || StringsKt__StringsKt.isBlank(str) || this.vehicleLicensePlateNumber.length() < this.VEHICLE_NUMBER_MIN_LENGTH || this.vehicleLicensePlateNumber.length() > this.VEHICLE_NUMBER_MAX_LENGTH || this.SPECIAL_CHARACTER_REGEX.matches(this.vehicleLicensePlateNumber)) {
            return false;
        }
        if (this.SPECIAL_VEHICLE_NUMBERS_PREFIX.contains(StringsKt___StringsKt.take(this.vehicleLicensePlateNumber, 2))) {
            return true;
        }
        Iterator<String> it = this.REGEX_VEHICLE_NUMBER.iterator();
        while (it.hasNext()) {
            if (new Regex(it.next()).matches(this.vehicleLicensePlateNumber)) {
                return true;
            }
        }
        return false;
    }

    public final void setFuelType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fuelType = str;
    }

    public final void setVehicleLicensePlateNumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vehicleLicensePlateNumber = str;
    }

    public final void setVehicleType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vehicleType = str;
    }
}

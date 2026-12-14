package com.amazon.rabbit.lasthundredyards.models;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Parcel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0005R\u0014\u0010%\u001a\u0004\u0018\u00010&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010)\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u0005R\u0016\u0010+\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0005¨\u0006-À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/Parcel;", "", "id", "", "getId", "()Ljava/lang/String;", OptionalModuleUtils.BARCODE, "getBarcode", "driverAssistLabel", "getDriverAssistLabel", "driverAssistLabelColorHexcode", "getDriverAssistLabelColorHexcode", "sortZone", "getSortZone", "state", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelState;", "getState", "()Lcom/amazon/rabbit/lasthundredyards/models/ParcelState;", "containerInfo", "Lcom/amazon/rabbit/lasthundredyards/models/ContainerInfo;", "getContainerInfo", "()Lcom/amazon/rabbit/lasthundredyards/models/ContainerInfo;", "parcelType", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType;", "getParcelType", "()Lcom/amazon/rabbit/lasthundredyards/models/ParcelType;", "parcelServices", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelServices;", "getParcelServices", "()Lcom/amazon/rabbit/lasthundredyards/models/ParcelServices;", "tags", "", "Lcom/amazon/rabbit/lasthundredyards/models/Tag;", "getTags", "()Ljava/util/List;", "amazonBarcode", "getAmazonBarcode", "programType", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelProgramType;", "getProgramType", "()Lcom/amazon/rabbit/lasthundredyards/models/ParcelProgramType;", "shipperId", "getShipperId", "payNowPaymentStatus", "getPayNowPaymentStatus", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Parcel {

    /* JADX INFO: compiled from: Parcel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String getPayNowPaymentStatus(Parcel parcel) {
            return Parcel.super.getPayNowPaymentStatus();
        }
    }

    String getAmazonBarcode();

    String getBarcode();

    ContainerInfo getContainerInfo();

    String getDriverAssistLabel();

    String getDriverAssistLabelColorHexcode();

    String getId();

    ParcelServices getParcelServices();

    ParcelType getParcelType();

    default String getPayNowPaymentStatus() {
        return null;
    }

    ParcelProgramType getProgramType();

    String getShipperId();

    String getSortZone();

    ParcelState getState();

    List<Tag> getTags();
}

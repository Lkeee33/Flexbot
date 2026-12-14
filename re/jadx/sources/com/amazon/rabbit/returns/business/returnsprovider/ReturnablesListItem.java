package com.amazon.rabbit.returns.business.returnsprovider;

import a.B$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.LinearGradient$$ExternalSyntheticOutline0;
import com.amazon.lux.instrumentation.event.GlanceViewTracker;
import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectReason;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectState;
import com.amazon.rabbit.pickuputilities.business.data.AlternateScannableId;
import com.facebook.react.runtime.ReactInstance$$ExternalSyntheticLambda1;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnablesListItem.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B·\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001c\u0010\u001dB\u009f\u0001\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001c\u0010\u001eJ\b\u00109\u001a\u00020\u0005H\u0016J\u0006\u0010:\u001a\u00020\u0005J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010A\u001a\u00020\rHÆ\u0003J\t\u0010B\u001a\u00020\rHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010E\u001a\u00020\rHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\t\u0010I\u001a\u00020\u0019HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003JË\u0001\u0010L\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010M\u001a\u00020\r2\b\u0010N\u001a\u0004\u0018\u00010OHÖ\u0083\u0004J\n\u0010P\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010Q\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\"R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010(R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010(R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u0011\u0010\u0011\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010(R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\"R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\"¨\u0006R"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnableListRow;", "itemIcon", "", "itemDescription", "", GlanceViewTracker.JSON_KEY_ITEM_ID, "itemSortId", "alternativeIds", "", "Lcom/amazon/rabbit/pickuputilities/business/data/AlternateScannableId;", HandleDeliveryExceptionTask.KEY_TRANSPORT_REQUEST_ID, "isAgeVerifiedDelivery", "", "isDamaged", "driverAssistLabel", "driverAssistColorHex", "isManuallyEntered", "objectState", "Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectState;", "objectReason", "Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectReason;", "scanStatus", "Lcom/amazon/rabbit/returns/business/returnsprovider/ScanStatus;", "returnableItemType", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnableItemType;", ShipperContainerMessagePayload.SERVICE_AREA_ID, "returnDeadline", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;ZLcom/amazon/rabbit/itinerarycontract/tr/TransportObjectState;Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectReason;Lcom/amazon/rabbit/returns/business/returnsprovider/ScanStatus;Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnableItemType;Ljava/lang/String;Ljava/lang/String;)V", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;ZLcom/amazon/rabbit/itinerarycontract/tr/TransportObjectState;Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectReason;Lcom/amazon/rabbit/returns/business/returnsprovider/ScanStatus;Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnableItemType;Ljava/lang/String;)V", "getItemIcon", "()I", "getItemDescription", "()Ljava/lang/String;", "getItemId", "getItemSortId", "getAlternativeIds", "()Ljava/util/List;", "getTransportRequestId", "()Z", "getDriverAssistLabel", "getDriverAssistColorHex", "getObjectState", "()Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectState;", "getObjectReason", "()Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectReason;", "getScanStatus", "()Lcom/amazon/rabbit/returns/business/returnsprovider/ScanStatus;", "setScanStatus", "(Lcom/amazon/rabbit/returns/business/returnsprovider/ScanStatus;)V", "getReturnableItemType", "()Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnableItemType;", "setReturnableItemType", "(Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnableItemType;)V", "getServiceAreaId", "getReturnDeadline", "getDescription", "getDisplayableId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "", "hashCode", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReturnablesListItem implements ReturnableListRow {
    private final List<AlternateScannableId> alternativeIds;
    private final String driverAssistColorHex;
    private final String driverAssistLabel;
    private final boolean isAgeVerifiedDelivery;
    private final boolean isDamaged;
    private final boolean isManuallyEntered;
    private final String itemDescription;
    private final int itemIcon;
    private final String itemId;
    private final String itemSortId;
    private final TransportObjectReason objectReason;
    private final TransportObjectState objectState;
    private final String returnDeadline;
    private ReturnableItemType returnableItemType;
    private ScanStatus scanStatus;
    private final String serviceAreaId;
    private final String transportRequestId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReturnablesListItem(int i2, String itemDescription, String itemId, String str, String str2, boolean z2, boolean z3, String str3, String str4, boolean z4, TransportObjectState transportObjectState, TransportObjectReason transportObjectReason, ScanStatus scanStatus, ReturnableItemType returnableItemType, String str5) {
        this(i2, itemDescription, itemId, str, CollectionsKt__CollectionsKt.emptyList(), str2, z2, z3, str3, str4, z4, transportObjectState, transportObjectReason, scanStatus, returnableItemType, str5, null, 65536, null);
        Intrinsics.checkNotNullParameter(itemDescription, "itemDescription");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(returnableItemType, "returnableItemType");
    }

    public /* synthetic */ ReturnablesListItem(int i2, String str, String str2, String str3, String str4, boolean z2, boolean z3, String str5, String str6, boolean z4, TransportObjectState transportObjectState, TransportObjectReason transportObjectReason, ScanStatus scanStatus, ReturnableItemType returnableItemType, String str7, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, str, str2, str3, str4, (i3 & 32) != 0 ? false : z2, (i3 & 64) != 0 ? false : z3, str5, str6, (i3 & 512) != 0 ? false : z4, (i3 & 1024) != 0 ? null : transportObjectState, (i3 & 2048) != 0 ? null : transportObjectReason, (i3 & 4096) != 0 ? ScanStatus.UNSCANNED : scanStatus, returnableItemType, (i3 & 16384) != 0 ? null : str7);
    }

    public ReturnablesListItem(int i2, String itemDescription, String itemId, String str, List<AlternateScannableId> alternativeIds, String str2, boolean z2, boolean z3, String str3, String str4, boolean z4, TransportObjectState transportObjectState, TransportObjectReason transportObjectReason, ScanStatus scanStatus, ReturnableItemType returnableItemType, String str5, String str6) {
        Intrinsics.checkNotNullParameter(itemDescription, "itemDescription");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(alternativeIds, "alternativeIds");
        Intrinsics.checkNotNullParameter(returnableItemType, "returnableItemType");
        this.itemIcon = i2;
        this.itemDescription = itemDescription;
        this.itemId = itemId;
        this.itemSortId = str;
        this.alternativeIds = alternativeIds;
        this.transportRequestId = str2;
        this.isAgeVerifiedDelivery = z2;
        this.isDamaged = z3;
        this.driverAssistLabel = str3;
        this.driverAssistColorHex = str4;
        this.isManuallyEntered = z4;
        this.objectState = transportObjectState;
        this.objectReason = transportObjectReason;
        this.scanStatus = scanStatus;
        this.returnableItemType = returnableItemType;
        this.serviceAreaId = str5;
        this.returnDeadline = str6;
    }

    public /* synthetic */ ReturnablesListItem(int i2, String str, String str2, String str3, List list, String str4, boolean z2, boolean z3, String str5, String str6, boolean z4, TransportObjectState transportObjectState, TransportObjectReason transportObjectReason, ScanStatus scanStatus, ReturnableItemType returnableItemType, String str7, String str8, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, str, str2, str3, (List<AlternateScannableId>) list, str4, (i3 & 64) != 0 ? false : z2, (i3 & 128) != 0 ? false : z3, str5, str6, (i3 & 1024) != 0 ? false : z4, (i3 & 2048) != 0 ? null : transportObjectState, (i3 & 4096) != 0 ? null : transportObjectReason, (i3 & 8192) != 0 ? ScanStatus.UNSCANNED : scanStatus, returnableItemType, (32768 & i3) != 0 ? null : str7, (i3 & 65536) != 0 ? null : str8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReturnablesListItem copy$default(ReturnablesListItem returnablesListItem, int i2, String str, String str2, String str3, List list, String str4, boolean z2, boolean z3, String str5, String str6, boolean z4, TransportObjectState transportObjectState, TransportObjectReason transportObjectReason, ScanStatus scanStatus, ReturnableItemType returnableItemType, String str7, String str8, int i3, Object obj) {
        String str9;
        String str10;
        int i4 = (i3 & 1) != 0 ? returnablesListItem.itemIcon : i2;
        String str11 = (i3 & 2) != 0 ? returnablesListItem.itemDescription : str;
        String str12 = (i3 & 4) != 0 ? returnablesListItem.itemId : str2;
        String str13 = (i3 & 8) != 0 ? returnablesListItem.itemSortId : str3;
        List list2 = (i3 & 16) != 0 ? returnablesListItem.alternativeIds : list;
        String str14 = (i3 & 32) != 0 ? returnablesListItem.transportRequestId : str4;
        boolean z5 = (i3 & 64) != 0 ? returnablesListItem.isAgeVerifiedDelivery : z2;
        boolean z6 = (i3 & 128) != 0 ? returnablesListItem.isDamaged : z3;
        String str15 = (i3 & 256) != 0 ? returnablesListItem.driverAssistLabel : str5;
        String str16 = (i3 & 512) != 0 ? returnablesListItem.driverAssistColorHex : str6;
        boolean z7 = (i3 & 1024) != 0 ? returnablesListItem.isManuallyEntered : z4;
        TransportObjectState transportObjectState2 = (i3 & 2048) != 0 ? returnablesListItem.objectState : transportObjectState;
        TransportObjectReason transportObjectReason2 = (i3 & 4096) != 0 ? returnablesListItem.objectReason : transportObjectReason;
        ScanStatus scanStatus2 = (i3 & 8192) != 0 ? returnablesListItem.scanStatus : scanStatus;
        int i5 = i4;
        ReturnableItemType returnableItemType2 = (i3 & 16384) != 0 ? returnablesListItem.returnableItemType : returnableItemType;
        String str17 = (i3 & 32768) != 0 ? returnablesListItem.serviceAreaId : str7;
        if ((i3 & 65536) != 0) {
            str10 = str17;
            str9 = returnablesListItem.returnDeadline;
        } else {
            str9 = str8;
            str10 = str17;
        }
        return returnablesListItem.copy(i5, str11, str12, str13, list2, str14, z5, z6, str15, str16, z7, transportObjectState2, transportObjectReason2, scanStatus2, returnableItemType2, str10, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getItemIcon() {
        return this.itemIcon;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDriverAssistColorHex() {
        return this.driverAssistColorHex;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsManuallyEntered() {
        return this.isManuallyEntered;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final TransportObjectState getObjectState() {
        return this.objectState;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final TransportObjectReason getObjectReason() {
        return this.objectReason;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final ScanStatus getScanStatus() {
        return this.scanStatus;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final ReturnableItemType getReturnableItemType() {
        return this.returnableItemType;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getReturnDeadline() {
        return this.returnDeadline;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItemDescription() {
        return this.itemDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getItemSortId() {
        return this.itemSortId;
    }

    public final List<AlternateScannableId> component5() {
        return this.alternativeIds;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTransportRequestId() {
        return this.transportRequestId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsAgeVerifiedDelivery() {
        return this.isAgeVerifiedDelivery;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsDamaged() {
        return this.isDamaged;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDriverAssistLabel() {
        return this.driverAssistLabel;
    }

    public final ReturnablesListItem copy(int itemIcon, String itemDescription, String itemId, String itemSortId, List<AlternateScannableId> alternativeIds, String transportRequestId, boolean isAgeVerifiedDelivery, boolean isDamaged, String driverAssistLabel, String driverAssistColorHex, boolean isManuallyEntered, TransportObjectState objectState, TransportObjectReason objectReason, ScanStatus scanStatus, ReturnableItemType returnableItemType, String serviceAreaId, String returnDeadline) {
        Intrinsics.checkNotNullParameter(itemDescription, "itemDescription");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(alternativeIds, "alternativeIds");
        Intrinsics.checkNotNullParameter(returnableItemType, "returnableItemType");
        return new ReturnablesListItem(itemIcon, itemDescription, itemId, itemSortId, alternativeIds, transportRequestId, isAgeVerifiedDelivery, isDamaged, driverAssistLabel, driverAssistColorHex, isManuallyEntered, objectState, objectReason, scanStatus, returnableItemType, serviceAreaId, returnDeadline);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReturnablesListItem)) {
            return false;
        }
        ReturnablesListItem returnablesListItem = (ReturnablesListItem) other;
        return this.itemIcon == returnablesListItem.itemIcon && Intrinsics.areEqual(this.itemDescription, returnablesListItem.itemDescription) && Intrinsics.areEqual(this.itemId, returnablesListItem.itemId) && Intrinsics.areEqual(this.itemSortId, returnablesListItem.itemSortId) && Intrinsics.areEqual(this.alternativeIds, returnablesListItem.alternativeIds) && Intrinsics.areEqual(this.transportRequestId, returnablesListItem.transportRequestId) && this.isAgeVerifiedDelivery == returnablesListItem.isAgeVerifiedDelivery && this.isDamaged == returnablesListItem.isDamaged && Intrinsics.areEqual(this.driverAssistLabel, returnablesListItem.driverAssistLabel) && Intrinsics.areEqual(this.driverAssistColorHex, returnablesListItem.driverAssistColorHex) && this.isManuallyEntered == returnablesListItem.isManuallyEntered && this.objectState == returnablesListItem.objectState && this.objectReason == returnablesListItem.objectReason && this.scanStatus == returnablesListItem.scanStatus && this.returnableItemType == returnablesListItem.returnableItemType && Intrinsics.areEqual(this.serviceAreaId, returnablesListItem.serviceAreaId) && Intrinsics.areEqual(this.returnDeadline, returnablesListItem.returnDeadline);
    }

    public final List<AlternateScannableId> getAlternativeIds() {
        return this.alternativeIds;
    }

    @Override // com.amazon.rabbit.returns.business.returnsprovider.ReturnableListRow
    public String getDescription() {
        return this.itemDescription;
    }

    public final String getDisplayableId() {
        Object next;
        String scannalbeId;
        if (this.returnableItemType != ReturnableItemType.CRETURNS_PICKUP_LABEL || this.alternativeIds.isEmpty()) {
            String str = this.itemSortId;
            return str == null ? this.itemId : str;
        }
        Iterator<T> it = this.alternativeIds.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((AlternateScannableId) next).getType() != AlternateScannableId.Type.GENERIC_LABEL);
        AlternateScannableId alternateScannableId = (AlternateScannableId) next;
        return (alternateScannableId == null || (scannalbeId = alternateScannableId.getScannalbeId()) == null) ? "" : scannalbeId;
    }

    public final String getDriverAssistColorHex() {
        return this.driverAssistColorHex;
    }

    public final String getDriverAssistLabel() {
        return this.driverAssistLabel;
    }

    public final String getItemDescription() {
        return this.itemDescription;
    }

    public final int getItemIcon() {
        return this.itemIcon;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getItemSortId() {
        return this.itemSortId;
    }

    public final TransportObjectReason getObjectReason() {
        return this.objectReason;
    }

    public final TransportObjectState getObjectState() {
        return this.objectState;
    }

    public final String getReturnDeadline() {
        return this.returnDeadline;
    }

    public final ReturnableItemType getReturnableItemType() {
        return this.returnableItemType;
    }

    public final ScanStatus getScanStatus() {
        return this.scanStatus;
    }

    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    public final String getTransportRequestId() {
        return this.transportRequestId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(Integer.hashCode(this.itemIcon) * 31, 31, this.itemDescription), 31, this.itemId);
        String str = this.itemSortId;
        int iM2 = B$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.alternativeIds);
        String str2 = this.transportRequestId;
        int iM3 = J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m((iM2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.isAgeVerifiedDelivery), 31, this.isDamaged);
        String str3 = this.driverAssistLabel;
        int iHashCode = (iM3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.driverAssistColorHex;
        int iM4 = J$$ExternalSyntheticOutline0.m((iHashCode + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.isManuallyEntered);
        TransportObjectState transportObjectState = this.objectState;
        int iHashCode2 = (iM4 + (transportObjectState == null ? 0 : transportObjectState.hashCode())) * 31;
        TransportObjectReason transportObjectReason = this.objectReason;
        int iHashCode3 = (iHashCode2 + (transportObjectReason == null ? 0 : transportObjectReason.hashCode())) * 31;
        ScanStatus scanStatus = this.scanStatus;
        int iHashCode4 = (this.returnableItemType.hashCode() + ((iHashCode3 + (scanStatus == null ? 0 : scanStatus.hashCode())) * 31)) * 31;
        String str5 = this.serviceAreaId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.returnDeadline;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final boolean isAgeVerifiedDelivery() {
        return this.isAgeVerifiedDelivery;
    }

    public final boolean isDamaged() {
        return this.isDamaged;
    }

    public final boolean isManuallyEntered() {
        return this.isManuallyEntered;
    }

    public final void setReturnableItemType(ReturnableItemType returnableItemType) {
        Intrinsics.checkNotNullParameter(returnableItemType, "<set-?>");
        this.returnableItemType = returnableItemType;
    }

    public final void setScanStatus(ScanStatus scanStatus) {
        this.scanStatus = scanStatus;
    }

    public String toString() {
        int i2 = this.itemIcon;
        String str = this.itemDescription;
        String str2 = this.itemId;
        String str3 = this.itemSortId;
        List<AlternateScannableId> list = this.alternativeIds;
        String str4 = this.transportRequestId;
        boolean z2 = this.isAgeVerifiedDelivery;
        boolean z3 = this.isDamaged;
        String str5 = this.driverAssistLabel;
        String str6 = this.driverAssistColorHex;
        boolean z4 = this.isManuallyEntered;
        TransportObjectState transportObjectState = this.objectState;
        TransportObjectReason transportObjectReason = this.objectReason;
        ScanStatus scanStatus = this.scanStatus;
        ReturnableItemType returnableItemType = this.returnableItemType;
        String str7 = this.serviceAreaId;
        String str8 = this.returnDeadline;
        StringBuilder sbM = ReactInstance$$ExternalSyntheticLambda1.m(i2, "ReturnablesListItem(itemIcon=", ", itemDescription=", str, ", itemId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str2, ", itemSortId=", str3, ", alternativeIds=");
        LinearGradient$$ExternalSyntheticOutline0.m(", transportRequestId=", str4, ", isAgeVerifiedDelivery=", sbM, list);
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z2, ", isDamaged=", z3, ", driverAssistLabel=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", driverAssistColorHex=", str6, ", isManuallyEntered=");
        sbM.append(z4);
        sbM.append(", objectState=");
        sbM.append(transportObjectState);
        sbM.append(", objectReason=");
        sbM.append(transportObjectReason);
        sbM.append(", scanStatus=");
        sbM.append(scanStatus);
        sbM.append(", returnableItemType=");
        sbM.append(returnableItemType);
        sbM.append(", serviceAreaId=");
        sbM.append(str7);
        sbM.append(", returnDeadline=");
        return G$$ExternalSyntheticOutline0.m(sbM, str8, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

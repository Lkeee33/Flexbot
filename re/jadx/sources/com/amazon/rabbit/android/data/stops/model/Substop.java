package com.amazon.rabbit.android.data.stops.model;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline3;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.ui.graphics.LinearGradient$$ExternalSyntheticOutline0;
import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda4;
import com.amazon.rabbit.android.data.ptrs.model.TRInstruction;
import com.amazon.rabbit.android.data.ptrs.model.TRPickupInstruction;
import com.amazon.rabbit.android.data.stops.ExecutionExceptionState;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import com.amazon.rabbit.itinerarycontract.tr.PromiseType;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectReason;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: Substop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bF\b\u0086\b\u0018\u00002\u00020\u0001BÇ\u0002\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0007\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\u001f\u001a\u00020 \u0012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010#\u001a\u00020 \u0012\u001c\b\u0002\u0010$\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0007\u0018\u00010%\u0012\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b*\u0010+J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0005HÆ\u0003J\u000f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\u000f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007HÆ\u0003J\u000f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007HÆ\u0003J\u000f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007HÆ\u0003J\t\u0010Y\u001a\u00020\u0014HÆ\u0003J\t\u0010Z\u001a\u00020\u0016HÆ\u0003J\t\u0010[\u001a\u00020\u0018HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0007HÆ\u0003J\u000f\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010a\u001a\u00020 HÆ\u0003J\u000f\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000f\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010d\u001a\u00020 HÆ\u0003J\u001d\u0010e\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0007\u0018\u00010%HÆ\u0003J\u0011\u0010f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010(HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jñ\u0002\u0010i\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00072\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\u001f\u001a\u00020 2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010#\u001a\u00020 2\u001c\b\u0002\u0010$\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0007\u0018\u00010%2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010j\u001a\u00020 2\b\u0010k\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010l\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010m\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010-R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b3\u00101R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b4\u00101R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007¢\u0006\b\n\u0000\u001a\u0004\b7\u00101R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007¢\u0006\b\n\u0000\u001a\u0004\b8\u00101R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\b\n\u0000\u001a\u0004\b9\u00101R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b@\u0010?R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\bA\u0010?R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010-R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0007¢\u0006\b\n\u0000\u001a\u0004\bC\u00101R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\bD\u00101R\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010ER\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\bF\u00101R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\bG\u00101R\u0011\u0010#\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\bH\u0010ER%\u0010$\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0007\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0019\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\bK\u00101R\u0013\u0010'\u001a\u0004\u0018\u00010(¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0013\u0010)\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u0010-¨\u0006n"}, d2 = {"Lcom/amazon/rabbit/android/data/stops/model/Substop;", "", "substopKey", "", "substopType", "Lcom/amazon/rabbit/android/data/stops/model/SubstopType;", "groupIds", "", "stopKey", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "lastActionTime", "Lorg/joda/time/DateTime;", "trInstructions", "Lcom/amazon/rabbit/android/data/ptrs/model/TRInstruction;", "trPickupInstructions", "Lcom/amazon/rabbit/android/data/ptrs/model/TRPickupInstruction;", "transportObjectReasons", "Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectReason;", "maxMinAge", "", "executionExceptionState", "Lcom/amazon/rabbit/android/data/stops/ExecutionExceptionState;", "location", "Lcom/amazon/rabbit/android/data/stops/model/Address;", "buildingAddress", "overrideDestinationAddress", "buildingKey", "promiseTypeList", "Lcom/amazon/rabbit/itinerarycontract/tr/PromiseType;", "taskConvertedTrIds", "isDivert", "", "destinationMarketplaceIds", "shipperIds", "requireInvoiceReconciliation", "trTags", "", "trExternalAccountIds", "buildingPlaceMetadata", "Lcom/amazon/rabbit/android/data/stops/model/BuildingPlaceMetadata;", "deliveryLocationId", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/data/stops/model/SubstopType;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lorg/joda/time/DateTime;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILcom/amazon/rabbit/android/data/stops/ExecutionExceptionState;Lcom/amazon/rabbit/android/data/stops/model/Address;Lcom/amazon/rabbit/android/data/stops/model/Address;Lcom/amazon/rabbit/android/data/stops/model/Address;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZLjava/util/List;Ljava/util/List;ZLjava/util/Map;Ljava/util/List;Lcom/amazon/rabbit/android/data/stops/model/BuildingPlaceMetadata;Ljava/lang/String;)V", "getSubstopKey", "()Ljava/lang/String;", "getSubstopType", "()Lcom/amazon/rabbit/android/data/stops/model/SubstopType;", "getGroupIds", "()Ljava/util/List;", "getStopKey", "getTrIds", "getScannableIds", "getLastActionTime", "()Lorg/joda/time/DateTime;", "getTrInstructions", "getTrPickupInstructions", "getTransportObjectReasons", "getMaxMinAge", "()I", "getExecutionExceptionState", "()Lcom/amazon/rabbit/android/data/stops/ExecutionExceptionState;", "getLocation", "()Lcom/amazon/rabbit/android/data/stops/model/Address;", "getBuildingAddress", "getOverrideDestinationAddress", "getBuildingKey", "getPromiseTypeList", "getTaskConvertedTrIds", "()Z", "getDestinationMarketplaceIds", "getShipperIds", "getRequireInvoiceReconciliation", "getTrTags", "()Ljava/util/Map;", "getTrExternalAccountIds", "getBuildingPlaceMetadata", "()Lcom/amazon/rabbit/android/data/stops/model/BuildingPlaceMetadata;", "getDeliveryLocationId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "equals", "other", "hashCode", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Substop {
    private final Address buildingAddress;
    private final String buildingKey;
    private final BuildingPlaceMetadata buildingPlaceMetadata;
    private final String deliveryLocationId;
    private final List<String> destinationMarketplaceIds;
    private final ExecutionExceptionState executionExceptionState;
    private final List<String> groupIds;
    private final boolean isDivert;
    private final DateTime lastActionTime;
    private final Address location;
    private final int maxMinAge;
    private final Address overrideDestinationAddress;
    private final List<PromiseType> promiseTypeList;
    private final boolean requireInvoiceReconciliation;
    private final List<String> scannableIds;
    private final List<String> shipperIds;
    private final String stopKey;
    private final String substopKey;
    private final SubstopType substopType;
    private final List<String> taskConvertedTrIds;
    private final List<String> trExternalAccountIds;
    private final List<String> trIds;
    private final List<TRInstruction> trInstructions;
    private final List<TRPickupInstruction> trPickupInstructions;
    private final Map<String, List<String>> trTags;
    private final List<TransportObjectReason> transportObjectReasons;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Substop(String substopKey, SubstopType substopType, List<String> groupIds, String stopKey, List<String> trIds, List<String> scannableIds, DateTime dateTime, List<? extends TRInstruction> trInstructions, List<? extends TRPickupInstruction> trPickupInstructions, List<? extends TransportObjectReason> transportObjectReasons, int i2, ExecutionExceptionState executionExceptionState, Address location, Address address, Address address2, String str, List<? extends PromiseType> promiseTypeList, List<String> taskConvertedTrIds, boolean z2, List<String> destinationMarketplaceIds, List<String> shipperIds) {
        this(substopKey, substopType, groupIds, stopKey, trIds, scannableIds, dateTime, trInstructions, trPickupInstructions, transportObjectReasons, i2, executionExceptionState, location, address, address2, str, promiseTypeList, taskConvertedTrIds, z2, destinationMarketplaceIds, shipperIds, false, null, null, null, null, 65011712, null);
        Intrinsics.checkNotNullParameter(substopKey, "substopKey");
        Intrinsics.checkNotNullParameter(substopType, "substopType");
        Intrinsics.checkNotNullParameter(groupIds, "groupIds");
        Intrinsics.checkNotNullParameter(stopKey, "stopKey");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(trInstructions, "trInstructions");
        Intrinsics.checkNotNullParameter(trPickupInstructions, "trPickupInstructions");
        Intrinsics.checkNotNullParameter(transportObjectReasons, "transportObjectReasons");
        Intrinsics.checkNotNullParameter(executionExceptionState, "executionExceptionState");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(promiseTypeList, "promiseTypeList");
        Intrinsics.checkNotNullParameter(taskConvertedTrIds, "taskConvertedTrIds");
        Intrinsics.checkNotNullParameter(destinationMarketplaceIds, "destinationMarketplaceIds");
        Intrinsics.checkNotNullParameter(shipperIds, "shipperIds");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Substop(String substopKey, SubstopType substopType, List<String> groupIds, String stopKey, List<String> trIds, List<String> scannableIds, DateTime dateTime, List<? extends TRInstruction> trInstructions, List<? extends TRPickupInstruction> trPickupInstructions, List<? extends TransportObjectReason> transportObjectReasons, int i2, ExecutionExceptionState executionExceptionState, Address location, Address address, Address address2, String str, List<? extends PromiseType> promiseTypeList, List<String> taskConvertedTrIds, boolean z2, List<String> destinationMarketplaceIds, List<String> shipperIds, boolean z3) {
        this(substopKey, substopType, groupIds, stopKey, trIds, scannableIds, dateTime, trInstructions, trPickupInstructions, transportObjectReasons, i2, executionExceptionState, location, address, address2, str, promiseTypeList, taskConvertedTrIds, z2, destinationMarketplaceIds, shipperIds, z3, null, null, null, null, 62914560, null);
        Intrinsics.checkNotNullParameter(substopKey, "substopKey");
        Intrinsics.checkNotNullParameter(substopType, "substopType");
        Intrinsics.checkNotNullParameter(groupIds, "groupIds");
        Intrinsics.checkNotNullParameter(stopKey, "stopKey");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(trInstructions, "trInstructions");
        Intrinsics.checkNotNullParameter(trPickupInstructions, "trPickupInstructions");
        Intrinsics.checkNotNullParameter(transportObjectReasons, "transportObjectReasons");
        Intrinsics.checkNotNullParameter(executionExceptionState, "executionExceptionState");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(promiseTypeList, "promiseTypeList");
        Intrinsics.checkNotNullParameter(taskConvertedTrIds, "taskConvertedTrIds");
        Intrinsics.checkNotNullParameter(destinationMarketplaceIds, "destinationMarketplaceIds");
        Intrinsics.checkNotNullParameter(shipperIds, "shipperIds");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Substop(String substopKey, SubstopType substopType, List<String> groupIds, String stopKey, List<String> trIds, List<String> scannableIds, DateTime dateTime, List<? extends TRInstruction> trInstructions, List<? extends TRPickupInstruction> trPickupInstructions, List<? extends TransportObjectReason> transportObjectReasons, int i2, ExecutionExceptionState executionExceptionState, Address location, Address address, Address address2, String str, List<? extends PromiseType> promiseTypeList, List<String> taskConvertedTrIds, boolean z2, List<String> destinationMarketplaceIds, List<String> shipperIds, boolean z3, Map<String, ? extends List<String>> map) {
        this(substopKey, substopType, groupIds, stopKey, trIds, scannableIds, dateTime, trInstructions, trPickupInstructions, transportObjectReasons, i2, executionExceptionState, location, address, address2, str, promiseTypeList, taskConvertedTrIds, z2, destinationMarketplaceIds, shipperIds, z3, map, null, null, null, GroupFlagsKt.UtilitySlotsMask, null);
        Intrinsics.checkNotNullParameter(substopKey, "substopKey");
        Intrinsics.checkNotNullParameter(substopType, "substopType");
        Intrinsics.checkNotNullParameter(groupIds, "groupIds");
        Intrinsics.checkNotNullParameter(stopKey, "stopKey");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(trInstructions, "trInstructions");
        Intrinsics.checkNotNullParameter(trPickupInstructions, "trPickupInstructions");
        Intrinsics.checkNotNullParameter(transportObjectReasons, "transportObjectReasons");
        Intrinsics.checkNotNullParameter(executionExceptionState, "executionExceptionState");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(promiseTypeList, "promiseTypeList");
        Intrinsics.checkNotNullParameter(taskConvertedTrIds, "taskConvertedTrIds");
        Intrinsics.checkNotNullParameter(destinationMarketplaceIds, "destinationMarketplaceIds");
        Intrinsics.checkNotNullParameter(shipperIds, "shipperIds");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Substop(String substopKey, SubstopType substopType, List<String> groupIds, String stopKey, List<String> trIds, List<String> scannableIds, DateTime dateTime, List<? extends TRInstruction> trInstructions, List<? extends TRPickupInstruction> trPickupInstructions, List<? extends TransportObjectReason> transportObjectReasons, int i2, ExecutionExceptionState executionExceptionState, Address location, Address address, Address address2, String str, List<? extends PromiseType> promiseTypeList, List<String> taskConvertedTrIds, boolean z2, List<String> destinationMarketplaceIds, List<String> shipperIds, boolean z3, Map<String, ? extends List<String>> map, List<String> list) {
        this(substopKey, substopType, groupIds, stopKey, trIds, scannableIds, dateTime, trInstructions, trPickupInstructions, transportObjectReasons, i2, executionExceptionState, location, address, address2, str, promiseTypeList, taskConvertedTrIds, z2, destinationMarketplaceIds, shipperIds, z3, map, list, null, null, 50331648, null);
        Intrinsics.checkNotNullParameter(substopKey, "substopKey");
        Intrinsics.checkNotNullParameter(substopType, "substopType");
        Intrinsics.checkNotNullParameter(groupIds, "groupIds");
        Intrinsics.checkNotNullParameter(stopKey, "stopKey");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(trInstructions, "trInstructions");
        Intrinsics.checkNotNullParameter(trPickupInstructions, "trPickupInstructions");
        Intrinsics.checkNotNullParameter(transportObjectReasons, "transportObjectReasons");
        Intrinsics.checkNotNullParameter(executionExceptionState, "executionExceptionState");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(promiseTypeList, "promiseTypeList");
        Intrinsics.checkNotNullParameter(taskConvertedTrIds, "taskConvertedTrIds");
        Intrinsics.checkNotNullParameter(destinationMarketplaceIds, "destinationMarketplaceIds");
        Intrinsics.checkNotNullParameter(shipperIds, "shipperIds");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Substop(String substopKey, SubstopType substopType, List<String> groupIds, String stopKey, List<String> trIds, List<String> scannableIds, DateTime dateTime, List<? extends TRInstruction> trInstructions, List<? extends TRPickupInstruction> trPickupInstructions, List<? extends TransportObjectReason> transportObjectReasons, int i2, ExecutionExceptionState executionExceptionState, Address location, Address address, Address address2, String str, List<? extends PromiseType> promiseTypeList, List<String> taskConvertedTrIds, boolean z2, List<String> destinationMarketplaceIds, List<String> shipperIds, boolean z3, Map<String, ? extends List<String>> map, List<String> list, BuildingPlaceMetadata buildingPlaceMetadata) {
        this(substopKey, substopType, groupIds, stopKey, trIds, scannableIds, dateTime, trInstructions, trPickupInstructions, transportObjectReasons, i2, executionExceptionState, location, address, address2, str, promiseTypeList, taskConvertedTrIds, z2, destinationMarketplaceIds, shipperIds, z3, map, list, buildingPlaceMetadata, null, GroupFlagsKt.HasAuxSlotFlag, null);
        Intrinsics.checkNotNullParameter(substopKey, "substopKey");
        Intrinsics.checkNotNullParameter(substopType, "substopType");
        Intrinsics.checkNotNullParameter(groupIds, "groupIds");
        Intrinsics.checkNotNullParameter(stopKey, "stopKey");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(trInstructions, "trInstructions");
        Intrinsics.checkNotNullParameter(trPickupInstructions, "trPickupInstructions");
        Intrinsics.checkNotNullParameter(transportObjectReasons, "transportObjectReasons");
        Intrinsics.checkNotNullParameter(executionExceptionState, "executionExceptionState");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(promiseTypeList, "promiseTypeList");
        Intrinsics.checkNotNullParameter(taskConvertedTrIds, "taskConvertedTrIds");
        Intrinsics.checkNotNullParameter(destinationMarketplaceIds, "destinationMarketplaceIds");
        Intrinsics.checkNotNullParameter(shipperIds, "shipperIds");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Substop(String substopKey, SubstopType substopType, List<String> groupIds, String stopKey, List<String> trIds, List<String> scannableIds, DateTime dateTime, List<? extends TRInstruction> trInstructions, List<? extends TRPickupInstruction> trPickupInstructions, List<? extends TransportObjectReason> transportObjectReasons, int i2, ExecutionExceptionState executionExceptionState, Address location, Address address, Address address2, String str, List<? extends PromiseType> promiseTypeList, List<String> taskConvertedTrIds, boolean z2, List<String> destinationMarketplaceIds, List<String> shipperIds, boolean z3, Map<String, ? extends List<String>> map, List<String> list, BuildingPlaceMetadata buildingPlaceMetadata, String str2) {
        Intrinsics.checkNotNullParameter(substopKey, "substopKey");
        Intrinsics.checkNotNullParameter(substopType, "substopType");
        Intrinsics.checkNotNullParameter(groupIds, "groupIds");
        Intrinsics.checkNotNullParameter(stopKey, "stopKey");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(trInstructions, "trInstructions");
        Intrinsics.checkNotNullParameter(trPickupInstructions, "trPickupInstructions");
        Intrinsics.checkNotNullParameter(transportObjectReasons, "transportObjectReasons");
        Intrinsics.checkNotNullParameter(executionExceptionState, "executionExceptionState");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(promiseTypeList, "promiseTypeList");
        Intrinsics.checkNotNullParameter(taskConvertedTrIds, "taskConvertedTrIds");
        Intrinsics.checkNotNullParameter(destinationMarketplaceIds, "destinationMarketplaceIds");
        Intrinsics.checkNotNullParameter(shipperIds, "shipperIds");
        this.substopKey = substopKey;
        this.substopType = substopType;
        this.groupIds = groupIds;
        this.stopKey = stopKey;
        this.trIds = trIds;
        this.scannableIds = scannableIds;
        this.lastActionTime = dateTime;
        this.trInstructions = trInstructions;
        this.trPickupInstructions = trPickupInstructions;
        this.transportObjectReasons = transportObjectReasons;
        this.maxMinAge = i2;
        this.executionExceptionState = executionExceptionState;
        this.location = location;
        this.buildingAddress = address;
        this.overrideDestinationAddress = address2;
        this.buildingKey = str;
        this.promiseTypeList = promiseTypeList;
        this.taskConvertedTrIds = taskConvertedTrIds;
        this.isDivert = z2;
        this.destinationMarketplaceIds = destinationMarketplaceIds;
        this.shipperIds = shipperIds;
        this.requireInvoiceReconciliation = z3;
        this.trTags = map;
        this.trExternalAccountIds = list;
        this.buildingPlaceMetadata = buildingPlaceMetadata;
        this.deliveryLocationId = str2;
    }

    public /* synthetic */ Substop(String str, SubstopType substopType, List list, String str2, List list2, List list3, DateTime dateTime, List list4, List list5, List list6, int i2, ExecutionExceptionState executionExceptionState, Address address, Address address2, Address address3, String str3, List list7, List list8, boolean z2, List list9, List list10, boolean z3, Map map, List list11, BuildingPlaceMetadata buildingPlaceMetadata, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, substopType, list, str2, list2, list3, dateTime, list4, list5, list6, i2, executionExceptionState, address, address2, address3, str3, list7, list8, z2, list9, list10, (i3 & 2097152) != 0 ? false : z3, (i3 & 4194304) != 0 ? null : map, (i3 & 8388608) != 0 ? null : list11, (i3 & 16777216) != 0 ? null : buildingPlaceMetadata, (i3 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? null : str4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Substop copy$default(Substop substop, String str, SubstopType substopType, List list, String str2, List list2, List list3, DateTime dateTime, List list4, List list5, List list6, int i2, ExecutionExceptionState executionExceptionState, Address address, Address address2, Address address3, String str3, List list7, List list8, boolean z2, List list9, List list10, boolean z3, Map map, List list11, BuildingPlaceMetadata buildingPlaceMetadata, String str4, int i3, Object obj) {
        String str5;
        BuildingPlaceMetadata buildingPlaceMetadata2;
        String str6 = (i3 & 1) != 0 ? substop.substopKey : str;
        SubstopType substopType2 = (i3 & 2) != 0 ? substop.substopType : substopType;
        List list12 = (i3 & 4) != 0 ? substop.groupIds : list;
        String str7 = (i3 & 8) != 0 ? substop.stopKey : str2;
        List list13 = (i3 & 16) != 0 ? substop.trIds : list2;
        List list14 = (i3 & 32) != 0 ? substop.scannableIds : list3;
        DateTime dateTime2 = (i3 & 64) != 0 ? substop.lastActionTime : dateTime;
        List list15 = (i3 & 128) != 0 ? substop.trInstructions : list4;
        List list16 = (i3 & 256) != 0 ? substop.trPickupInstructions : list5;
        List list17 = (i3 & 512) != 0 ? substop.transportObjectReasons : list6;
        int i4 = (i3 & 1024) != 0 ? substop.maxMinAge : i2;
        ExecutionExceptionState executionExceptionState2 = (i3 & 2048) != 0 ? substop.executionExceptionState : executionExceptionState;
        Address address4 = (i3 & 4096) != 0 ? substop.location : address;
        Address address5 = (i3 & 8192) != 0 ? substop.buildingAddress : address2;
        String str8 = str6;
        Address address6 = (i3 & 16384) != 0 ? substop.overrideDestinationAddress : address3;
        String str9 = (i3 & 32768) != 0 ? substop.buildingKey : str3;
        List list18 = (i3 & 65536) != 0 ? substop.promiseTypeList : list7;
        List list19 = (i3 & 131072) != 0 ? substop.taskConvertedTrIds : list8;
        boolean z4 = (i3 & 262144) != 0 ? substop.isDivert : z2;
        List list20 = (i3 & 524288) != 0 ? substop.destinationMarketplaceIds : list9;
        List list21 = (i3 & 1048576) != 0 ? substop.shipperIds : list10;
        boolean z5 = (i3 & 2097152) != 0 ? substop.requireInvoiceReconciliation : z3;
        Map map2 = (i3 & 4194304) != 0 ? substop.trTags : map;
        List list22 = (i3 & 8388608) != 0 ? substop.trExternalAccountIds : list11;
        BuildingPlaceMetadata buildingPlaceMetadata3 = (i3 & 16777216) != 0 ? substop.buildingPlaceMetadata : buildingPlaceMetadata;
        if ((i3 & GroupFlagsKt.HasAuxSlotFlag) != 0) {
            buildingPlaceMetadata2 = buildingPlaceMetadata3;
            str5 = substop.deliveryLocationId;
        } else {
            str5 = str4;
            buildingPlaceMetadata2 = buildingPlaceMetadata3;
        }
        return substop.copy(str8, substopType2, list12, str7, list13, list14, dateTime2, list15, list16, list17, i4, executionExceptionState2, address4, address5, address6, str9, list18, list19, z4, list20, list21, z5, map2, list22, buildingPlaceMetadata2, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubstopKey() {
        return this.substopKey;
    }

    public final List<TransportObjectReason> component10() {
        return this.transportObjectReasons;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getMaxMinAge() {
        return this.maxMinAge;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final ExecutionExceptionState getExecutionExceptionState() {
        return this.executionExceptionState;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Address getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Address getBuildingAddress() {
        return this.buildingAddress;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Address getOverrideDestinationAddress() {
        return this.overrideDestinationAddress;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getBuildingKey() {
        return this.buildingKey;
    }

    public final List<PromiseType> component17() {
        return this.promiseTypeList;
    }

    public final List<String> component18() {
        return this.taskConvertedTrIds;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getIsDivert() {
        return this.isDivert;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SubstopType getSubstopType() {
        return this.substopType;
    }

    public final List<String> component20() {
        return this.destinationMarketplaceIds;
    }

    public final List<String> component21() {
        return this.shipperIds;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getRequireInvoiceReconciliation() {
        return this.requireInvoiceReconciliation;
    }

    public final Map<String, List<String>> component23() {
        return this.trTags;
    }

    public final List<String> component24() {
        return this.trExternalAccountIds;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final BuildingPlaceMetadata getBuildingPlaceMetadata() {
        return this.buildingPlaceMetadata;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getDeliveryLocationId() {
        return this.deliveryLocationId;
    }

    public final List<String> component3() {
        return this.groupIds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStopKey() {
        return this.stopKey;
    }

    public final List<String> component5() {
        return this.trIds;
    }

    public final List<String> component6() {
        return this.scannableIds;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final DateTime getLastActionTime() {
        return this.lastActionTime;
    }

    public final List<TRInstruction> component8() {
        return this.trInstructions;
    }

    public final List<TRPickupInstruction> component9() {
        return this.trPickupInstructions;
    }

    public final Substop copy(String substopKey, SubstopType substopType, List<String> groupIds, String stopKey, List<String> trIds, List<String> scannableIds, DateTime lastActionTime, List<? extends TRInstruction> trInstructions, List<? extends TRPickupInstruction> trPickupInstructions, List<? extends TransportObjectReason> transportObjectReasons, int maxMinAge, ExecutionExceptionState executionExceptionState, Address location, Address buildingAddress, Address overrideDestinationAddress, String buildingKey, List<? extends PromiseType> promiseTypeList, List<String> taskConvertedTrIds, boolean isDivert, List<String> destinationMarketplaceIds, List<String> shipperIds, boolean requireInvoiceReconciliation, Map<String, ? extends List<String>> trTags, List<String> trExternalAccountIds, BuildingPlaceMetadata buildingPlaceMetadata, String deliveryLocationId) {
        Intrinsics.checkNotNullParameter(substopKey, "substopKey");
        Intrinsics.checkNotNullParameter(substopType, "substopType");
        Intrinsics.checkNotNullParameter(groupIds, "groupIds");
        Intrinsics.checkNotNullParameter(stopKey, "stopKey");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(trInstructions, "trInstructions");
        Intrinsics.checkNotNullParameter(trPickupInstructions, "trPickupInstructions");
        Intrinsics.checkNotNullParameter(transportObjectReasons, "transportObjectReasons");
        Intrinsics.checkNotNullParameter(executionExceptionState, "executionExceptionState");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(promiseTypeList, "promiseTypeList");
        Intrinsics.checkNotNullParameter(taskConvertedTrIds, "taskConvertedTrIds");
        Intrinsics.checkNotNullParameter(destinationMarketplaceIds, "destinationMarketplaceIds");
        Intrinsics.checkNotNullParameter(shipperIds, "shipperIds");
        return new Substop(substopKey, substopType, groupIds, stopKey, trIds, scannableIds, lastActionTime, trInstructions, trPickupInstructions, transportObjectReasons, maxMinAge, executionExceptionState, location, buildingAddress, overrideDestinationAddress, buildingKey, promiseTypeList, taskConvertedTrIds, isDivert, destinationMarketplaceIds, shipperIds, requireInvoiceReconciliation, trTags, trExternalAccountIds, buildingPlaceMetadata, deliveryLocationId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Substop)) {
            return false;
        }
        Substop substop = (Substop) other;
        return Intrinsics.areEqual(this.substopKey, substop.substopKey) && this.substopType == substop.substopType && Intrinsics.areEqual(this.groupIds, substop.groupIds) && Intrinsics.areEqual(this.stopKey, substop.stopKey) && Intrinsics.areEqual(this.trIds, substop.trIds) && Intrinsics.areEqual(this.scannableIds, substop.scannableIds) && Intrinsics.areEqual(this.lastActionTime, substop.lastActionTime) && Intrinsics.areEqual(this.trInstructions, substop.trInstructions) && Intrinsics.areEqual(this.trPickupInstructions, substop.trPickupInstructions) && Intrinsics.areEqual(this.transportObjectReasons, substop.transportObjectReasons) && this.maxMinAge == substop.maxMinAge && this.executionExceptionState == substop.executionExceptionState && Intrinsics.areEqual(this.location, substop.location) && Intrinsics.areEqual(this.buildingAddress, substop.buildingAddress) && Intrinsics.areEqual(this.overrideDestinationAddress, substop.overrideDestinationAddress) && Intrinsics.areEqual(this.buildingKey, substop.buildingKey) && Intrinsics.areEqual(this.promiseTypeList, substop.promiseTypeList) && Intrinsics.areEqual(this.taskConvertedTrIds, substop.taskConvertedTrIds) && this.isDivert == substop.isDivert && Intrinsics.areEqual(this.destinationMarketplaceIds, substop.destinationMarketplaceIds) && Intrinsics.areEqual(this.shipperIds, substop.shipperIds) && this.requireInvoiceReconciliation == substop.requireInvoiceReconciliation && Intrinsics.areEqual(this.trTags, substop.trTags) && Intrinsics.areEqual(this.trExternalAccountIds, substop.trExternalAccountIds) && Intrinsics.areEqual(this.buildingPlaceMetadata, substop.buildingPlaceMetadata) && Intrinsics.areEqual(this.deliveryLocationId, substop.deliveryLocationId);
    }

    public final Address getBuildingAddress() {
        return this.buildingAddress;
    }

    public final String getBuildingKey() {
        return this.buildingKey;
    }

    public final BuildingPlaceMetadata getBuildingPlaceMetadata() {
        return this.buildingPlaceMetadata;
    }

    public final String getDeliveryLocationId() {
        return this.deliveryLocationId;
    }

    public final List<String> getDestinationMarketplaceIds() {
        return this.destinationMarketplaceIds;
    }

    public final ExecutionExceptionState getExecutionExceptionState() {
        return this.executionExceptionState;
    }

    public final List<String> getGroupIds() {
        return this.groupIds;
    }

    public final DateTime getLastActionTime() {
        return this.lastActionTime;
    }

    public final Address getLocation() {
        return this.location;
    }

    public final int getMaxMinAge() {
        return this.maxMinAge;
    }

    public final Address getOverrideDestinationAddress() {
        return this.overrideDestinationAddress;
    }

    public final List<PromiseType> getPromiseTypeList() {
        return this.promiseTypeList;
    }

    public final boolean getRequireInvoiceReconciliation() {
        return this.requireInvoiceReconciliation;
    }

    public final List<String> getScannableIds() {
        return this.scannableIds;
    }

    public final List<String> getShipperIds() {
        return this.shipperIds;
    }

    public final String getStopKey() {
        return this.stopKey;
    }

    public final String getSubstopKey() {
        return this.substopKey;
    }

    public final SubstopType getSubstopType() {
        return this.substopType;
    }

    public final List<String> getTaskConvertedTrIds() {
        return this.taskConvertedTrIds;
    }

    public final List<String> getTrExternalAccountIds() {
        return this.trExternalAccountIds;
    }

    public final List<String> getTrIds() {
        return this.trIds;
    }

    public final List<TRInstruction> getTrInstructions() {
        return this.trInstructions;
    }

    public final List<TRPickupInstruction> getTrPickupInstructions() {
        return this.trPickupInstructions;
    }

    public final Map<String, List<String>> getTrTags() {
        return this.trTags;
    }

    public final List<TransportObjectReason> getTransportObjectReasons() {
        return this.transportObjectReasons;
    }

    public int hashCode() {
        int iM = B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((this.substopType.hashCode() + (this.substopKey.hashCode() * 31)) * 31, 31, this.groupIds), 31, this.stopKey), 31, this.trIds), 31, this.scannableIds);
        DateTime dateTime = this.lastActionTime;
        int iHashCode = (this.location.hashCode() + ((this.executionExceptionState.hashCode() + F$$ExternalSyntheticOutline0.m(this.maxMinAge, B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((iM + (dateTime == null ? 0 : dateTime.hashCode())) * 31, 31, this.trInstructions), 31, this.trPickupInstructions), 31, this.transportObjectReasons), 31)) * 31)) * 31;
        Address address = this.buildingAddress;
        int iHashCode2 = (iHashCode + (address == null ? 0 : address.hashCode())) * 31;
        Address address2 = this.overrideDestinationAddress;
        int iHashCode3 = (iHashCode2 + (address2 == null ? 0 : address2.hashCode())) * 31;
        String str = this.buildingKey;
        int iM2 = J$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31, 31, this.promiseTypeList), 31, this.taskConvertedTrIds), 31, this.isDivert), 31, this.destinationMarketplaceIds), 31, this.shipperIds), 31, this.requireInvoiceReconciliation);
        Map<String, List<String>> map = this.trTags;
        int iHashCode4 = (iM2 + (map == null ? 0 : map.hashCode())) * 31;
        List<String> list = this.trExternalAccountIds;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        BuildingPlaceMetadata buildingPlaceMetadata = this.buildingPlaceMetadata;
        int iHashCode6 = (iHashCode5 + (buildingPlaceMetadata == null ? 0 : buildingPlaceMetadata.hashCode())) * 31;
        String str2 = this.deliveryLocationId;
        return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isDivert() {
        return this.isDivert;
    }

    public String toString() {
        String str = this.substopKey;
        SubstopType substopType = this.substopType;
        List<String> list = this.groupIds;
        String str2 = this.stopKey;
        List<String> list2 = this.trIds;
        List<String> list3 = this.scannableIds;
        DateTime dateTime = this.lastActionTime;
        List<TRInstruction> list4 = this.trInstructions;
        List<TRPickupInstruction> list5 = this.trPickupInstructions;
        List<TransportObjectReason> list6 = this.transportObjectReasons;
        int i2 = this.maxMinAge;
        ExecutionExceptionState executionExceptionState = this.executionExceptionState;
        Address address = this.location;
        Address address2 = this.buildingAddress;
        Address address3 = this.overrideDestinationAddress;
        String str3 = this.buildingKey;
        List<PromiseType> list7 = this.promiseTypeList;
        List<String> list8 = this.taskConvertedTrIds;
        boolean z2 = this.isDivert;
        List<String> list9 = this.destinationMarketplaceIds;
        List<String> list10 = this.shipperIds;
        boolean z3 = this.requireInvoiceReconciliation;
        Map<String, List<String>> map = this.trTags;
        List<String> list11 = this.trExternalAccountIds;
        BuildingPlaceMetadata buildingPlaceMetadata = this.buildingPlaceMetadata;
        String str4 = this.deliveryLocationId;
        StringBuilder sb = new StringBuilder("Substop(substopKey=");
        sb.append(str);
        sb.append(", substopType=");
        sb.append(substopType);
        sb.append(", groupIds=");
        LinearGradient$$ExternalSyntheticOutline0.m(", stopKey=", str2, ", trIds=", sb, list);
        IonBufferConfiguration$Builder$$ExternalSyntheticLambda4.m(sb, list2, ", scannableIds=", list3, ", lastActionTime=");
        sb.append(dateTime);
        sb.append(", trInstructions=");
        sb.append(list4);
        sb.append(", trPickupInstructions=");
        IonBufferConfiguration$Builder$$ExternalSyntheticLambda4.m(sb, list5, ", transportObjectReasons=", list6, ", maxMinAge=");
        sb.append(i2);
        sb.append(", executionExceptionState=");
        sb.append(executionExceptionState);
        sb.append(", location=");
        sb.append(address);
        sb.append(", buildingAddress=");
        sb.append(address2);
        sb.append(", overrideDestinationAddress=");
        sb.append(address3);
        sb.append(", buildingKey=");
        sb.append(str3);
        sb.append(", promiseTypeList=");
        IonBufferConfiguration$Builder$$ExternalSyntheticLambda4.m(sb, list7, ", taskConvertedTrIds=", list8, ", isDivert=");
        sb.append(z2);
        sb.append(", destinationMarketplaceIds=");
        sb.append(list9);
        sb.append(", shipperIds=");
        F$$ExternalSyntheticOutline3.m(sb, list10, ", requireInvoiceReconciliation=", z3, ", trTags=");
        sb.append(map);
        sb.append(", trExternalAccountIds=");
        sb.append(list11);
        sb.append(", buildingPlaceMetadata=");
        sb.append(buildingPlaceMetadata);
        sb.append(", deliveryLocationId=");
        sb.append(str4);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

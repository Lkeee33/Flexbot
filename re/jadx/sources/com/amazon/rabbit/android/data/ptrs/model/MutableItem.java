package com.amazon.rabbit.android.data.ptrs.model;

import androidx.core.app.FrameMetricsAggregator;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.lux.instrumentation.event.GlanceViewTracker;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.visualnav.internal.ui.RoutingFragmentV2$$ExternalSyntheticLambda0;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import e.w0$$ExternalSyntheticLambda1;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: MutableItem.kt */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0002ABBQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010Bs\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u000f\u0010\u0015J\u0016\u0010'\u001a\u00020(2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010)\u001a\u00020\u0000H\u0016J\n\u0010*\u001a\u00020\u0012H\u0096\u0080\u0004J\u0014\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.H\u0096\u0082\u0004J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\tHÆ\u0003J\t\u00105\u001a\u00020\u000bHÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u000eHÆ\u0003Je\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\n\u00109\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010:\u001a\u00020(2\u0006\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?H\u0001¢\u0006\u0002\b@R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u001a\u0010\b\u001a\u00020\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\n\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0014\u0010\f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006C"}, d2 = {"Lcom/amazon/rabbit/android/data/ptrs/model/MutableItem;", "Lcom/amazon/rabbit/android/data/ptrs/model/Item;", GlanceViewTracker.JSON_KEY_ITEM_ID, "", "externalItemId", HandleDeliveryExceptionTask.KEY_TRANSPORT_REQUEST_ID, "scannableId", MetricsConstants.DESCRIPTION, "itemStatusCode", "Lcom/amazon/rabbit/android/data/ptrs/model/ItemStatusCode;", "itemReasonCode", "Lcom/amazon/rabbit/android/data/ptrs/model/ItemReasonCode;", ExtendedNewsfeedRow.IMAGE_URL, "itemPrice", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/data/ptrs/model/ItemStatusCode;Lcom/amazon/rabbit/android/data/ptrs/model/ItemReasonCode;Ljava/lang/String;D)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/data/ptrs/model/ItemStatusCode;Lcom/amazon/rabbit/android/data/ptrs/model/ItemReasonCode;Ljava/lang/String;DLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getItemId", "()Ljava/lang/String;", "getExternalItemId", "getTransportRequestId", "getScannableId", "getDescription", "getItemStatusCode", "()Lcom/amazon/rabbit/android/data/ptrs/model/ItemStatusCode;", "setItemStatusCode", "(Lcom/amazon/rabbit/android/data/ptrs/model/ItemStatusCode;)V", "getItemReasonCode", "()Lcom/amazon/rabbit/android/data/ptrs/model/ItemReasonCode;", "setItemReasonCode", "(Lcom/amazon/rabbit/android/data/ptrs/model/ItemReasonCode;)V", "getImageURL", "getItemPrice", "()D", "setItemStatus", "", "toMutableItem", "hashCode", "equals", "", "other", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "toString", "write$Self", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$itinerary_models_public_release", "$serializer", "Companion", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class MutableItem implements Item {
    private static final Lazy<KSerializer<Object>>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String description;
    private final String externalItemId;
    private final String imageURL;
    private final String itemId;
    private final double itemPrice;
    private ItemReasonCode itemReasonCode;
    private ItemStatusCode itemStatusCode;
    private final String scannableId;
    private final String transportRequestId;

    /* JADX INFO: compiled from: MutableItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/data/ptrs/model/MutableItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/rabbit/android/data/ptrs/model/MutableItem;", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<MutableItem> serializer() {
            return MutableItem$$serializer.INSTANCE;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new RoutingFragmentV2$$ExternalSyntheticLambda0(4)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new w0$$ExternalSyntheticLambda1(9)), null, null};
    }

    public /* synthetic */ MutableItem(int i2, String str, String str2, String str3, String str4, String str5, ItemStatusCode itemStatusCode, ItemReasonCode itemReasonCode, String str6, double d2, SerializationConstructorMarker serializationConstructorMarker) {
        if (511 != (i2 & FrameMetricsAggregator.EVERY_DURATION)) {
            PluginExceptionsKt.throwMissingFieldException(i2, FrameMetricsAggregator.EVERY_DURATION, MutableItem$$serializer.INSTANCE.getDescriptor());
        }
        this.itemId = str;
        this.externalItemId = str2;
        this.transportRequestId = str3;
        this.scannableId = str4;
        this.description = str5;
        this.itemStatusCode = itemStatusCode;
        this.itemReasonCode = itemReasonCode;
        this.imageURL = str6;
        this.itemPrice = d2;
    }

    public MutableItem(String itemId, String externalItemId, String transportRequestId, String str, String description, ItemStatusCode itemStatusCode, ItemReasonCode itemReasonCode, String imageURL, double d2) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(externalItemId, "externalItemId");
        Intrinsics.checkNotNullParameter(transportRequestId, "transportRequestId");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(itemStatusCode, "itemStatusCode");
        Intrinsics.checkNotNullParameter(itemReasonCode, "itemReasonCode");
        Intrinsics.checkNotNullParameter(imageURL, "imageURL");
        this.itemId = itemId;
        this.externalItemId = externalItemId;
        this.transportRequestId = transportRequestId;
        this.scannableId = str;
        this.description = description;
        this.itemStatusCode = itemStatusCode;
        this.itemReasonCode = itemReasonCode;
        this.imageURL = imageURL;
        this.itemPrice = d2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return ItemStatusCode.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return ItemReasonCode.INSTANCE.serializer();
    }

    public static /* synthetic */ MutableItem copy$default(MutableItem mutableItem, String str, String str2, String str3, String str4, String str5, ItemStatusCode itemStatusCode, ItemReasonCode itemReasonCode, String str6, double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mutableItem.itemId;
        }
        if ((i2 & 2) != 0) {
            str2 = mutableItem.externalItemId;
        }
        if ((i2 & 4) != 0) {
            str3 = mutableItem.transportRequestId;
        }
        if ((i2 & 8) != 0) {
            str4 = mutableItem.scannableId;
        }
        if ((i2 & 16) != 0) {
            str5 = mutableItem.description;
        }
        if ((i2 & 32) != 0) {
            itemStatusCode = mutableItem.itemStatusCode;
        }
        if ((i2 & 64) != 0) {
            itemReasonCode = mutableItem.itemReasonCode;
        }
        if ((i2 & 128) != 0) {
            str6 = mutableItem.imageURL;
        }
        if ((i2 & 256) != 0) {
            d2 = mutableItem.itemPrice;
        }
        double d3 = d2;
        ItemReasonCode itemReasonCode2 = itemReasonCode;
        String str7 = str6;
        String str8 = str5;
        ItemStatusCode itemStatusCode2 = itemStatusCode;
        return mutableItem.copy(str, str2, str3, str4, str8, itemStatusCode2, itemReasonCode2, str7, d3);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$itinerary_models_public_release(MutableItem self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.getItemId());
        output.encodeStringElement(serialDesc, 1, self.getExternalItemId());
        output.encodeStringElement(serialDesc, 2, self.getTransportRequestId());
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.getScannableId());
        output.encodeStringElement(serialDesc, 4, self.getDescription());
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.getItemStatusCode());
        output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.getItemReasonCode());
        output.encodeStringElement(serialDesc, 7, self.getImageURL());
        output.encodeDoubleElement(serialDesc, 8, self.getItemPrice());
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExternalItemId() {
        return this.externalItemId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTransportRequestId() {
        return this.transportRequestId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ItemStatusCode getItemStatusCode() {
        return this.itemStatusCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ItemReasonCode getItemReasonCode() {
        return this.itemReasonCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getImageURL() {
        return this.imageURL;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getItemPrice() {
        return this.itemPrice;
    }

    public final MutableItem copy(String itemId, String externalItemId, String transportRequestId, String scannableId, String description, ItemStatusCode itemStatusCode, ItemReasonCode itemReasonCode, String imageURL, double itemPrice) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(externalItemId, "externalItemId");
        Intrinsics.checkNotNullParameter(transportRequestId, "transportRequestId");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(itemStatusCode, "itemStatusCode");
        Intrinsics.checkNotNullParameter(itemReasonCode, "itemReasonCode");
        Intrinsics.checkNotNullParameter(imageURL, "imageURL");
        return new MutableItem(itemId, externalItemId, transportRequestId, scannableId, description, itemStatusCode, itemReasonCode, imageURL, itemPrice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof MutableItem) {
            MutableItem mutableItem = (MutableItem) other;
            if (Intrinsics.areEqual(getItemId(), mutableItem.getItemId()) && Intrinsics.areEqual(getTransportRequestId(), mutableItem.getTransportRequestId())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.amazon.rabbit.android.data.ptrs.model.Item
    public String getDescription() {
        return this.description;
    }

    @Override // com.amazon.rabbit.android.data.ptrs.model.Item
    public String getExternalItemId() {
        return this.externalItemId;
    }

    @Override // com.amazon.rabbit.android.data.ptrs.model.Item
    public String getImageURL() {
        return this.imageURL;
    }

    @Override // com.amazon.rabbit.android.data.ptrs.model.Item
    public String getItemId() {
        return this.itemId;
    }

    @Override // com.amazon.rabbit.android.data.ptrs.model.Item
    public double getItemPrice() {
        return this.itemPrice;
    }

    @Override // com.amazon.rabbit.android.data.ptrs.model.Item
    public ItemReasonCode getItemReasonCode() {
        return this.itemReasonCode;
    }

    @Override // com.amazon.rabbit.android.data.ptrs.model.Item
    public ItemStatusCode getItemStatusCode() {
        return this.itemStatusCode;
    }

    @Override // com.amazon.rabbit.android.data.ptrs.model.Item
    public String getScannableId() {
        return this.scannableId;
    }

    @Override // com.amazon.rabbit.android.data.ptrs.model.Item
    public String getTransportRequestId() {
        return this.transportRequestId;
    }

    public int hashCode() {
        return getTransportRequestId().hashCode() + (getItemId().hashCode() * 31);
    }

    public void setItemReasonCode(ItemReasonCode itemReasonCode) {
        Intrinsics.checkNotNullParameter(itemReasonCode, "<set-?>");
        this.itemReasonCode = itemReasonCode;
    }

    public final void setItemStatus(ItemStatusCode itemStatusCode, ItemReasonCode itemReasonCode) {
        Intrinsics.checkNotNullParameter(itemStatusCode, "itemStatusCode");
        Intrinsics.checkNotNullParameter(itemReasonCode, "itemReasonCode");
        setItemStatusCode(itemStatusCode);
        setItemReasonCode(itemReasonCode);
    }

    public void setItemStatusCode(ItemStatusCode itemStatusCode) {
        Intrinsics.checkNotNullParameter(itemStatusCode, "<set-?>");
        this.itemStatusCode = itemStatusCode;
    }

    @Override // com.amazon.rabbit.android.data.ptrs.model.Item
    public MutableItem toMutableItem() {
        return copy$default(this, null, null, null, null, null, null, null, null, 0.0d, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public String toString() {
        String str = this.itemId;
        String str2 = this.externalItemId;
        String str3 = this.transportRequestId;
        String str4 = this.scannableId;
        String str5 = this.description;
        ItemStatusCode itemStatusCode = this.itemStatusCode;
        ItemReasonCode itemReasonCode = this.itemReasonCode;
        String str6 = this.imageURL;
        double d2 = this.itemPrice;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("MutableItem(itemId=", str, ", externalItemId=", str2, ", transportRequestId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", scannableId=", str4, ", description=");
        sbM.append(str5);
        sbM.append(", itemStatusCode=");
        sbM.append(itemStatusCode);
        sbM.append(", itemReasonCode=");
        sbM.append(itemReasonCode);
        sbM.append(", imageURL=");
        sbM.append(str6);
        sbM.append(", itemPrice=");
        return zzbe$$ExternalSyntheticOutline0.m(sbM, d2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

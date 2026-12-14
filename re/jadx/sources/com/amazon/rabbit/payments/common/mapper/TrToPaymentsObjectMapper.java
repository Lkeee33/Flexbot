package com.amazon.rabbit.payments.common.mapper;

import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import com.amazon.rabbit.android.data.ptrs.model.Item;
import com.amazon.rabbit.android.data.ptrs.model.ItemReasonCode;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectState;
import com.amazon.rabbit.payments.common.model.charges.BuyBackCharge;
import com.amazon.rabbit.payments.common.model.charges.CODCharge;
import com.amazon.rabbit.payments.common.model.charges.ChargeType;
import com.amazon.rabbit.payments.common.model.charges.DeliveryCharge;
import com.amazon.rabbit.payments.common.model.charges.PaymentsObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrToPaymentsObjectMapper.kt */
/* JADX INFO: loaded from: classes16.dex */
@Singleton
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0007J\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0014¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/payments/common/mapper/TrToPaymentsObjectMapper;", "", "<init>", "()V", "toPaymentsObject", "Lcom/amazon/rabbit/payments/common/model/charges/PaymentsObject;", "transportRequest", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "buyBackCharge", "", "addDeliveryCharge", "", "shouldExcludeRejectedItems", "isNoItemOrTrRejected", "tr", "isItemRejected", "item", "Lcom/amazon/rabbit/android/data/ptrs/model/Item;", "isTrStateValidForCashCollection", EnrichmentsDaoConstants.COL_SHIPPERPACKAGETROBJECTSTATE, "Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectState;", "RabbitAndroidPayments-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TrToPaymentsObjectMapper {
    @Inject
    public TrToPaymentsObjectMapper() {
    }

    public final boolean isItemRejected(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.getItemReasonCode() != ItemReasonCode.NONE;
    }

    public final boolean isNoItemOrTrRejected(TransportRequest tr) {
        Intrinsics.checkNotNullParameter(tr, "tr");
        if (tr.getItems().isEmpty()) {
            return isTrStateValidForCashCollection(tr.getTransportObjectState());
        }
        List<Item> items = tr.getItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            if (((Item) obj).getItemReasonCode() == ItemReasonCode.ITEM_MISSING) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() == tr.getItems().size()) {
            return true;
        }
        Iterator<Item> it = tr.getItems().iterator();
        while (it.hasNext()) {
            if (isItemRejected(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean isTrStateValidForCashCollection(TransportObjectState transportObjectState) {
        Intrinsics.checkNotNullParameter(transportObjectState, "transportObjectState");
        return (transportObjectState == TransportObjectState.REJECTED || transportObjectState == TransportObjectState.NOT_DELIVERED || transportObjectState == TransportObjectState.DIVERT_FAILED) ? false : true;
    }

    public final PaymentsObject toPaymentsObject(TransportRequest transportRequest, double buyBackCharge, boolean addDeliveryCharge, boolean shouldExcludeRejectedItems) {
        Intrinsics.checkNotNullParameter(transportRequest, "transportRequest");
        HashMap map = new HashMap();
        Double codAmount = transportRequest.getCodAmount();
        double dDoubleValue = codAmount != null ? codAmount.doubleValue() : 0.0d;
        String deliveryFeeUnit = transportRequest.getDeliveryFeeUnit();
        if ((!shouldExcludeRejectedItems || isNoItemOrTrRejected(transportRequest)) && dDoubleValue != 0.0d) {
            map.put(ChargeType.COD, new CODCharge(dDoubleValue, deliveryFeeUnit));
        } else {
            ArrayList arrayList = new ArrayList();
            List<Item> items = transportRequest.getItems();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : items) {
                Item item = (Item) obj;
                if (!shouldExcludeRejectedItems || !isItemRejected(item)) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(Double.valueOf(((Item) it.next()).getItemPrice()));
            }
            map.put(ChargeType.COD, new CODCharge(0.0d, deliveryFeeUnit, arrayList));
        }
        if (buyBackCharge > 0.0d) {
            map.put(ChargeType.BUYBACK, new BuyBackCharge(buyBackCharge, deliveryFeeUnit));
        }
        if (addDeliveryCharge) {
            map.put(ChargeType.DELIVERY, new DeliveryCharge(transportRequest.getDeliveryFee(), deliveryFeeUnit));
        }
        return new PaymentsObject(map);
    }
}

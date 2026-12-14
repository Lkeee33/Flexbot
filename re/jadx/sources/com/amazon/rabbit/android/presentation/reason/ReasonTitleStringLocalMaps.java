package com.amazon.rabbit.android.presentation.reason;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReasonTitleStringLocalMaps.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0017\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reason/ReasonTitleStringLocalMaps;", "", "<init>", "()V", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ReasonTitleStringLocalMaps {
    public static final int $stable = 0;
    protected static final ReasonStringMap TITLE_STRING_MAP;

    static {
        ReasonStringMap reasonStringMap = new ReasonStringMap();
        reasonStringMap.addDefaultReasonStringPair(ReturnMenuReason.ORDER_NO_LONGER_WANTED, R.string.return_reason_unwanted_title);
        reasonStringMap.addDefaultReasonStringPair(ReturnMenuReason.PACKAGE_NO_LONGER_WANTED, R.string.return_reason_unwanted_package_title);
        reasonStringMap.addDefaultReasonStringPair(ReturnMenuReason.PACKAGE_DAMAGED, R.string.return_reason_damaged_title);
        reasonStringMap.addDefaultReasonStringPair(ReturnMenuReason.PACKAGE_MISSING, R.string.return_reason_packages_missing_title);
        reasonStringMap.addDefaultReasonStringPair(ReturnMenuReason.ITEM_INCORRECT, R.string.return_reason_incorrect_title);
        reasonStringMap.addDefaultReasonStringPair(ReturnMenuReason.ITEM_MISSING, R.string.return_reason_items_missing_title);
        reasonStringMap.addDefaultReasonStringPair(ReturnMenuReason.ITEM_DAMAGED, R.string.return_reason_items_damaged_title);
        reasonStringMap.addDefaultReasonStringPair(ReturnMenuReason.ITEM_NO_LONGER_WANTED, R.string.return_reason_unwanted_title);
        reasonStringMap.addDefaultReasonStringPair(ReturnMenuReason.POOR_QUALITY, R.string.return_reason_product_quality_title);
        reasonStringMap.addDefaultReasonStringPair(ReturnMenuReason.CARRIER_DELAY, R.string.return_reason_carrier_delay_title);
        reasonStringMap.addDefaultReasonStringPair(ReturnMenuReason.MISSING_PARTS, R.string.return_reason_missing_parts_title);
        reasonStringMap.addDefaultReasonStringPair(ReturnMenuReason.UNEXPECTED_ITEM, R.string.return_reason_unexpected_item_title);
        reasonStringMap.addDefaultReasonStringPair(ReturnMenuReason.PRODUCT_DAMAGE, R.string.return_reason_product_damage_title);
        reasonStringMap.addDefaultReasonStringPair(ReturnMenuReason.BAG_ID_MISMATCH, R.string.return_reason_bag_id_mismatch_title);
        TITLE_STRING_MAP = reasonStringMap;
    }
}

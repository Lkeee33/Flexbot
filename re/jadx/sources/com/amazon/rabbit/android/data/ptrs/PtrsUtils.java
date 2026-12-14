package com.amazon.rabbit.android.data.ptrs;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.data.ptrs.model.ItemReasonCode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PtrsUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/data/ptrs/PtrsUtils;", "", "<init>", "()V", "getStringRefForItemReasonCode", "", "itemReasonCode", "Lcom/amazon/rabbit/android/data/ptrs/model/ItemReasonCode;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PtrsUtils {
    public static final int $stable = 0;
    public static final PtrsUtils INSTANCE = new PtrsUtils();

    /* JADX INFO: compiled from: PtrsUtils.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ItemReasonCode.values().length];
            try {
                iArr[ItemReasonCode.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ItemReasonCode.ITEM_DAMAGED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ItemReasonCode.ITEM_INCORRECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ItemReasonCode.NO_LONGER_WANTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ItemReasonCode.DELIVERY_REJECTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ItemReasonCode.ITEM_MISSING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ItemReasonCode.LATE_DELIVERY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private PtrsUtils() {
    }

    @JvmStatic
    public static final int getStringRefForItemReasonCode(ItemReasonCode itemReasonCode) {
        Intrinsics.checkNotNullParameter(itemReasonCode, "itemReasonCode");
        switch (WhenMappings.$EnumSwitchMapping$0[itemReasonCode.ordinal()]) {
            case 1:
                return R.string.return_items_reason_code_none;
            case 2:
                return R.string.return_items_reason_code_item_damaged;
            case 3:
                return R.string.return_items_reason_code_item_incorrect;
            case 4:
                return R.string.return_items_reason_code_no_longer_wanted;
            case 5:
                return R.string.return_items_reason_code_rejected;
            case 6:
                return R.string.return_items_reason_code_item_missing;
            case 7:
                return R.string.return_items_reason_code_late_deliery;
            default:
                return R.string.return_items_reason_code_none;
        }
    }
}

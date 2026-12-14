package com.amazon.rabbit.android.presentation.reason;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReasonSubTextStringLocalMaps.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0017\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reason/ReasonSubTextStringLocalMaps;", "", "<init>", "()V", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ReasonSubTextStringLocalMaps {
    public static final int $stable = 0;
    protected static final ReasonStringMap SUBTEXT_STRING_MAP;

    static {
        ReasonStringMap reasonStringMap = new ReasonStringMap();
        reasonStringMap.addDefaultReasonStringPair(ReturnMenuReason.ITEM_INCORRECT, R.plurals.return_reason_subtext_incorrect);
        reasonStringMap.addDefaultReasonStringPair(ReturnMenuReason.ITEM_MISSING, R.plurals.return_reason_subtext_items_missing);
        reasonStringMap.addDefaultReasonStringPair(ReturnMenuReason.ITEM_DAMAGED, R.plurals.return_reason_subtext_damaged);
        reasonStringMap.addDefaultReasonStringPair(ReturnMenuReason.ITEM_NO_LONGER_WANTED, R.plurals.return_reason_subtext_unwanted);
        SUBTEXT_STRING_MAP = reasonStringMap;
    }
}

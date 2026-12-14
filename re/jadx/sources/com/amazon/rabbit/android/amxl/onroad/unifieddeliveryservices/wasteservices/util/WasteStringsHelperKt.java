package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util;

import com.amazon.rabbit.android.amxl.onroad.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: WasteStringsHelper.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"stringRes", "", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/AddressType;", "getStringRes", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/AddressType;)I", "RabbitAMXLOnroad-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WasteStringsHelperKt {

    /* JADX INFO: compiled from: WasteStringsHelper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AddressType.values().length];
            try {
                iArr[AddressType.RESIDENTIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AddressType.COMMERCIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getStringRes(AddressType addressType) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[addressType.ordinal()];
        if (i2 == 1) {
            return R.string.e_waste_residential;
        }
        if (i2 == 2) {
            return R.string.e_waste_commercial;
        }
        throw new NoWhenBranchMatchedException();
    }
}

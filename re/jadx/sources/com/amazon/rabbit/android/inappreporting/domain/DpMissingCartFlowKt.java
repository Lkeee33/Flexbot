package com.amazon.rabbit.android.inappreporting.domain;

import com.amazon.rabbit.android.inappreporting.R;
import com.amazon.rabbit.android.presentation.onetimepassword.OTPStateMachineConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DpMissingCartFlow.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0005"}, d2 = {"locateCartOptions", "", "Lcom/amazon/rabbit/android/inappreporting/domain/OptionItem;", OTPStateMachineConstants.STRINGS, "Lcom/amazon/rabbit/android/inappreporting/domain/FlowStrings;", "RabbitAndroidInAppReporting-Impl_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DpMissingCartFlowKt {
    public static final List<OptionItem> locateCartOptions(FlowStrings strings) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new OptionItem[]{new OptionItem("cart_found", strings.get(R.string.iar_opt_found, new Object[0])), new OptionItem("cart_not_here", strings.get(R.string.iar_opt_not_here, new Object[0]))});
    }
}

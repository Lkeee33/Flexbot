package com.amazon.flex.rabbit.sentinel.statemachine.states.santiyCheckFailure.bric;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.rabbit.sentinel.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SanityCheckFailureContract.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/santiyCheckFailure/bric/SanityCheckFailureContractHelper;", "", "<init>", "()V", "Companion", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SanityCheckFailureContractHelper {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: SanityCheckFailureContract.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/santiyCheckFailure/bric/SanityCheckFailureContractHelper$Companion;", "", "<init>", "()V", "setSanityCheckFailureContractStrings", "", "contract", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/santiyCheckFailure/bric/SanityCheckFailureContract;", "context", "Landroid/content/Context;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void setSanityCheckFailureContractStrings(SanityCheckFailureContract contract, Context context) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getString(R.string.sentinel_screen_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            contract.setScreenTitle(string);
            String string2 = context.getString(R.string.take_selfie_confirm_error);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            contract.setFailedSanityChecksMessage(string2);
            String string3 = context.getString(R.string.take_selfie_retake);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            contract.setRetakeButtonTitle(string3);
        }
    }
}

package com.amazon.rabbit.android.onroad.data.disposition.fulfillment;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.TextInclusionStrategy$Companion$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.onroad.core.data.disposition.fulfillment.ReasonCodeOptionValidatorDelegate;
import com.amazon.rabbit.instruction.client.kotlin.ReasonCodeOption;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnPackagesValidatorDelegate.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/onroad/data/disposition/fulfillment/ReturnPackagesValidatorDelegate;", "Lcom/amazon/rabbit/android/onroad/core/data/disposition/fulfillment/ReasonCodeOptionValidatorDelegate;", "isMultiLocationStop", "", "<init>", "(Z)V", "isOptionValid", "option", "Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeOption;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReturnPackagesValidatorDelegate implements ReasonCodeOptionValidatorDelegate {
    private final boolean isMultiLocationStop;

    public ReturnPackagesValidatorDelegate(boolean z2) {
        this.isMultiLocationStop = z2;
    }

    @Override // com.amazon.rabbit.android.onroad.core.data.disposition.fulfillment.ReasonCodeOptionValidatorDelegate
    public boolean isOptionValid(ReasonCodeOption option) {
        Boolean isValidForGroupReturn;
        Intrinsics.checkNotNullParameter(option, "option");
        if (option.getReturnMenuReason() == null || option.getFulfillmentReasonCode() == null || option.getStatusCode() == null) {
            TextInclusionStrategy$Companion$$ExternalSyntheticLambda0.m("Return option ", option.getReasonCode(), " not valid: missing configuration data", (Throwable) null, "ReturnPackagesValidatorDelegate");
            return false;
        }
        if (!this.isMultiLocationStop || (isValidForGroupReturn = option.getIsValidForGroupReturn()) == null || !(!isValidForGroupReturn.booleanValue())) {
            return true;
        }
        G$$ExternalSyntheticOutline0.m("Return option ", option.getReasonCode(), " not available for MultiLocationStop with ValidForGroupReturn: false", null, "ReturnPackagesValidatorDelegate");
        return false;
    }
}

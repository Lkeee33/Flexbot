package com.amazon.rabbit.returns.business.endofroutesummary;

import com.amazon.rabbit.returns.business.statemachine.ReturnsStateMachineInputProviderImpl;
import com.amazon.rabbit.returns.framework.gating.ReturnsVersion;
import com.amazon.rabbit.returns.framework.statemachine.ReturnsStateMachineLaunchSource;
import com.amazon.rabbit.returns.framework.util.ExecutionTime;
import kotlin.Metadata;

/* JADX INFO: compiled from: EndOfRouteSummaryButtonConfigurationProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J=\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH&¢\u0006\u0002\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryButtonConfigurationProvider;", "", "getButtonConfiguration", "Lcom/amazon/rabbit/returns/business/endofroutesummary/ButtonStringConfiguration;", ReturnsStateMachineInputProviderImpl.KEY_RETURNS_VERSION, "Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "executionTime", "Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;", "reservationId", "", "launchSource", "Lcom/amazon/rabbit/returns/framework/statemachine/ReturnsStateMachineLaunchSource;", "remindersDeadlineMillis", "", "(Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;Ljava/lang/String;Lcom/amazon/rabbit/returns/framework/statemachine/ReturnsStateMachineLaunchSource;Ljava/lang/Long;)Lcom/amazon/rabbit/returns/business/endofroutesummary/ButtonStringConfiguration;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EndOfRouteSummaryButtonConfigurationProvider {

    /* JADX INFO: compiled from: EndOfRouteSummaryButtonConfigurationProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ ButtonStringConfiguration getButtonConfiguration$default(EndOfRouteSummaryButtonConfigurationProvider endOfRouteSummaryButtonConfigurationProvider, ReturnsVersion returnsVersion, ExecutionTime executionTime, String str, ReturnsStateMachineLaunchSource returnsStateMachineLaunchSource, Long l2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getButtonConfiguration");
        }
        if ((i2 & 8) != 0) {
            returnsStateMachineLaunchSource = null;
        }
        if ((i2 & 16) != 0) {
            l2 = null;
        }
        return endOfRouteSummaryButtonConfigurationProvider.getButtonConfiguration(returnsVersion, executionTime, str, returnsStateMachineLaunchSource, l2);
    }

    ButtonStringConfiguration getButtonConfiguration(ReturnsVersion returnsVersion, ExecutionTime executionTime, String reservationId, ReturnsStateMachineLaunchSource launchSource, Long remindersDeadlineMillis);
}

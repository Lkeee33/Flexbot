package com.amazon.rabbit.returns.business.returnissueselection;

import com.amazon.rabbit.returns.business.statemachine.ReturnsStateMachineInputProviderImpl;
import com.amazon.rabbit.returns.business.util.EnteredFromStateSources;
import com.amazon.rabbit.returns.framework.gating.ReturnsVersion;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReportReturnsIssueOptionsProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueOptionsProvider;", "", "getIssueOptions", "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueOptions;", ReturnsStateMachineInputProviderImpl.KEY_RETURNS_VERSION, "Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "enteredFromStateSources", "Lcom/amazon/rabbit/returns/business/util/EnteredFromStateSources;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ReportReturnsIssueOptionsProvider {
    ReportReturnsIssueOptions getIssueOptions(ReturnsVersion returnsVersion, EnteredFromStateSources enteredFromStateSources);
}

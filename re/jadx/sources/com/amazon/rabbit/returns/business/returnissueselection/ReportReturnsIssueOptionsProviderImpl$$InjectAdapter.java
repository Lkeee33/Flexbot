package com.amazon.rabbit.returns.business.returnissueselection;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class ReportReturnsIssueOptionsProviderImpl$$InjectAdapter extends Binding<ReportReturnsIssueOptionsProviderImpl> implements Provider<ReportReturnsIssueOptionsProviderImpl> {
    public ReportReturnsIssueOptionsProviderImpl$$InjectAdapter() {
        super("com.amazon.rabbit.returns.business.returnissueselection.ReportReturnsIssueOptionsProviderImpl", "members/com.amazon.rabbit.returns.business.returnissueselection.ReportReturnsIssueOptionsProviderImpl", false, ReportReturnsIssueOptionsProviderImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ReportReturnsIssueOptionsProviderImpl get() {
        return new ReportReturnsIssueOptionsProviderImpl();
    }
}

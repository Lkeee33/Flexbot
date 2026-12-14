package com.amazon.rabbit.returns.business.returnissueselection;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ReportReturnsIssueOptionsProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&\u0082\u0001\u0004\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueOptions;", "", "<init>", "()V", "getOptions", "", "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssue;", "RafikiIssueOptions", "ZazuIssueOptionsFromActionableSummary", "ZazuIssueOptionsFromScanView", "EmptyIssueOptions", "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueOptions$EmptyIssueOptions;", "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueOptions$RafikiIssueOptions;", "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueOptions$ZazuIssueOptionsFromActionableSummary;", "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueOptions$ZazuIssueOptionsFromScanView;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReportReturnsIssueOptions {

    /* JADX INFO: compiled from: ReportReturnsIssueOptionsProvider.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueOptions$EmptyIssueOptions;", "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueOptions;", "<init>", "()V", "getOptions", "", "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssue;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EmptyIssueOptions extends ReportReturnsIssueOptions {
        public static final EmptyIssueOptions INSTANCE = new EmptyIssueOptions();

        private EmptyIssueOptions() {
            super(null);
        }

        @Override // com.amazon.rabbit.returns.business.returnissueselection.ReportReturnsIssueOptions
        public List<ReportReturnsIssue> getOptions() {
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    /* JADX INFO: compiled from: ReportReturnsIssueOptionsProvider.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueOptions$RafikiIssueOptions;", "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueOptions;", "<init>", "()V", "getOptions", "", "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssue;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RafikiIssueOptions extends ReportReturnsIssueOptions {
        public static final RafikiIssueOptions INSTANCE = new RafikiIssueOptions();

        private RafikiIssueOptions() {
            super(null);
        }

        @Override // com.amazon.rabbit.returns.business.returnissueselection.ReportReturnsIssueOptions
        public List<ReportReturnsIssue> getOptions() {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ReportReturnsIssue[]{ReportReturnsIssue.AlreadyDelivered, ReportReturnsIssue.AlreadyReturned});
        }
    }

    /* JADX INFO: compiled from: ReportReturnsIssueOptionsProvider.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueOptions$ZazuIssueOptionsFromActionableSummary;", "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueOptions;", "<init>", "()V", "getOptions", "", "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssue;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ZazuIssueOptionsFromActionableSummary extends ReportReturnsIssueOptions {
        public static final ZazuIssueOptionsFromActionableSummary INSTANCE = new ZazuIssueOptionsFromActionableSummary();

        private ZazuIssueOptionsFromActionableSummary() {
            super(null);
        }

        @Override // com.amazon.rabbit.returns.business.returnissueselection.ReportReturnsIssueOptions
        public List<ReportReturnsIssue> getOptions() {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ReportReturnsIssue[]{ReportReturnsIssue.Missing, ReportReturnsIssue.Damaged});
        }
    }

    /* JADX INFO: compiled from: ReportReturnsIssueOptionsProvider.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueOptions$ZazuIssueOptionsFromScanView;", "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueOptions;", "<init>", "()V", "getOptions", "", "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssue;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ZazuIssueOptionsFromScanView extends ReportReturnsIssueOptions {
        public static final ZazuIssueOptionsFromScanView INSTANCE = new ZazuIssueOptionsFromScanView();

        private ZazuIssueOptionsFromScanView() {
            super(null);
        }

        @Override // com.amazon.rabbit.returns.business.returnissueselection.ReportReturnsIssueOptions
        public List<ReportReturnsIssue> getOptions() {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ReportReturnsIssue[]{ReportReturnsIssue.Damaged, ReportReturnsIssue.Delivered});
        }
    }

    private ReportReturnsIssueOptions() {
    }

    public /* synthetic */ ReportReturnsIssueOptions(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract List<ReportReturnsIssue> getOptions();
}

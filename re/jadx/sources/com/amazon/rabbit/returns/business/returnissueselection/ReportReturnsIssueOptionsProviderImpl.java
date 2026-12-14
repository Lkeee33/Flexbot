package com.amazon.rabbit.returns.business.returnissueselection;

import com.amazon.rabbit.returns.business.statemachine.ReturnsStateMachineInputProviderImpl;
import com.amazon.rabbit.returns.business.util.EnteredFromStateSources;
import com.amazon.rabbit.returns.framework.gating.ReturnsVersion;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReportReturnsIssueOptionsProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueOptionsProviderImpl;", "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueOptionsProvider;", "<init>", "()V", "getIssueOptions", "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueOptions;", ReturnsStateMachineInputProviderImpl.KEY_RETURNS_VERSION, "Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "enteredFromStateSources", "Lcom/amazon/rabbit/returns/business/util/EnteredFromStateSources;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReportReturnsIssueOptionsProviderImpl implements ReportReturnsIssueOptionsProvider {

    /* JADX INFO: compiled from: ReportReturnsIssueOptionsProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReturnsVersion.values().length];
            try {
                iArr[ReturnsVersion.CRETURNS_VERSION_V2.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReturnsVersion.CRETURNS_VERSION_V3.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ReturnsVersion.HOMECOMING_VERSION_V1.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ReturnsVersion.LIGHTHOUSE_VERSION_V1.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ReturnsVersion.HOMECOMING_VERSION_V2.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ReturnsVersion.LIGHTHOUSE_VERSION_V2.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ReturnsVersion.HOMECOMING_VERSION_V3.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ReturnsVersion.LIGHTHOUSE_VERSION_V3.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ReturnsVersion.REVY_BACKHAUL_HOMECOMING_V1.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ReturnsVersion.REVY_BACKHAUL_LIGHTHOUSE_V1.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ReturnsVersion.ZAZU_VERSION_V6.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ReturnsVersion.MULTI_TURN_V1.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ReturnsVersion.CONTROL.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public ReportReturnsIssueOptionsProviderImpl() {
    }

    @Override // com.amazon.rabbit.returns.business.returnissueselection.ReportReturnsIssueOptionsProvider
    public ReportReturnsIssueOptions getIssueOptions(ReturnsVersion returnsVersion, EnteredFromStateSources enteredFromStateSources) {
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        Intrinsics.checkNotNullParameter(enteredFromStateSources, "enteredFromStateSources");
        if (enteredFromStateSources == EnteredFromStateSources.ACTIONABLE_SUMMARY) {
            switch (WhenMappings.$EnumSwitchMapping$0[returnsVersion.ordinal()]) {
                case 1:
                    return ReportReturnsIssueOptions.ZazuIssueOptionsFromActionableSummary.INSTANCE;
                case 2:
                    return ReportReturnsIssueOptions.ZazuIssueOptionsFromActionableSummary.INSTANCE;
                case 3:
                    return ReportReturnsIssueOptions.EmptyIssueOptions.INSTANCE;
                case 4:
                    return ReportReturnsIssueOptions.EmptyIssueOptions.INSTANCE;
                case 5:
                    return ReportReturnsIssueOptions.EmptyIssueOptions.INSTANCE;
                case 6:
                    return ReportReturnsIssueOptions.EmptyIssueOptions.INSTANCE;
                case 7:
                    return ReportReturnsIssueOptions.EmptyIssueOptions.INSTANCE;
                case 8:
                    return ReportReturnsIssueOptions.EmptyIssueOptions.INSTANCE;
                case 9:
                case 10:
                    return ReportReturnsIssueOptions.EmptyIssueOptions.INSTANCE;
                case 11:
                    return ReportReturnsIssueOptions.ZazuIssueOptionsFromActionableSummary.INSTANCE;
                case 12:
                    return ReportReturnsIssueOptions.EmptyIssueOptions.INSTANCE;
                case 13:
                    return ReportReturnsIssueOptions.EmptyIssueOptions.INSTANCE;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        if (enteredFromStateSources != EnteredFromStateSources.IN_STATION_SCAN) {
            return ReportReturnsIssueOptions.EmptyIssueOptions.INSTANCE;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[returnsVersion.ordinal()]) {
            case 1:
                return ReportReturnsIssueOptions.ZazuIssueOptionsFromScanView.INSTANCE;
            case 2:
                return ReportReturnsIssueOptions.ZazuIssueOptionsFromScanView.INSTANCE;
            case 3:
                return ReportReturnsIssueOptions.RafikiIssueOptions.INSTANCE;
            case 4:
                return ReportReturnsIssueOptions.RafikiIssueOptions.INSTANCE;
            case 5:
                return ReportReturnsIssueOptions.RafikiIssueOptions.INSTANCE;
            case 6:
                return ReportReturnsIssueOptions.RafikiIssueOptions.INSTANCE;
            case 7:
                return ReportReturnsIssueOptions.RafikiIssueOptions.INSTANCE;
            case 8:
                return ReportReturnsIssueOptions.RafikiIssueOptions.INSTANCE;
            case 9:
            case 10:
                return ReportReturnsIssueOptions.RafikiIssueOptions.INSTANCE;
            case 11:
                return ReportReturnsIssueOptions.ZazuIssueOptionsFromScanView.INSTANCE;
            case 12:
                return ReportReturnsIssueOptions.EmptyIssueOptions.INSTANCE;
            case 13:
                return ReportReturnsIssueOptions.EmptyIssueOptions.INSTANCE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}

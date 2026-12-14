package com.amazon.rabbit.lmp.earnings.presentation.earningslist.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.ProviderEarningsBillerInternal;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.SimpsonConfigRequestInternal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EarningsHomePageInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsListCommand;", "", "<init>", "()V", "ShowEarningsDetail", "LoadAMWebView", "LoadCashoutPage", "Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsListCommand$LoadAMWebView;", "Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsListCommand$LoadCashoutPage;", "Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsListCommand$ShowEarningsDetail;", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EarningsListCommand {

    /* JADX INFO: compiled from: EarningsHomePageInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsListCommand$LoadAMWebView;", "Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsListCommand;", "<init>", "()V", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LoadAMWebView extends EarningsListCommand {
        public static final LoadAMWebView INSTANCE = new LoadAMWebView();

        private LoadAMWebView() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: EarningsHomePageInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsListCommand$LoadCashoutPage;", "Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsListCommand;", "biller", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;)V", "getBiller", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LoadCashoutPage extends EarningsListCommand {
        private final ProviderEarningsBillerInternal biller;

        public LoadCashoutPage(ProviderEarningsBillerInternal providerEarningsBillerInternal) {
            super(null);
            this.biller = providerEarningsBillerInternal;
        }

        public static /* synthetic */ LoadCashoutPage copy$default(LoadCashoutPage loadCashoutPage, ProviderEarningsBillerInternal providerEarningsBillerInternal, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                providerEarningsBillerInternal = loadCashoutPage.biller;
            }
            return loadCashoutPage.copy(providerEarningsBillerInternal);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProviderEarningsBillerInternal getBiller() {
            return this.biller;
        }

        public final LoadCashoutPage copy(ProviderEarningsBillerInternal biller) {
            return new LoadCashoutPage(biller);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadCashoutPage) && Intrinsics.areEqual(this.biller, ((LoadCashoutPage) other).biller);
        }

        public final ProviderEarningsBillerInternal getBiller() {
            return this.biller;
        }

        public int hashCode() {
            ProviderEarningsBillerInternal providerEarningsBillerInternal = this.biller;
            if (providerEarningsBillerInternal == null) {
                return 0;
            }
            return providerEarningsBillerInternal.hashCode();
        }

        public String toString() {
            return "LoadCashoutPage(biller=" + this.biller + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: EarningsHomePageInteractor.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsListCommand$ShowEarningsDetail;", "Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsListCommand;", "additionalData", "Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/WidgetFeedAdditionalData;", "widgetConfigRequest", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/SimpsonConfigRequestInternal;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/WidgetFeedAdditionalData;Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/SimpsonConfigRequestInternal;)V", "getAdditionalData", "()Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/WidgetFeedAdditionalData;", "getWidgetConfigRequest", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/SimpsonConfigRequestInternal;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowEarningsDetail extends EarningsListCommand {
        private final WidgetFeedAdditionalData additionalData;
        private final SimpsonConfigRequestInternal widgetConfigRequest;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowEarningsDetail(WidgetFeedAdditionalData additionalData, SimpsonConfigRequestInternal widgetConfigRequest) {
            super(null);
            Intrinsics.checkNotNullParameter(additionalData, "additionalData");
            Intrinsics.checkNotNullParameter(widgetConfigRequest, "widgetConfigRequest");
            this.additionalData = additionalData;
            this.widgetConfigRequest = widgetConfigRequest;
        }

        public static /* synthetic */ ShowEarningsDetail copy$default(ShowEarningsDetail showEarningsDetail, WidgetFeedAdditionalData widgetFeedAdditionalData, SimpsonConfigRequestInternal simpsonConfigRequestInternal, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                widgetFeedAdditionalData = showEarningsDetail.additionalData;
            }
            if ((i2 & 2) != 0) {
                simpsonConfigRequestInternal = showEarningsDetail.widgetConfigRequest;
            }
            return showEarningsDetail.copy(widgetFeedAdditionalData, simpsonConfigRequestInternal);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final WidgetFeedAdditionalData getAdditionalData() {
            return this.additionalData;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final SimpsonConfigRequestInternal getWidgetConfigRequest() {
            return this.widgetConfigRequest;
        }

        public final ShowEarningsDetail copy(WidgetFeedAdditionalData additionalData, SimpsonConfigRequestInternal widgetConfigRequest) {
            Intrinsics.checkNotNullParameter(additionalData, "additionalData");
            Intrinsics.checkNotNullParameter(widgetConfigRequest, "widgetConfigRequest");
            return new ShowEarningsDetail(additionalData, widgetConfigRequest);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowEarningsDetail)) {
                return false;
            }
            ShowEarningsDetail showEarningsDetail = (ShowEarningsDetail) other;
            return Intrinsics.areEqual(this.additionalData, showEarningsDetail.additionalData) && Intrinsics.areEqual(this.widgetConfigRequest, showEarningsDetail.widgetConfigRequest);
        }

        public final WidgetFeedAdditionalData getAdditionalData() {
            return this.additionalData;
        }

        public final SimpsonConfigRequestInternal getWidgetConfigRequest() {
            return this.widgetConfigRequest;
        }

        public int hashCode() {
            return this.widgetConfigRequest.hashCode() + (this.additionalData.hashCode() * 31);
        }

        public String toString() {
            return "ShowEarningsDetail(additionalData=" + this.additionalData + ", widgetConfigRequest=" + this.widgetConfigRequest + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private EarningsListCommand() {
    }

    public /* synthetic */ EarningsListCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

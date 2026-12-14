package com.amazon.rabbit.lmp.earnings.presentation.earningslist.bric;

import a.J$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.core.app.FrameMetricsAggregator;
import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.BannersDataInternal;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.BillerPaymentPreferenceInternal;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.ProviderEarningsBillerInternal;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.ProviderEarningsInternal;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.config.WidgetsConfig;
import com.google.protobuf.DescriptorProtos$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EarningsHomePageInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u00105\u001a\u0002062\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0019\u00107\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J\u0019\u00108\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u0010=\u001a\u00020\u0011HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010?\u001a\u00020\u0011HÆ\u0003J\u008d\u0001\u0010@\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0011HÆ\u0001J\u0014\u0010A\u001a\u00020\u00112\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010C\u001a\u00020DHÖ\u0081\u0004J\n\u0010E\u001a\u00020FHÖ\u0081\u0004R*\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010-\"\u0004\b.\u0010/R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u0010\u0014\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010-\"\u0004\b4\u0010/¨\u0006G"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/earningslist/bric/EarningsHomePageData;", "", "earningsList", "Ljava/util/ArrayList;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "Lkotlin/collections/ArrayList;", "bannersList", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/BannersDataInternal;", "currentBalance", "Lcom/amazon/rabbit/android/data/currency/Money;", "earningsBiller", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "earningsPaymentPreference", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/BillerPaymentPreferenceInternal;", "cause", "", "isLoading", "", "homePageWidgetsConfig", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/config/WidgetsConfig;", "isCashoutDisabled", "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Lcom/amazon/rabbit/android/data/currency/Money;Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/BillerPaymentPreferenceInternal;Ljava/lang/Throwable;ZLcom/amazon/rabbit/lmp/earnings/presentation/common/model/config/WidgetsConfig;Z)V", "getEarningsList", "()Ljava/util/ArrayList;", "setEarningsList", "(Ljava/util/ArrayList;)V", "getBannersList", "setBannersList", "getCurrentBalance", "()Lcom/amazon/rabbit/android/data/currency/Money;", "setCurrentBalance", "(Lcom/amazon/rabbit/android/data/currency/Money;)V", "getEarningsBiller", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "setEarningsBiller", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;)V", "getEarningsPaymentPreference", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/BillerPaymentPreferenceInternal;", "setEarningsPaymentPreference", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/BillerPaymentPreferenceInternal;)V", "getCause", "()Ljava/lang/Throwable;", "setCause", "(Ljava/lang/Throwable;)V", "()Z", "setLoading", "(Z)V", "getHomePageWidgetsConfig", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/config/WidgetsConfig;", "setHomePageWidgetsConfig", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/config/WidgetsConfig;)V", "setCashoutDisabled", "updateLoadingAndCause", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EarningsHomePageData {
    private ArrayList<BannersDataInternal> bannersList;
    private Throwable cause;
    private Money currentBalance;
    private ProviderEarningsBillerInternal earningsBiller;
    private ArrayList<ProviderEarningsInternal> earningsList;
    private BillerPaymentPreferenceInternal earningsPaymentPreference;
    private WidgetsConfig homePageWidgetsConfig;
    private boolean isCashoutDisabled;
    private boolean isLoading;

    public EarningsHomePageData() {
        this(null, null, null, null, null, null, false, null, false, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public EarningsHomePageData(ArrayList<ProviderEarningsInternal> earningsList, ArrayList<BannersDataInternal> bannersList, Money money, ProviderEarningsBillerInternal providerEarningsBillerInternal, BillerPaymentPreferenceInternal billerPaymentPreferenceInternal, Throwable th, boolean z2, WidgetsConfig widgetsConfig, boolean z3) {
        Intrinsics.checkNotNullParameter(earningsList, "earningsList");
        Intrinsics.checkNotNullParameter(bannersList, "bannersList");
        this.earningsList = earningsList;
        this.bannersList = bannersList;
        this.currentBalance = money;
        this.earningsBiller = providerEarningsBillerInternal;
        this.earningsPaymentPreference = billerPaymentPreferenceInternal;
        this.cause = th;
        this.isLoading = z2;
        this.homePageWidgetsConfig = widgetsConfig;
        this.isCashoutDisabled = z3;
    }

    public /* synthetic */ EarningsHomePageData(ArrayList arrayList, ArrayList arrayList2, Money money, ProviderEarningsBillerInternal providerEarningsBillerInternal, BillerPaymentPreferenceInternal billerPaymentPreferenceInternal, Throwable th, boolean z2, WidgetsConfig widgetsConfig, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new ArrayList() : arrayList, (i2 & 2) != 0 ? new ArrayList() : arrayList2, (i2 & 4) != 0 ? null : money, (i2 & 8) != 0 ? null : providerEarningsBillerInternal, (i2 & 16) != 0 ? null : billerPaymentPreferenceInternal, (i2 & 32) != 0 ? null : th, (i2 & 64) != 0 ? true : z2, (i2 & 128) != 0 ? null : widgetsConfig, (i2 & 256) != 0 ? true : z3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EarningsHomePageData copy$default(EarningsHomePageData earningsHomePageData, ArrayList arrayList, ArrayList arrayList2, Money money, ProviderEarningsBillerInternal providerEarningsBillerInternal, BillerPaymentPreferenceInternal billerPaymentPreferenceInternal, Throwable th, boolean z2, WidgetsConfig widgetsConfig, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            arrayList = earningsHomePageData.earningsList;
        }
        if ((i2 & 2) != 0) {
            arrayList2 = earningsHomePageData.bannersList;
        }
        if ((i2 & 4) != 0) {
            money = earningsHomePageData.currentBalance;
        }
        if ((i2 & 8) != 0) {
            providerEarningsBillerInternal = earningsHomePageData.earningsBiller;
        }
        if ((i2 & 16) != 0) {
            billerPaymentPreferenceInternal = earningsHomePageData.earningsPaymentPreference;
        }
        if ((i2 & 32) != 0) {
            th = earningsHomePageData.cause;
        }
        if ((i2 & 64) != 0) {
            z2 = earningsHomePageData.isLoading;
        }
        if ((i2 & 128) != 0) {
            widgetsConfig = earningsHomePageData.homePageWidgetsConfig;
        }
        if ((i2 & 256) != 0) {
            z3 = earningsHomePageData.isCashoutDisabled;
        }
        WidgetsConfig widgetsConfig2 = widgetsConfig;
        boolean z4 = z3;
        Throwable th2 = th;
        boolean z5 = z2;
        BillerPaymentPreferenceInternal billerPaymentPreferenceInternal2 = billerPaymentPreferenceInternal;
        Money money2 = money;
        return earningsHomePageData.copy(arrayList, arrayList2, money2, providerEarningsBillerInternal, billerPaymentPreferenceInternal2, th2, z5, widgetsConfig2, z4);
    }

    public final ArrayList<ProviderEarningsInternal> component1() {
        return this.earningsList;
    }

    public final ArrayList<BannersDataInternal> component2() {
        return this.bannersList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Money getCurrentBalance() {
        return this.currentBalance;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ProviderEarningsBillerInternal getEarningsBiller() {
        return this.earningsBiller;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BillerPaymentPreferenceInternal getEarningsPaymentPreference() {
        return this.earningsPaymentPreference;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Throwable getCause() {
        return this.cause;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final WidgetsConfig getHomePageWidgetsConfig() {
        return this.homePageWidgetsConfig;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsCashoutDisabled() {
        return this.isCashoutDisabled;
    }

    public final EarningsHomePageData copy(ArrayList<ProviderEarningsInternal> earningsList, ArrayList<BannersDataInternal> bannersList, Money currentBalance, ProviderEarningsBillerInternal earningsBiller, BillerPaymentPreferenceInternal earningsPaymentPreference, Throwable cause, boolean isLoading, WidgetsConfig homePageWidgetsConfig, boolean isCashoutDisabled) {
        Intrinsics.checkNotNullParameter(earningsList, "earningsList");
        Intrinsics.checkNotNullParameter(bannersList, "bannersList");
        return new EarningsHomePageData(earningsList, bannersList, currentBalance, earningsBiller, earningsPaymentPreference, cause, isLoading, homePageWidgetsConfig, isCashoutDisabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EarningsHomePageData)) {
            return false;
        }
        EarningsHomePageData earningsHomePageData = (EarningsHomePageData) other;
        return Intrinsics.areEqual(this.earningsList, earningsHomePageData.earningsList) && Intrinsics.areEqual(this.bannersList, earningsHomePageData.bannersList) && Intrinsics.areEqual(this.currentBalance, earningsHomePageData.currentBalance) && Intrinsics.areEqual(this.earningsBiller, earningsHomePageData.earningsBiller) && Intrinsics.areEqual(this.earningsPaymentPreference, earningsHomePageData.earningsPaymentPreference) && Intrinsics.areEqual(this.cause, earningsHomePageData.cause) && this.isLoading == earningsHomePageData.isLoading && Intrinsics.areEqual(this.homePageWidgetsConfig, earningsHomePageData.homePageWidgetsConfig) && this.isCashoutDisabled == earningsHomePageData.isCashoutDisabled;
    }

    public final ArrayList<BannersDataInternal> getBannersList() {
        return this.bannersList;
    }

    public final Throwable getCause() {
        return this.cause;
    }

    public final Money getCurrentBalance() {
        return this.currentBalance;
    }

    public final ProviderEarningsBillerInternal getEarningsBiller() {
        return this.earningsBiller;
    }

    public final ArrayList<ProviderEarningsInternal> getEarningsList() {
        return this.earningsList;
    }

    public final BillerPaymentPreferenceInternal getEarningsPaymentPreference() {
        return this.earningsPaymentPreference;
    }

    public final WidgetsConfig getHomePageWidgetsConfig() {
        return this.homePageWidgetsConfig;
    }

    public int hashCode() {
        int iM = DescriptorProtos$$ExternalSyntheticOutline0.m(this.bannersList, this.earningsList.hashCode() * 31, 31);
        Money money = this.currentBalance;
        int iHashCode = (iM + (money == null ? 0 : money.hashCode())) * 31;
        ProviderEarningsBillerInternal providerEarningsBillerInternal = this.earningsBiller;
        int iHashCode2 = (iHashCode + (providerEarningsBillerInternal == null ? 0 : providerEarningsBillerInternal.hashCode())) * 31;
        BillerPaymentPreferenceInternal billerPaymentPreferenceInternal = this.earningsPaymentPreference;
        int iHashCode3 = (iHashCode2 + (billerPaymentPreferenceInternal == null ? 0 : billerPaymentPreferenceInternal.hashCode())) * 31;
        Throwable th = this.cause;
        int iM2 = J$$ExternalSyntheticOutline0.m((iHashCode3 + (th == null ? 0 : th.hashCode())) * 31, 31, this.isLoading);
        WidgetsConfig widgetsConfig = this.homePageWidgetsConfig;
        return Boolean.hashCode(this.isCashoutDisabled) + ((iM2 + (widgetsConfig != null ? widgetsConfig.hashCode() : 0)) * 31);
    }

    public final boolean isCashoutDisabled() {
        return this.isCashoutDisabled;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final void setBannersList(ArrayList<BannersDataInternal> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.bannersList = arrayList;
    }

    public final void setCashoutDisabled(boolean z2) {
        this.isCashoutDisabled = z2;
    }

    public final void setCause(Throwable th) {
        this.cause = th;
    }

    public final void setCurrentBalance(Money money) {
        this.currentBalance = money;
    }

    public final void setEarningsBiller(ProviderEarningsBillerInternal providerEarningsBillerInternal) {
        this.earningsBiller = providerEarningsBillerInternal;
    }

    public final void setEarningsList(ArrayList<ProviderEarningsInternal> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.earningsList = arrayList;
    }

    public final void setEarningsPaymentPreference(BillerPaymentPreferenceInternal billerPaymentPreferenceInternal) {
        this.earningsPaymentPreference = billerPaymentPreferenceInternal;
    }

    public final void setHomePageWidgetsConfig(WidgetsConfig widgetsConfig) {
        this.homePageWidgetsConfig = widgetsConfig;
    }

    public final void setLoading(boolean z2) {
        this.isLoading = z2;
    }

    public String toString() {
        ArrayList<ProviderEarningsInternal> arrayList = this.earningsList;
        ArrayList<BannersDataInternal> arrayList2 = this.bannersList;
        Money money = this.currentBalance;
        ProviderEarningsBillerInternal providerEarningsBillerInternal = this.earningsBiller;
        BillerPaymentPreferenceInternal billerPaymentPreferenceInternal = this.earningsPaymentPreference;
        Throwable th = this.cause;
        boolean z2 = this.isLoading;
        WidgetsConfig widgetsConfig = this.homePageWidgetsConfig;
        boolean z3 = this.isCashoutDisabled;
        StringBuilder sb = new StringBuilder("EarningsHomePageData(earningsList=");
        sb.append(arrayList);
        sb.append(", bannersList=");
        sb.append(arrayList2);
        sb.append(", currentBalance=");
        sb.append(money);
        sb.append(", earningsBiller=");
        sb.append(providerEarningsBillerInternal);
        sb.append(", earningsPaymentPreference=");
        sb.append(billerPaymentPreferenceInternal);
        sb.append(", cause=");
        sb.append(th);
        sb.append(", isLoading=");
        sb.append(z2);
        sb.append(", homePageWidgetsConfig=");
        sb.append(widgetsConfig);
        sb.append(", isCashoutDisabled=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    public final void updateLoadingAndCause(boolean isLoading, Throwable cause) {
        this.isLoading = isLoading;
        this.cause = cause;
    }
}

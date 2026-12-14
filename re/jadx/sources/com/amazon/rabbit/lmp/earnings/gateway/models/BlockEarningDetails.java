package com.amazon.rabbit.lmp.earnings.gateway.models;

import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: BelizeProviderEarnings.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0014\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000fR\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010\u001a\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0012\u0010\u001c\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0019R\u0012\u0010\u001e\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0019R\u0012\u0010 \u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0019R\u0012\u0010\"\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0019R\u0014\u0010$\u001a\u0004\u0018\u00010%X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\u0004\u0018\u00010)X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+\u0082\u0001\u0002,-¨\u0006."}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/gateway/models/BlockEarningDetails;", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/ServiceProvidedEarnings;", "<init>", "()V", ExecutionEventDaoConstants.COLUMN_MILEAGE, "Lcom/amazon/rabbit/lmp/earnings/gateway/models/Mileage;", "getMileage", "()Lcom/amazon/rabbit/lmp/earnings/gateway/models/Mileage;", "deliveryCount", "", "getDeliveryCount", "()I", "city", "", "getCity", "()Ljava/lang/String;", "routesDurationSumInSeconds", "", "getRoutesDurationSumInSeconds", "()J", EnrichmentsDaoConstants.COL_SHIPPERPACKAGESTATIONCODE, "getStationCode", "mileageIncentivePay", "Lcom/amazon/rabbit/android/data/currency/Money;", "getMileageIncentivePay", "()Lcom/amazon/rabbit/android/data/currency/Money;", "attendanceIncentivePay", "getAttendanceIncentivePay", "waitTimeIncentivePay", "getWaitTimeIncentivePay", "lateRoutePay", "getLateRoutePay", "basePay", "getBasePay", "totalBlockAdjustments", "getTotalBlockAdjustments", "earningsBusiness", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/EarningsBusiness;", "getEarningsBusiness", "()Lcom/amazon/rabbit/lmp/earnings/gateway/models/EarningsBusiness;", "earningsModel", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/EarningsModel;", "getEarningsModel", "()Lcom/amazon/rabbit/lmp/earnings/gateway/models/EarningsModel;", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/PendingBlockEarnings;", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/SettledBlockEarnings;", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BlockEarningDetails extends ServiceProvidedEarnings {
    private BlockEarningDetails() {
        super(null);
    }

    public /* synthetic */ BlockEarningDetails(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract Money getAttendanceIncentivePay();

    public abstract Money getBasePay();

    public abstract String getCity();

    public abstract int getDeliveryCount();

    public abstract EarningsBusiness getEarningsBusiness();

    public abstract EarningsModel getEarningsModel();

    public abstract Money getLateRoutePay();

    public abstract Mileage getMileage();

    public abstract Money getMileageIncentivePay();

    public abstract long getRoutesDurationSumInSeconds();

    public abstract String getStationCode();

    public abstract Money getTotalBlockAdjustments();

    public abstract Money getWaitTimeIncentivePay();
}

package com.amazon.rabbit.android.data.stops;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.data.currency.Money;
import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CashloadContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 22\u00020\u0001:\u000223B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0017\b\u0012\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0002\u0010\u0007B\u0011\b\u0012\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0002\u0010\nJ\u0010\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018J\u000e\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0006J\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018J\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001dJ\u0006\u0010\u001e\u001a\u00020\u0012J\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0018J\u0010\u0010 \u001a\u00020\u00152\b\u0010!\u001a\u0004\u0018\u00010\u000eJ\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0018J\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0018J\u0010\u0010$\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010&\u001a\u00020\u00152\b\u0010'\u001a\u0004\u0018\u00010\u000eJ\r\u0010(\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010)J\u0015\u0010*\u001a\u00020\u00152\b\u0010+\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010,J\u0018\u0010-\u001a\u00020\u00152\u0006\u0010.\u001a\u00020\t2\u0006\u0010/\u001a\u000200H\u0016J\b\u00101\u001a\u000200H\u0016R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013¨\u00064"}, d2 = {"Lcom/amazon/rabbit/android/data/stops/CashloadContext;", "Landroid/os/Parcelable;", "<init>", "()V", "amountHistory", "", "Lcom/amazon/rabbit/android/data/currency/Money;", "(Ljava/util/List;)V", "source", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "mAmountHistory", "mCashChangeReturned", "mCashLoadId", "", "mScannableId", "mTrId", "mEligibleToAvailCashload", "", "Ljava/lang/Boolean;", "setCashChangeReturned", "", "cashChangeReturned", "getCashChangeReturned", "Lcom/google/common/base/Optional;", "setCashLoad", "cashLoad", "getSvaCashLoad", "getSvaLoadAmountHistory", "", "isCashLoadRequested", "getCashLoadId", "setCashLoadId", "cashLoadId", "getScannableId", "getTrId", "setScannableId", "scannableId", "setTrId", "trId", "getEligibleToAvailCashload", "()Ljava/lang/Boolean;", "setEligibleToAvailCashload", "eligibleToAvailCashload", "(Ljava/lang/Boolean;)V", "writeToParcel", "out", "flags", "", "describeContents", "Companion", "CashloadContextCreator", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CashloadContext implements Parcelable {
    private List<Money> mAmountHistory;
    private Money mCashChangeReturned;
    private String mCashLoadId;
    private Boolean mEligibleToAvailCashload;
    private String mScannableId;
    private String mTrId;
    public static final int $stable = 8;
    public static final Parcelable.Creator<CashloadContext> CREATOR = new CashloadContextCreator();

    /* JADX INFO: compiled from: CashloadContext.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/data/stops/CashloadContext$CashloadContextCreator;", "Landroid/os/Parcelable$Creator;", "Lcom/amazon/rabbit/android/data/stops/CashloadContext;", "<init>", "()V", "createFromParcel", "source", "Landroid/os/Parcel;", "newArray", "", MetricsConfigurationConstants.SIZE_KEY, "", "(I)[Lcom/amazon/rabbit/android/data/stops/CashloadContext;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CashloadContextCreator implements Parcelable.Creator<CashloadContext> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CashloadContext createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new CashloadContext(source, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CashloadContext[] newArray(int size) {
            return new CashloadContext[size];
        }
    }

    public CashloadContext() {
        this(new ArrayList());
    }

    private CashloadContext(Parcel parcel) {
        this.mCashLoadId = parcel.readString();
        this.mScannableId = parcel.readString();
        this.mTrId = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.mAmountHistory = arrayList;
        parcel.readTypedList(arrayList, Money.CREATOR);
        this.mEligibleToAvailCashload = Boolean.valueOf(parcel.readInt() == 1);
        if (parcel.readInt() != 0) {
            this.mCashChangeReturned = (Money) parcel.readParcelable(Money.class.getClassLoader());
        }
    }

    public /* synthetic */ CashloadContext(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    private CashloadContext(List<Money> list) {
        this.mAmountHistory = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Optional<Money> getCashChangeReturned() {
        Optional<Money> optionalFromNullable = Optional.fromNullable(this.mCashChangeReturned);
        Intrinsics.checkNotNullExpressionValue(optionalFromNullable, "fromNullable(...)");
        return optionalFromNullable;
    }

    public final Optional<String> getCashLoadId() {
        Optional<String> optionalFromNullable = Optional.fromNullable(this.mCashLoadId);
        Intrinsics.checkNotNullExpressionValue(optionalFromNullable, "fromNullable(...)");
        return optionalFromNullable;
    }

    /* JADX INFO: renamed from: getEligibleToAvailCashload, reason: from getter */
    public final Boolean getMEligibleToAvailCashload() {
        return this.mEligibleToAvailCashload;
    }

    public final Optional<String> getScannableId() {
        Optional<String> optionalFromNullable = Optional.fromNullable(this.mScannableId);
        Intrinsics.checkNotNullExpressionValue(optionalFromNullable, "fromNullable(...)");
        return optionalFromNullable;
    }

    public final Optional<Money> getSvaCashLoad() {
        if (this.mAmountHistory.size() == 0) {
            Optional<Money> optionalAbsent = Optional.absent();
            Intrinsics.checkNotNullExpressionValue(optionalAbsent, "absent(...)");
            return optionalAbsent;
        }
        List<Money> list = this.mAmountHistory;
        Optional<Money> optionalOf = Optional.of(list.get(list.size() - 1));
        Intrinsics.checkNotNullExpressionValue(optionalOf, "of(...)");
        return optionalOf;
    }

    public final List<Money> getSvaLoadAmountHistory() {
        List<Money> listUnmodifiableList = Collections.unmodifiableList(this.mAmountHistory);
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(...)");
        return listUnmodifiableList;
    }

    public final Optional<String> getTrId() {
        Optional<String> optionalFromNullable = Optional.fromNullable(this.mTrId);
        Intrinsics.checkNotNullExpressionValue(optionalFromNullable, "fromNullable(...)");
        return optionalFromNullable;
    }

    public final boolean isCashLoadRequested() {
        Optional<Money> svaCashLoad = getSvaCashLoad();
        Money money = Money.ZERO;
        return svaCashLoad.or(money).gt(money);
    }

    public final void setCashChangeReturned(Money cashChangeReturned) {
        this.mCashChangeReturned = cashChangeReturned;
    }

    public final void setCashLoad(Money cashLoad) {
        Intrinsics.checkNotNullParameter(cashLoad, "cashLoad");
        this.mAmountHistory.add(cashLoad);
    }

    public final void setCashLoadId(String cashLoadId) {
        this.mCashLoadId = cashLoadId;
    }

    public final void setEligibleToAvailCashload(Boolean eligibleToAvailCashload) {
        this.mEligibleToAvailCashload = eligibleToAvailCashload;
    }

    public final void setScannableId(String scannableId) {
        this.mScannableId = scannableId;
    }

    public final void setTrId(String trId) {
        this.mTrId = trId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.mCashLoadId);
        out.writeString(this.mScannableId);
        out.writeString(this.mTrId);
        out.writeTypedList(this.mAmountHistory);
        Boolean bool = this.mEligibleToAvailCashload;
        out.writeInt((bool == null || !Intrinsics.areEqual(bool, Boolean.TRUE)) ? 0 : 1);
        out.writeInt(this.mCashChangeReturned != null ? 1 : 0);
        Money money = this.mCashChangeReturned;
        if (money != null) {
            out.writeParcelable(money, flags);
        }
    }
}

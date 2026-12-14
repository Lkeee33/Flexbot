package com.amazon.rabbit.payments.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.currency.Money;
import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes16.dex */
public class CashloadContext implements Parcelable {
    public static final CashloadContextCreator CREATOR = new CashloadContextCreator(0);
    private List<Money> mAmountHistory;
    private Money mCashChangeReturned;
    private String mCashLoadId;
    private Boolean mEligibleToAvailCashload;
    private String mScannableId;
    private String mTrId;

    public static class CashloadContextCreator implements Parcelable.Creator<CashloadContext> {
        private CashloadContextCreator() {
        }

        public /* synthetic */ CashloadContextCreator(int i2) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CashloadContext createFromParcel(Parcel parcel) {
            return new CashloadContext(parcel, 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CashloadContext[] newArray(int i2) {
            return new CashloadContext[i2];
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

    public /* synthetic */ CashloadContext(Parcel parcel, int i2) {
        this(parcel);
    }

    private CashloadContext(List<Money> list) {
        this.mAmountHistory = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Optional<Money> getCashChangeReturned() {
        return Optional.fromNullable(this.mCashChangeReturned);
    }

    public Optional<String> getCashLoadId() {
        return Optional.fromNullable(this.mCashLoadId);
    }

    public Boolean getEligibleToAvailCashload() {
        return this.mEligibleToAvailCashload;
    }

    public Optional<String> getScannableId() {
        return Optional.fromNullable(this.mScannableId);
    }

    public Optional<Money> getSvaCashLoad() {
        return this.mAmountHistory.size() == 0 ? Optional.absent() : Optional.of((Money) CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, this.mAmountHistory));
    }

    public List<Money> getSvaLoadAmountHistory() {
        return Collections.unmodifiableList(this.mAmountHistory);
    }

    public Optional<String> getTrId() {
        return Optional.fromNullable(this.mTrId);
    }

    public boolean isCashLoadRequested() {
        Optional<Money> svaCashLoad = getSvaCashLoad();
        Money money = Money.ZERO;
        return svaCashLoad.or(money).gt(money);
    }

    public void setCashChangeReturned(Money money) {
        this.mCashChangeReturned = money;
    }

    public void setCashLoad(Money money) {
        this.mAmountHistory.add(money);
    }

    public void setCashLoadId(String str) {
        this.mCashLoadId = str;
    }

    public void setEligibleToAvailCashload(Boolean bool) {
        this.mEligibleToAvailCashload = bool;
    }

    public void setScannableId(String str) {
        this.mScannableId = str;
    }

    public void setTrId(String str) {
        this.mTrId = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.mCashLoadId);
        parcel.writeString(this.mScannableId);
        parcel.writeString(this.mTrId);
        parcel.writeTypedList(this.mAmountHistory);
        Boolean bool = this.mEligibleToAvailCashload;
        parcel.writeInt((bool == null || !bool.booleanValue()) ? 0 : 1);
        parcel.writeInt(this.mCashChangeReturned != null ? 1 : 0);
        Money money = this.mCashChangeReturned;
        if (money != null) {
            parcel.writeParcelable(money, i2);
        }
    }
}

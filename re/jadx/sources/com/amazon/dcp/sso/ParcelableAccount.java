package com.amazon.dcp.sso;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes23.dex */
public class ParcelableAccount implements Parcelable {
    public static final Parcelable.Creator<ParcelableAccount> CREATOR = new a();
    private final String mAccountName;
    private final String mAccountType;

    /* JADX INFO: compiled from: DCP */
    public class a implements Parcelable.Creator<ParcelableAccount> {
        @Override // android.os.Parcelable.Creator
        public final ParcelableAccount createFromParcel(Parcel parcel) {
            return new ParcelableAccount(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        public final ParcelableAccount[] newArray(int i2) {
            return new ParcelableAccount[i2];
        }
    }

    public ParcelableAccount(Account account) {
        this(account.name, account.type);
    }

    private ParcelableAccount(Parcel parcel) {
        this.mAccountName = parcel.readString();
        this.mAccountType = parcel.readString();
    }

    public /* synthetic */ ParcelableAccount(Parcel parcel, a aVar) {
        this(parcel);
    }

    public ParcelableAccount(String str, String str2) {
        this.mAccountName = str;
        this.mAccountType = str2;
    }

    public static ParcelableAccount[] fromAccounts(Account... accountArr) {
        if (accountArr == null) {
            return null;
        }
        ParcelableAccount[] parcelableAccountArr = new ParcelableAccount[accountArr.length];
        for (int i2 = 0; i2 < accountArr.length; i2++) {
            parcelableAccountArr[i2] = new ParcelableAccount(accountArr[i2]);
        }
        return parcelableAccountArr;
    }

    public static Account[] toAccounts(ParcelableAccount... parcelableAccountArr) {
        if (parcelableAccountArr == null) {
            return null;
        }
        Account[] accountArr = new Account[parcelableAccountArr.length];
        for (int i2 = 0; i2 < parcelableAccountArr.length; i2++) {
            ParcelableAccount parcelableAccount = parcelableAccountArr[i2];
            if (parcelableAccount != null) {
                accountArr[i2] = parcelableAccount.getAccount();
            }
        }
        return accountArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ParcelableAccount parcelableAccount = (ParcelableAccount) obj;
            if (TextUtils.equals(this.mAccountName, parcelableAccount.mAccountName) && TextUtils.equals(this.mAccountType, parcelableAccount.mAccountType)) {
                return true;
            }
        }
        return false;
    }

    public Account getAccount() {
        return new Account(this.mAccountName, this.mAccountType);
    }

    public int hashCode() {
        String str = this.mAccountName;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.mAccountType;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.mAccountName);
        parcel.writeString(this.mAccountType);
    }
}

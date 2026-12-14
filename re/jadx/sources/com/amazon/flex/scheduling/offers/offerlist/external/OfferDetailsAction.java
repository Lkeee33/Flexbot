package com.amazon.flex.scheduling.offers.offerlist.external;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfferDetailsAction.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000fj\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/external/OfferDetailsAction;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "ACCEPT", "ACCEPT_REPLACEMENT", "ACCEPT_WORK_OFFER", "ACCEPT_WORK_ACKNOWLEDGEMENT_OFFER", "ACCEPT_AVAILABLE_NOW_OFFER", "REJECT", "REQUEST", "WITHDRAW", "CHALLENGE_VALIDATION", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum OfferDetailsAction implements Parcelable {
    ACCEPT,
    ACCEPT_REPLACEMENT,
    ACCEPT_WORK_OFFER,
    ACCEPT_WORK_ACKNOWLEDGEMENT_OFFER,
    ACCEPT_AVAILABLE_NOW_OFFER,
    REJECT,
    REQUEST,
    WITHDRAW,
    CHALLENGE_VALIDATION;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final Parcelable.Creator<OfferDetailsAction> CREATOR = new Parcelable.Creator<OfferDetailsAction>() { // from class: com.amazon.flex.scheduling.offers.offerlist.external.OfferDetailsAction.Creator
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OfferDetailsAction createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return OfferDetailsAction.valueOf(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OfferDetailsAction[] newArray(int i2) {
            return new OfferDetailsAction[i2];
        }
    };

    public static EnumEntries<OfferDetailsAction> getEntries() {
        return $ENTRIES;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(name());
    }
}

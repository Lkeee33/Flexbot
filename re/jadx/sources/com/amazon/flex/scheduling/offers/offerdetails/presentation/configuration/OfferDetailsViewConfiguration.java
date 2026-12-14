package com.amazon.flex.scheduling.offers.offerdetails.presentation.configuration;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.driversafety.enforcement.models.EnforcementSummary$$ExternalSyntheticOutline0;
import com.amazon.flex.scheduling.data.offer.model.ParcelableSchedulingExtension;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: OfferDetailsViewConfiguration.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nH\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/presentation/configuration/OfferDetailsViewConfiguration;", "Landroid/os/Parcelable;", "extensions", "", "Lcom/amazon/flex/scheduling/data/offer/model/ParcelableSchedulingExtension;", "<init>", "(Ljava/util/List;)V", "getExtensions", "()Ljava/util/List;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class OfferDetailsViewConfiguration implements Parcelable {
    private final List<ParcelableSchedulingExtension> extensions;
    public static final Parcelable.Creator<OfferDetailsViewConfiguration> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: OfferDetailsViewConfiguration.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OfferDetailsViewConfiguration> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OfferDetailsViewConfiguration createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iM = 0;
            while (iM != i2) {
                iM = LMSigParameters$1$$ExternalSyntheticOutline0.m(OfferDetailsViewConfiguration.class, parcel, arrayList, iM, 1);
            }
            return new OfferDetailsViewConfiguration(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OfferDetailsViewConfiguration[] newArray(int i2) {
            return new OfferDetailsViewConfiguration[i2];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OfferDetailsViewConfiguration() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OfferDetailsViewConfiguration(List<? extends ParcelableSchedulingExtension> extensions) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        this.extensions = extensions;
    }

    public /* synthetic */ OfferDetailsViewConfiguration(List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final List<ParcelableSchedulingExtension> getExtensions() {
        return this.extensions;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Iterator itM = EnforcementSummary$$ExternalSyntheticOutline0.m(this.extensions, dest);
        while (itM.hasNext()) {
            dest.writeParcelable((Parcelable) itM.next(), flags);
        }
    }
}

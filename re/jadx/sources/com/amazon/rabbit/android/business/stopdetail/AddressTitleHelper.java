package com.amazon.rabbit.android.business.stopdetail;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.data.stops.model.Address;
import com.amazon.rabbit.android.data.stops.model.AddressType;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.data.stops.model.StopHelper;
import com.amazon.rabbit.android.shared.view.AddressTitle;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddressTitleHelper.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/business/stopdetail/AddressTitleHelper;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "parseAddressTitle", "Lcom/amazon/rabbit/android/shared/view/AddressTitle;", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "Lcom/amazon/rabbit/android/data/stops/model/Address;", "parseLandmarkAddress", "parseNamedAddress", "parseResidentialAddress", "shouldForceNamedAddress", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AddressTitleHelper {
    public static final int $stable = 8;
    private final Context context;

    @Inject
    public AddressTitleHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public static /* synthetic */ AddressTitle parseAddressTitle$default(AddressTitleHelper addressTitleHelper, Stop stop, Address address, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            address = stop.getAddress();
        }
        return addressTitleHelper.parseAddressTitle(stop, address);
    }

    private final AddressTitle parseLandmarkAddress(Address address) throws IOException {
        String[] addressLines = address.toAddressLines();
        return new AddressTitle(this.context.getString(R.string.stop_detail_address_near_destination, addressLines[2]), addressLines[0], addressLines[1]);
    }

    private final AddressTitle parseNamedAddress(Address address) throws IOException {
        String[] addressLines = address.toAddressLines();
        return new AddressTitle(address.getName(), addressLines[0], addressLines[1]);
    }

    private final AddressTitle parseResidentialAddress(Address address) throws IOException {
        String[] addressLines = address.toAddressLines();
        return new AddressTitle(addressLines[0], null, addressLines[1], 2, null);
    }

    private final boolean shouldForceNamedAddress(Stop stop) {
        return (StopHelper.isPickup(stop) && !StopHelper.isCReturnPickup(stop)) || StopHelper.isLockerDelivery(stop);
    }

    public final AddressTitle parseAddressTitle(Stop stop) {
        Intrinsics.checkNotNullParameter(stop, "stop");
        return parseAddressTitle$default(this, stop, null, 2, null);
    }

    public final AddressTitle parseAddressTitle(Stop stop, Address address) {
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intrinsics.checkNotNullParameter(address, "address");
        if (address.getLandmark().length() > 0) {
            return parseLandmarkAddress(address);
        }
        return (address.getAddressType() == AddressType.COMMERCIAL || shouldForceNamedAddress(stop)) ? parseNamedAddress(address) : parseResidentialAddress(address);
    }
}

package com.amazon.lastmile.mobile.network.address;

import com.amazon.lastmile.mobile.network.MultiAddress;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;

/* JADX INFO: compiled from: AddressStore.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007H&J\"\u0010\b\u001a\u00020\t2\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0014\u0010\u000b\u001a\u00020\t2\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/address/AddressStore;", "", "getAddresses", "", "Lcom/amazon/lastmile/mobile/network/MultiAddress;", "endpointIdentifier", "Ljava/util/UUID;", "Lcom/amazon/lastmile/mobile/network/EndpointIdentifier;", "updateEndpoint", "", MagicStopsDaoConstants.TABLE_STOP_ADDRESSES, "removeEndpoint", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AddressStore {
    Set<MultiAddress> getAddresses(UUID endpointIdentifier);

    void removeEndpoint(UUID endpointIdentifier);

    void updateEndpoint(UUID endpointIdentifier, Set<MultiAddress> addresses);
}

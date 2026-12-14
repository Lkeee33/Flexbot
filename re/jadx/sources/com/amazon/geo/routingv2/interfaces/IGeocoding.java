package com.amazon.geo.routingv2.interfaces;

import com.amazon.geo.client.navigation.GCSGeocoderCallback;
import com.amazon.geo.client.navigation.QueryAddress;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: IGeocoding.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J;\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&¢\u0006\u0002\u0010\rJ<\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0010j\b\u0012\u0004\u0012\u00020\u0007`\u00112\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/geo/routingv2/interfaces/IGeocoding;", "", "getGeocode", "", "country", "", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "Lcom/amazon/geo/client/navigation/QueryAddress;", DeviceInformationInspector.LANGUAGE, "maxResults", "", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/geo/client/navigation/GCSGeocoderCallback;", "(Ljava/lang/String;Lcom/amazon/geo/client/navigation/QueryAddress;Ljava/lang/String;Ljava/lang/Integer;Lcom/amazon/geo/client/navigation/GCSGeocoderCallback;)V", "getGeocodes", MagicStopsDaoConstants.TABLE_STOP_ADDRESSES, "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IGeocoding {
    void getGeocode(String country, QueryAddress address, String language, Integer maxResults, GCSGeocoderCallback callback);

    void getGeocodes(String country, ArrayList<QueryAddress> addresses, String language, GCSGeocoderCallback callback);
}

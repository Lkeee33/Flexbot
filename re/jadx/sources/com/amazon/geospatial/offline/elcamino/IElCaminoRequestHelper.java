package com.amazon.geospatial.offline.elcamino;

import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: IElCaminoRequestHelper.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&J\u0014\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/elcamino/IElCaminoRequestHelper;", "", "getElCaminoEndpoint", "", "country", "getMetadata", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IElCaminoRequestHelper {

    /* JADX INFO: compiled from: IElCaminoRequestHelper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ String getElCaminoEndpoint$default(IElCaminoRequestHelper iElCaminoRequestHelper, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getElCaminoEndpoint");
        }
        if ((i2 & 1) != 0) {
            str = null;
        }
        return iElCaminoRequestHelper.getElCaminoEndpoint(str);
    }

    String getElCaminoEndpoint(String country);

    Map<String, String> getMetadata();
}

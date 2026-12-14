package com.amazon.geospatial.offline.elcamino;

import a.F$$ExternalSyntheticOutline3;
import com.amazon.geo.client.navigation.Http;
import com.amazon.geo.client.navigation.HttpCallback;
import com.amazon.geo.client.navigation.HttpResponse;
import com.amazon.geo.client.navigation.NetworkService;
import com.amazon.geo.mapsv2.texmex.IConfigManager;
import com.amazon.geo.mapsv2.texmex.treatments.TreatmentExtensionsKt;
import com.amazon.majixplatform.log.MLog;
import com.amazon.majixplatform.texmex.MajixPlatformConfigConstants;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.amazon.texmexconfig.models.Treatment;
import com.amazonaws.services.s3.internal.Constants;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ECHttp.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0006\b\u0016\u0018\u0000 )2\u00020\u0001:\u0001)B)\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ`\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\"\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0014j\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f`\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002Jx\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\"\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0014j\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f`\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016JF\u0010\"\u001a\u00020!2\u0006\u0010\u000e\u001a\u00020\u000f2\"\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0014j\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f`\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016JV\u0010#\u001a\u00020!2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020$2\u0006\u0010%\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016JF\u0010&\u001a\u00020!2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0012H\u0016Jv\u0010'\u001a\u00020!2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\"\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0014j\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f`\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020$2\u0006\u0010%\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010(\u001a\u00020\u0012H\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/amazon/geospatial/offline/elcamino/ECHttp;", "Lcom/amazon/geo/client/navigation/Http;", "metricDelegate", "Lcom/amazon/geospatial/offline/elcamino/MetricDelegate;", "configManager", "Lcom/amazon/geo/mapsv2/texmex/IConfigManager;", "queue", "Lcom/android/volley/RequestQueue;", "<init>", "(Lcom/amazon/geospatial/offline/elcamino/MetricDelegate;Lcom/amazon/geo/mapsv2/texmex/IConfigManager;Lcom/android/volley/RequestQueue;)V", "createRequest", "Lcom/amazon/geospatial/offline/elcamino/ElCaminoRequest;", "method", "", Constants.URL_ENCODING, "", "payload", "compressPayload", "", "headers", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/geo/client/navigation/HttpCallback;", "networkService", "Lcom/amazon/geo/client/navigation/NetworkService;", "maxNumRetries", "initialTimeoutMs", "backoffMultiplier", "", "cancelRequest", "", "tag", "", "getUrl", "retryableGetUrl", "", "delayMs", "postUrl", "retryablePostUrl", "retainContentEncodingHeader", "Companion", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ECHttp extends Http {
    private static final short DEFAULT_STATUS_CODE = -1;
    private static final String GROUND_CONTROL_SERVICE_V3 = "GroundControlServiceV3";
    private static final String GROUND_CONTROL_SERVICE_V3_ENABLED = "enabled";
    private static final String TAG = "ElCaminoHttp";
    private final IConfigManager configManager;
    private final MetricDelegate metricDelegate;
    private final RequestQueue queue;

    public ECHttp(MetricDelegate metricDelegate, IConfigManager iConfigManager, RequestQueue queue) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        this.metricDelegate = metricDelegate;
        this.configManager = iConfigManager;
        this.queue = queue;
        ECLog.INSTANCE.d(TAG, "created ElCaminoHttp object");
    }

    public /* synthetic */ ECHttp(MetricDelegate metricDelegate, IConfigManager iConfigManager, RequestQueue requestQueue, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : metricDelegate, (i2 & 2) != 0 ? null : iConfigManager, requestQueue);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECHttp(MetricDelegate metricDelegate, RequestQueue queue) {
        this(metricDelegate, null, queue, 2, null);
        Intrinsics.checkNotNullParameter(queue, "queue");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECHttp(RequestQueue queue) {
        this(null, null, queue, 3, null);
        Intrinsics.checkNotNullParameter(queue, "queue");
    }

    private final ElCaminoRequest createRequest(int method, String url, String payload, boolean compressPayload, HashMap<String, String> headers, HttpCallback callback, NetworkService networkService) {
        ElCaminoRequest elCaminoRequest = new ElCaminoRequest(method, url, networkService, Gzip.INSTANCE.compressRequest(payload, headers, compressPayload, retainContentEncodingHeader()), headers, this.metricDelegate, this.configManager, new ECHttp$$ExternalSyntheticLambda2(callback), new ECHttp$$ExternalSyntheticLambda3(callback));
        elCaminoRequest.setShouldCache(false);
        return elCaminoRequest;
    }

    private final ElCaminoRequest createRequest(int method, String url, String payload, boolean compressPayload, HashMap<String, String> headers, final HttpCallback callback, NetworkService networkService, int maxNumRetries, int initialTimeoutMs, float backoffMultiplier) {
        ElCaminoRequest elCaminoRequest = new ElCaminoRequest(method, url, networkService, Gzip.INSTANCE.compressRequest(payload, headers, compressPayload, retainContentEncodingHeader()), headers, this.metricDelegate, this.configManager, maxNumRetries, initialTimeoutMs, backoffMultiplier, new ECHttp$$ExternalSyntheticLambda0(callback), new Response.ErrorListener() { // from class: com.amazon.geospatial.offline.elcamino.ECHttp$$ExternalSyntheticLambda1
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                ECHttp.createRequest$lambda$3(callback, volleyError);
            }
        });
        elCaminoRequest.setShouldCache(false);
        return elCaminoRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createRequest$lambda$0(HttpCallback httpCallback, NetworkResponse networkResponse) {
        String strDecompressResponse = Gzip.INSTANCE.decompressResponse(networkResponse != null ? networkResponse.data : null, networkResponse != null ? networkResponse.headers : null);
        ECLog eCLog = ECLog.INSTANCE;
        int i2 = networkResponse.statusCode;
        Map<String, String> map = networkResponse.headers;
        eCLog.v(TAG, "HTTP Response: " + i2);
        eCLog.v(TAG, "Response headers: " + map);
        eCLog.v(TAG, "Response payload: " + strDecompressResponse);
        boolean z2 = strDecompressResponse == null;
        HashMap map2 = new HashMap(map);
        if (strDecompressResponse == null) {
            strDecompressResponse = "";
        }
        HttpResponse httpResponse = new HttpResponse(z2, map2, strDecompressResponse, (short) networkResponse.statusCode);
        if (httpCallback != null) {
            httpCallback.onSuccessResponse(httpResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createRequest$lambda$1(HttpCallback httpCallback, VolleyError volleyError) {
        ECLog.INSTANCE.e(TAG, "onErrorResponse: " + volleyError);
        NetworkResponse networkResponse = volleyError != null ? volleyError.networkResponse : null;
        if (networkResponse == null) {
            if (httpCallback != null) {
                httpCallback.onNetworkError((short) -1, volleyError.toString());
                return;
            }
            return;
        }
        String strDecompressResponse = Gzip.INSTANCE.decompressResponse(networkResponse.data, networkResponse.headers);
        if (httpCallback != null) {
            short s2 = (short) networkResponse.statusCode;
            if (strDecompressResponse == null) {
                strDecompressResponse = "[No error message]";
            }
            httpCallback.onNetworkError(s2, strDecompressResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createRequest$lambda$2(HttpCallback httpCallback, NetworkResponse networkResponse) {
        String strDecompressResponse = Gzip.INSTANCE.decompressResponse(networkResponse != null ? networkResponse.data : null, networkResponse != null ? networkResponse.headers : null);
        ECLog eCLog = ECLog.INSTANCE;
        int i2 = networkResponse.statusCode;
        Map<String, String> map = networkResponse.headers;
        eCLog.v(TAG, "HTTP Response: " + i2);
        eCLog.v(TAG, "Response headers: " + map);
        eCLog.v(TAG, "Response payload: " + strDecompressResponse);
        boolean z2 = strDecompressResponse == null;
        HashMap map2 = new HashMap(map);
        if (strDecompressResponse == null) {
            strDecompressResponse = "";
        }
        HttpResponse httpResponse = new HttpResponse(z2, map2, strDecompressResponse, (short) networkResponse.statusCode);
        if (httpCallback != null) {
            httpCallback.onSuccessResponse(httpResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createRequest$lambda$3(HttpCallback httpCallback, VolleyError volleyError) {
        ECLog.INSTANCE.e(TAG, "onErrorResponse: " + volleyError);
        NetworkResponse networkResponse = volleyError != null ? volleyError.networkResponse : null;
        if (networkResponse == null) {
            if (httpCallback != null) {
                httpCallback.onNetworkError((short) -1, volleyError.toString());
                return;
            }
            return;
        }
        String strDecompressResponse = Gzip.INSTANCE.decompressResponse(networkResponse.data, networkResponse.headers);
        if (httpCallback != null) {
            short s2 = (short) networkResponse.statusCode;
            if (strDecompressResponse == null) {
                strDecompressResponse = "[No error message]";
            }
            httpCallback.onNetworkError(s2, strDecompressResponse);
        }
    }

    private final boolean retainContentEncodingHeader() {
        Treatment treatment;
        IConfigManager iConfigManager = this.configManager;
        if (iConfigManager == null || (treatment = iConfigManager.getTreatment(MajixPlatformConfigConstants.CONFIG_NAME_CLIENT_CONFIG, GROUND_CONTROL_SERVICE_V3)) == null) {
            return false;
        }
        return TreatmentExtensionsKt.getValueAsBoolean(treatment, "enabled", false);
    }

    @Override // com.amazon.geo.client.navigation.Http
    public void cancelRequest(long tag) {
        MLog mLog = MLog.INSTANCE;
        RequestQueue requestQueue = this.queue;
        Long lValueOf = Long.valueOf(tag);
        synchronized (requestQueue.mCurrentRequests) {
            try {
                for (Request request : requestQueue.mCurrentRequests) {
                    if (request.getTag() == lValueOf) {
                        request.cancel();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.amazon.geo.client.navigation.Http
    public long getUrl(String url, HashMap<String, String> headers, HttpCallback callback, NetworkService networkService) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(networkService, "networkService");
        ECLog.INSTANCE.v(TAG, "GET request url=" + url + " headers=" + headers);
        long mostSignificantBits = UUID.randomUUID().getMostSignificantBits();
        ElCaminoRequest elCaminoRequestCreateRequest = createRequest(0, url, null, false, headers, callback, networkService);
        elCaminoRequestCreateRequest.setTag(Long.valueOf(mostSignificantBits));
        elCaminoRequestCreateRequest.setRequestQueueTimeToNow();
        this.queue.add(elCaminoRequestCreateRequest);
        return mostSignificantBits;
    }

    @Override // com.amazon.geo.client.navigation.Http
    public long postUrl(String url, String payload, HashMap<String, String> headers, HttpCallback callback, NetworkService networkService, boolean compressPayload) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(networkService, "networkService");
        ECLog.INSTANCE.v(TAG, "POST request url=" + url + " headers=" + headers + " payload=" + payload + ", compressPayload;" + compressPayload);
        long mostSignificantBits = UUID.randomUUID().getMostSignificantBits();
        ElCaminoRequest elCaminoRequestCreateRequest = createRequest(1, url, payload, compressPayload, headers, callback, networkService);
        elCaminoRequestCreateRequest.setTag(Long.valueOf(mostSignificantBits));
        elCaminoRequestCreateRequest.setRequestQueueTimeToNow();
        this.queue.add(elCaminoRequestCreateRequest);
        return mostSignificantBits;
    }

    @Override // com.amazon.geo.client.navigation.Http
    public long retryableGetUrl(String url, HashMap<String, String> headers, HttpCallback callback, NetworkService networkService, byte maxNumRetries, int delayMs, int initialTimeoutMs, float backoffMultiplier) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(networkService, "networkService");
        ECLog eCLog = ECLog.INSTANCE;
        StringBuilder sb = new StringBuilder("GET request url=");
        sb.append(url);
        sb.append(" headers=");
        sb.append(headers);
        sb.append(" maxNumRetries=");
        MetricSchema$$ExternalSyntheticOutline1.m(maxNumRetries, initialTimeoutMs, ", initialTimeoutMs=", ", backoffMultiplier=", sb);
        sb.append(backoffMultiplier);
        eCLog.v(TAG, sb.toString());
        long mostSignificantBits = UUID.randomUUID().getMostSignificantBits();
        ElCaminoRequest elCaminoRequestCreateRequest = createRequest(0, url, null, false, headers, callback, networkService, maxNumRetries, initialTimeoutMs, backoffMultiplier);
        elCaminoRequestCreateRequest.setTag(Long.valueOf(mostSignificantBits));
        elCaminoRequestCreateRequest.setRequestQueueTimeToNow();
        this.queue.add(elCaminoRequestCreateRequest);
        return mostSignificantBits;
    }

    @Override // com.amazon.geo.client.navigation.Http
    public long retryablePostUrl(String url, String payload, HashMap<String, String> headers, HttpCallback callback, NetworkService networkService, boolean compressPayload, byte maxNumRetries, int delayMs, int initialTimeoutMs, float backoffMultiplier) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(networkService, "networkService");
        ECLog eCLog = ECLog.INSTANCE;
        StringBuilder sb = new StringBuilder("POST request url=");
        sb.append(url);
        sb.append(" headers=");
        sb.append(headers);
        sb.append(" payload=");
        F$$ExternalSyntheticOutline3.m(maxNumRetries, payload, " maxNumRetries=", ", initialTimeoutMs=", sb);
        sb.append(initialTimeoutMs);
        sb.append(", backoffMultiplier=");
        sb.append(backoffMultiplier);
        sb.append(", compressPayload;");
        sb.append(compressPayload);
        eCLog.v(TAG, sb.toString());
        long mostSignificantBits = UUID.randomUUID().getMostSignificantBits();
        ElCaminoRequest elCaminoRequestCreateRequest = createRequest(1, url, payload, compressPayload, headers, callback, networkService, maxNumRetries, initialTimeoutMs, backoffMultiplier);
        elCaminoRequestCreateRequest.setTag(Long.valueOf(mostSignificantBits));
        elCaminoRequestCreateRequest.setRequestQueueTimeToNow();
        this.queue.add(elCaminoRequestCreateRequest);
        return mostSignificantBits;
    }
}

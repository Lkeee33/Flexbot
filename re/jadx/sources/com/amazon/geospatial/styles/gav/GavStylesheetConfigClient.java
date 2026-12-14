package com.amazon.geospatial.styles.gav;

import com.amazon.geospatial.styles.Stylesheet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: GavStylesheetConfigClient.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\"\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\rH&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/styles/gav/GavStylesheetConfigClient;", "", "getCachedStylesheets", "", "Lcom/amazon/geospatial/styles/Stylesheet;", "isServingFallbackSource", "", "stylesheetId", "", "refresh", "", "force", "onUpdated", "Lkotlin/Function0;", "Companion", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GavStylesheetConfigClient {
    public static final String ASSET_PROBE_SERVICE_NAME = "GAVAssetProbe";
    public static final String CONFIG_SERVICE_NAME = "GAVStylesheetConfig";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String METRIC_TAG = "GAV";
    public static final String SOURCE_FALLBACK = "fallbackSource";
    public static final String SOURCE_GAV = "gav";
    public static final String SOURCE_GAV_PARTIAL = "gav_partial";
    public static final String SOURCE_TEXMEX = "texmex";
    public static final String STATUS_NO_AUTH_TOKEN = "no_auth_token";
    public static final String STATUS_PARSE_ERROR = "parse_error";
    public static final String STATUS_TRANSPORT_ERROR = "-1";
    public static final String STYLESHEET_SOURCE_KEY = "gav_stylesheet_source";

    /* JADX INFO: compiled from: GavStylesheetConfigClient.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/geospatial/styles/gav/GavStylesheetConfigClient$Companion;", "", "<init>", "()V", "CONFIG_SERVICE_NAME", "", "ASSET_PROBE_SERVICE_NAME", "METRIC_TAG", "STYLESHEET_SOURCE_KEY", "SOURCE_GAV", "SOURCE_GAV_PARTIAL", "SOURCE_TEXMEX", "SOURCE_FALLBACK", "STATUS_TRANSPORT_ERROR", "STATUS_NO_AUTH_TOKEN", "STATUS_PARSE_ERROR", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String ASSET_PROBE_SERVICE_NAME = "GAVAssetProbe";
        public static final String CONFIG_SERVICE_NAME = "GAVStylesheetConfig";
        public static final String METRIC_TAG = "GAV";
        public static final String SOURCE_FALLBACK = "fallbackSource";
        public static final String SOURCE_GAV = "gav";
        public static final String SOURCE_GAV_PARTIAL = "gav_partial";
        public static final String SOURCE_TEXMEX = "texmex";
        public static final String STATUS_NO_AUTH_TOKEN = "no_auth_token";
        public static final String STATUS_PARSE_ERROR = "parse_error";
        public static final String STATUS_TRANSPORT_ERROR = "-1";
        public static final String STYLESHEET_SOURCE_KEY = "gav_stylesheet_source";

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: GavStylesheetConfigClient.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void refresh$default(GavStylesheetConfigClient gavStylesheetConfigClient, boolean z2, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refresh");
        }
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        gavStylesheetConfigClient.refresh(z2, function0);
    }

    List<Stylesheet> getCachedStylesheets();

    boolean isServingFallbackSource(String stylesheetId);

    void refresh(boolean force, Function0<Unit> onUpdated);
}

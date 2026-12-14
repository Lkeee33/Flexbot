package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.http;

import android.util.Log;
import com.amazonaws.Request;
import com.amazonaws.Response;
import com.amazonaws.handlers.RequestHandler2;
import com.amazonaws.mobileconnectors.amazonmobileanalytics.AnalyticsEvent;
import com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.system.Connectivity;
import com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.util.DateUtil;
import com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.util.StringUtil;
import com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.event.InternalEventClient;
import com.amazonaws.services.s3.internal.Constants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public class RequestTimingHandler extends RequestHandler2 {
    public static final String REQUESTATTEMPTS_HEADER = "x-amzn-RequestAttempts";
    public static final String REQUESTTIME_HEADER = "x-amzn-RequestTime";
    public static final String SERVERINFO_HEADER = "x-amzn-ServerInfo";
    private static final String TAG = "RequestTimingHandler";
    private static final String TIMEZONE_FORMAT = "Z";
    private final Connectivity connectivity;
    private int contentLength;
    private DateFormat df = DateUtil.createLocaleIndependentDateFormatter(TIMEZONE_FORMAT);
    private final InternalEventClient eventClient;
    private long startTime;

    public RequestTimingHandler(Connectivity connectivity, InternalEventClient internalEventClient) {
        this.eventClient = internalEventClient;
        this.connectivity = connectivity;
    }

    private synchronized String getTimeZone() {
        return this.df.format(new Date());
    }

    @Override // com.amazonaws.handlers.RequestHandler2
    public void afterError(Request<?> request, Response<?> response, Exception exc) {
    }

    @Override // com.amazonaws.handlers.RequestHandler2
    public void afterResponse(Request<?> request, Response<?> response) {
        double dDoubleValue;
        double d2;
        InternalEventClient internalEventClient;
        if (response == null) {
            return;
        }
        try {
            Map<String, String> headers = response.getHttpResponse().getHeaders();
            String str = headers.get(REQUESTTIME_HEADER);
            long jCurrentTimeMillis = this.startTime - System.currentTimeMillis();
            if (str != null && str.trim().length() > 0) {
                try {
                    jCurrentTimeMillis = Long.parseLong(str.trim());
                } catch (NumberFormatException unused) {
                }
            }
            try {
                dDoubleValue = Double.valueOf(Long.toString(jCurrentTimeMillis)).doubleValue();
            } catch (NumberFormatException e2) {
                Log.e(TAG, "Couldn't convert response time to double format", e2);
                dDoubleValue = -1.0d;
            }
            String str2 = headers.get(REQUESTATTEMPTS_HEADER);
            if (str2 == null || str2.trim().length() <= 0) {
                d2 = 0.0d;
            } else {
                try {
                    d2 = Double.parseDouble(str2.trim());
                } catch (NumberFormatException unused2) {
                    d2 = 0.0d;
                }
            }
            String str3 = headers.get(SERVERINFO_HEADER);
            if (!StringUtil.isNullOrEmpty(str) && (internalEventClient = this.eventClient) != null) {
                AnalyticsEvent analyticsEventWithMetric = internalEventClient.createEvent("_httpRequestTiming").withAttribute(Constants.URL_ENCODING, request.getEndpoint().toURL().toString()).withAttribute("responseCode", Integer.toString(response.getHttpResponse().getStatusCode())).withAttribute("timeZone", getTimeZone()).withMetric("attempts", Double.valueOf(d2)).withMetric("totalTime", Double.valueOf(dDoubleValue)).withMetric("requestSize", Double.valueOf(this.contentLength));
                String str4 = "UNKNOWN";
                Connectivity connectivity = this.connectivity;
                if (connectivity != null) {
                    if (connectivity.hasWifi()) {
                        str4 = "WIFI";
                    } else if (this.connectivity.hasWAN()) {
                        str4 = "WAN";
                    }
                }
                analyticsEventWithMetric.withAttribute("network", str4);
                if (str3 != null) {
                    analyticsEventWithMetric.withAttribute("serverInfo", str3);
                }
                this.eventClient.recordEvent(analyticsEventWithMetric);
            }
        } catch (Exception e3) {
            Log.e(TAG, "Unable to record _RequestTime event", e3);
        }
    }

    @Override // com.amazonaws.handlers.RequestHandler2
    public void beforeRequest(Request<?> request) {
        this.startTime = System.currentTimeMillis();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        InputStream content = request.getContent();
        while (true) {
            try {
                int i2 = content.read();
                if (i2 == -1) {
                    this.contentLength = byteArrayOutputStream.size();
                    request.setContent(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
                    return;
                }
                byteArrayOutputStream.write(i2);
            } catch (IOException e2) {
                Log.e(TAG, "Cannot read content of request");
                throw new RuntimeException(e2);
            }
        }
    }
}

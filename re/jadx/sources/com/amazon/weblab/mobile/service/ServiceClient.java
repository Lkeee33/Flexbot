package com.amazon.weblab.mobile.service;

import android.net.TrafficStats;
import android.net.Uri;
import com.amazon.weblab.mobile.model.MobileWeblabException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
class ServiceClient {
    private static final String CACHE_CONTROL_HEADER = "Cache-Control";
    private static final Charset CHARSET_UTF_8 = Charset.forName("UTF-8");
    private static final int EXPERIMENTS_THREAD_ID = 87561;
    protected static final int MAX_REQUEST_LINE_SIZE = 8190;
    private static final String NO_CACHE = "no-cache";
    private static final String SCHEME = "https";
    private static final int THROTTLED_REQUEST_STATUS_CODE = 429;
    private static final String UNKNOWN = "Unknown";
    private int mMaxNumOfRetries;
    private String mWeblabClientIdentifier;

    public ServiceClient(int i2, String str) {
        this.mMaxNumOfRetries = 0;
        if (i2 < 0) {
            throw new IllegalArgumentException("maxNumOfRetries can't be less than 0.");
        }
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("weblabClientIdentifier can't be null nor empty");
        }
        this.mMaxNumOfRetries = i2;
        this.mWeblabClientIdentifier = str;
    }

    private void buildBaseUrl(Uri.Builder builder, String str) {
        builder.scheme("https");
        builder.encodedAuthority(str);
    }

    private ServiceResponse createResponse(HttpURLConnection httpURLConnection) throws IOException {
        return new ServiceResponse(httpURLConnection.getHeaderFields(), readPayload(httpURLConnection.getInputStream()), this.mWeblabClientIdentifier);
    }

    private String readPayload(InputStream inputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, CHARSET_UTF_8));
        try {
            char[] cArr = new char[1024];
            while (true) {
                int i2 = bufferedReader.read(cArr);
                if (i2 <= 0) {
                    bufferedReader.close();
                    return sb.toString();
                }
                sb.append(cArr, 0, i2);
            }
        } catch (Throwable th) {
            bufferedReader.close();
            throw th;
        }
    }

    public ServiceResponse invoke(String str, ServiceRequest serviceRequest) throws MobileWeblabException, IOException, UriTooLongException {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("basePath can't be null.");
        }
        if (serviceRequest == null) {
            throw new IllegalArgumentException("request can't be null.");
        }
        Uri.Builder builder = new Uri.Builder();
        buildBaseUrl(builder, str);
        serviceRequest.appendParamToUrl(builder);
        int length = builder.toString().length();
        if (length >= MAX_REQUEST_LINE_SIZE) {
            throw new UriTooLongException("Request line too long", length);
        }
        URL url = new URL(builder.toString());
        int threadStatsTag = TrafficStats.getThreadStatsTag();
        TrafficStats.setThreadStatsTag(EXPERIMENTS_THREAD_ID);
        for (int i2 = 0; i2 <= this.mMaxNumOfRetries; i2++) {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            try {
                httpURLConnection.setRequestProperty("Cache-Control", NO_CACHE);
                for (Map.Entry<String, String> entry : serviceRequest.getHttpHeaders().entrySet()) {
                    httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                }
                String strConstructPayload = serviceRequest.constructPayload();
                if (strConstructPayload != null) {
                    byte[] bytes = strConstructPayload.getBytes(CHARSET_UTF_8);
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.getOutputStream().write(bytes);
                }
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode == 204) {
                    ServiceResponse serviceResponse = new ServiceResponse(httpURLConnection.getHeaderFields());
                    try {
                        if (httpURLConnection.getOutputStream() != null) {
                            httpURLConnection.getOutputStream().close();
                        }
                    } catch (IOException unused) {
                    }
                    try {
                        if (httpURLConnection.getInputStream() != null) {
                            httpURLConnection.getInputStream().close();
                        }
                    } catch (IOException unused2) {
                    }
                    try {
                        if (httpURLConnection.getErrorStream() != null) {
                            httpURLConnection.getErrorStream().close();
                        }
                    } catch (IOException unused3) {
                    }
                    httpURLConnection.disconnect();
                    TrafficStats.setThreadStatsTag(threadStatsTag);
                    return serviceResponse;
                }
                if (responseCode == 200) {
                    ServiceResponse serviceResponseCreateResponse = createResponse(httpURLConnection);
                    try {
                        if (httpURLConnection.getOutputStream() != null) {
                            httpURLConnection.getOutputStream().close();
                        }
                    } catch (IOException unused4) {
                    }
                    try {
                        if (httpURLConnection.getInputStream() != null) {
                            httpURLConnection.getInputStream().close();
                        }
                    } catch (IOException unused5) {
                    }
                    try {
                        if (httpURLConnection.getErrorStream() != null) {
                            httpURLConnection.getErrorStream().close();
                        }
                    } catch (IOException unused6) {
                    }
                    httpURLConnection.disconnect();
                    TrafficStats.setThreadStatsTag(threadStatsTag);
                    return serviceResponseCreateResponse;
                }
                if (responseCode == 414) {
                    throw new UriTooLongException("Request too long", length);
                }
                if (responseCode == 429) {
                    throw new ThrottledServiceCallException("Request was throttled");
                }
                String payload = "Unknown";
                if (responseCode < 500 || responseCode > 599) {
                    if (httpURLConnection.getErrorStream() != null) {
                        payload = readPayload(httpURLConnection.getErrorStream());
                    }
                    throw new IOException("Service doesn't respond OK or No Content. Response message: " + httpURLConnection.getResponseMessage() + ". Detail: " + payload);
                }
                if (httpURLConnection.getErrorStream() != null) {
                    payload = readPayload(httpURLConnection.getErrorStream());
                }
                throw new InternalServerErrorException("Service doesn't respond OK or No Content. Response message: " + httpURLConnection.getResponseMessage() + ". Detail: " + payload);
            } catch (IOException e2) {
                try {
                    if (i2 >= this.mMaxNumOfRetries) {
                        throw e2;
                    }
                    if (httpURLConnection != null) {
                        try {
                            if (httpURLConnection.getOutputStream() != null) {
                                httpURLConnection.getOutputStream().close();
                            }
                        } catch (IOException unused7) {
                        }
                        try {
                            if (httpURLConnection.getInputStream() != null) {
                                httpURLConnection.getInputStream().close();
                            }
                        } catch (IOException unused8) {
                        }
                        try {
                            if (httpURLConnection.getErrorStream() != null) {
                                httpURLConnection.getErrorStream().close();
                            }
                        } catch (IOException unused9) {
                        }
                        httpURLConnection.disconnect();
                    }
                    TrafficStats.setThreadStatsTag(threadStatsTag);
                } catch (Throwable th) {
                    if (httpURLConnection != null) {
                        try {
                            if (httpURLConnection.getOutputStream() != null) {
                                httpURLConnection.getOutputStream().close();
                            }
                        } catch (IOException unused10) {
                        }
                        try {
                            if (httpURLConnection.getInputStream() != null) {
                                httpURLConnection.getInputStream().close();
                            }
                        } catch (IOException unused11) {
                        }
                        try {
                            if (httpURLConnection.getErrorStream() != null) {
                                httpURLConnection.getErrorStream().close();
                            }
                        } catch (IOException unused12) {
                        }
                        httpURLConnection.disconnect();
                    }
                    TrafficStats.setThreadStatsTag(threadStatsTag);
                    throw th;
                }
            } catch (ArrayIndexOutOfBoundsException e3) {
                throw new IOException("OkHttp client threw an ArrayIndexOutOfBoundsException", e3);
            }
        }
        throw new IOException("Exceeds max number of retries.");
    }
}

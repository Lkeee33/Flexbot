package com.amazon.switchyard.logging.util;

import android.util.Log;
import java.io.IOException;
import javax.inject.Inject;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.message.BasicHttpResponse;

/* JADX INFO: loaded from: classes18.dex */
public class ExponentialRetryHelper {
    private static final int COEFFICIENT = 2;
    private static final int MAXIMUM_DELAY_MILLIS = 2000;
    private static final int MAX_RETRY_COUNT = 3;
    private static final int MINIMUM_DELAY_MILLIS = 200;
    private static final int MULTIPLIER_MILLIS = 100;
    private static final String TAG = "com.amazon.switchyard.logging.util.ExponentialRetryHelper";
    private int minimumDelayMillis = 200;
    private int maximumDelayMillis = 2000;
    private int maxRetryCount = 3;
    private int multiplier = 100;

    @Inject
    public ExponentialRetryHelper() {
    }

    private long getDelayInMillisForNextRetry(int i2) {
        long jPow = (((long) Math.pow(2.0d, i2)) * ((long) this.multiplier)) + ((long) this.minimumDelayMillis);
        int i3 = this.maximumDelayMillis;
        return jPow > ((long) i3) ? i3 : jPow;
    }

    public HttpResponse executeHttpPostWithRetries(HttpClient httpClient, HttpPost httpPost) throws IOException {
        BasicHttpResponse basicHttpResponse;
        IOException e2;
        IOException iOException = null;
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        BasicHttpResponse basicHttpResponse2 = null;
        do {
            try {
                try {
                    basicHttpResponse = (BasicHttpResponse) httpClient.execute(httpPost);
                    try {
                        int statusCode = basicHttpResponse.getStatusLine().getStatusCode();
                        z2 = statusCode == 200 || statusCode < 500 || statusCode > 599;
                        if (!z2) {
                            try {
                                Thread.sleep(getDelayInMillisForNextRetry(i2));
                            } catch (InterruptedException e3) {
                                Log.e(TAG, "Failed to delay before next retry of " + i2, e3);
                            }
                            i2++;
                        }
                        if (z3) {
                            throw iOException;
                        }
                    } catch (IOException e4) {
                        e2 = e4;
                        Log.e(TAG, "exception happened when executing the post request, will retry...", e2);
                        if (i2 == this.maxRetryCount) {
                            iOException = e2;
                            z3 = true;
                        }
                        if (!z2) {
                            try {
                                Thread.sleep(getDelayInMillisForNextRetry(i2));
                            } catch (InterruptedException e5) {
                                Log.e(TAG, "Failed to delay before next retry of " + i2, e5);
                            }
                            i2++;
                        }
                        if (z3) {
                            throw iOException;
                        }
                    }
                } catch (IOException e6) {
                    basicHttpResponse = basicHttpResponse2;
                    e2 = e6;
                }
                basicHttpResponse2 = basicHttpResponse;
                if (z2) {
                    break;
                }
            } catch (Throwable th) {
                if (!z2) {
                    try {
                        Thread.sleep(getDelayInMillisForNextRetry(i2));
                    } catch (InterruptedException e7) {
                        Log.e(TAG, "Failed to delay before next retry of " + i2, e7);
                    }
                }
                if (z3) {
                    throw iOException;
                }
                throw th;
            }
        } while (i2 <= this.maxRetryCount);
        return basicHttpResponse2;
    }
}

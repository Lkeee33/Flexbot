package com.amazon.client.metrics.thirdparty.configuration;

import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.dp.logger.DPLogger;
import com.amazonaws.services.s3.Headers;
import com.amplifyframework.core.model.ModelIdentifier;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Random;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes23.dex */
public class MetricsBloomFilterS3Syncer {
    protected static final String EXPECTED_CONTENT_TYPE = "binary/octet-stream";
    private static final DPLogger log = new DPLogger((Class<?>) MetricsBloomFilterS3Syncer.class);
    private Random mRandom = new Random();

    private URL constructUrl(MetricsAllowlistConfiguration metricsAllowlistConfiguration) {
        String domain = metricsAllowlistConfiguration.getDomain();
        int iNextInt = this.mRandom.nextInt(metricsAllowlistConfiguration.getPrefixMirrors());
        String key = metricsAllowlistConfiguration.getKey();
        StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(iNextInt, "https://", domain, "/", "/");
        sbM.append(key);
        try {
            return new URL(sbM.toString());
        } catch (MalformedURLException e2) {
            log.error("constructUrl", "Malformed URL encountered! Exception is " + e2.getMessage(), new Object[0]);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.net.HttpURLConnection] */
    public byte[] downloadFilterFromS3(MetricsAllowlistConfiguration metricsAllowlistConfiguration) throws Throwable {
        HttpsURLConnection httpsConnection;
        DPLogger dPLogger = log;
        dPLogger.debug("downloadFilterFromS3", "Beginning syncing of Bloom Filter from S3", new Object[0]);
        URL urlConstructUrl = constructUrl(metricsAllowlistConfiguration);
        ?? r4 = 0;
        try {
            if (urlConstructUrl == null) {
                return null;
            }
            try {
                httpsConnection = getHttpsConnection(urlConstructUrl);
                try {
                    if (httpsConnection.getResponseCode() != 200) {
                        dPLogger.warn("downloadFilterFromS3", "Non-200 response code returned. Allowlist skipped!", new Object[0]);
                        httpsConnection.disconnect();
                        return null;
                    }
                    String eTag = metricsAllowlistConfiguration.getETag();
                    int size = metricsAllowlistConfiguration.getSize();
                    String headerField = httpsConnection.getHeaderField(Headers.ETAG);
                    String strReplace = headerField != null ? headerField.replace(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR, "") : null;
                    int headerFieldInt = httpsConnection.getHeaderFieldInt("Content-Length", 0);
                    String headerField2 = httpsConnection.getHeaderField("Content-Type");
                    if (eTag.equals(strReplace) && size == headerFieldInt && EXPECTED_CONTENT_TYPE.equals(headerField2)) {
                        byte[] bArr = new byte[headerFieldInt];
                        DataInputStream dataInputStream = new DataInputStream(httpsConnection.getInputStream());
                        try {
                            dataInputStream.readFully(bArr);
                            dataInputStream.close();
                            httpsConnection.disconnect();
                            return bArr;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                try {
                                    dataInputStream.close();
                                } catch (Throwable th3) {
                                    th.addSuppressed(th3);
                                }
                                throw th2;
                            }
                        }
                    }
                    dPLogger.error("downloadFilterFromS3", "Header mismatch with values! File not pulled", new Object[0]);
                    httpsConnection.getInputStream().close();
                    httpsConnection.disconnect();
                    return null;
                } catch (IOException e2) {
                    e = e2;
                    log.error("downloadFilterFromS3", "Error encountered while trying to download filter from S3! No file downloaded", e);
                    if (httpsConnection != null) {
                    }
                    return null;
                } catch (Exception e3) {
                    e = e3;
                    log.error("downloadFilterFromS3", "Unexpected error occurred while trying to download allowlist! No file downloaded", e);
                    if (httpsConnection != null) {
                    }
                    return null;
                }
            } catch (IOException e4) {
                e = e4;
                httpsConnection = null;
            } catch (Exception e5) {
                e = e5;
                httpsConnection = null;
            } catch (Throwable th4) {
                th = th4;
                if (r4 != 0) {
                    r4.disconnect();
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            r4 = this;
        }
    }

    public HttpsURLConnection getHttpsConnection(URL url) throws IOException {
        return (HttpsURLConnection) url.openConnection();
    }
}

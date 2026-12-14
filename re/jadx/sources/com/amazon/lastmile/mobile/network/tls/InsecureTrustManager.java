package com.amazon.lastmile.mobile.network.tls;

import com.amazon.lastmile.mobile.logging.Logger;
import com.amazon.lastmile.mobile.logging.Severity;
import defpackage.MetricSchema$$ExternalSyntheticOutline0;
import java.net.Socket;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.X509ExtendedTrustManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: InsecureTrustManager.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u0006\u001a\u00020\u00072\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\n\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0002\u0010\u000fJ3\u0010\u0006\u001a\u00020\u00072\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\n\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0002\u0010\u0012J)\u0010\u0006\u001a\u00020\u00072\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\n\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0002\u0010\u0013J3\u0010\u0014\u001a\u00020\u00072\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\n\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0002\u0010\u000fJ3\u0010\u0014\u001a\u00020\u00072\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\n\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0002\u0010\u0012J)\u0010\u0014\u001a\u00020\u00072\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\n\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/lastmile/mobile/network/tls/InsecureTrustManager;", "Ljavax/net/ssl/X509ExtendedTrustManager;", "<init>", "()V", "logger", "Lcom/amazon/lastmile/mobile/logging/Logger;", "checkClientTrusted", "", "chain", "", "Ljava/security/cert/X509Certificate;", "authType", "", "socket", "Ljava/net/Socket;", "([Ljava/security/cert/X509Certificate;Ljava/lang/String;Ljava/net/Socket;)V", "engine", "Ljavax/net/ssl/SSLEngine;", "([Ljava/security/cert/X509Certificate;Ljava/lang/String;Ljavax/net/ssl/SSLEngine;)V", "([Ljava/security/cert/X509Certificate;Ljava/lang/String;)V", "checkServerTrusted", "getAcceptedIssuers", "()[Ljava/security/cert/X509Certificate;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InsecureTrustManager extends X509ExtendedTrustManager {
    private final Logger logger;

    public InsecureTrustManager() {
        Logger.Companion companion = Logger.INSTANCE;
        this.logger = new Logger(MetricSchema$$ExternalSyntheticOutline0.m(InsecureTrustManager.class), Severity.Verbose, null, 4, null);
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] chain, String authType) {
        Logger logger = this.logger;
        String tag = logger.getTag();
        Severity severity = Severity.Warn;
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, null, tag, "Blindly trusting certificate chain");
        }
    }

    @Override // javax.net.ssl.X509ExtendedTrustManager
    public void checkClientTrusted(X509Certificate[] chain, String authType, Socket socket) {
        Logger logger = this.logger;
        String tag = logger.getTag();
        Severity severity = Severity.Warn;
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, null, tag, "Blindly trusting certificate chain");
        }
    }

    @Override // javax.net.ssl.X509ExtendedTrustManager
    public void checkClientTrusted(X509Certificate[] chain, String authType, SSLEngine engine) {
        Logger logger = this.logger;
        String tag = logger.getTag();
        Severity severity = Severity.Warn;
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, null, tag, "Blindly trusting certificate chain");
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] chain, String authType) {
        Logger logger = this.logger;
        String tag = logger.getTag();
        Severity severity = Severity.Warn;
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, null, tag, "Blindly trusting certificate chain");
        }
    }

    @Override // javax.net.ssl.X509ExtendedTrustManager
    public void checkServerTrusted(X509Certificate[] chain, String authType, Socket socket) {
        Logger logger = this.logger;
        String tag = logger.getTag();
        Severity severity = Severity.Warn;
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, null, tag, "Blindly trusting certificate chain");
        }
    }

    @Override // javax.net.ssl.X509ExtendedTrustManager
    public void checkServerTrusted(X509Certificate[] chain, String authType, SSLEngine engine) {
        Logger logger = this.logger;
        String tag = logger.getTag();
        Severity severity = Severity.Warn;
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, null, tag, "Blindly trusting certificate chain");
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return new X509Certificate[0];
    }
}

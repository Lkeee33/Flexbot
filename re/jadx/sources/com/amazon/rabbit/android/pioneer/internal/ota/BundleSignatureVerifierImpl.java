package com.amazon.rabbit.android.pioneer.internal.ota;

import android.util.Base64;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.logger.LogExtensionsKt;
import com.amazon.lastmile.logger.LogLevel;
import com.amazon.lastmile.logger.Logger;
import com.amazon.lastmile.logger.LoggingStrategy;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.Signature;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BundleSignatureVerifierImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/pioneer/internal/ota/BundleSignatureVerifierImpl;", "Lcom/amazon/rabbit/android/pioneer/internal/ota/BundleSignatureVerifier;", "publicKeyProvider", "Lcom/amazon/rabbit/android/pioneer/internal/ota/PublicKeyProvider;", "<init>", "(Lcom/amazon/rabbit/android/pioneer/internal/ota/PublicKeyProvider;)V", "verify", "", "canonicalBytes", "", "signatureBase64", "", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BundleSignatureVerifierImpl implements BundleSignatureVerifier {

    @Deprecated
    public static final String ALGORITHM = "SHA384withECDSA";
    private final PublicKeyProvider publicKeyProvider;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: BundleSignatureVerifierImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/pioneer/internal/ota/BundleSignatureVerifierImpl$Companion;", "", "<init>", "()V", "ALGORITHM", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public BundleSignatureVerifierImpl(PublicKeyProvider publicKeyProvider) {
        Intrinsics.checkNotNullParameter(publicKeyProvider, "publicKeyProvider");
        this.publicKeyProvider = publicKeyProvider;
    }

    @Override // com.amazon.rabbit.android.pioneer.internal.ota.BundleSignatureVerifier
    public boolean verify(byte[] canonicalBytes, String signatureBase64) {
        Intrinsics.checkNotNullParameter(canonicalBytes, "canonicalBytes");
        Intrinsics.checkNotNullParameter(signatureBase64, "signatureBase64");
        PublicKey publicKey = this.publicKeyProvider.publicKey();
        if (publicKey == null) {
            String logger = LogExtensionsKt.getLogger(this);
            LogLevel logLevel = LogLevel.INFO;
            int level = logLevel.getLevel();
            Logger.Companion companion = Logger.INSTANCE;
            if (level >= companion.getMinLevel().getLevel()) {
                LoggingStrategy.logMessage$default(companion.getLoggingStrategy(), logLevel, logger, "No signing public key configured — skipping verification (debug=false)", null, 8, null);
            }
            return false;
        }
        try {
            Signature signature = Signature.getInstance(ALGORITHM);
            signature.initVerify(publicKey);
            signature.update(canonicalBytes);
            boolean zVerify = signature.verify(Base64.decode(signatureBase64, 0));
            if (zVerify) {
                String logger2 = LogExtensionsKt.getLogger(this);
                LogLevel logLevel2 = LogLevel.INFO;
                int level2 = logLevel2.getLevel();
                Logger.Companion companion2 = Logger.INSTANCE;
                if (level2 >= companion2.getMinLevel().getLevel()) {
                    LoggingStrategy.logMessage$default(companion2.getLoggingStrategy(), logLevel2, logger2, "Manifest signature verified", null, 8, null);
                    return zVerify;
                }
            } else {
                String logger3 = LogExtensionsKt.getLogger(this);
                LogLevel logLevel3 = LogLevel.WARN;
                int level3 = logLevel3.getLevel();
                Logger.Companion companion3 = Logger.INSTANCE;
                if (level3 >= companion3.getMinLevel().getLevel()) {
                    companion3.getLoggingStrategy().logMessage(logLevel3, logger3, "Manifest signature INVALID", null);
                }
            }
            return zVerify;
        } catch (IllegalArgumentException e2) {
            String logger4 = LogExtensionsKt.getLogger(this);
            LogLevel logLevel4 = LogLevel.ERROR;
            int level4 = logLevel4.getLevel();
            Logger.Companion companion4 = Logger.INSTANCE;
            if (level4 >= companion4.getMinLevel().getLevel()) {
                companion4.getLoggingStrategy().logMessage(logLevel4, logger4, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Signature verification failed: ", e2.getMessage()), null);
            }
            return false;
        } catch (GeneralSecurityException e3) {
            String logger5 = LogExtensionsKt.getLogger(this);
            LogLevel logLevel5 = LogLevel.ERROR;
            int level5 = logLevel5.getLevel();
            Logger.Companion companion5 = Logger.INSTANCE;
            if (level5 >= companion5.getMinLevel().getLevel()) {
                companion5.getLoggingStrategy().logMessage(logLevel5, logger5, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Signature verification failed: ", e3.getMessage()), null);
            }
            return false;
        }
    }
}

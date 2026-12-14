package com.amazon.rabbit.android.bunny;

import android.util.Base64;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import com.amazon.bivis.middleware.utils.Logger;
import com.amazon.rabbit.avd.business.AVDEncryptor;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyUtils.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/bunny/KeyUtils;", "", "<init>", "()V", "generatePublicKey", "Ljava/security/PublicKey;", "publicKeyStr", "", "RabbitBunnyIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KeyUtils {
    public static final KeyUtils INSTANCE = new KeyUtils();

    private KeyUtils() {
    }

    public final PublicKey generatePublicKey(String publicKeyStr) {
        Intrinsics.checkNotNullParameter(publicKeyStr, "publicKeyStr");
        try {
            return KeyFactory.getInstance(AVDEncryptor.RSA_KEY_SPEC_NAME).generatePublic(new X509EncodedKeySpec(Base64.decode(publicKeyStr, 2)));
        } catch (IllegalArgumentException unused) {
            Logger logger = Logger.INSTANCE;
            CubicBezierEasing$$ExternalSyntheticOutline0.m("lookupClass(...)", logger, "Not a valid Base64-encoded string.", logger.getTAG());
            return null;
        } catch (InvalidKeySpecException unused2) {
            Logger logger2 = Logger.INSTANCE;
            CubicBezierEasing$$ExternalSyntheticOutline0.m("lookupClass(...)", logger2, "Invalid public key!", logger2.getTAG());
            return null;
        }
    }
}

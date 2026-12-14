package com.amazon.android.yatagarasu;

import android.content.Context;
import android.content.res.Resources;
import com.google.common.base.Optional;
import java.io.IOException;
import java.io.InputStream;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;

/* JADX INFO: loaded from: classes.dex */
public final class DebugCertificate {
    static final String DEF_TYPE = "raw";
    static final String NAME = "debug_certificate";
    static final String X_509 = "X.509";

    private DebugCertificate() {
    }

    public static Certificate fromInputStream(InputStream inputStream) {
        try {
            try {
                Certificate certificateGenerateCertificate = CertificateFactory.getInstance(X_509).generateCertificate(inputStream);
                try {
                    inputStream.close();
                    return certificateGenerateCertificate;
                } catch (IOException e2) {
                    e2.printStackTrace();
                    return certificateGenerateCertificate;
                }
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                throw th;
            }
        } catch (CertificateException e4) {
            throw new IllegalStateException(e4);
        }
    }

    public static Optional<Certificate> readFromResources(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier(NAME, "raw", context.getApplicationInfo().packageName);
        return identifier == 0 ? Optional.absent() : Optional.of(fromInputStream(resources.openRawResource(identifier)));
    }
}

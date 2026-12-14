package com.google.crypto.tink;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes12.dex */
public final class KeyTemplates {
    private KeyTemplates() {
    }

    public static KeyTemplate get(String str) throws GeneralSecurityException {
        KeyTemplate keyTemplate = Registry.keyTemplateMap().get(str);
        if (keyTemplate != null) {
            return keyTemplate;
        }
        throw new GeneralSecurityException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("cannot find key template: ", str));
    }
}

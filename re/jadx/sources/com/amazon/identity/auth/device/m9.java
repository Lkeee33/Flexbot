package com.amazon.identity.auth.device;

import androidx.credentials.CredentialManagerCallback;
import com.amazon.identity.auth.device.framework.webauthn.CredentialManagerError;
import java.util.HashMap;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public interface m9<T, U> {
    CredentialManagerCallback<T, U> a();

    CredentialManagerCallback a(HashMap map);

    void a(CredentialManagerError credentialManagerError);
}

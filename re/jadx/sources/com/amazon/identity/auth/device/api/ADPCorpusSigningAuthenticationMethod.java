package com.amazon.identity.auth.device.api;

import android.os.Bundle;
import com.amazon.fireos.sdk.annotations.FireOsSdk;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
@Deprecated
public interface ADPCorpusSigningAuthenticationMethod {

    @FireOsSdk
    @Deprecated
    public static final String KEY_ADP_AUTH_SIGNATURE = "adp_signature";

    @FireOsSdk
    @Deprecated
    public static final String KEY_ADP_AUTH_TOKEN = "adp_token";

    @FireOsSdk
    @Deprecated
    public static final String KEY_ERROR_CODE = "error_code_key";

    @FireOsSdk
    @Deprecated
    public static final String KEY_ERROR_MESSAGE = "error_message_key";

    /* JADX INFO: compiled from: DCP */
    @Deprecated
    public static final class SignCorpusError {

        @FireOsSdk
        @Deprecated
        public static final int INVALID_ARGUMENT = 3;

        @FireOsSdk
        @Deprecated
        public static final int IPC_ERROR = 1;

        @FireOsSdk
        @Deprecated
        public static final int NO_CREDENTIALS = 2;

        @FireOsSdk
        @Deprecated
        public static final int UNRECOGNIZED = 5;

        private SignCorpusError() {
        }
    }

    /* JADX INFO: compiled from: DCP */
    @Deprecated
    public static final class SignCorpusOption {

        @FireOsSdk
        @Deprecated
        public static final String USE_FALL_BACK_CREDENTIALS = "UseFallBackCredentials";

        private SignCorpusOption() {
        }
    }

    @FireOsSdk
    @Deprecated
    MAPFuture<Bundle> signCorpus(byte[] bArr, Bundle bundle, Callback callback);
}

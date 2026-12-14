package com.withpersona.sdk2.inquiry.jpmynumber;

import a.c$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JpMyNumberNfcValidOperation.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class JpMyNumberNfcValidOperation {
    public static final Companion Companion = new Companion(0);
    public final JpMyNumberNfcHashAlgorithm hashAlgorithm;
    public final String nonce;
    public final JpMyNumberNfcOperation operation;
    public final List<String> passwords;

    /* JADX INFO: compiled from: JpMyNumberNfcValidOperation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/jpmynumber/JpMyNumberNfcValidOperation$Companion;", "", "<init>", "()V", "jp-my-number_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public JpMyNumberNfcValidOperation(JpMyNumberNfcOperation operation, String nonce, JpMyNumberNfcHashAlgorithm hashAlgorithm, List<String> passwords) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(hashAlgorithm, "hashAlgorithm");
        Intrinsics.checkNotNullParameter(passwords, "passwords");
        this.operation = operation;
        this.nonce = nonce;
        this.hashAlgorithm = hashAlgorithm;
        this.passwords = passwords;
    }

    public static JpMyNumberNfcValidOperation copy$default(JpMyNumberNfcValidOperation jpMyNumberNfcValidOperation, JpMyNumberNfcOperation operation, String nonce, JpMyNumberNfcHashAlgorithm hashAlgorithm, List passwords, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            operation = jpMyNumberNfcValidOperation.operation;
        }
        if ((i2 & 2) != 0) {
            nonce = jpMyNumberNfcValidOperation.nonce;
        }
        if ((i2 & 4) != 0) {
            hashAlgorithm = jpMyNumberNfcValidOperation.hashAlgorithm;
        }
        if ((i2 & 8) != 0) {
            passwords = jpMyNumberNfcValidOperation.passwords;
        }
        jpMyNumberNfcValidOperation.getClass();
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(hashAlgorithm, "hashAlgorithm");
        Intrinsics.checkNotNullParameter(passwords, "passwords");
        return new JpMyNumberNfcValidOperation(operation, nonce, hashAlgorithm, passwords);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JpMyNumberNfcValidOperation)) {
            return false;
        }
        JpMyNumberNfcValidOperation jpMyNumberNfcValidOperation = (JpMyNumberNfcValidOperation) obj;
        return this.operation == jpMyNumberNfcValidOperation.operation && Intrinsics.areEqual(this.nonce, jpMyNumberNfcValidOperation.nonce) && this.hashAlgorithm == jpMyNumberNfcValidOperation.hashAlgorithm && Intrinsics.areEqual(this.passwords, jpMyNumberNfcValidOperation.passwords);
    }

    public final int hashCode() {
        return this.passwords.hashCode() + ((this.hashAlgorithm.hashCode() + c$$ExternalSyntheticOutline0.m(this.operation.hashCode() * 31, 31, this.nonce)) * 31);
    }

    public final String toString() {
        return "JpMyNumberNfcValidOperation(operation=" + this.operation + ", hashAlgorithm=" + this.hashAlgorithm + ", nonce=<redacted>, passwords=<redacted>)";
    }
}

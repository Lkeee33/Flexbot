package org.bouncycastle.cms;

import org.bouncycastle.operator.OperatorCreationException;

/* JADX INFO: loaded from: classes20.dex */
public interface SignerInformationVerifierProvider {
    SignerInformationVerifier get(SignerId signerId) throws OperatorCreationException;
}

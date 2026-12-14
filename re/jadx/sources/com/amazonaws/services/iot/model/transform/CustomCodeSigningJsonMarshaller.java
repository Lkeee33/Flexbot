package com.amazonaws.services.iot.model.transform;

import com.amazon.switchyard.mads.sdk.MadsConstants;
import com.amazonaws.services.iot.model.CodeSigningCertificateChain;
import com.amazonaws.services.iot.model.CodeSigningSignature;
import com.amazonaws.services.iot.model.CustomCodeSigning;
import com.amazonaws.util.json.AwsJsonWriter;

/* JADX INFO: loaded from: classes18.dex */
class CustomCodeSigningJsonMarshaller {
    private static CustomCodeSigningJsonMarshaller instance;

    public static CustomCodeSigningJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new CustomCodeSigningJsonMarshaller();
        }
        return instance;
    }

    public void marshall(CustomCodeSigning customCodeSigning, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (customCodeSigning.getSignature() != null) {
            CodeSigningSignature signature = customCodeSigning.getSignature();
            awsJsonWriter.name("signature");
            CodeSigningSignatureJsonMarshaller.getInstance().marshall(signature, awsJsonWriter);
        }
        if (customCodeSigning.getCertificateChain() != null) {
            CodeSigningCertificateChain certificateChain = customCodeSigning.getCertificateChain();
            awsJsonWriter.name("certificateChain");
            CodeSigningCertificateChainJsonMarshaller.getInstance().marshall(certificateChain, awsJsonWriter);
        }
        if (customCodeSigning.getHashAlgorithm() != null) {
            String hashAlgorithm = customCodeSigning.getHashAlgorithm();
            awsJsonWriter.name(MadsConstants.JSON_PATCH_HASH_ALGORITHM);
            awsJsonWriter.value(hashAlgorithm);
        }
        if (customCodeSigning.getSignatureAlgorithm() != null) {
            String signatureAlgorithm = customCodeSigning.getSignatureAlgorithm();
            awsJsonWriter.name("signatureAlgorithm");
            awsJsonWriter.value(signatureAlgorithm);
        }
        awsJsonWriter.endObject();
    }
}

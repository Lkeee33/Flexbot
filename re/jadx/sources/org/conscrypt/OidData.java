package org.conscrypt;

import com.amazon.accesspoint.security.commons.CryptoConstants;
import com.amazon.rabbit.android.pioneer.internal.ota.BundleSignatureVerifierImpl;
import java.util.HashMap;
import java.util.Map;
import org.jmrtd.lds.SignedDataUtil;

/* JADX INFO: loaded from: classes21.dex */
final class OidData {
    private static final Map<String, String> OID_TO_NAME_MAP;

    static {
        HashMap map = new HashMap();
        OID_TO_NAME_MAP = map;
        map.put(SignedDataUtil.PKCS1_MD2_WITH_RSA_OID, "MD2withRSA");
        map.put(SignedDataUtil.PKCS1_MD5_WITH_RSA_OID, "MD5withRSA");
        map.put(SignedDataUtil.PKCS1_SHA1_WITH_RSA_OID, "SHA1withRSA");
        map.put("1.2.840.10040.4.3", "SHA1withDSA");
        map.put(SignedDataUtil.X9_SHA1_WITH_ECDSA_OID, "SHA1withECDSA");
        map.put(SignedDataUtil.PKCS1_SHA224_WITH_RSA_OID, "SHA224withRSA");
        map.put(SignedDataUtil.PKCS1_SHA256_WITH_RSA_OID, "SHA256withRSA");
        map.put(SignedDataUtil.PKCS1_SHA384_WITH_RSA_OID, "SHA384withRSA");
        map.put(SignedDataUtil.PKCS1_SHA512_WITH_RSA_OID, "SHA512withRSA");
        map.put("2.16.840.1.101.3.4.3.1", "SHA224withDSA");
        map.put("2.16.840.1.101.3.4.3.2", "SHA256withDSA");
        map.put(SignedDataUtil.X9_SHA224_WITH_ECDSA_OID, "SHA224withECDSA");
        map.put(SignedDataUtil.X9_SHA256_WITH_ECDSA_OID, "SHA256withECDSA");
        map.put(SignedDataUtil.X9_SHA384_WITH_ECDSA_OID, BundleSignatureVerifierImpl.ALGORITHM);
        map.put(SignedDataUtil.X9_SHA512_WITH_ECDSA_OID, CryptoConstants.ECDSA_ALGORITHM_MODE);
    }

    private OidData() {
    }

    public static String oidToAlgorithmName(String str) {
        return OID_TO_NAME_MAP.get(str);
    }
}

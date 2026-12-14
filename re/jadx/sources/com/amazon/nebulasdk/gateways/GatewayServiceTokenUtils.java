package com.amazon.nebulasdk.gateways;

import com.amazon.mobile.attestation.HeaderName;
import com.amazon.nebulasdk.gateways.model.Action;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Formatter;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GatewayServiceTokenUtils.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0007J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/nebulasdk/gateways/GatewayServiceTokenUtils;", "", "<init>", "()V", "MAC_ALGORITHM", "", "ENCODING_CHARSET", "buildHashedToken", HeaderName.NONCE_PARAM, "secretKey", "deviceAction", "Lcom/amazon/nebulasdk/gateways/model/Action;", "data", "validateToken", "", "tokenToValidate", "fromBytesToHexString", "bytes", "", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GatewayServiceTokenUtils {
    private static final String ENCODING_CHARSET = "UTF-8";
    public static final GatewayServiceTokenUtils INSTANCE = new GatewayServiceTokenUtils();
    private static final String MAC_ALGORITHM = "HmacSHA256";

    private GatewayServiceTokenUtils() {
    }

    @JvmStatic
    public static final String buildHashedToken(String data, String secretKey) throws NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Charset charsetForName = Charset.forName("UTF-8");
        Mac mac = Mac.getInstance(MAC_ALGORITHM);
        Intrinsics.checkNotNull(charsetForName);
        byte[] bytes = secretKey.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        mac.init(new SecretKeySpec(bytes, MAC_ALGORITHM));
        byte[] bytes2 = data.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        mac.update(bytes2);
        GatewayServiceTokenUtils gatewayServiceTokenUtils = INSTANCE;
        byte[] bArrDoFinal = mac.doFinal();
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return gatewayServiceTokenUtils.fromBytesToHexString(bArrDoFinal);
    }

    private final String fromBytesToHexString(byte[] bytes) {
        Formatter formatter = new Formatter();
        for (byte b2 : bytes) {
            formatter.format("%02x", Byte.valueOf(b2));
        }
        String string = formatter.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String buildHashedToken(String nonce, String secretKey, Action deviceAction) throws NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(deviceAction, "deviceAction");
        Charset charsetForName = Charset.forName("UTF-8");
        Mac mac = Mac.getInstance(MAC_ALGORITHM);
        Intrinsics.checkNotNull(charsetForName);
        byte[] bytes = secretKey.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        mac.init(new SecretKeySpec(bytes, MAC_ALGORITHM));
        byte[] bytes2 = nonce.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        mac.update(bytes2);
        byte[] bytes3 = deviceAction.getName().getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
        mac.update(bytes3);
        byte[] bArrDoFinal = mac.doFinal();
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return fromBytesToHexString(bArrDoFinal);
    }

    public final boolean validateToken(String data, String secretKey, String tokenToValidate) throws NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(tokenToValidate, "tokenToValidate");
        return Intrinsics.areEqual(tokenToValidate, buildHashedToken(data, secretKey));
    }
}

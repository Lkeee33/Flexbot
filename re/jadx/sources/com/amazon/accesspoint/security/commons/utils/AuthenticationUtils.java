package com.amazon.accesspoint.security.commons.utils;

import com.amazon.accesspoint.security.exception.AuthenticationCoreException;
import com.amazon.accesspoint.security.message.MessageType;
import com.amazon.accesspoint.security.message.SecurityMessageType;
import com.amazon.accesspoint.security.message.model.Message;
import com.amazon.accesspoint.security.serializers.SecuritySerializer;
import com.amazon.accesspoint.security.serializers.exception.SecuritySerializationException;

/* JADX INFO: loaded from: classes22.dex */
public final class AuthenticationUtils {
    private AuthenticationUtils() {
    }

    public static byte[] createSecurityMessage(byte[] bArr, int i2, SecuritySerializer securitySerializer) throws SecuritySerializationException {
        if (bArr == null) {
            throw new NullPointerException("payload is marked non-null but is null");
        }
        if (securitySerializer != null) {
            return securitySerializer.serialize(Message.builder().version(i2).type(MessageType.SECURITY).senderTimestampInSecondsSinceEpoch((int) (System.currentTimeMillis() / 1000)).payload(bArr).build());
        }
        throw new NullPointerException("securitySerializer is marked non-null but is null");
    }

    public static byte[] createUserMessage(byte[] bArr, int i2, SecuritySerializer securitySerializer) throws SecuritySerializationException {
        if (bArr == null) {
            throw new NullPointerException("payload is marked non-null but is null");
        }
        if (securitySerializer != null) {
            return securitySerializer.serialize(Message.builder().version(i2).type(MessageType.USER_MESSAGE).senderTimestampInSecondsSinceEpoch((int) (System.currentTimeMillis() / 1000)).payload(bArr).build());
        }
        throw new NullPointerException("securitySerializer is marked non-null but is null");
    }

    public static String getHex(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            sb.append(String.format("%02X", Byte.valueOf(b2)));
        }
        return sb.toString();
    }

    public static void validateMessageType(Message message, MessageType messageType) throws AuthenticationCoreException {
        if (message == null) {
            throw new NullPointerException("message is marked non-null but is null");
        }
        if (messageType == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        if (message.getType() != messageType) {
            throw new AuthenticationCoreException("Incorrect Message type");
        }
    }

    public static void validateSecurityMessageType(SecurityMessageType securityMessageType, SecurityMessageType securityMessageType2) throws AuthenticationCoreException {
        if (securityMessageType == null) {
            throw new NullPointerException("expectedType is marked non-null but is null");
        }
        if (securityMessageType2 == null) {
            throw new NullPointerException("actualType is marked non-null but is null");
        }
        if (securityMessageType != securityMessageType2) {
            throw new AuthenticationCoreException("Incorrect Security type");
        }
    }
}

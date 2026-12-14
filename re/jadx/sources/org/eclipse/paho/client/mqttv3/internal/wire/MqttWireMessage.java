package org.eclipse.paho.client.mqttv3.internal.wire;

import com.amazon.accesspointdxcore.modules.odin.SDKMetricsConstants;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.accesspoints.data.coreblelockers.CoreBleConstants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttPersistable;
import org.eclipse.paho.client.mqttv3.MqttToken;
import org.eclipse.paho.client.mqttv3.internal.ExceptionHelper;

/* JADX INFO: loaded from: classes21.dex */
public abstract class MqttWireMessage {
    private static final long FOUR_BYTE_INT_MAX = 4294967295L;
    public static final byte MESSAGE_TYPE_CONNACK = 2;
    public static final byte MESSAGE_TYPE_CONNECT = 1;
    public static final byte MESSAGE_TYPE_DISCONNECT = 14;
    public static final byte MESSAGE_TYPE_PINGREQ = 12;
    public static final byte MESSAGE_TYPE_PINGRESP = 13;
    public static final byte MESSAGE_TYPE_PUBACK = 4;
    public static final byte MESSAGE_TYPE_PUBCOMP = 7;
    public static final byte MESSAGE_TYPE_PUBLISH = 3;
    public static final byte MESSAGE_TYPE_PUBREC = 5;
    public static final byte MESSAGE_TYPE_PUBREL = 6;
    public static final byte MESSAGE_TYPE_SUBACK = 9;
    public static final byte MESSAGE_TYPE_SUBSCRIBE = 8;
    public static final byte MESSAGE_TYPE_UNSUBACK = 11;
    public static final byte MESSAGE_TYPE_UNSUBSCRIBE = 10;
    private static final int VARIABLE_BYTE_INT_MAX = 268435455;
    public boolean duplicate = false;
    public int msgId = 0;
    public MqttToken token;
    public final byte type;
    protected static final Charset STRING_ENCODING = StandardCharsets.UTF_8;
    private static final String[] PACKET_NAMES = {"reserved", CoreBleConstants.METRICS_ERROR_CONNECT, "CONNACK", "PUBLISH", "PUBACK", "PUBREC", "PUBREL", "PUBCOMP", "SUBSCRIBE", "SUBACK", "UNSUBSCRIBE", "UNSUBACK", "PINGREQ", "PINGRESP", SDKMetricsConstants.DISCONNECT};

    public MqttWireMessage(byte b2) {
        this.type = b2;
    }

    private static MqttWireMessage createWireMessage(InputStream inputStream) throws MqttException {
        try {
            CountingInputStream countingInputStream = new CountingInputStream(inputStream);
            DataInputStream dataInputStream = new DataInputStream(countingInputStream);
            int unsignedByte = dataInputStream.readUnsignedByte();
            byte b2 = (byte) (unsignedByte >> 4);
            byte b3 = (byte) (unsignedByte & 15);
            long j2 = readMBI(dataInputStream).value;
            long j3 = countingInputStream.counter;
            long j4 = (j2 + j3) - j3;
            byte[] bArr = new byte[0];
            if (j4 > 0) {
                int i2 = (int) j4;
                bArr = new byte[i2];
                dataInputStream.readFully(bArr, 0, i2);
            }
            if (b2 == 1) {
                MqttConnect mqttConnect = new MqttConnect((byte) 1);
                DataInputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream(bArr));
                decodeUTF8(dataInputStream2);
                dataInputStream2.readByte();
                dataInputStream2.readByte();
                mqttConnect.keepAliveInterval = dataInputStream2.readUnsignedShort();
                mqttConnect.clientId = decodeUTF8(dataInputStream2);
                dataInputStream2.close();
                return mqttConnect;
            }
            if (b2 == 3) {
                return new MqttPublish(b3, bArr);
            }
            if (b2 == 4) {
                MqttPubAck mqttPubAck = new MqttPubAck((byte) 4);
                DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream(bArr));
                mqttPubAck.msgId = dataInputStream3.readUnsignedShort();
                dataInputStream3.close();
                return mqttPubAck;
            }
            if (b2 == 7) {
                MqttPubComp mqttPubComp = new MqttPubComp((byte) 7);
                DataInputStream dataInputStream4 = new DataInputStream(new ByteArrayInputStream(bArr));
                mqttPubComp.msgId = dataInputStream4.readUnsignedShort();
                dataInputStream4.close();
                return mqttPubComp;
            }
            if (b2 == 2) {
                MqttConnack mqttConnack = new MqttConnack((byte) 2);
                DataInputStream dataInputStream5 = new DataInputStream(new ByteArrayInputStream(bArr));
                mqttConnack.sessionPresent = (dataInputStream5.readUnsignedByte() & 1) == 1;
                mqttConnack.returnCode = dataInputStream5.readUnsignedByte();
                dataInputStream5.close();
                return mqttConnack;
            }
            if (b2 == 12) {
                return new MqttPingReq((byte) 12);
            }
            if (b2 == 13) {
                return new MqttPingResp((byte) 13);
            }
            if (b2 == 8) {
                return new MqttSubscribe(bArr);
            }
            if (b2 == 9) {
                return new MqttSuback(bArr);
            }
            if (b2 == 10) {
                MqttUnsubscribe mqttUnsubscribe = new MqttUnsubscribe((byte) 10);
                DataInputStream dataInputStream6 = new DataInputStream(new ByteArrayInputStream(bArr));
                mqttUnsubscribe.msgId = dataInputStream6.readUnsignedShort();
                mqttUnsubscribe.names = new String[10];
                boolean z2 = false;
                while (!z2) {
                    try {
                        mqttUnsubscribe.names[0] = decodeUTF8(dataInputStream6);
                    } catch (Exception unused) {
                        z2 = true;
                    }
                }
                dataInputStream6.close();
                return mqttUnsubscribe;
            }
            if (b2 == 11) {
                MqttUnsubAck mqttUnsubAck = new MqttUnsubAck((byte) 11);
                DataInputStream dataInputStream7 = new DataInputStream(new ByteArrayInputStream(bArr));
                mqttUnsubAck.msgId = dataInputStream7.readUnsignedShort();
                dataInputStream7.close();
                return mqttUnsubAck;
            }
            if (b2 == 6) {
                MqttPubRel mqttPubRel = new MqttPubRel((byte) 6);
                DataInputStream dataInputStream8 = new DataInputStream(new ByteArrayInputStream(bArr));
                mqttPubRel.msgId = dataInputStream8.readUnsignedShort();
                dataInputStream8.close();
                return mqttPubRel;
            }
            if (b2 != 5) {
                if (b2 == 14) {
                    return new MqttDisconnect((byte) 14);
                }
                throw ExceptionHelper.createMqttException(6);
            }
            MqttPubRec mqttPubRec = new MqttPubRec((byte) 5);
            DataInputStream dataInputStream9 = new DataInputStream(new ByteArrayInputStream(bArr));
            mqttPubRec.msgId = dataInputStream9.readUnsignedShort();
            dataInputStream9.close();
            return mqttPubRec;
        } catch (IOException e2) {
            throw new MqttException(e2);
        }
    }

    public static MqttWireMessage createWireMessage(MqttPersistable mqttPersistable) throws MqttException {
        byte[] payloadBytes = mqttPersistable.getPayloadBytes();
        if (payloadBytes == null) {
            payloadBytes = new byte[0];
        }
        byte[] headerBytes = mqttPersistable.getHeaderBytes();
        int headerLength = mqttPersistable.getHeaderLength();
        int payloadLength = mqttPersistable.getPayloadLength();
        MultiByteArrayInputStream multiByteArrayInputStream = new MultiByteArrayInputStream();
        multiByteArrayInputStream.pos = 0;
        multiByteArrayInputStream.bytesA = (byte[]) headerBytes.clone();
        multiByteArrayInputStream.bytesB = (byte[]) payloadBytes.clone();
        multiByteArrayInputStream.offsetA = 0;
        multiByteArrayInputStream.offsetB = 0;
        multiByteArrayInputStream.lengthA = headerLength;
        multiByteArrayInputStream.lengthB = payloadLength;
        return createWireMessage(multiByteArrayInputStream);
    }

    public static MqttWireMessage createWireMessage(byte[] bArr) throws MqttException {
        return createWireMessage(new ByteArrayInputStream(bArr));
    }

    public static String decodeUTF8(DataInputStream dataInputStream) throws MqttException {
        try {
            byte[] bArr = new byte[dataInputStream.readUnsignedShort()];
            dataInputStream.readFully(bArr);
            String str = new String(bArr, STRING_ENCODING);
            validateUTF8String(str);
            return str;
        } catch (IOException e2) {
            throw new MqttException(e2);
        }
    }

    public static byte[] encodeMBI(long j2) {
        validateVariableByteInt((int) j2);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i2 = 0;
        do {
            byte b2 = (byte) (j2 % 128);
            j2 /= 128;
            if (j2 > 0) {
                b2 = (byte) (b2 | 128);
            }
            byteArrayOutputStream.write(b2);
            i2++;
            if (j2 <= 0) {
                break;
            }
        } while (i2 < 4);
        return byteArrayOutputStream.toByteArray();
    }

    public static void encodeUTF8(DataOutputStream dataOutputStream, String str) throws MqttException {
        validateUTF8String(str);
        try {
            byte[] bytes = str.getBytes(STRING_ENCODING);
            byte length = (byte) ((bytes.length >>> 8) & 255);
            byte length2 = (byte) (bytes.length & 255);
            dataOutputStream.write(length);
            dataOutputStream.write(length2);
            dataOutputStream.write(bytes);
        } catch (UnsupportedEncodingException e2) {
            throw new MqttException(e2);
        } catch (IOException e3) {
            throw new MqttException(e3);
        }
    }

    public static MultiByteInteger readMBI(DataInputStream dataInputStream) throws IOException {
        byte b2;
        int i2 = 0;
        int i3 = 1;
        do {
            b2 = dataInputStream.readByte();
            i2 += (b2 & 127) * i3;
            i3 *= 128;
        } while ((b2 & 128) != 0);
        if (i2 < 0 || i2 > VARIABLE_BYTE_INT_MAX) {
            throw new IOException(j$a$$ExternalSyntheticOutline1.m(i2, "This property must be a number between 0 and 268435455. Read value was: "));
        }
        MultiByteInteger multiByteInteger = new MultiByteInteger();
        multiByteInteger.value = i2;
        return multiByteInteger;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c A[PHI: r1
      0x003c: PHI (r1v2 int) = (r1v1 int), (r1v1 int), (r1v7 int) binds: [B:25:0x004e, B:29:0x0057, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    private static void validateUTF8String(String str) throws IllegalArgumentException {
        boolean z2;
        int i2 = 0;
        while (i2 < str.length()) {
            char cCharAt = str.charAt(i2);
            if (Character.isHighSurrogate(cCharAt)) {
                i2++;
                if (i2 != str.length()) {
                    char cCharAt2 = str.charAt(i2);
                    if (!Character.isLowSurrogate(cCharAt2)) {
                        int i3 = ((cCharAt2 & 1023) | ((cCharAt & 1023) << 10)) & 65535;
                        if (i3 != 65535 && i3 != 65534) {
                            z2 = false;
                        }
                    }
                }
                z2 = true;
            } else if (Character.isISOControl(cCharAt) || Character.isLowSurrogate(cCharAt) || (cCharAt >= 64976 && (cCharAt == 65534 || cCharAt >= 64976 || cCharAt <= 64991))) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                throw new IllegalArgumentException(String.format("Invalid UTF-8 char: [%x]", Integer.valueOf(cCharAt)));
            }
            i2++;
        }
    }

    public static void validateVariableByteInt(int i2) throws IllegalArgumentException {
        if (i2 < 0 || i2 > VARIABLE_BYTE_INT_MAX) {
            throw new IllegalArgumentException("This property must be a number between 0 and 268435455");
        }
    }

    public final byte[] encodeMessageId() throws MqttException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeShort(this.msgId);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            throw new MqttException(e2);
        }
    }

    public final byte[] getHeader() throws MqttException {
        try {
            int messageInfo = ((this.type & 15) << 4) ^ (getMessageInfo() & 15);
            byte[] variableHeader = getVariableHeader();
            int length = variableHeader.length + getPayload().length;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(messageInfo);
            dataOutputStream.write(encodeMBI(length));
            dataOutputStream.write(variableHeader);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            throw new MqttException(e2);
        }
    }

    public String getKey() {
        return Integer.toString(this.msgId);
    }

    public abstract byte getMessageInfo();

    public byte[] getPayload() throws MqttException {
        return new byte[0];
    }

    public abstract byte[] getVariableHeader() throws MqttException;

    public boolean isMessageIdRequired() {
        return !(this instanceof MqttConnack);
    }

    public void setMessageId(int i2) {
        this.msgId = i2;
    }

    public String toString() {
        return PACKET_NAMES[this.type];
    }
}

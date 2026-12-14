package org.java_websocket.drafts;

import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.sf.scuba.smartcards.ISO7816;
import org.apache.commons.math3.geometry.VectorFormat;
import org.java_websocket.WebSocketImpl;
import org.java_websocket.enums.CloseHandshakeType;
import org.java_websocket.enums.HandshakeState;
import org.java_websocket.enums.Role;
import org.java_websocket.exceptions.IncompleteHandshakeException;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidHandshakeException;
import org.java_websocket.framing.Framedata;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.handshake.HandshakeBuilder;
import org.java_websocket.handshake.HandshakeImpl1Client;
import org.java_websocket.handshake.HandshakeImpl1Server;
import org.java_websocket.handshake.ServerHandshake;
import org.java_websocket.util.Charsetfunctions;
import org.json.HTTP;

/* JADX INFO: loaded from: classes21.dex */
public abstract class Draft {
    public Role role = null;

    public static List createHandshake(HandshakeBuilder handshakeBuilder) {
        StringBuilder sb = new StringBuilder(100);
        if (handshakeBuilder instanceof ClientHandshake) {
            sb.append("GET ");
            sb.append(((ClientHandshake) handshakeBuilder).getResourceDescriptor());
            sb.append(" HTTP/1.1");
        } else {
            if (!(handshakeBuilder instanceof ServerHandshake)) {
                throw new IllegalArgumentException("unknown role");
            }
            sb.append("HTTP/1.1 101 ");
            sb.append(((ServerHandshake) handshakeBuilder).getHttpStatusMessage());
        }
        sb.append(HTTP.CRLF);
        Iterator<String> itIterateHttpFields = handshakeBuilder.iterateHttpFields();
        while (itIterateHttpFields.hasNext()) {
            String next = itIterateHttpFields.next();
            String fieldValue = handshakeBuilder.getFieldValue(next);
            sb.append(next);
            sb.append(": ");
            sb.append(fieldValue);
            sb.append(HTTP.CRLF);
        }
        sb.append(HTTP.CRLF);
        byte[] bArrAsciiBytes = Charsetfunctions.asciiBytes(sb.toString());
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArrAsciiBytes.length);
        byteBufferAllocate.put(bArrAsciiBytes);
        byteBufferAllocate.flip();
        return Collections.singletonList(byteBufferAllocate);
    }

    public static ByteBuffer readLine(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        byte b2 = ISO7816.INS_DECREASE;
        while (byteBuffer.hasRemaining()) {
            byte b3 = byteBuffer.get();
            byteBufferAllocate.put(b3);
            if (b2 == 13 && b3 == 10) {
                byteBufferAllocate.limit(byteBufferAllocate.position() - 2);
                byteBufferAllocate.position(0);
                return byteBufferAllocate;
            }
            b2 = b3;
        }
        byteBuffer.position(byteBuffer.position() - byteBufferAllocate.position());
        return null;
    }

    public static String readStringLine(ByteBuffer byteBuffer) {
        ByteBuffer line = readLine(byteBuffer);
        if (line == null) {
            return null;
        }
        return Charsetfunctions.stringAscii(line.array(), 0, line.limit());
    }

    public static HandshakeBuilder translateHandshakeHttp(ByteBuffer byteBuffer, Role role) throws InvalidHandshakeException {
        String stringLine = readStringLine(byteBuffer);
        if (stringLine == null) {
            throw new IncompleteHandshakeException(byteBuffer.capacity() + 128);
        }
        String[] strArrSplit = stringLine.split(" ", 3);
        if (strArrSplit.length != 3) {
            throw new InvalidHandshakeException();
        }
        HandshakeBuilder handshakeBuilderTranslateHandshakeHttpClient = role == Role.CLIENT ? translateHandshakeHttpClient(strArrSplit, stringLine) : translateHandshakeHttpServer(strArrSplit, stringLine);
        String stringLine2 = readStringLine(byteBuffer);
        while (stringLine2 != null && stringLine2.length() > 0) {
            String[] strArrSplit2 = stringLine2.split(":", 2);
            if (strArrSplit2.length != 2) {
                throw new InvalidHandshakeException("not an http header");
            }
            if (handshakeBuilderTranslateHandshakeHttpClient.hasFieldValue(strArrSplit2[0])) {
                handshakeBuilderTranslateHandshakeHttpClient.put(strArrSplit2[0], handshakeBuilderTranslateHandshakeHttpClient.getFieldValue(strArrSplit2[0]) + VectorFormat.DEFAULT_SEPARATOR + strArrSplit2[1].replaceFirst("^ +", ""));
            } else {
                handshakeBuilderTranslateHandshakeHttpClient.put(strArrSplit2[0], strArrSplit2[1].replaceFirst("^ +", ""));
            }
            stringLine2 = readStringLine(byteBuffer);
        }
        if (stringLine2 != null) {
            return handshakeBuilderTranslateHandshakeHttpClient;
        }
        throw new IncompleteHandshakeException();
    }

    private static HandshakeBuilder translateHandshakeHttpClient(String[] strArr, String str) throws InvalidHandshakeException {
        if (!"101".equals(strArr[1])) {
            throw new InvalidHandshakeException(Camera2CameraImpl$$ExternalSyntheticOutline1.m("Invalid status code received: ", strArr[1], " Status line: ", str));
        }
        if (!"HTTP/1.1".equalsIgnoreCase(strArr[0])) {
            throw new InvalidHandshakeException(Camera2CameraImpl$$ExternalSyntheticOutline1.m("Invalid status line received: ", strArr[0], " Status line: ", str));
        }
        HandshakeImpl1Server handshakeImpl1Server = new HandshakeImpl1Server();
        Short.parseShort(strArr[1]);
        handshakeImpl1Server.httpstatusmessage = strArr[2];
        return handshakeImpl1Server;
    }

    private static HandshakeBuilder translateHandshakeHttpServer(String[] strArr, String str) throws InvalidHandshakeException {
        if (!"GET".equalsIgnoreCase(strArr[0])) {
            throw new InvalidHandshakeException(Camera2CameraImpl$$ExternalSyntheticOutline1.m("Invalid request method received: ", strArr[0], " Status line: ", str));
        }
        if (!"HTTP/1.1".equalsIgnoreCase(strArr[2])) {
            throw new InvalidHandshakeException(Camera2CameraImpl$$ExternalSyntheticOutline1.m("Invalid status line received: ", strArr[2], " Status line: ", str));
        }
        HandshakeImpl1Client handshakeImpl1Client = new HandshakeImpl1Client();
        String str2 = strArr[1];
        if (str2 == null) {
            throw new IllegalArgumentException("http resource descriptor must not be null");
        }
        handshakeImpl1Client.resourceDescriptor = str2;
        return handshakeImpl1Client;
    }

    public abstract HandshakeState acceptHandshakeAsClient(ServerHandshake serverHandshake) throws InvalidHandshakeException;

    public abstract HandshakeState acceptHandshakeAsServer(ClientHandshake clientHandshake) throws InvalidHandshakeException;

    public abstract Draft_6455 copyInstance();

    public abstract ByteBuffer createBinaryFrame(Framedata framedata);

    public abstract List<Framedata> createFrames(String str, boolean z2);

    public abstract List createFrames(ByteBuffer byteBuffer);

    public abstract CloseHandshakeType getCloseHandshakeType();

    public abstract void processFrame(WebSocketImpl webSocketImpl, Framedata framedata) throws InvalidDataException;

    public abstract void reset();

    public String toString() {
        return getClass().getSimpleName();
    }

    public abstract List<Framedata> translateFrame(ByteBuffer byteBuffer) throws InvalidDataException;
}

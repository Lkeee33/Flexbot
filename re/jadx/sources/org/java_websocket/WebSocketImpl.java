package org.java_websocket;

import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import org.java_websocket.drafts.Draft;
import org.java_websocket.drafts.Draft_6455;
import org.java_websocket.enums.CloseHandshakeType;
import org.java_websocket.enums.HandshakeState;
import org.java_websocket.enums.ReadyState;
import org.java_websocket.enums.Role;
import org.java_websocket.exceptions.IncompleteHandshakeException;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidHandshakeException;
import org.java_websocket.exceptions.LimitExceededException;
import org.java_websocket.exceptions.WebsocketNotConnectedException;
import org.java_websocket.framing.CloseFrame;
import org.java_websocket.framing.DataFrame;
import org.java_websocket.framing.Framedata;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.handshake.HandshakeBuilder;
import org.java_websocket.handshake.Handshakedata;
import org.java_websocket.handshake.ServerHandshake;
import org.java_websocket.handshake.ServerHandshakeBuilder;
import org.java_websocket.server.WebSocketServer;
import org.java_websocket.util.Charsetfunctions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes21.dex */
public final class WebSocketImpl implements WebSocket {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int DEFAULT_PORT = 80;
    public static final int DEFAULT_WSS_PORT = 443;
    public static final int RCVBUF = 16384;
    public SocketChannel channel;
    public final LinkedBlockingQueue inQueue;
    public SelectionKey key;
    public final List<Draft> knownDrafts;
    public final LinkedBlockingQueue outQueue;
    public final Role role;
    public WebSocketServer.WebSocketWorker workerThread;
    public final WebSocketServer wsl;
    public final Logger log = LoggerFactory.getLogger((Class<?>) WebSocketImpl.class);
    public boolean flushandclosestate = false;
    public volatile ReadyState readyState = ReadyState.NOT_YET_CONNECTED;
    public Draft draft = null;
    public ByteBuffer tmpHandshakeBytes = ByteBuffer.allocate(0);
    public String closemessage = null;
    public Integer closecode = null;
    public Boolean closedremotely = null;
    public long lastPong = System.nanoTime();
    public final Object synchronizeWriteObject = new Object();

    public WebSocketImpl(WebSocketServer webSocketServer, List list) {
        Role role = this.role;
        Role role2 = Role.SERVER;
        if (role == role2) {
            throw new IllegalArgumentException("parameters must not be null");
        }
        this.outQueue = new LinkedBlockingQueue();
        this.inQueue = new LinkedBlockingQueue();
        this.wsl = webSocketServer;
        this.role = role2;
        if (list != null && !list.isEmpty()) {
            this.knownDrafts = list;
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.knownDrafts = arrayList;
        arrayList.add(new Draft_6455());
    }

    public static ByteBuffer generateHttpResponseDueToError(int i2) {
        String str = i2 != 404 ? "500 Internal Server Error" : "404 WebSocket Upgrade Failure";
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("HTTP/1.1 ", str, "\r\nContent-Type: text/html\r\nServer: TooTallNate Java-WebSocket\r\nContent-Length: ");
        sbM.append(str.length() + 48);
        sbM.append("\r\n\r\n<html><head></head><body><h1>");
        sbM.append(str);
        sbM.append("</h1></body></html>");
        return ByteBuffer.wrap(Charsetfunctions.asciiBytes(sbM.toString()));
    }

    @Override // org.java_websocket.WebSocket
    public final void close(int i2) {
        close(i2, "", false);
    }

    @Override // org.java_websocket.WebSocket
    public final void close(int i2, String str) {
        close(i2, str, false);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0042 A[Catch: all -> 0x001f, InvalidDataException -> 0x0034, TryCatch #1 {InvalidDataException -> 0x0034, blocks: (B:19:0x002e, B:25:0x003c, B:27:0x0042, B:31:0x004d, B:33:0x0058, B:34:0x0060, B:24:0x0037), top: B:52:0x002e, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058 A[Catch: all -> 0x001f, InvalidDataException -> 0x0034, TryCatch #1 {InvalidDataException -> 0x0034, blocks: (B:19:0x002e, B:25:0x003c, B:27:0x0042, B:31:0x004d, B:33:0x0058, B:34:0x0060, B:24:0x0037), top: B:52:0x002e, outer: #2 }] */
    public final synchronized void close(int i2, String str, boolean z2) {
        CloseFrame closeFrame;
        String str2;
        ReadyState readyState = this.readyState;
        ReadyState readyState2 = ReadyState.CLOSING;
        if (readyState == readyState2 || this.readyState == ReadyState.CLOSED) {
            return;
        }
        if (this.readyState == ReadyState.OPEN) {
            if (i2 == 1006) {
                this.readyState = readyState2;
                flushAndClose(i2, str, false);
                return;
            }
            if (this.draft.getCloseHandshakeType() != CloseHandshakeType.NONE) {
                if (!z2) {
                    try {
                        try {
                            this.wsl.onWebsocketCloseInitiated(this, i2, str);
                        } catch (RuntimeException e2) {
                            this.wsl.onWebsocketError(this, e2);
                        }
                        if (isOpen()) {
                            closeFrame = new CloseFrame();
                            if (str == null) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            closeFrame.reason = str2;
                            closeFrame.updatePayload();
                            closeFrame.code = i2;
                            if (i2 == 1015) {
                                closeFrame.code = 1005;
                                closeFrame.reason = "";
                            }
                            closeFrame.updatePayload();
                            closeFrame.isValid();
                            sendFrame(closeFrame);
                        }
                    } catch (InvalidDataException e3) {
                        this.log.error("generated frame is invalid", (Throwable) e3);
                        this.wsl.onWebsocketError(this, e3);
                        flushAndClose(1006, "generated frame is invalid", false);
                    }
                } else if (isOpen()) {
                    closeFrame = new CloseFrame();
                    if (str == null) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    closeFrame.reason = str2;
                    closeFrame.updatePayload();
                    closeFrame.code = i2;
                    if (i2 == 1015) {
                        closeFrame.code = 1005;
                        closeFrame.reason = "";
                    }
                    closeFrame.updatePayload();
                    closeFrame.isValid();
                    sendFrame(closeFrame);
                }
            }
            flushAndClose(i2, str, z2);
        } else if (i2 == -3) {
            flushAndClose(-3, str, true);
        } else if (i2 == 1002) {
            flushAndClose(i2, str, z2);
        } else {
            flushAndClose(-1, str, false);
        }
        this.readyState = ReadyState.CLOSING;
        this.tmpHandshakeBytes = null;
    }

    public final synchronized void closeConnection(int i2, String str, boolean z2) {
        try {
            if (this.readyState == ReadyState.CLOSED) {
                return;
            }
            if (this.readyState == ReadyState.OPEN && i2 == 1006) {
                this.readyState = ReadyState.CLOSING;
            }
            SelectionKey selectionKey = this.key;
            if (selectionKey != null) {
                selectionKey.cancel();
            }
            SocketChannel socketChannel = this.channel;
            if (socketChannel != null) {
                try {
                    socketChannel.close();
                } catch (IOException e2) {
                    if (e2.getMessage() == null || !e2.getMessage().equals("Broken pipe")) {
                        this.log.error("Exception during channel.close()", (Throwable) e2);
                        this.wsl.onWebsocketError(this, e2);
                    } else {
                        this.log.trace("Caught IOException: Broken pipe during closeConnection()", e2);
                    }
                }
            }
            try {
                this.wsl.onWebsocketClose(this, i2, str, z2);
            } catch (RuntimeException e3) {
                this.wsl.onWebsocketError(this, e3);
            }
            Draft draft = this.draft;
            if (draft != null) {
                draft.reset();
            }
            this.readyState = ReadyState.CLOSED;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // org.java_websocket.WebSocket
    public final void closeConnection(String str) {
        closeConnection(1006, str, false);
    }

    public final void closeConnectionDueToWrongHandshake(InvalidDataException invalidDataException) {
        write(generateHttpResponseDueToError(404));
        flushAndClose(invalidDataException.closecode, invalidDataException.getMessage(), false);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void decode(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        if (this.log.isTraceEnabled()) {
            this.log.trace(Integer.valueOf(byteBuffer.remaining()), byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining()), "process({}): ({})");
        }
        if (this.readyState != ReadyState.NOT_YET_CONNECTED) {
            if (this.readyState == ReadyState.OPEN) {
                decodeFrames(byteBuffer);
                return;
            }
            return;
        }
        Role role = this.role;
        WebSocketServer webSocketServer = this.wsl;
        Logger logger = this.log;
        if (this.tmpHandshakeBytes.capacity() == 0) {
            byteBuffer2 = byteBuffer;
        } else {
            if (this.tmpHandshakeBytes.remaining() < byteBuffer.remaining()) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining() + this.tmpHandshakeBytes.capacity());
                this.tmpHandshakeBytes.flip();
                byteBufferAllocate.put(this.tmpHandshakeBytes);
                this.tmpHandshakeBytes = byteBufferAllocate;
            }
            this.tmpHandshakeBytes.put(byteBuffer);
            this.tmpHandshakeBytes.flip();
            byteBuffer2 = this.tmpHandshakeBytes;
        }
        byteBuffer2.mark();
        try {
            try {
                if (role == Role.SERVER) {
                    Draft draft = this.draft;
                    if (draft == null) {
                        Iterator<Draft> it = this.knownDrafts.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                if (this.draft == null) {
                                    logger.trace("Closing due to protocol error: no draft matches");
                                    closeConnectionDueToWrongHandshake(new InvalidDataException(1002, "no draft matches"));
                                    return;
                                }
                                return;
                            }
                            Draft_6455 draft_6455CopyInstance = it.next().copyInstance();
                            try {
                                draft_6455CopyInstance.role = role;
                                byteBuffer2.reset();
                                HandshakeBuilder handshakeBuilderTranslateHandshakeHttp = Draft.translateHandshakeHttp(byteBuffer2, draft_6455CopyInstance.role);
                                if (!(handshakeBuilderTranslateHandshakeHttp instanceof ClientHandshake)) {
                                    logger.trace("Closing due to wrong handshake");
                                    closeConnectionDueToWrongHandshake(new InvalidDataException(1002, "wrong http function"));
                                    return;
                                }
                                ClientHandshake clientHandshake = (ClientHandshake) handshakeBuilderTranslateHandshakeHttp;
                                if (draft_6455CopyInstance.acceptHandshakeAsServer(clientHandshake) == HandshakeState.MATCHED) {
                                    try {
                                        ServerHandshakeBuilder serverHandshakeBuilderOnWebsocketHandshakeReceivedAsServer = webSocketServer.onWebsocketHandshakeReceivedAsServer(this, draft_6455CopyInstance, clientHandshake);
                                        draft_6455CopyInstance.postProcessHandshakeResponseAsServer(clientHandshake, serverHandshakeBuilderOnWebsocketHandshakeReceivedAsServer);
                                        write(Draft.createHandshake(serverHandshakeBuilderOnWebsocketHandshakeReceivedAsServer));
                                        this.draft = draft_6455CopyInstance;
                                        open(clientHandshake);
                                        break;
                                    } catch (RuntimeException e2) {
                                        logger.error("Closing due to internal server error", (Throwable) e2);
                                        webSocketServer.onWebsocketError(this, e2);
                                        write(generateHttpResponseDueToError(500));
                                        flushAndClose(-1, e2.getMessage(), false);
                                        return;
                                    } catch (InvalidDataException e3) {
                                        logger.trace("Closing due to wrong handshake. Possible handshake rejection", e3);
                                        closeConnectionDueToWrongHandshake(e3);
                                        return;
                                    }
                                }
                            } catch (InvalidHandshakeException unused) {
                            }
                        }
                    } else {
                        HandshakeBuilder handshakeBuilderTranslateHandshakeHttp2 = Draft.translateHandshakeHttp(byteBuffer2, draft.role);
                        if (!(handshakeBuilderTranslateHandshakeHttp2 instanceof ClientHandshake)) {
                            logger.trace("Closing due to protocol error: wrong http function");
                            flushAndClose(1002, "wrong http function", false);
                            return;
                        }
                        ClientHandshake clientHandshake2 = (ClientHandshake) handshakeBuilderTranslateHandshakeHttp2;
                        if (this.draft.acceptHandshakeAsServer(clientHandshake2) != HandshakeState.MATCHED) {
                            logger.trace("Closing due to protocol error: the handshake did finally not match");
                            close(1002, "the handshake did finally not match", false);
                            return;
                        }
                        open(clientHandshake2);
                    }
                } else {
                    if (role != Role.CLIENT) {
                        return;
                    }
                    this.draft.role = role;
                    HandshakeBuilder handshakeBuilderTranslateHandshakeHttp3 = Draft.translateHandshakeHttp(byteBuffer2, role);
                    if (!(handshakeBuilderTranslateHandshakeHttp3 instanceof ServerHandshake)) {
                        logger.trace("Closing due to protocol error: wrong http function");
                        flushAndClose(1002, "wrong http function", false);
                        return;
                    }
                    ServerHandshake serverHandshake = (ServerHandshake) handshakeBuilderTranslateHandshakeHttp3;
                    if (this.draft.acceptHandshakeAsClient(serverHandshake) != HandshakeState.MATCHED) {
                        logger.trace(this.draft, "Closing due to protocol error: draft {} refuses handshake");
                        close(1002, "draft " + this.draft + " refuses handshake", false);
                        return;
                    }
                    try {
                        webSocketServer.onWebsocketHandshakeReceivedAsClient(this, null, serverHandshake);
                        open(serverHandshake);
                    } catch (RuntimeException e4) {
                        logger.error("Closing since client was never connected", (Throwable) e4);
                        webSocketServer.onWebsocketError(this, e4);
                        flushAndClose(-1, e4.getMessage(), false);
                        return;
                    } catch (InvalidDataException e5) {
                        logger.trace("Closing due to invalid data exception. Possible handshake rejection", e5);
                        flushAndClose(e5.closecode, e5.getMessage(), false);
                        return;
                    }
                }
                if (this.readyState == ReadyState.CLOSING || this.readyState == ReadyState.CLOSED) {
                    return;
                }
                if (byteBuffer.hasRemaining()) {
                    decodeFrames(byteBuffer);
                } else if (this.tmpHandshakeBytes.hasRemaining()) {
                    decodeFrames(this.tmpHandshakeBytes);
                }
            } catch (InvalidHandshakeException e6) {
                logger.trace("Closing due to invalid handshake", e6);
                close(e6.closecode, e6.getMessage(), false);
            }
        } catch (IncompleteHandshakeException e7) {
            if (this.tmpHandshakeBytes.capacity() != 0) {
                ByteBuffer byteBuffer3 = this.tmpHandshakeBytes;
                byteBuffer3.position(byteBuffer3.limit());
                ByteBuffer byteBuffer4 = this.tmpHandshakeBytes;
                byteBuffer4.limit(byteBuffer4.capacity());
                return;
            }
            byteBuffer2.reset();
            int iCapacity = e7.preferredSize;
            if (iCapacity == 0) {
                iCapacity = byteBuffer2.capacity() + 16;
            }
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(iCapacity);
            this.tmpHandshakeBytes = byteBufferAllocate2;
            byteBufferAllocate2.put(byteBuffer);
        }
    }

    public final void decodeFrames(ByteBuffer byteBuffer) {
        WebSocketServer webSocketServer = this.wsl;
        Logger logger = this.log;
        try {
            for (Framedata framedata : this.draft.translateFrame(byteBuffer)) {
                logger.trace(framedata, "matched frame: {}");
                this.draft.processFrame(this, framedata);
            }
        } catch (LinkageError | ThreadDeath | VirtualMachineError e2) {
            logger.error("Got fatal error during frame processing");
            throw e2;
        } catch (Error e3) {
            logger.error("Closing web socket due to an error during frame processing");
            webSocketServer.onWebsocketError(this, new Exception(e3));
            close(1011, "Got error ".concat(e3.getClass().getName()), false);
        } catch (LimitExceededException e4) {
            if (e4.limit == Integer.MAX_VALUE) {
                logger.error("Closing due to invalid size of frame", (Throwable) e4);
                webSocketServer.onWebsocketError(this, e4);
            }
            close(e4.closecode, e4.getMessage(), false);
        } catch (InvalidDataException e5) {
            logger.error("Closing due to invalid data in frame", (Throwable) e5);
            webSocketServer.onWebsocketError(this, e5);
            close(e5.closecode, e5.getMessage(), false);
        }
    }

    public final void eot() {
        if (this.readyState == ReadyState.NOT_YET_CONNECTED) {
            closeConnection(-1, "", true);
            return;
        }
        if (this.flushandclosestate) {
            closeConnection(this.closecode.intValue(), this.closemessage, this.closedremotely.booleanValue());
            return;
        }
        if (this.draft.getCloseHandshakeType() == CloseHandshakeType.NONE) {
            closeConnection(1000, "", true);
            return;
        }
        if (this.draft.getCloseHandshakeType() != CloseHandshakeType.ONEWAY) {
            closeConnection(1006, "", true);
        } else if (this.role == Role.SERVER) {
            closeConnection(1006, "", true);
        } else {
            closeConnection(1000, "", true);
        }
    }

    public final synchronized void flushAndClose(int i2, String str, boolean z2) {
        if (this.flushandclosestate) {
            return;
        }
        this.closecode = Integer.valueOf(i2);
        this.closemessage = str;
        this.closedremotely = Boolean.valueOf(z2);
        this.flushandclosestate = true;
        this.wsl.onWriteDemand(this);
        try {
            this.wsl.onWebsocketClosing(this, i2, str, z2);
        } catch (RuntimeException e2) {
            this.log.error("Exception in onWebsocketClosing", (Throwable) e2);
            this.wsl.onWebsocketError(this, e2);
        }
        Draft draft = this.draft;
        if (draft != null) {
            draft.reset();
        }
    }

    @Override // org.java_websocket.WebSocket
    public final Draft getDraft() {
        return this.draft;
    }

    @Override // org.java_websocket.WebSocket
    public final boolean isOpen() {
        return this.readyState == ReadyState.OPEN;
    }

    public final void open(Handshakedata handshakedata) {
        this.log.trace(this.draft, "open using draft: {}");
        this.readyState = ReadyState.OPEN;
        this.lastPong = System.nanoTime();
        try {
            this.wsl.onWebsocketOpen(this, handshakedata);
        } catch (RuntimeException e2) {
            this.wsl.onWebsocketError(this, e2);
        }
    }

    @Override // org.java_websocket.WebSocket
    public final void send(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
        }
        send(this.draft.createFrames(str, this.role == Role.CLIENT));
    }

    public final void send(Collection<Framedata> collection) {
        if (!isOpen()) {
            throw new WebsocketNotConnectedException();
        }
        if (collection == null) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList();
        for (Framedata framedata : collection) {
            this.log.trace(framedata, "send frame: {}");
            arrayList.add(this.draft.createBinaryFrame(framedata));
        }
        write(arrayList);
    }

    @Override // org.java_websocket.WebSocket
    public final void sendFrame(Collection<Framedata> collection) {
        send(collection);
    }

    @Override // org.java_websocket.WebSocket
    public final void sendFrame(DataFrame dataFrame) {
        send(Collections.singletonList(dataFrame));
    }

    public final void write(ByteBuffer byteBuffer) {
        this.log.trace(Integer.valueOf(byteBuffer.remaining()), byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array()), "write({}): {}");
        this.outQueue.add(byteBuffer);
        this.wsl.onWriteDemand(this);
    }

    public final void write(List<ByteBuffer> list) {
        synchronized (this.synchronizeWriteObject) {
            try {
                Iterator<ByteBuffer> it = list.iterator();
                while (it.hasNext()) {
                    write(it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

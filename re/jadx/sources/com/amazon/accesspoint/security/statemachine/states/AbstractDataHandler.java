package com.amazon.accesspoint.security.statemachine.states;

import com.amazon.accesspoint.security.commons.databinder.NetworkContext;
import com.amazon.accesspoint.security.exception.AuthenticationCoreException;
import com.amazon.accesspoint.security.exception.IOTDeviceException;
import com.amazon.accesspoint.security.message.MessageType;
import com.amazon.accesspoint.security.message.model.Message;
import com.amazon.accesspoint.security.message.model.UserMessage;
import com.amazon.accesspoint.security.message.security.model.SecurityMessage;
import com.amazon.accesspoint.security.serializers.exception.SecuritySerializationException;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes22.dex */
public class AbstractDataHandler extends State {
    protected final ExecutorService callbackExecutor = Executors.newCachedThreadPool();
    private NetworkContext networkContext;

    public AbstractDataHandler(NetworkContext networkContext) {
        this.networkContext = networkContext;
    }

    public NetworkContext getNetworkContext() {
        return this.networkContext;
    }

    public ListenableFuture<Void> handleSecurityMessage(SecurityMessage securityMessage) throws AuthenticationCoreException, IOTDeviceException {
        throw new IOTDeviceException("Incorrect data call by device");
    }

    public ListenableFuture<Void> handleUserMessage(UserMessage userMessage) throws AuthenticationCoreException, IOTDeviceException {
        throw new IOTDeviceException("Incorrect data call by device");
    }

    @Override // com.amazon.accesspoint.security.statemachine.states.State
    public ListenableFuture<Void> networkDataChange(byte[] bArr) throws AuthenticationCoreException, IOTDeviceException {
        try {
            Message message = (Message) this.networkContext.getSecuritySerializer().deserialize(bArr, Message.class);
            if (message.getType() == MessageType.USER_MESSAGE) {
                return handleUserMessage((UserMessage) this.networkContext.getSecuritySerializer().deserialize(message.getPayload(), UserMessage.class));
            }
            if (message.getType() == MessageType.SECURITY) {
                return handleSecurityMessage((SecurityMessage) this.networkContext.getSecuritySerializer().deserialize(message.getPayload(), SecurityMessage.class));
            }
            throw new AuthenticationCoreException("Unreadable Message");
        } catch (SecuritySerializationException e2) {
            throw new AuthenticationCoreException("Unable to create payload from Message", e2);
        }
    }
}

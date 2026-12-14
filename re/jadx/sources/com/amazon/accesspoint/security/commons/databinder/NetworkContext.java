package com.amazon.accesspoint.security.commons.databinder;

import com.amazon.accesspoint.security.network.interfaces.NetworkConnection;
import com.amazon.accesspoint.security.serializers.SecuritySerializer;
import com.amazon.accesspoint.security.session.model.SessionCredentialsWrapper;

/* JADX INFO: loaded from: classes22.dex */
public class NetworkContext {
    private NetworkConnection networkConnection;
    private SecuritySerializer securitySerializer;
    private SessionCredentialsWrapper sessionCredentialsWrapper;

    public NetworkConnection getNetworkConnection() {
        return this.networkConnection;
    }

    public SecuritySerializer getSecuritySerializer() {
        return this.securitySerializer;
    }

    public SessionCredentialsWrapper getSessionCredentialsWrapper() {
        return this.sessionCredentialsWrapper;
    }

    public void setNetworkConnection(NetworkConnection networkConnection) {
        this.networkConnection = networkConnection;
    }

    public void setSecuritySerializer(SecuritySerializer securitySerializer) {
        this.securitySerializer = securitySerializer;
    }

    public void setSessionCredentialsWrapper(SessionCredentialsWrapper sessionCredentialsWrapper) {
        this.sessionCredentialsWrapper = sessionCredentialsWrapper;
    }
}

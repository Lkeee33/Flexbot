package org.eclipse.paho.client.mqttv3.internal;

import java.net.URI;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.internal.security.SSLSocketFactoryFactory;
import org.eclipse.paho.client.mqttv3.spi.NetworkModuleFactory;

/* JADX INFO: loaded from: classes21.dex */
public class SSLNetworkModuleFactory implements NetworkModuleFactory {
    @Override // org.eclipse.paho.client.mqttv3.spi.NetworkModuleFactory
    public final NetworkModule createNetworkModule(URI uri, MqttConnectOptions mqttConnectOptions, String str) throws MqttException {
        SSLSocketFactoryFactory sSLSocketFactoryFactory;
        String[] strArrUnpackCipherSuites;
        String host = uri.getHost();
        int port = uri.getPort();
        if (port == -1) {
            port = 8883;
        }
        String path = uri.getPath();
        if (path != null && !path.isEmpty()) {
            throw new IllegalArgumentException(uri.toString());
        }
        SocketFactory socketFactoryCreateSocketFactory = mqttConnectOptions.socketFactory;
        if (socketFactoryCreateSocketFactory == null) {
            SSLSocketFactoryFactory sSLSocketFactoryFactory2 = new SSLSocketFactoryFactory();
            sSLSocketFactoryFactory = sSLSocketFactoryFactory2;
            socketFactoryCreateSocketFactory = sSLSocketFactoryFactory2.createSocketFactory();
        } else {
            if (!(socketFactoryCreateSocketFactory instanceof SSLSocketFactory)) {
                throw ExceptionHelper.createMqttException(32105);
            }
            sSLSocketFactoryFactory = null;
        }
        SSLNetworkModule sSLNetworkModule = new SSLNetworkModule((SSLSocketFactory) socketFactoryCreateSocketFactory, host, port, str);
        sSLNetworkModule.conTimeout = 30;
        sSLNetworkModule.handshakeTimeoutSecs = 30;
        sSLNetworkModule.httpsHostnameVerificationEnabled = true;
        if (sSLSocketFactoryFactory != null && (strArrUnpackCipherSuites = SSLSocketFactoryFactory.unpackCipherSuites(sSLSocketFactoryFactory.getProperty(null, SSLSocketFactoryFactory.CIPHERSUITES, null))) != null) {
            sSLNetworkModule.setEnabledCiphers(strArrUnpackCipherSuites);
        }
        return sSLNetworkModule;
    }

    @Override // org.eclipse.paho.client.mqttv3.spi.NetworkModuleFactory
    public final Set<String> getSupportedUriSchemes() {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList("ssl")));
    }

    @Override // org.eclipse.paho.client.mqttv3.spi.NetworkModuleFactory
    public final void validateURI(URI uri) throws IllegalArgumentException {
        String path = uri.getPath();
        if (path != null && !path.isEmpty()) {
            throw new IllegalArgumentException(uri.toString());
        }
    }
}

package com.amazonaws.mobileconnectors.iot;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes18.dex */
public class AWSIotProxiedSocketFactory extends SSLSocketFactory {
    private final Proxy proxy;
    private final SSLSocketFactory socketFactory;

    public AWSIotProxiedSocketFactory(SSLSocketFactory sSLSocketFactory, String str, int i2) {
        this.socketFactory = sSLSocketFactory;
        this.proxy = new Proxy(Proxy.Type.SOCKS, new InetSocketAddress(str, i2));
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket() {
        return new AWSIotProxiedSSLSocket(this.socketFactory, new Socket(this.proxy));
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i2) throws IOException {
        return this.socketFactory.createSocket(str, i2);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i2, InetAddress inetAddress, int i3) throws IOException {
        return this.socketFactory.createSocket(str, i2, inetAddress, i3);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i2) throws IOException {
        return this.socketFactory.createSocket(inetAddress, i2);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i2, InetAddress inetAddress2, int i3) throws IOException {
        return this.socketFactory.createSocket(inetAddress, i2, inetAddress2, i3);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i2, boolean z2) throws IOException {
        return this.socketFactory.createSocket(socket, str, i2, z2);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return this.socketFactory.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return this.socketFactory.getSupportedCipherSuites();
    }
}

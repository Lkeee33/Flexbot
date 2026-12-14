package com.amazon.accesspoint.security.network.model;

import com.google.common.util.concurrent.SettableFuture;
import java.util.Arrays;

/* JADX INFO: loaded from: classes22.dex */
public class Command {
    private final SettableFuture<Void> commandFuture;
    private final byte[] messageBytes;

    public Command(byte[] bArr, SettableFuture<Void> settableFuture) {
        if (bArr == null) {
            throw new NullPointerException("messageBytes is marked non-null but is null");
        }
        if (settableFuture == null) {
            throw new NullPointerException("commandFuture is marked non-null but is null");
        }
        this.messageBytes = Arrays.copyOf(bArr, bArr.length);
        this.commandFuture = settableFuture;
    }

    public SettableFuture<Void> getCommandFuture() {
        return this.commandFuture;
    }

    public byte[] getMessageBytes() {
        byte[] bArr = this.messageBytes;
        return Arrays.copyOf(bArr, bArr.length);
    }
}

package com.amazon.rabbit.platform.io;

import java.io.InputStream;
import java.io.OutputStream;
import javax.crypto.SecretKey;
import kotlin.Metadata;

/* JADX INFO: compiled from: PlatformEncryptionProvider.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/io/PlatformEncryptionProvider;", "", "key", "Ljavax/crypto/SecretKey;", "getKey", "()Ljavax/crypto/SecretKey;", "outputStream", "Ljava/io/OutputStream;", "baseOutputStream", "inputStream", "Ljava/io/InputStream;", "baseInputStream", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PlatformEncryptionProvider {
    SecretKey getKey();

    InputStream inputStream(InputStream baseInputStream);

    OutputStream outputStream(OutputStream baseOutputStream);
}

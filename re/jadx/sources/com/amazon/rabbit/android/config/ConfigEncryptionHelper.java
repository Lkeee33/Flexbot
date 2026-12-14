package com.amazon.rabbit.android.config;

import com.amazon.rabbit.platform.io.PlatformEncryptionProvider;
import com.amazon.rabbit.platform.logging.LogExtensionsKt;
import com.amazon.rabbit.platform.logging.Logger;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: ConfigEncryptionHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/config/ConfigEncryptionHelper;", "", "encryptionProvider", "Lcom/amazon/rabbit/platform/io/PlatformEncryptionProvider;", "<init>", "(Lcom/amazon/rabbit/platform/io/PlatformEncryptionProvider;)V", "encrypt", "", "data", "decrypt", "", "encryptedBytes", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ConfigEncryptionHelper {
    private final PlatformEncryptionProvider encryptionProvider;

    @Inject
    public ConfigEncryptionHelper(PlatformEncryptionProvider encryptionProvider) {
        Intrinsics.checkNotNullParameter(encryptionProvider, "encryptionProvider");
        this.encryptionProvider = encryptionProvider;
    }

    public final String decrypt(byte[] encryptedBytes) {
        Intrinsics.checkNotNullParameter(encryptedBytes, "encryptedBytes");
        try {
            InputStream inputStream = this.encryptionProvider.inputStream(new ByteArrayInputStream(encryptedBytes));
            try {
                byte[] bytes = ByteStreamsKt.readBytes(inputStream);
                CloseableKt.closeFinally(inputStream, null);
                return new String(bytes, Charsets.UTF_8);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e2) {
            Logger platformLogger = LogExtensionsKt.getPlatformLogger();
            Intrinsics.checkNotNullExpressionValue("ConfigEncryptionHelper", "getSimpleName(...)");
            platformLogger.i("ConfigEncryptionHelper", "Failed to decrypt data: " + e2.getMessage(), null);
            return "";
        }
    }

    public final byte[] encrypt(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        OutputStream outputStream = this.encryptionProvider.outputStream(byteArrayOutputStream);
        try {
            outputStream.write(data);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(outputStream, null);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            return byteArray;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(outputStream, th);
                throw th2;
            }
        }
    }
}

package com.amazon.lastmile.mobile.security.ciphers;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.lastmile.mobile.security.SecretKey;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Cipher.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002:\u0001\u0015J%\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u0000H&¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH&J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH&J0\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\fH&J\"\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH&J0\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\fH&¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/security/ciphers/Cipher;", ExifInterface.GPS_DIRECTION_TRUE, "", "init", "", ConfigurationConstants.AttrKeys.mode, "Lcom/amazon/lastmile/mobile/security/ciphers/Cipher$Mode;", "key", "Lcom/amazon/lastmile/mobile/security/SecretKey;", "parameters", "(Lcom/amazon/lastmile/mobile/security/ciphers/Cipher$Mode;Lcom/amazon/lastmile/mobile/security/SecretKey;Ljava/lang/Object;)V", "getOutputSize", "", "inputLen", "doFinal", "", HistoryManagerImpl.INPUT_KEY, "inputOffset", "output", "outputOffset", "update", "Mode", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Cipher<T> {

    /* JADX INFO: compiled from: Cipher.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/lastmile/mobile/security/ciphers/Cipher$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "ENCRYPT", "DECRYPT", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Mode {
        ENCRYPT,
        DECRYPT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }
    }

    int doFinal(byte[] input, int inputOffset, int inputLen, byte[] output, int outputOffset) throws CipherException;

    byte[] doFinal(byte[] input, int inputOffset, int inputLen) throws CipherException;

    int getOutputSize(int inputLen);

    void init(Mode mode, SecretKey key, T parameters);

    int update(byte[] input, int inputOffset, int inputLen, byte[] output, int outputOffset);

    byte[] update(byte[] input, int inputOffset, int inputLen);
}

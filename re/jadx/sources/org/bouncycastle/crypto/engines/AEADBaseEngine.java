package org.bouncycastle.crypto.engines;

import a.G$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.constraints.DefaultServiceProperties;
import org.bouncycastle.crypto.modes.AEADCipher;
import org.bouncycastle.crypto.params.AEADParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
abstract class AEADBaseEngine implements AEADCipher {
    protected int AADBufferSize;
    protected int BlockSize;
    protected int IV_SIZE;
    protected int KEY_SIZE;
    protected int MAC_SIZE;
    protected AADOperator aadOperator;
    protected String algorithmName;
    protected DataOperator dataOperator;
    protected boolean forEncryption;
    protected byte[] initialAssociatedText;
    protected byte[] m_aad;
    protected int m_aadPos;
    protected byte[] m_buf;
    protected int m_bufPos;
    protected int m_bufferSizeDecrypt;
    protected State m_state = State.Uninitialized;
    protected byte[] mac;
    protected AADProcessingBuffer processor;

    public interface AADOperator {
        int getLen();

        void processAADByte(byte b2);

        void processAADBytes(byte[] bArr, int i2, int i3);

        void reset();
    }

    public static class AADOperatorType {
        public static final int COUNTER = 1;
        public static final int DEFAULT = 0;
        public static final int STREAM = 2;
        private final int ord;
        public static final AADOperatorType Default = new AADOperatorType(0);
        public static final AADOperatorType Counter = new AADOperatorType(1);
        public static final AADOperatorType Stream = new AADOperatorType(2);

        public AADOperatorType(int i2) {
            this.ord = i2;
        }
    }

    public interface AADProcessingBuffer {
        int getUpdateOutputSize(int i2);

        boolean isLengthExceedingBlockSize(int i2, int i3);

        boolean isLengthWithinAvailableSpace(int i2, int i3);

        void processAADByte(byte b2);

        int processByte(byte b2, byte[] bArr, int i2);
    }

    public class BufferedAADProcessor implements AADProcessingBuffer {
        private BufferedAADProcessor() {
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADProcessingBuffer
        public int getUpdateOutputSize(int i2) {
            return Math.max(0, i2) - 1;
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADProcessingBuffer
        public boolean isLengthExceedingBlockSize(int i2, int i3) {
            return i2 > i3;
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADProcessingBuffer
        public boolean isLengthWithinAvailableSpace(int i2, int i3) {
            return i2 <= i3;
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADProcessingBuffer
        public void processAADByte(byte b2) {
            AEADBaseEngine aEADBaseEngine = AEADBaseEngine.this;
            if (aEADBaseEngine.m_aadPos == aEADBaseEngine.AADBufferSize) {
                aEADBaseEngine.processBufferAAD(aEADBaseEngine.m_aad, 0);
                AEADBaseEngine.this.m_aadPos = 0;
            }
            AEADBaseEngine aEADBaseEngine2 = AEADBaseEngine.this;
            byte[] bArr = aEADBaseEngine2.m_aad;
            int i2 = aEADBaseEngine2.m_aadPos;
            aEADBaseEngine2.m_aadPos = i2 + 1;
            bArr[i2] = b2;
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADProcessingBuffer
        public int processByte(byte b2, byte[] bArr, int i2) {
            AEADBaseEngine.this.checkData(false);
            int iProcessEncDecByte = AEADBaseEngine.this.processEncDecByte(bArr, i2);
            AEADBaseEngine aEADBaseEngine = AEADBaseEngine.this;
            byte[] bArr2 = aEADBaseEngine.m_buf;
            int i3 = aEADBaseEngine.m_bufPos;
            aEADBaseEngine.m_bufPos = i3 + 1;
            bArr2[i3] = b2;
            return iProcessEncDecByte;
        }
    }

    public class CounterAADOperator implements AADOperator {
        private int aadLen;

        private CounterAADOperator() {
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADOperator
        public int getLen() {
            return this.aadLen;
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADOperator
        public void processAADByte(byte b2) {
            this.aadLen++;
            AEADBaseEngine.this.processor.processAADByte(b2);
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADOperator
        public void processAADBytes(byte[] bArr, int i2, int i3) {
            this.aadLen += i3;
            AEADBaseEngine.this.processAadBytes(bArr, i2, i3);
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADOperator
        public void reset() {
            this.aadLen = 0;
        }
    }

    public class CounterDataOperator implements DataOperator {
        private int messegeLen;

        private CounterDataOperator() {
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.DataOperator
        public int getLen() {
            return this.messegeLen;
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.DataOperator
        public int processByte(byte b2, byte[] bArr, int i2) {
            this.messegeLen++;
            return AEADBaseEngine.this.processor.processByte(b2, bArr, i2);
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.DataOperator
        public int processBytes(byte[] bArr, int i2, int i3, byte[] bArr2, int i4) {
            this.messegeLen += i3;
            return AEADBaseEngine.this.processEncDecBytes(bArr, i2, i3, bArr2, i4);
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.DataOperator
        public void reset() {
            this.messegeLen = 0;
        }
    }

    public interface DataOperator {
        int getLen();

        int processByte(byte b2, byte[] bArr, int i2);

        int processBytes(byte[] bArr, int i2, int i3, byte[] bArr2, int i4);

        void reset();
    }

    public static class DataOperatorType {
        public static final int COUNTER = 1;
        public static final int DEFAULT = 0;
        public static final int STREAM = 2;
        public static final int STREAM_CIPHER = 3;
        private final int ord;
        public static final DataOperatorType Default = new DataOperatorType(0);
        public static final DataOperatorType Counter = new DataOperatorType(1);
        public static final DataOperatorType Stream = new DataOperatorType(2);
        public static final DataOperatorType StreamCipher = new DataOperatorType(3);

        public DataOperatorType(int i2) {
            this.ord = i2;
        }
    }

    public class DefaultAADOperator implements AADOperator {
        private DefaultAADOperator() {
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADOperator
        public int getLen() {
            return AEADBaseEngine.this.m_aadPos;
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADOperator
        public void processAADByte(byte b2) {
            AEADBaseEngine.this.processor.processAADByte(b2);
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADOperator
        public void processAADBytes(byte[] bArr, int i2, int i3) {
            AEADBaseEngine.this.processAadBytes(bArr, i2, i3);
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADOperator
        public void reset() {
        }
    }

    public class DefaultDataOperator implements DataOperator {
        private DefaultDataOperator() {
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.DataOperator
        public int getLen() {
            return AEADBaseEngine.this.m_bufPos;
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.DataOperator
        public int processByte(byte b2, byte[] bArr, int i2) {
            return AEADBaseEngine.this.processor.processByte(b2, bArr, i2);
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.DataOperator
        public int processBytes(byte[] bArr, int i2, int i3, byte[] bArr2, int i4) {
            return AEADBaseEngine.this.processEncDecBytes(bArr, i2, i3, bArr2, i4);
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.DataOperator
        public void reset() {
        }
    }

    public static final class ErasableOutputStream extends ByteArrayOutputStream {
        public byte[] getBuf() {
            return ((ByteArrayOutputStream) this).buf;
        }
    }

    public class ImmediateAADProcessor implements AADProcessingBuffer {
        private ImmediateAADProcessor() {
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADProcessingBuffer
        public int getUpdateOutputSize(int i2) {
            return Math.max(0, i2);
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADProcessingBuffer
        public boolean isLengthExceedingBlockSize(int i2, int i3) {
            return i2 >= i3;
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADProcessingBuffer
        public boolean isLengthWithinAvailableSpace(int i2, int i3) {
            return i2 < i3;
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADProcessingBuffer
        public void processAADByte(byte b2) {
            AEADBaseEngine aEADBaseEngine = AEADBaseEngine.this;
            byte[] bArr = aEADBaseEngine.m_aad;
            int i2 = aEADBaseEngine.m_aadPos;
            int i3 = i2 + 1;
            aEADBaseEngine.m_aadPos = i3;
            bArr[i2] = b2;
            if (i3 == aEADBaseEngine.AADBufferSize) {
                aEADBaseEngine.processBufferAAD(bArr, 0);
                AEADBaseEngine.this.m_aadPos = 0;
            }
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADProcessingBuffer
        public int processByte(byte b2, byte[] bArr, int i2) {
            AEADBaseEngine.this.checkData(false);
            AEADBaseEngine aEADBaseEngine = AEADBaseEngine.this;
            byte[] bArr2 = aEADBaseEngine.m_buf;
            int i3 = aEADBaseEngine.m_bufPos;
            aEADBaseEngine.m_bufPos = i3 + 1;
            bArr2[i3] = b2;
            return aEADBaseEngine.processEncDecByte(bArr, i2);
        }
    }

    public static class ProcessingBufferType {
        public static final int BUFFERED = 0;
        public static final int IMMEDIATE = 1;
        private final int ord;
        public static final ProcessingBufferType Buffered = new ProcessingBufferType(0);
        public static final ProcessingBufferType Immediate = new ProcessingBufferType(1);

        public ProcessingBufferType(int i2) {
            this.ord = i2;
        }
    }

    public static class State {
        public static final int DEC_AAD = 6;
        public static final int DEC_DATA = 7;
        public static final int DEC_FINAL = 8;
        public static final int DEC_INIT = 5;
        public static final int ENC_AAD = 2;
        public static final int ENC_DATA = 3;
        public static final int ENC_FINAL = 4;
        public static final int ENC_INIT = 1;
        public static final int UNINITIALIZED = 0;
        final int ord;
        public static final State Uninitialized = new State(0);
        public static final State EncInit = new State(1);
        public static final State EncAad = new State(2);
        public static final State EncData = new State(3);
        public static final State EncFinal = new State(4);
        public static final State DecInit = new State(5);
        public static final State DecAad = new State(6);
        public static final State DecData = new State(7);
        public static final State DecFinal = new State(8);

        public State(int i2) {
            this.ord = i2;
        }
    }

    public static class StreamAADOperator implements AADOperator {
        private final ErasableOutputStream stream = new ErasableOutputStream();

        public byte[] getBytes() {
            return this.stream.getBuf();
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADOperator
        public int getLen() {
            return this.stream.size();
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADOperator
        public void processAADByte(byte b2) throws IOException {
            this.stream.write(b2);
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADOperator
        public void processAADBytes(byte[] bArr, int i2, int i3) throws IOException {
            this.stream.write(bArr, i2, i3);
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.AADOperator
        public void reset() {
            this.stream.reset();
        }
    }

    public class StreamCipherOperator implements DataOperator {
        private int len;

        private StreamCipherOperator() {
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.DataOperator
        public int getLen() {
            return this.len;
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.DataOperator
        public int processByte(byte b2, byte[] bArr, int i2) {
            if (AEADBaseEngine.this.checkData(false)) {
                this.len = 1;
                AEADBaseEngine.this.processBufferEncrypt(new byte[]{b2}, 0, bArr, i2);
                return 1;
            }
            AEADBaseEngine aEADBaseEngine = AEADBaseEngine.this;
            int i3 = aEADBaseEngine.m_bufPos;
            if (i3 != aEADBaseEngine.MAC_SIZE) {
                byte[] bArr2 = aEADBaseEngine.m_buf;
                aEADBaseEngine.m_bufPos = i3 + 1;
                bArr2[i3] = b2;
                return 0;
            }
            this.len = 1;
            aEADBaseEngine.processBufferDecrypt(aEADBaseEngine.m_buf, 0, bArr, i2);
            AEADBaseEngine aEADBaseEngine2 = AEADBaseEngine.this;
            byte[] bArr3 = aEADBaseEngine2.m_buf;
            System.arraycopy(bArr3, 1, bArr3, 0, aEADBaseEngine2.m_bufPos - 1);
            AEADBaseEngine aEADBaseEngine3 = AEADBaseEngine.this;
            aEADBaseEngine3.m_buf[aEADBaseEngine3.m_bufPos - 1] = b2;
            return 1;
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.DataOperator
        public int processBytes(byte[] bArr, int i2, int i3, byte[] bArr2, int i4) {
            int i5 = 0;
            if (bArr == bArr2 && Arrays.segmentsOverlap(i2, i3, i4, AEADBaseEngine.this.processor.getUpdateOutputSize(i3))) {
                bArr = new byte[i3];
                System.arraycopy(bArr2, i2, bArr, 0, i3);
                i2 = 0;
            }
            if (AEADBaseEngine.this.checkData(false)) {
                this.len = i3;
                AEADBaseEngine.this.processBufferEncrypt(bArr, i2, bArr2, i4);
                return i3;
            }
            AEADBaseEngine aEADBaseEngine = AEADBaseEngine.this;
            int iMax = Math.max((aEADBaseEngine.m_bufPos + i3) - aEADBaseEngine.MAC_SIZE, 0);
            int i6 = AEADBaseEngine.this.m_bufPos;
            if (i6 > 0) {
                int iMin = Math.min(iMax, i6);
                this.len = iMin;
                AEADBaseEngine aEADBaseEngine2 = AEADBaseEngine.this;
                aEADBaseEngine2.processBufferDecrypt(aEADBaseEngine2.m_buf, 0, bArr2, i4);
                iMax -= iMin;
                AEADBaseEngine aEADBaseEngine3 = AEADBaseEngine.this;
                int i7 = aEADBaseEngine3.m_bufPos - iMin;
                aEADBaseEngine3.m_bufPos = i7;
                byte[] bArr3 = aEADBaseEngine3.m_buf;
                System.arraycopy(bArr3, iMin, bArr3, 0, i7);
                i5 = iMin;
            }
            if (iMax > 0) {
                this.len = iMax;
                AEADBaseEngine.this.processBufferDecrypt(bArr, i2, bArr2, i4);
                i5 += iMax;
                i3 -= iMax;
                i2 += iMax;
            }
            AEADBaseEngine aEADBaseEngine4 = AEADBaseEngine.this;
            System.arraycopy(bArr, i2, aEADBaseEngine4.m_buf, aEADBaseEngine4.m_bufPos, i3);
            AEADBaseEngine.this.m_bufPos += i3;
            return i5;
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.DataOperator
        public void reset() {
        }
    }

    public class StreamDataOperator implements DataOperator {
        private final ErasableOutputStream stream = new ErasableOutputStream();

        public StreamDataOperator() {
        }

        public byte[] getBytes() {
            return this.stream.getBuf();
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.DataOperator
        public int getLen() {
            return this.stream.size();
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.DataOperator
        public int processByte(byte b2, byte[] bArr, int i2) throws IOException {
            AEADBaseEngine.this.checkData(false);
            AEADBaseEngine.this.ensureInitialized();
            this.stream.write(b2);
            AEADBaseEngine.this.m_bufPos = this.stream.size();
            return 0;
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.DataOperator
        public int processBytes(byte[] bArr, int i2, int i3, byte[] bArr2, int i4) throws IOException {
            AEADBaseEngine.this.checkData(false);
            AEADBaseEngine.this.ensureInitialized();
            this.stream.write(bArr, i2, i3);
            AEADBaseEngine.this.m_bufPos = this.stream.size();
            return 0;
        }

        @Override // org.bouncycastle.crypto.engines.AEADBaseEngine.DataOperator
        public void reset() {
            this.stream.reset();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processAadBytes(byte[] bArr, int i2, int i3) {
        int i4 = this.m_aadPos;
        if (i4 > 0) {
            int i5 = this.AADBufferSize - i4;
            if (this.processor.isLengthWithinAvailableSpace(i3, i5)) {
                System.arraycopy(bArr, i2, this.m_aad, this.m_aadPos, i3);
                this.m_aadPos += i3;
                return;
            } else {
                System.arraycopy(bArr, i2, this.m_aad, this.m_aadPos, i5);
                i2 += i5;
                i3 -= i5;
                processBufferAAD(this.m_aad, 0);
            }
        }
        while (this.processor.isLengthExceedingBlockSize(i3, this.AADBufferSize)) {
            processBufferAAD(bArr, i2);
            int i6 = this.AADBufferSize;
            i2 += i6;
            i3 -= i6;
        }
        System.arraycopy(bArr, i2, this.m_aad, 0, i3);
        this.m_aadPos = i3;
    }

    public void checkAAD() {
        State state;
        int i2 = this.m_state.ord;
        if (i2 == 1) {
            state = State.EncAad;
        } else {
            if (i2 == 2) {
                return;
            }
            if (i2 == 4) {
                throw new IllegalStateException(G$$ExternalSyntheticOutline0.m(new StringBuilder(), getAlgorithmName(), " cannot be reused for encryption"));
            }
            if (i2 != 5) {
                if (i2 != 6) {
                    throw new IllegalStateException(G$$ExternalSyntheticOutline0.m(new StringBuilder(), getAlgorithmName(), " needs to be initialized"));
                }
                return;
            }
            state = State.DecAad;
        }
        this.m_state = state;
    }

    public boolean checkData(boolean z2) {
        switch (this.m_state.ord) {
            case 1:
            case 2:
                finishAAD(State.EncData, z2);
                return true;
            case 3:
                return true;
            case 4:
                throw new IllegalStateException(G$$ExternalSyntheticOutline0.m(new StringBuilder(), getAlgorithmName(), " cannot be reused for encryption"));
            case 5:
            case 6:
                finishAAD(State.DecData, z2);
                return false;
            case 7:
                return false;
            default:
                throw new IllegalStateException(G$$ExternalSyntheticOutline0.m(new StringBuilder(), getAlgorithmName(), " needs to be initialized"));
        }
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public int doFinal(byte[] bArr, int i2) throws InvalidCipherTextException, IllegalStateException {
        int i3;
        boolean zCheckData = checkData(true);
        int i4 = this.m_bufPos;
        int i5 = this.MAC_SIZE;
        if (zCheckData) {
            i3 = i4 + i5;
        } else {
            if (i4 < i5) {
                throw new InvalidCipherTextException("data too short");
            }
            i3 = i4 - i5;
            this.m_bufPos = i3;
        }
        ensureSufficientOutputBuffer(bArr, i2, i3);
        this.mac = new byte[this.MAC_SIZE];
        processFinalBlock(bArr, i2);
        if (zCheckData) {
            byte[] bArr2 = this.mac;
            int i6 = this.MAC_SIZE;
            System.arraycopy(bArr2, 0, bArr, (i2 + i3) - i6, i6);
        } else if (!Arrays.constantTimeAreEqual(this.MAC_SIZE, this.mac, 0, this.m_buf, this.m_bufPos)) {
            throw new InvalidCipherTextException(G$$ExternalSyntheticOutline0.m(new StringBuilder(), this.algorithmName, " mac does not match"));
        }
        reset(!zCheckData);
        return i3;
    }

    public final void ensureInitialized() {
        if (this.m_state == State.Uninitialized) {
            throw new IllegalStateException("Need to call init function before operation");
        }
    }

    public final void ensureSufficientInputBuffer(byte[] bArr, int i2, int i3) {
        if (i2 + i3 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
    }

    public final void ensureSufficientOutputBuffer(byte[] bArr, int i2, int i3) {
        if (i2 + i3 > bArr.length) {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public abstract void finishAAD(State state, boolean z2);

    public void finishAAD1(State state) {
        int i2 = this.m_state.ord;
        if (i2 == 1 || i2 == 2 || i2 == 5 || i2 == 6) {
            processFinalAAD();
        }
        this.m_state = state;
    }

    public void finishAAD2(State state) {
        int i2 = this.m_state.ord;
        if (i2 == 2 || i2 == 6) {
            processFinalAAD();
        }
        this.m_aadPos = 0;
        this.m_state = state;
    }

    public void finishAAD3(State state, boolean z2) {
        int i2 = this.m_state.ord;
        if (i2 == 1 || i2 == 2) {
            processFinalAAD();
        } else if (i2 == 5 || i2 == 6) {
            if (!z2 && this.dataOperator.getLen() <= this.MAC_SIZE) {
                return;
            }
            processFinalAAD();
        }
        this.m_aadPos = 0;
        this.m_state = state;
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public String getAlgorithmName() {
        return this.algorithmName;
    }

    public final int getBlockSize() {
        return this.BlockSize;
    }

    public int getIVBytesSize() {
        return this.IV_SIZE;
    }

    public int getKeyBytesSize() {
        return this.KEY_SIZE;
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public byte[] getMac() {
        return this.mac;
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public int getOutputSize(int i2) {
        int iMax = Math.max(0, i2);
        switch (this.m_state.ord) {
            case 3:
            case 4:
                iMax += this.m_bufPos;
                break;
            case 5:
            case 6:
            case 7:
            case 8:
                return Math.max(0, (iMax + this.m_bufPos) - this.MAC_SIZE);
        }
        return iMax + this.MAC_SIZE;
    }

    public int getTotalBytesForUpdate(int i2) {
        int i3;
        int updateOutputSize = this.processor.getUpdateOutputSize(i2);
        switch (this.m_state.ord) {
            case 3:
            case 4:
                i3 = updateOutputSize + this.m_bufPos;
                break;
            case 5:
            case 6:
            case 7:
            case 8:
                i3 = (updateOutputSize + this.m_bufPos) - this.MAC_SIZE;
                break;
            default:
                return updateOutputSize;
        }
        return Math.max(0, i3);
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public int getUpdateOutputSize(int i2) {
        int totalBytesForUpdate = getTotalBytesForUpdate(i2);
        return totalBytesForUpdate - (totalBytesForUpdate % this.BlockSize);
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public void init(boolean z2, CipherParameters cipherParameters) {
        KeyParameter key;
        byte[] iv;
        this.forEncryption = z2;
        if (cipherParameters instanceof AEADParameters) {
            AEADParameters aEADParameters = (AEADParameters) cipherParameters;
            key = aEADParameters.getKey();
            iv = aEADParameters.getNonce();
            this.initialAssociatedText = aEADParameters.getAssociatedText();
            int macSize = aEADParameters.getMacSize();
            if (macSize != this.MAC_SIZE * 8) {
                throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(macSize, "Invalid value for MAC size: "));
            }
        } else {
            if (!(cipherParameters instanceof ParametersWithIV)) {
                throw new IllegalArgumentException("invalid parameters passed to " + this.algorithmName);
            }
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            key = (KeyParameter) parametersWithIV.getParameters();
            iv = parametersWithIV.getIV();
            this.initialAssociatedText = null;
        }
        if (key == null) {
            throw new IllegalArgumentException(G$$ExternalSyntheticOutline0.m(new StringBuilder(), this.algorithmName, " Init parameters must include a key"));
        }
        if (iv == null || iv.length != this.IV_SIZE) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.algorithmName);
            sb.append(" requires exactly ");
            throw new IllegalArgumentException(ExifInterface$$ExternalSyntheticOutline0.m(" bytes of IV", this.IV_SIZE, sb));
        }
        byte[] key2 = key.getKey();
        if (key2.length != this.KEY_SIZE) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.algorithmName);
            sb2.append(" key must be ");
            throw new IllegalArgumentException(ExifInterface$$ExternalSyntheticOutline0.m(" bytes long", this.KEY_SIZE, sb2));
        }
        CryptoServicesRegistrar.checkConstraints(new DefaultServiceProperties(getAlgorithmName(), 128, cipherParameters, Utils.getPurpose(z2)));
        this.m_state = z2 ? State.EncInit : State.DecInit;
        init(key2, iv);
        reset(true);
        byte[] bArr = this.initialAssociatedText;
        if (bArr != null) {
            processAADBytes(bArr, 0, bArr.length);
        }
    }

    public abstract void init(byte[] bArr, byte[] bArr2);

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public void processAADByte(byte b2) {
        checkAAD();
        this.aadOperator.processAADByte(b2);
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public void processAADBytes(byte[] bArr, int i2, int i3) {
        ensureSufficientInputBuffer(bArr, i2, i3);
        if (i3 <= 0) {
            return;
        }
        checkAAD();
        this.aadOperator.processAADBytes(bArr, i2, i3);
    }

    public abstract void processBufferAAD(byte[] bArr, int i2);

    public abstract void processBufferDecrypt(byte[] bArr, int i2, byte[] bArr2, int i3);

    public abstract void processBufferEncrypt(byte[] bArr, int i2, byte[] bArr2, int i3);

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public int processByte(byte b2, byte[] bArr, int i2) throws DataLengthException {
        return this.dataOperator.processByte(b2, bArr, i2);
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public int processBytes(byte[] bArr, int i2, int i3, byte[] bArr2, int i4) throws DataLengthException {
        ensureSufficientInputBuffer(bArr, i2, i3);
        return this.dataOperator.processBytes(bArr, i2, i3, bArr2, i4);
    }

    public int processEncDecByte(byte[] bArr, int i2) {
        if ((this.forEncryption ? this.BlockSize : this.m_bufferSizeDecrypt) - this.m_bufPos != 0) {
            return 0;
        }
        ensureSufficientOutputBuffer(bArr, i2, this.BlockSize);
        if (this.forEncryption) {
            processBufferEncrypt(this.m_buf, 0, bArr, i2);
        } else {
            processBufferDecrypt(this.m_buf, 0, bArr, i2);
            byte[] bArr2 = this.m_buf;
            int i3 = this.BlockSize;
            System.arraycopy(bArr2, i3, bArr2, 0, this.m_bufPos - i3);
        }
        int i4 = this.m_bufPos;
        int i5 = this.BlockSize;
        this.m_bufPos = i4 - i5;
        return i5;
    }

    public int processEncDecBytes(byte[] bArr, int i2, int i3, byte[] bArr2, int i4) {
        int i5;
        boolean zCheckData = checkData(false);
        int i6 = (zCheckData ? this.BlockSize : this.m_bufferSizeDecrypt) - this.m_bufPos;
        if (this.processor.isLengthWithinAvailableSpace(i3, i6)) {
            System.arraycopy(bArr, i2, this.m_buf, this.m_bufPos, i3);
            this.m_bufPos += i3;
            return 0;
        }
        int updateOutputSize = this.processor.getUpdateOutputSize(i3);
        int i7 = (this.m_bufPos + updateOutputSize) - (zCheckData ? 0 : this.MAC_SIZE);
        ensureSufficientOutputBuffer(bArr2, i4, i7 - (i7 % this.BlockSize));
        if (bArr == bArr2 && Arrays.segmentsOverlap(i2, i3, i4, updateOutputSize)) {
            bArr = new byte[i3];
            System.arraycopy(bArr2, i2, bArr, 0, i3);
            i2 = 0;
        }
        if (zCheckData) {
            int i8 = this.m_bufPos;
            if (i8 > 0) {
                System.arraycopy(bArr, i2, this.m_buf, i8, i6);
                i2 += i6;
                i3 -= i6;
                processBufferEncrypt(this.m_buf, 0, bArr2, i4);
                i5 = this.BlockSize;
            } else {
                i5 = 0;
            }
            while (this.processor.isLengthExceedingBlockSize(i3, this.BlockSize)) {
                processBufferEncrypt(bArr, i2, bArr2, i4 + i5);
                int i9 = this.BlockSize;
                i2 += i9;
                i3 -= i9;
                i5 += i9;
            }
        } else {
            i5 = 0;
            while (this.processor.isLengthExceedingBlockSize(this.m_bufPos, this.BlockSize) && this.processor.isLengthExceedingBlockSize(this.m_bufPos + i3, this.m_bufferSizeDecrypt)) {
                processBufferDecrypt(this.m_buf, i5, bArr2, i4 + i5);
                int i10 = this.m_bufPos;
                int i11 = this.BlockSize;
                this.m_bufPos = i10 - i11;
                i5 += i11;
            }
            int i12 = this.m_bufPos;
            if (i12 > 0) {
                byte[] bArr3 = this.m_buf;
                System.arraycopy(bArr3, i5, bArr3, 0, i12);
                if (this.processor.isLengthWithinAvailableSpace(this.m_bufPos + i3, this.m_bufferSizeDecrypt)) {
                    System.arraycopy(bArr, i2, this.m_buf, this.m_bufPos, i3);
                    this.m_bufPos += i3;
                    return i5;
                }
                int iMax = Math.max(this.BlockSize - this.m_bufPos, 0);
                System.arraycopy(bArr, i2, this.m_buf, this.m_bufPos, iMax);
                i2 += iMax;
                i3 -= iMax;
                processBufferDecrypt(this.m_buf, 0, bArr2, i4 + i5);
                i5 += this.BlockSize;
            }
            while (this.processor.isLengthExceedingBlockSize(i3, this.m_bufferSizeDecrypt)) {
                processBufferDecrypt(bArr, i2, bArr2, i4 + i5);
                int i13 = this.BlockSize;
                i2 += i13;
                i3 -= i13;
                i5 += i13;
            }
        }
        System.arraycopy(bArr, i2, this.m_buf, 0, i3);
        this.m_bufPos = i3;
        return i5;
    }

    public abstract void processFinalAAD();

    public abstract void processFinalBlock(byte[] bArr, int i2);

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public void reset() {
        reset(true);
    }

    public void reset(boolean z2) {
        ensureInitialized();
        if (z2) {
            this.mac = null;
        }
        byte[] bArr = this.m_buf;
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
            this.m_bufPos = 0;
        }
        byte[] bArr2 = this.m_aad;
        if (bArr2 != null) {
            Arrays.fill(bArr2, (byte) 0);
            this.m_aadPos = 0;
        }
        switch (this.m_state.ord) {
            case 1:
            case 5:
                break;
            case 2:
            case 3:
            case 4:
                this.m_state = State.EncFinal;
                return;
            case 6:
            case 7:
            case 8:
                this.m_state = State.DecFinal;
                break;
            default:
                throw new IllegalStateException(G$$ExternalSyntheticOutline0.m(new StringBuilder(), getAlgorithmName(), " needs to be initialized"));
        }
        this.aadOperator.reset();
        this.dataOperator.reset();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x002a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:17:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Code duplicated, block: B:24:0x005c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    public void setInnerMembers(ProcessingBufferType processingBufferType, AADOperatorType aADOperatorType, DataOperatorType dataOperatorType) {
        AADProcessingBuffer bufferedAADProcessor;
        int i2;
        AADOperator defaultAADOperator;
        int i3;
        DataOperator defaultDataOperator;
        int i4 = processingBufferType.ord;
        if (i4 != 0) {
            if (i4 == 1) {
                bufferedAADProcessor = new ImmediateAADProcessor();
            }
            this.m_bufferSizeDecrypt = this.BlockSize + this.MAC_SIZE;
            i2 = aADOperatorType.ord;
            if (i2 != 0) {
                this.m_aad = new byte[this.AADBufferSize];
                defaultAADOperator = new DefaultAADOperator();
            } else {
                if (i2 != 1) {
                    if (i2 == 2) {
                        this.AADBufferSize = 0;
                        defaultAADOperator = new StreamAADOperator();
                    }
                    i3 = dataOperatorType.ord;
                    if (i3 != 0) {
                        this.m_buf = new byte[this.m_bufferSizeDecrypt];
                        defaultDataOperator = new DefaultDataOperator();
                    } else if (i3 != 1) {
                        this.m_buf = new byte[this.m_bufferSizeDecrypt];
                        defaultDataOperator = new CounterDataOperator();
                    } else if (i3 != 2) {
                        this.m_buf = new byte[this.MAC_SIZE];
                        defaultDataOperator = new StreamDataOperator();
                    } else {
                        if (i3 != 3) {
                            return;
                        }
                        this.BlockSize = 0;
                        this.m_buf = new byte[this.m_bufferSizeDecrypt];
                        defaultDataOperator = new StreamCipherOperator();
                    }
                    this.dataOperator = defaultDataOperator;
                }
                this.m_aad = new byte[this.AADBufferSize];
                defaultAADOperator = new CounterAADOperator();
            }
            this.aadOperator = defaultAADOperator;
            i3 = dataOperatorType.ord;
            if (i3 != 0) {
                this.m_buf = new byte[this.m_bufferSizeDecrypt];
                defaultDataOperator = new DefaultDataOperator();
            } else if (i3 != 1) {
                this.m_buf = new byte[this.m_bufferSizeDecrypt];
                defaultDataOperator = new CounterDataOperator();
            } else if (i3 != 2) {
                this.m_buf = new byte[this.MAC_SIZE];
                defaultDataOperator = new StreamDataOperator();
            } else {
                if (i3 != 3) {
                    return;
                }
                this.BlockSize = 0;
                this.m_buf = new byte[this.m_bufferSizeDecrypt];
                defaultDataOperator = new StreamCipherOperator();
            }
            this.dataOperator = defaultDataOperator;
        }
        bufferedAADProcessor = new BufferedAADProcessor();
        this.processor = bufferedAADProcessor;
        this.m_bufferSizeDecrypt = this.BlockSize + this.MAC_SIZE;
        i2 = aADOperatorType.ord;
        if (i2 != 0) {
            this.m_aad = new byte[this.AADBufferSize];
            defaultAADOperator = new DefaultAADOperator();
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    this.AADBufferSize = 0;
                    defaultAADOperator = new StreamAADOperator();
                }
                i3 = dataOperatorType.ord;
                if (i3 != 0) {
                    this.m_buf = new byte[this.m_bufferSizeDecrypt];
                    defaultDataOperator = new DefaultDataOperator();
                } else if (i3 != 1) {
                    this.m_buf = new byte[this.m_bufferSizeDecrypt];
                    defaultDataOperator = new CounterDataOperator();
                } else if (i3 != 2) {
                    this.m_buf = new byte[this.MAC_SIZE];
                    defaultDataOperator = new StreamDataOperator();
                } else {
                    if (i3 != 3) {
                        return;
                    }
                    this.BlockSize = 0;
                    this.m_buf = new byte[this.m_bufferSizeDecrypt];
                    defaultDataOperator = new StreamCipherOperator();
                }
                this.dataOperator = defaultDataOperator;
            }
            this.m_aad = new byte[this.AADBufferSize];
            defaultAADOperator = new CounterAADOperator();
        }
        this.aadOperator = defaultAADOperator;
        i3 = dataOperatorType.ord;
        if (i3 != 0) {
            this.m_buf = new byte[this.m_bufferSizeDecrypt];
            defaultDataOperator = new DefaultDataOperator();
        } else if (i3 != 1) {
            this.m_buf = new byte[this.m_bufferSizeDecrypt];
            defaultDataOperator = new CounterDataOperator();
        } else if (i3 != 2) {
            this.m_buf = new byte[this.MAC_SIZE];
            defaultDataOperator = new StreamDataOperator();
        } else {
            if (i3 != 3) {
                return;
            }
            this.BlockSize = 0;
            this.m_buf = new byte[this.m_bufferSizeDecrypt];
            defaultDataOperator = new StreamCipherOperator();
        }
        this.dataOperator = defaultDataOperator;
    }
}

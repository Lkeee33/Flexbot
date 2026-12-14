package net.sf.scuba.tlv;

import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.transportstops.model.TransportVectorReasonCode;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.sf.scuba.util.Hex;

/* JADX INFO: loaded from: classes20.dex */
class TLVOutputState {
    private static final Logger LOGGER = Logger.getLogger("net.sf.scuba.tlv");
    private boolean isAtStartOfLength;
    private boolean isAtStartOfTag;
    private boolean isReadingValue;
    private Deque<TLVStruct> state;

    public class TLVStruct {
        private boolean isLengthSet;
        private int length;
        private int tag;
        private ByteArrayOutputStream value;

        public TLVStruct(TLVOutputState tLVOutputState, int i2) {
            this(i2, Integer.MAX_VALUE, false, null);
        }

        public TLVStruct(int i2, int i3, boolean z2, byte[] bArr) {
            this.tag = i2;
            this.length = i3;
            this.isLengthSet = z2;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            this.value = byteArrayOutputStream;
            if (bArr != null) {
                try {
                    byteArrayOutputStream.write(bArr);
                } catch (IOException e2) {
                    TLVOutputState.LOGGER.log(Level.FINE, "Exception writing bytes in memory", (Throwable) e2);
                }
            }
        }

        public TLVStruct(TLVOutputState tLVOutputState, TLVStruct tLVStruct) {
            this(tLVStruct.tag, tLVStruct.length, tLVStruct.isLengthSet, tLVStruct.getValue());
        }

        public int getLength() {
            return this.length;
        }

        public int getTag() {
            return this.tag;
        }

        public byte[] getValue() {
            return this.value.toByteArray();
        }

        public int getValueBytesProcessed() {
            return this.value.size();
        }

        public boolean isLengthSet() {
            return this.isLengthSet;
        }

        public void setLength(int i2) {
            this.length = i2;
            this.isLengthSet = true;
        }

        public String toString() {
            byte[] byteArray = this.value.toByteArray();
            StringBuilder sb = new StringBuilder("[TLVStruct ");
            sb.append(Integer.toHexString(this.tag));
            sb.append(", ");
            sb.append(this.isLengthSet ? Integer.valueOf(this.length) : TransportVectorReasonCode.UNDEFINED);
            sb.append(", ");
            sb.append(Hex.bytesToHexString(byteArray));
            sb.append("(");
            return ExifInterface$$ExternalSyntheticOutline0.m(") ]", byteArray.length, sb);
        }

        public void write(byte[] bArr, int i2, int i3) {
            this.value.write(bArr, i2, i3);
        }
    }

    public TLVOutputState() {
        this(new ArrayDeque(), true, false, false);
    }

    private TLVOutputState(Deque<TLVStruct> deque, boolean z2, boolean z3, boolean z4) {
        this.state = deque;
        this.isAtStartOfTag = z2;
        this.isAtStartOfLength = z3;
        this.isReadingValue = z4;
    }

    public TLVOutputState(TLVOutputState tLVOutputState) {
        this(tLVOutputState.getDeepCopyOfState(), tLVOutputState.isAtStartOfTag, tLVOutputState.isAtStartOfLength, tLVOutputState.isReadingValue);
    }

    private Deque<TLVStruct> getDeepCopyOfState() {
        ArrayDeque arrayDeque = new ArrayDeque(this.state.size());
        Iterator<TLVStruct> it = this.state.iterator();
        while (it.hasNext()) {
            arrayDeque.add(new TLVStruct(this, it.next()));
        }
        return arrayDeque;
    }

    public boolean canBeWritten() {
        Iterator<TLVStruct> it = this.state.iterator();
        while (it.hasNext()) {
            if (!it.next().isLengthSet()) {
                return false;
            }
        }
        return true;
    }

    public int getLength() {
        if (this.state.isEmpty()) {
            throw new IllegalStateException("Length not yet known.");
        }
        int length = this.state.peek().getLength();
        if (length >= 0) {
            return length;
        }
        throw new IllegalStateException("Length not yet knwon.");
    }

    public int getTag() {
        if (this.state.isEmpty()) {
            throw new IllegalStateException("Tag not yet read.");
        }
        return this.state.peek().getTag();
    }

    public byte[] getValue() {
        if (this.state.isEmpty()) {
            throw new IllegalStateException("Cannot get value yet.");
        }
        return this.state.peek().getValue();
    }

    public int getValueBytesLeft() {
        if (this.state.isEmpty()) {
            throw new IllegalStateException("Length of value is unknown.");
        }
        TLVStruct tLVStructPeek = this.state.peek();
        return tLVStructPeek.getLength() - tLVStructPeek.getValueBytesProcessed();
    }

    public int getValueBytesProcessed() {
        return this.state.peek().getValueBytesProcessed();
    }

    public boolean isAtStartOfLength() {
        return this.isAtStartOfLength;
    }

    public boolean isAtStartOfTag() {
        return this.isAtStartOfTag;
    }

    public boolean isDummyLengthSet() {
        if (this.state.isEmpty()) {
            return false;
        }
        return !this.state.peek().isLengthSet();
    }

    public boolean isProcessingValue() {
        return this.isReadingValue;
    }

    public void setDummyLengthProcessed() {
        this.isAtStartOfTag = false;
        this.isAtStartOfLength = false;
        this.isReadingValue = true;
    }

    public void setLengthProcessed(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i2, "Cannot set negative length (length = ", ")."));
        }
        TLVStruct tLVStructPop = this.state.pop();
        if (!this.state.isEmpty()) {
            TLVStruct tLVStructPeek = this.state.peek();
            byte[] lengthAsBytes = TLVUtil.getLengthAsBytes(i2);
            tLVStructPeek.write(lengthAsBytes, 0, lengthAsBytes.length);
        }
        tLVStructPop.setLength(i2);
        this.state.push(tLVStructPop);
        this.isAtStartOfTag = false;
        this.isAtStartOfLength = false;
        this.isReadingValue = true;
    }

    public void setTagProcessed(int i2) {
        TLVStruct tLVStruct = new TLVStruct(this, i2);
        if (!this.state.isEmpty()) {
            TLVStruct tLVStructPeek = this.state.peek();
            byte[] tagAsBytes = TLVUtil.getTagAsBytes(i2);
            tLVStructPeek.write(tagAsBytes, 0, tagAsBytes.length);
        }
        this.state.push(tLVStruct);
        this.isAtStartOfTag = false;
        this.isAtStartOfLength = true;
        this.isReadingValue = false;
    }

    public String toString() {
        return this.state.toString();
    }

    public void updatePreviousLength(int i2) {
        if (this.state.isEmpty()) {
            return;
        }
        TLVStruct tLVStructPeek = this.state.peek();
        if (tLVStructPeek.isLengthSet && tLVStructPeek.getLength() == i2) {
            return;
        }
        tLVStructPeek.setLength(i2);
        if (tLVStructPeek.getValueBytesProcessed() == tLVStructPeek.getLength()) {
            this.state.pop();
            byte[] lengthAsBytes = TLVUtil.getLengthAsBytes(i2);
            byte[] value = tLVStructPeek.getValue();
            updateValueBytesProcessed(lengthAsBytes, 0, lengthAsBytes.length);
            updateValueBytesProcessed(value, 0, value.length);
            this.isAtStartOfTag = true;
            this.isAtStartOfLength = false;
            this.isReadingValue = false;
        }
    }

    public void updateValueBytesProcessed(byte[] bArr, int i2, int i3) {
        if (this.state.isEmpty()) {
            return;
        }
        TLVStruct tLVStructPeek = this.state.peek();
        int length = tLVStructPeek.getLength() - tLVStructPeek.getValueBytesProcessed();
        if (i3 > length) {
            StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("Cannot process ", i3, " bytes! Only ", length, " bytes left in this TLV object ");
            sbM.append(tLVStructPeek);
            throw new IllegalArgumentException(sbM.toString());
        }
        tLVStructPeek.write(bArr, i2, i3);
        if (tLVStructPeek.getValueBytesProcessed() != tLVStructPeek.getLength()) {
            this.isAtStartOfTag = false;
            this.isAtStartOfLength = false;
            this.isReadingValue = true;
        } else {
            this.state.pop();
            updateValueBytesProcessed(tLVStructPeek.getValue(), 0, tLVStructPeek.getLength());
            this.isAtStartOfTag = true;
            this.isAtStartOfLength = false;
            this.isReadingValue = false;
        }
    }
}

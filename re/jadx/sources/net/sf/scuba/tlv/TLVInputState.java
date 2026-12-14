package net.sf.scuba.tlv;

import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.camera.video.Recorder$$ExternalSyntheticLambda17;
import androidx.compose.animation.core.Motion$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes20.dex */
class TLVInputState {
    private boolean isAtStartOfLength;
    private boolean isAtStartOfTag;
    private boolean isReadingValue;
    private Deque<TLStruct> state;

    public class TLStruct {
        private int length;
        private int tag;
        private int valueBytesRead;

        public TLStruct(TLVInputState tLVInputState, int i2) {
            this(i2, Integer.MAX_VALUE, 0);
        }

        public TLStruct(int i2, int i3, int i4) {
            this.tag = i2;
            this.length = i3;
            this.valueBytesRead = i4;
        }

        public TLStruct(TLVInputState tLVInputState, TLStruct tLStruct) {
            this(tLStruct.tag, tLStruct.length, tLStruct.valueBytesRead);
        }

        public int getLength() {
            return this.length;
        }

        public int getTag() {
            return this.tag;
        }

        public int getValueBytesProcessed() {
            return this.valueBytesRead;
        }

        public void setLength(int i2) {
            this.length = i2;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("[TLStruct ");
            sb.append(Integer.toHexString(this.tag));
            sb.append(", ");
            sb.append(this.length);
            sb.append(", ");
            return ExifInterface$$ExternalSyntheticOutline0.m("]", this.valueBytesRead, sb);
        }

        public void updateValueBytesProcessed(int i2) {
            this.valueBytesRead += i2;
        }
    }

    public TLVInputState() {
        this(new ArrayDeque(), true, false, false);
    }

    private TLVInputState(Deque<TLStruct> deque, boolean z2, boolean z3, boolean z4) {
        this.state = deque;
        this.isAtStartOfTag = z2;
        this.isAtStartOfLength = z3;
        this.isReadingValue = z4;
    }

    public TLVInputState(TLVInputState tLVInputState) {
        this(tLVInputState.getDeepCopyOfState(), tLVInputState.isAtStartOfTag, tLVInputState.isAtStartOfLength, tLVInputState.isReadingValue);
    }

    private Deque<TLStruct> getDeepCopyOfState() {
        ArrayDeque arrayDeque = new ArrayDeque(this.state.size());
        Iterator<TLStruct> it = this.state.iterator();
        while (it.hasNext()) {
            arrayDeque.addLast(new TLStruct(this, it.next()));
        }
        return arrayDeque;
    }

    public int getLength() {
        if (this.state.isEmpty()) {
            throw new IllegalStateException("Length not yet known.");
        }
        return this.state.peek().getLength();
    }

    public int getTag() {
        if (this.state.isEmpty()) {
            throw new IllegalStateException("Tag not yet read.");
        }
        return this.state.peek().getTag();
    }

    public int getValueBytesLeft() {
        if (this.state.isEmpty()) {
            throw new IllegalStateException("Length of value is unknown.");
        }
        TLStruct tLStructPeek = this.state.peek();
        return tLStructPeek.getLength() - tLStructPeek.getValueBytesProcessed();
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

    public boolean isProcessingValue() {
        return this.isReadingValue;
    }

    public void setDummyLengthProcessed() {
        this.isAtStartOfTag = false;
        this.isAtStartOfLength = false;
        this.isReadingValue = true;
    }

    public void setLengthProcessed(int i2, int i3) {
        if (i2 < 0) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "Cannot set negative length (length = ", ", 0x");
            sbM.append(Integer.toHexString(i2));
            sbM.append(" for tag ");
            throw new IllegalArgumentException(Motion$$ExternalSyntheticOutline0.m(").", getTag(), sbM));
        }
        TLStruct tLStructPop = this.state.pop();
        if (!this.state.isEmpty()) {
            this.state.peek().updateValueBytesProcessed(i3);
        }
        tLStructPop.setLength(i2);
        this.state.push(tLStructPop);
        this.isAtStartOfTag = false;
        this.isAtStartOfLength = false;
        this.isReadingValue = true;
    }

    public void setTagProcessed(int i2, int i3) {
        TLStruct tLStruct = new TLStruct(this, i2);
        if (!this.state.isEmpty()) {
            this.state.peek().updateValueBytesProcessed(i3);
        }
        this.state.push(tLStruct);
        this.isAtStartOfTag = false;
        this.isAtStartOfLength = true;
        this.isReadingValue = false;
    }

    public String toString() {
        return this.state.toString();
    }

    public void updateValueBytesProcessed(int i2) {
        if (this.state.isEmpty()) {
            return;
        }
        TLStruct tLStructPeek = this.state.peek();
        int length = tLStructPeek.getLength() - tLStructPeek.getValueBytesProcessed();
        if (i2 > length) {
            StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("Cannot process ", i2, " bytes! Only ", length, " bytes left in this TLV object ");
            sbM.append(tLStructPeek);
            throw new IllegalArgumentException(sbM.toString());
        }
        tLStructPeek.updateValueBytesProcessed(i2);
        int length2 = tLStructPeek.getLength();
        if (tLStructPeek.getValueBytesProcessed() != length2) {
            this.isAtStartOfTag = false;
            this.isAtStartOfLength = false;
            this.isReadingValue = true;
        } else {
            this.state.pop();
            updateValueBytesProcessed(length2);
            this.isAtStartOfTag = true;
            this.isAtStartOfLength = false;
            this.isReadingValue = false;
        }
    }
}

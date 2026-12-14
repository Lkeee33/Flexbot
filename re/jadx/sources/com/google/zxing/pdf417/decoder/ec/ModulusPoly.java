package com.google.zxing.pdf417.decoder.ec;

import com.birbit.android.jobqueue.log.JqLog;
import com.birbit.android.jobqueue.messaging.Message;
import com.birbit.android.jobqueue.messaging.MessageFactory;
import com.birbit.android.jobqueue.messaging.MessageQueue;
import com.google.zxing.pdf417.PDF417Common;

/* JADX INFO: loaded from: classes15.dex */
public final class ModulusPoly {
    public final /* synthetic */ int $r8$classId;
    public final Object coefficients;
    public Object field;

    public ModulusPoly(MessageFactory messageFactory) {
        this.$r8$classId = 1;
        this.field = null;
        this.coefficients = messageFactory;
    }

    public ModulusPoly(ModulusGF modulusGF, int[] iArr) {
        this.$r8$classId = 0;
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.field = modulusGF;
        int length = iArr.length;
        int i2 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.coefficients = iArr;
            return;
        }
        while (i2 < length && iArr[i2] == 0) {
            i2++;
        }
        if (i2 == length) {
            this.coefficients = new int[]{0};
            return;
        }
        int i3 = length - i2;
        int[] iArr2 = new int[i3];
        this.coefficients = iArr2;
        System.arraycopy(iArr, i2, iArr2, 0, i3);
    }

    public ModulusPoly add(ModulusPoly modulusPoly) {
        ModulusGF modulusGF = (ModulusGF) this.field;
        if (!modulusGF.equals((ModulusGF) modulusPoly.field)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (isZero()) {
            return modulusPoly;
        }
        if (modulusPoly.isZero()) {
            return this;
        }
        int[] iArr = (int[]) this.coefficients;
        int[] iArr2 = (int[]) modulusPoly.coefficients;
        if (iArr.length <= iArr2.length) {
            iArr2 = iArr;
            iArr = iArr2;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i2 = length; i2 < iArr.length; i2++) {
            iArr3[i2] = modulusGF.add(iArr2[i2 - length], iArr[i2]);
        }
        return new ModulusPoly(modulusGF, iArr3);
    }

    public void add(Message message, long j2) {
        JqLog.d("add delayed message %s at time %s", message, Long.valueOf(j2));
        message.readyNs = j2;
        Message message2 = (Message) this.field;
        if (message2 == null) {
            this.field = message;
            return;
        }
        Message message3 = null;
        while (message2 != null && message2.readyNs <= j2) {
            message3 = message2;
            message2 = message2.next;
        }
        if (message3 == null) {
            message.next = (Message) this.field;
            this.field = message;
        } else {
            message3.next = message;
            message.next = message2;
        }
    }

    public int evaluateAt(int i2) {
        ModulusGF modulusGF = (ModulusGF) this.field;
        int[] iArr = (int[]) this.coefficients;
        if (i2 == 0) {
            return getCoefficient(0);
        }
        int length = iArr.length;
        if (i2 != 1) {
            int iAdd = iArr[0];
            for (int i3 = 1; i3 < length; i3++) {
                iAdd = modulusGF.add(modulusGF.multiply(i2, iAdd), iArr[i3]);
            }
            return iAdd;
        }
        int iAdd2 = 0;
        for (int i4 : iArr) {
            iAdd2 = modulusGF.add(iAdd2, i4);
        }
        return iAdd2;
    }

    public Long flushReadyMessages(long j2, MessageQueue messageQueue) {
        Message message;
        JqLog.d("flushing messages at time %s", Long.valueOf(j2));
        while (true) {
            message = (Message) this.field;
            if (message == null || message.readyNs > j2) {
                break;
            }
            this.field = message.next;
            message.next = null;
            messageQueue.post(message);
        }
        if (message == null) {
            return null;
        }
        JqLog.d("returning next ready at %d ns", Long.valueOf(message.readyNs - j2));
        return Long.valueOf(((Message) this.field).readyNs);
    }

    public int getCoefficient(int i2) {
        int[] iArr = (int[]) this.coefficients;
        return iArr[(iArr.length - 1) - i2];
    }

    public int getDegree() {
        return ((int[]) this.coefficients).length - 1;
    }

    public boolean isZero() {
        return ((int[]) this.coefficients)[0] == 0;
    }

    public ModulusPoly multiply(int i2) {
        int[] iArr = (int[]) this.coefficients;
        ModulusGF modulusGF = (ModulusGF) this.field;
        if (i2 == 0) {
            return modulusGF.zero;
        }
        if (i2 == 1) {
            return this;
        }
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr2[i3] = modulusGF.multiply(iArr[i3], i2);
        }
        return new ModulusPoly(modulusGF, iArr2);
    }

    public ModulusPoly multiply(ModulusPoly modulusPoly) {
        ModulusGF modulusGF = (ModulusGF) this.field;
        if (!modulusGF.equals((ModulusGF) modulusPoly.field)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (isZero() || modulusPoly.isZero()) {
            return modulusGF.zero;
        }
        int[] iArr = (int[]) this.coefficients;
        int length = iArr.length;
        int[] iArr2 = (int[]) modulusPoly.coefficients;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = iArr[i2];
            for (int i4 = 0; i4 < length2; i4++) {
                int i5 = i2 + i4;
                iArr3[i5] = modulusGF.add(iArr3[i5], modulusGF.multiply(i3, iArr2[i4]));
            }
        }
        return new ModulusPoly(modulusGF, iArr3);
    }

    public ModulusPoly subtract(ModulusPoly modulusPoly) {
        if (!((ModulusGF) this.field).equals((ModulusGF) modulusPoly.field)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (modulusPoly.isZero()) {
            return this;
        }
        ModulusGF modulusGF = (ModulusGF) modulusPoly.field;
        int[] iArr = (int[]) modulusPoly.coefficients;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = iArr[i2];
            modulusGF.getClass();
            iArr2[i2] = (929 - i3) % PDF417Common.NUMBER_OF_CODEWORDS;
        }
        return add(new ModulusPoly(modulusGF, iArr2));
    }

    public String toString() {
        switch (this.$r8$classId) {
            case 0:
                StringBuilder sb = new StringBuilder(getDegree() * 8);
                for (int degree = getDegree(); degree >= 0; degree--) {
                    int coefficient = getCoefficient(degree);
                    if (coefficient != 0) {
                        if (coefficient < 0) {
                            sb.append(" - ");
                            coefficient = -coefficient;
                        } else if (sb.length() > 0) {
                            sb.append(" + ");
                        }
                        if (degree == 0 || coefficient != 1) {
                            sb.append(coefficient);
                        }
                        if (degree != 0) {
                            if (degree == 1) {
                                sb.append('x');
                            } else {
                                sb.append("x^");
                                sb.append(degree);
                            }
                        }
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }
}

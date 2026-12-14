package kotlin.reflect.jvm.internal.impl.protobuf;

import a.G$$ExternalSyntheticOutline0;
import androidx.collection.SieveCacheKt;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda3;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

/* JADX INFO: loaded from: classes20.dex */
public final class RopeByteString extends ByteString {
    private static final int[] minLengthByDepth;
    public int hash = 0;
    public final ByteString left;
    public final int leftLength;
    public final ByteString right;
    public final int totalLength;
    public final int treeDepth;

    public static class Balancer {
        public final Stack<ByteString> prefixesStack;

        private Balancer() {
            this.prefixesStack = new Stack<>();
        }

        public /* synthetic */ Balancer(int i2) {
            this();
        }

        public static ByteString access$100(Balancer balancer, ByteString byteString, ByteString byteString2) {
            balancer.doBalance(byteString);
            balancer.doBalance(byteString2);
            Stack<ByteString> stack = balancer.prefixesStack;
            ByteString byteStringPop = stack.pop();
            while (!stack.isEmpty()) {
                byteStringPop = new RopeByteString(stack.pop(), byteStringPop);
            }
            return byteStringPop;
        }

        public final void doBalance(ByteString byteString) {
            if (!byteString.isBalanced()) {
                if (!(byteString instanceof RopeByteString)) {
                    String strValueOf = String.valueOf(byteString.getClass());
                    throw new IllegalArgumentException(G$$ExternalSyntheticOutline0.m(new StringBuilder(strValueOf.length() + 49), "Has a new type of ByteString been created? Found ", strValueOf));
                }
                RopeByteString ropeByteString = (RopeByteString) byteString;
                doBalance(ropeByteString.left);
                doBalance(ropeByteString.right);
                return;
            }
            int iBinarySearch = Arrays.binarySearch(RopeByteString.minLengthByDepth, byteString.size());
            if (iBinarySearch < 0) {
                iBinarySearch = (-(iBinarySearch + 1)) - 1;
            }
            int i2 = RopeByteString.minLengthByDepth[iBinarySearch + 1];
            Stack<ByteString> stack = this.prefixesStack;
            if (stack.isEmpty() || stack.peek().size() >= i2) {
                stack.push(byteString);
                return;
            }
            int i3 = RopeByteString.minLengthByDepth[iBinarySearch];
            ByteString byteStringPop = stack.pop();
            while (!stack.isEmpty() && stack.peek().size() < i3) {
                byteStringPop = new RopeByteString(stack.pop(), byteStringPop);
            }
            RopeByteString ropeByteString2 = new RopeByteString(byteStringPop, byteString);
            while (!stack.isEmpty()) {
                int iBinarySearch2 = Arrays.binarySearch(RopeByteString.minLengthByDepth, ropeByteString2.totalLength);
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
                }
                if (stack.peek().size() >= RopeByteString.minLengthByDepth[iBinarySearch2 + 1]) {
                    break;
                } else {
                    ropeByteString2 = new RopeByteString(stack.pop(), ropeByteString2);
                }
            }
            stack.push(ropeByteString2);
        }
    }

    public static class PieceIterator implements Iterator<LiteralByteString> {
        public final Stack<RopeByteString> breadCrumbs = new Stack<>();
        public LiteralByteString next;

        public PieceIterator(ByteString byteString) {
            while (byteString instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString;
                this.breadCrumbs.push(ropeByteString);
                byteString = ropeByteString.left;
            }
            this.next = (LiteralByteString) byteString;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.next != null;
        }

        @Override // java.util.Iterator
        public final LiteralByteString next() {
            LiteralByteString literalByteString;
            LiteralByteString literalByteString2 = this.next;
            if (literalByteString2 == null) {
                throw new NoSuchElementException();
            }
            do {
                Stack<RopeByteString> stack = this.breadCrumbs;
                if (stack.isEmpty()) {
                    literalByteString = null;
                    break;
                }
                ByteString byteString = stack.pop().right;
                while (byteString instanceof RopeByteString) {
                    RopeByteString ropeByteString = (RopeByteString) byteString;
                    stack.push(ropeByteString);
                    byteString = ropeByteString.left;
                }
                literalByteString = (LiteralByteString) byteString;
            } while (literalByteString.isEmpty());
            this.next = literalByteString;
            return literalByteString2;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public class RopeByteIterator implements ByteString.ByteIterator {
        public ByteString.ByteIterator bytes;
        public int bytesRemaining;
        public final PieceIterator pieces;

        /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.reflect.jvm.internal.impl.protobuf.ByteString$ByteIterator] */
        public RopeByteIterator(RopeByteString ropeByteString) {
            PieceIterator pieceIterator = new PieceIterator(ropeByteString);
            this.pieces = pieceIterator;
            this.bytes = pieceIterator.next().iterator();
            this.bytesRemaining = ropeByteString.totalLength;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.bytesRemaining > 0;
        }

        @Override // java.util.Iterator
        public final Byte next() {
            return Byte.valueOf(nextByte());
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [kotlin.reflect.jvm.internal.impl.protobuf.ByteString$ByteIterator] */
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString.ByteIterator
        public final byte nextByte() {
            if (!this.bytes.hasNext()) {
                this.bytes = this.pieces.next().iterator();
            }
            this.bytesRemaining--;
            return this.bytes.nextByte();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public class RopeInputStream extends InputStream {
        public LiteralByteString currentPiece;
        public int currentPieceIndex;
        public int currentPieceOffsetInRope;
        public int currentPieceSize;
        public int mark;
        public PieceIterator pieceIterator;

        public RopeInputStream() {
            PieceIterator pieceIterator = new PieceIterator(RopeByteString.this);
            this.pieceIterator = pieceIterator;
            LiteralByteString next = pieceIterator.next();
            this.currentPiece = next;
            this.currentPieceSize = next.size();
            this.currentPieceIndex = 0;
            this.currentPieceOffsetInRope = 0;
        }

        public final void advanceIfCurrentPieceFullyRead() {
            if (this.currentPiece != null) {
                int i2 = this.currentPieceIndex;
                int i3 = this.currentPieceSize;
                if (i2 == i3) {
                    this.currentPieceOffsetInRope += i3;
                    this.currentPieceIndex = 0;
                    if (!this.pieceIterator.hasNext()) {
                        this.currentPiece = null;
                        this.currentPieceSize = 0;
                    } else {
                        LiteralByteString next = this.pieceIterator.next();
                        this.currentPiece = next;
                        this.currentPieceSize = next.size();
                    }
                }
            }
        }

        @Override // java.io.InputStream
        public final int available() throws IOException {
            return RopeByteString.this.totalLength - (this.currentPieceOffsetInRope + this.currentPieceIndex);
        }

        @Override // java.io.InputStream
        public final void mark(int i2) {
            this.mark = this.currentPieceOffsetInRope + this.currentPieceIndex;
        }

        @Override // java.io.InputStream
        public final boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public final int read() throws IOException {
            advanceIfCurrentPieceFullyRead();
            LiteralByteString literalByteString = this.currentPiece;
            if (literalByteString == null) {
                return -1;
            }
            int i2 = this.currentPieceIndex;
            this.currentPieceIndex = i2 + 1;
            return literalByteString.bytes[i2] & 255;
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i2, int i3) {
            bArr.getClass();
            if (i2 < 0 || i3 < 0 || i3 > bArr.length - i2) {
                throw new IndexOutOfBoundsException();
            }
            return readSkipInternal(bArr, i2, i3);
        }

        public final int readSkipInternal(byte[] bArr, int i2, int i3) {
            int i4 = i3;
            while (i4 > 0) {
                advanceIfCurrentPieceFullyRead();
                if (this.currentPiece == null) {
                    if (i4 != i3) {
                        break;
                    }
                    return -1;
                }
                int iMin = Math.min(this.currentPieceSize - this.currentPieceIndex, i4);
                if (bArr != null) {
                    this.currentPiece.copyTo(bArr, this.currentPieceIndex, i2, iMin);
                    i2 += iMin;
                }
                this.currentPieceIndex += iMin;
                i4 -= iMin;
            }
            return i3 - i4;
        }

        @Override // java.io.InputStream
        public final synchronized void reset() {
            PieceIterator pieceIterator = new PieceIterator(RopeByteString.this);
            this.pieceIterator = pieceIterator;
            LiteralByteString next = pieceIterator.next();
            this.currentPiece = next;
            this.currentPieceSize = next.size();
            this.currentPieceIndex = 0;
            this.currentPieceOffsetInRope = 0;
            readSkipInternal(null, 0, this.mark);
        }

        @Override // java.io.InputStream
        public final long skip(long j2) {
            if (j2 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j2 > SieveCacheKt.NodeLinkMask) {
                j2 = 2147483647L;
            }
            return readSkipInternal(null, 0, (int) j2);
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        int i2 = 1;
        int i3 = 1;
        while (i2 > 0) {
            int iM = DefaultGainProvider$$ExternalSyntheticLambda3.m(i2, arrayList, i3, i2);
            i3 = i2;
            i2 = iM;
        }
        arrayList.add(Integer.MAX_VALUE);
        minLengthByDepth = new int[arrayList.size()];
        int i4 = 0;
        while (true) {
            int[] iArr = minLengthByDepth;
            if (i4 >= iArr.length) {
                return;
            }
            iArr[i4] = ((Integer) arrayList.get(i4)).intValue();
            i4++;
        }
    }

    public RopeByteString(ByteString byteString, ByteString byteString2) {
        this.left = byteString;
        this.right = byteString2;
        int size = byteString.size();
        this.leftLength = size;
        this.totalLength = byteString2.size() + size;
        this.treeDepth = Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1;
    }

    public static ByteString concatenate(ByteString byteString, ByteString byteString2) {
        RopeByteString ropeByteString = byteString instanceof RopeByteString ? (RopeByteString) byteString : null;
        if (byteString2.size() == 0) {
            return byteString;
        }
        if (byteString.size() == 0) {
            return byteString2;
        }
        int size = byteString2.size() + byteString.size();
        if (size < 128) {
            return concatenateBytes(byteString, byteString2);
        }
        if (ropeByteString != null) {
            ByteString byteString3 = ropeByteString.right;
            if (byteString2.size() + byteString3.size() < 128) {
                return new RopeByteString(ropeByteString.left, concatenateBytes(byteString3, byteString2));
            }
        }
        if (ropeByteString != null) {
            ByteString byteString4 = ropeByteString.right;
            ByteString byteString5 = ropeByteString.left;
            if (byteString5.getTreeDepth() > byteString4.getTreeDepth() && ropeByteString.treeDepth > byteString2.getTreeDepth()) {
                return new RopeByteString(byteString5, new RopeByteString(byteString4, byteString2));
            }
        }
        return size >= minLengthByDepth[Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1] ? new RopeByteString(byteString, byteString2) : Balancer.access$100(new Balancer(0), byteString, byteString2);
    }

    private static LiteralByteString concatenateBytes(ByteString byteString, ByteString byteString2) {
        int size = byteString.size();
        int size2 = byteString2.size();
        byte[] bArr = new byte[size + size2];
        byteString.copyTo(bArr, 0, 0, size);
        byteString2.copyTo(bArr, 0, size, size2);
        return new LiteralByteString(bArr);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public final void copyToInternal(byte[] bArr, int i2, int i3, int i4) {
        int i5 = i2 + i4;
        ByteString byteString = this.left;
        int i6 = this.leftLength;
        if (i5 <= i6) {
            byteString.copyToInternal(bArr, i2, i3, i4);
            return;
        }
        ByteString byteString2 = this.right;
        if (i2 >= i6) {
            byteString2.copyToInternal(bArr, i2 - i6, i3, i4);
            return;
        }
        int i7 = i6 - i2;
        byteString.copyToInternal(bArr, i2, i3, i7);
        byteString2.copyToInternal(bArr, 0, i3 + i7, i4 - i7);
    }

    public final boolean equals(Object obj) {
        int iPeekCachedHashCode;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            int size = byteString.size();
            int i2 = this.totalLength;
            if (i2 == size) {
                if (i2 == 0) {
                    return true;
                }
                if (this.hash == 0 || (iPeekCachedHashCode = byteString.peekCachedHashCode()) == 0 || this.hash == iPeekCachedHashCode) {
                    PieceIterator pieceIterator = new PieceIterator(this);
                    LiteralByteString next = pieceIterator.next();
                    PieceIterator pieceIterator2 = new PieceIterator(byteString);
                    LiteralByteString next2 = pieceIterator2.next();
                    int i3 = 0;
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        int size2 = next.size() - i3;
                        int size3 = next2.size() - i4;
                        int iMin = Math.min(size2, size3);
                        if (!(i3 == 0 ? next.equalsRange(next2, i4, iMin) : next2.equalsRange(next, i3, iMin))) {
                            break;
                        }
                        i5 += iMin;
                        if (i5 >= i2) {
                            if (i5 == i2) {
                                return true;
                            }
                            throw new IllegalStateException();
                        }
                        if (iMin == size2) {
                            next = pieceIterator.next();
                            i3 = 0;
                        } else {
                            i3 += iMin;
                        }
                        if (iMin == size3) {
                            next2 = pieceIterator2.next();
                            i4 = 0;
                        } else {
                            i4 += iMin;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public final int getTreeDepth() {
        return this.treeDepth;
    }

    public final int hashCode() {
        int iPartialHash = this.hash;
        if (iPartialHash == 0) {
            int i2 = this.totalLength;
            iPartialHash = partialHash(i2, 0, i2);
            if (iPartialHash == 0) {
                iPartialHash = 1;
            }
            this.hash = iPartialHash;
        }
        return iPartialHash;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public final boolean isBalanced() {
        return this.totalLength >= minLengthByDepth[this.treeDepth];
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public final boolean isValidUtf8() {
        int iPartialIsValidUtf8 = this.left.partialIsValidUtf8(0, 0, this.leftLength);
        ByteString byteString = this.right;
        return byteString.partialIsValidUtf8(iPartialIsValidUtf8, 0, byteString.size()) == 0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString, java.lang.Iterable
    public final Iterator<Byte> iterator() {
        return new RopeByteIterator(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString, java.lang.Iterable
    public final Iterator<Byte> iterator() {
        return new RopeByteIterator(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public final CodedInputStream newCodedInput() {
        return CodedInputStream.newInstance(new RopeInputStream());
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public final int partialHash(int i2, int i3, int i4) {
        int i5 = i3 + i4;
        ByteString byteString = this.left;
        int i6 = this.leftLength;
        if (i5 <= i6) {
            return byteString.partialHash(i2, i3, i4);
        }
        ByteString byteString2 = this.right;
        if (i3 >= i6) {
            return byteString2.partialHash(i2, i3 - i6, i4);
        }
        int i7 = i6 - i3;
        return byteString2.partialHash(byteString.partialHash(i2, i3, i7), 0, i4 - i7);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public final int partialIsValidUtf8(int i2, int i3, int i4) {
        int i5 = i3 + i4;
        ByteString byteString = this.left;
        int i6 = this.leftLength;
        if (i5 <= i6) {
            return byteString.partialIsValidUtf8(i2, i3, i4);
        }
        ByteString byteString2 = this.right;
        if (i3 >= i6) {
            return byteString2.partialIsValidUtf8(i2, i3 - i6, i4);
        }
        int i7 = i6 - i3;
        return byteString2.partialIsValidUtf8(byteString.partialIsValidUtf8(i2, i3, i7), 0, i4 - i7);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public final int peekCachedHashCode() {
        return this.hash;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public final int size() {
        return this.totalLength;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public final String toString(String str) throws UnsupportedEncodingException {
        return new String(toByteArray(), str);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public final void writeToInternal(OutputStream outputStream, int i2, int i3) throws IOException {
        int i4 = i2 + i3;
        ByteString byteString = this.left;
        int i5 = this.leftLength;
        if (i4 <= i5) {
            byteString.writeToInternal(outputStream, i2, i3);
            return;
        }
        ByteString byteString2 = this.right;
        if (i2 >= i5) {
            byteString2.writeToInternal(outputStream, i2 - i5, i3);
            return;
        }
        int i6 = i5 - i2;
        byteString.writeToInternal(outputStream, i2, i6);
        byteString2.writeToInternal(outputStream, 0, i3 - i6);
    }
}

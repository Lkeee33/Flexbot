package org.jmrtd.io;

import a.Z$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;

/* JADX INFO: loaded from: classes21.dex */
public class FragmentBuffer implements Serializable {
    private static final int DEFAULT_SIZE = 2000;
    private static final long serialVersionUID = -3510872461790499721L;
    private byte[] buffer;
    private Collection<Fragment> fragments;

    public static class Fragment implements Serializable {
        private static final long serialVersionUID = -3795931618553980328L;
        private int length;
        private int offset;

        private Fragment(int i2, int i3) {
            this.offset = i2;
            this.length = i3;
        }

        public static Fragment getInstance(int i2, int i3) {
            return new Fragment(i2, i3);
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            if (!obj.getClass().equals(Fragment.class)) {
                return false;
            }
            Fragment fragment = (Fragment) obj;
            return fragment.offset == this.offset && fragment.length == this.length;
        }

        public int getLength() {
            return this.length;
        }

        public int getOffset() {
            return this.offset;
        }

        public int hashCode() {
            return Z$$ExternalSyntheticOutline0.m$1(this.length, 3, this.offset * 2, 5);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("[");
            sb.append(this.offset);
            sb.append(" .. ");
            sb.append((this.offset + this.length) - 1);
            sb.append(" (");
            return ExifInterface$$ExternalSyntheticOutline0.m(")]", this.length, sb);
        }
    }

    public FragmentBuffer() {
        this(2000);
    }

    public FragmentBuffer(int i2) {
        this.buffer = new byte[i2];
        this.fragments = new HashSet();
    }

    private void setLength(int i2) {
        synchronized (this) {
            try {
                byte[] bArr = this.buffer;
                if (i2 <= bArr.length) {
                    return;
                }
                byte[] bArr2 = new byte[i2];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.buffer = bArr2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void addFragment(int i2, byte b2) {
        addFragment(i2, new byte[]{b2});
    }

    public synchronized void addFragment(int i2, byte[] bArr) {
        addFragment(i2, bArr, 0, bArr.length);
    }

    public synchronized void addFragment(int i2, byte[] bArr, int i3, int i4) {
        int i5 = i2 + i4;
        try {
            byte[] bArr2 = this.buffer;
            if (i5 > bArr2.length) {
                setLength(Math.max(i5, bArr2.length) * 2);
            }
            System.arraycopy(bArr, i3, this.buffer, i2, i4);
            for (Fragment fragment : new ArrayList(this.fragments)) {
                if (fragment.getOffset() <= i2 && i2 + i4 <= fragment.getOffset() + fragment.getLength()) {
                    return;
                }
                if (fragment.getOffset() <= i2 && i2 <= fragment.getOffset() + fragment.getLength()) {
                    int offset = (i2 + i4) - fragment.getOffset();
                    int offset2 = fragment.getOffset();
                    this.fragments.remove(fragment);
                    i4 = offset;
                    i2 = offset2;
                } else if (i2 <= fragment.getOffset() && fragment.getOffset() + fragment.getLength() <= i2 + i4) {
                    this.fragments.remove(fragment);
                } else if (i2 <= fragment.getOffset() && fragment.getOffset() <= i2 + i4) {
                    i4 = (fragment.getOffset() + fragment.getLength()) - i2;
                    this.fragments.remove(fragment);
                }
            }
            this.fragments.add(Fragment.getInstance(i2, i4));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean equals(Object obj) {
        boolean z2 = false;
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!obj.getClass().equals(FragmentBuffer.class)) {
            return false;
        }
        FragmentBuffer fragmentBuffer = (FragmentBuffer) obj;
        byte[] bArr = fragmentBuffer.buffer;
        if (bArr == null && this.buffer != null) {
            return false;
        }
        if (bArr != null && this.buffer == null) {
            return false;
        }
        Collection<Fragment> collection = fragmentBuffer.fragments;
        if (collection == null && this.fragments != null) {
            return false;
        }
        if (collection != null && this.fragments == null) {
            return false;
        }
        if (Arrays.equals(bArr, this.buffer) && fragmentBuffer.fragments.equals(this.fragments)) {
            z2 = true;
        }
        return z2;
    }

    public byte[] getBuffer() {
        return this.buffer;
    }

    public synchronized int getBufferedLength(int i2) {
        int i3;
        int i4 = 0;
        if (i2 >= this.buffer.length) {
            return 0;
        }
        for (Fragment fragment : this.fragments) {
            int offset = fragment.getOffset();
            int offset2 = fragment.getOffset() + fragment.getLength();
            if (offset <= i2 && i2 < offset2 && (i3 = offset2 - i2) > i4) {
                i4 = i3;
            }
        }
        return i4;
    }

    public synchronized int getBytesBuffered() {
        int i2;
        i2 = 0;
        for (int i3 = 0; i3 < this.buffer.length; i3++) {
            if (isCoveredByFragment(i3)) {
                i2++;
            }
        }
        return i2;
    }

    public Collection<Fragment> getFragments() {
        return this.fragments;
    }

    public int getLength() {
        int length;
        synchronized (this) {
            length = this.buffer.length;
        }
        return length;
    }

    public synchronized int getPosition() {
        int i2;
        i2 = 0;
        for (int i3 = 0; i3 < this.buffer.length; i3++) {
            if (isCoveredByFragment(i3)) {
                i2 = i3 + 1;
            }
        }
        return i2;
    }

    public synchronized Fragment getSmallestUnbufferedFragment(int i2, int i3) {
        int i4;
        try {
            i4 = i2;
            for (Fragment fragment : this.fragments) {
                if (fragment.getOffset() <= i4 && i4 + i3 <= fragment.getOffset() + fragment.getLength()) {
                    i3 = 0;
                    break;
                }
                if (fragment.getOffset() <= i4 && i4 < fragment.getOffset() + fragment.getLength()) {
                    int offset = fragment.getOffset() + fragment.getLength();
                    i3 = (i4 + i3) - offset;
                    i4 = offset;
                } else if (i4 > fragment.getOffset() || fragment.getOffset() + fragment.getLength() > i4 + i3) {
                    if (i2 <= fragment.getOffset() && fragment.getOffset() < i4 + i3) {
                        i3 = fragment.getOffset() - i4;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return Fragment.getInstance(i4, i3);
    }

    public int hashCode() {
        return (this.fragments.hashCode() * 2) + (Arrays.hashCode(this.buffer) * 3) + 7;
    }

    public synchronized boolean isCoveredByFragment(int i2) {
        return isCoveredByFragment(i2, 1);
    }

    public synchronized boolean isCoveredByFragment(int i2, int i3) {
        for (Fragment fragment : this.fragments) {
            int offset = fragment.getOffset();
            int offset2 = fragment.getOffset() + fragment.getLength();
            if (offset <= i2 && i2 + i3 <= offset2) {
                return true;
            }
        }
        return false;
    }

    public synchronized String toString() {
        return "FragmentBuffer [" + this.buffer.length + ", " + this.fragments + "]";
    }

    public synchronized void updateFrom(FragmentBuffer fragmentBuffer) {
        for (Fragment fragment : fragmentBuffer.fragments) {
            addFragment(fragment.offset, fragmentBuffer.buffer, fragment.offset, fragment.length);
        }
    }
}

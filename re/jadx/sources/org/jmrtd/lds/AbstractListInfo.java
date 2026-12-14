package org.jmrtd.lds;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes21.dex */
public abstract class AbstractListInfo<R extends Serializable> extends AbstractLDSInfo {
    private static final Logger LOGGER = Logger.getLogger("org.jmrtd");
    private static final long serialVersionUID = 2970076896364365191L;
    private List<R> subRecords;

    public void add(R r2) {
        if (this.subRecords == null) {
            this.subRecords = new ArrayList();
        }
        this.subRecords.add(r2);
    }

    public void addAll(List<R> list) {
        if (this.subRecords == null) {
            this.subRecords = new ArrayList();
        }
        this.subRecords.addAll(list);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractListInfo)) {
            return false;
        }
        try {
            List<R> subRecords = getSubRecords();
            List<R> subRecords2 = ((AbstractListInfo) obj).getSubRecords();
            int size = subRecords.size();
            if (size != subRecords2.size()) {
                return false;
            }
            for (int i2 = 0; i2 < size; i2++) {
                R r2 = subRecords.get(i2);
                R r3 = subRecords2.get(i2);
                if (r2 == null) {
                    if (r3 != null) {
                        return false;
                    }
                } else if (!r2.equals(r3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException e2) {
            LOGGER.log(Level.WARNING, "Wrong class", (Throwable) e2);
            return false;
        }
    }

    public List<R> getSubRecords() {
        if (this.subRecords == null) {
            this.subRecords = new ArrayList();
        }
        return new ArrayList(this.subRecords);
    }

    public int hashCode() {
        Iterator<R> it = getSubRecords().iterator();
        int iHashCode = 1234567891;
        while (it.hasNext()) {
            R next = it.next();
            iHashCode = next == null ? (iHashCode * 3) + 5 : ((next.hashCode() + iHashCode) * 5) + 7;
        }
        return (iHashCode * 7) + 11;
    }

    public abstract void readObject(InputStream inputStream) throws IOException;

    public void remove(int i2) {
        if (this.subRecords == null) {
            this.subRecords = new ArrayList();
        }
        this.subRecords.remove(i2);
    }

    @Override // org.jmrtd.lds.AbstractLDSInfo
    public abstract void writeObject(OutputStream outputStream) throws IOException;
}

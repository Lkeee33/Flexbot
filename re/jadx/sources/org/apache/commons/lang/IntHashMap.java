package org.apache.commons.lang;

/* JADX INFO: loaded from: classes20.dex */
public class IntHashMap {
    public transient int count;
    public transient Entry[] table = new Entry[20];
    public int threshold = (int) (20 * 0.75f);

    public static class Entry {
        public final int hash;
        public Entry next;
        public Object value;

        public Entry(int i2, String str, Entry entry) {
            this.hash = i2;
            this.value = str;
            this.next = entry;
        }
    }
}

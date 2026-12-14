package com.fasterxml.jackson.databind.util;

import a.G$$ExternalSyntheticOutline0;
import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class NameTransformer {
    public static final NameTransformer NOP = new NopTransformer();

    public static class Chained extends NameTransformer implements Serializable {
        private static final long serialVersionUID = 1;
        protected final NameTransformer _t1;
        protected final NameTransformer _t2;

        public Chained(NameTransformer nameTransformer, NameTransformer nameTransformer2) {
            this._t1 = nameTransformer;
            this._t2 = nameTransformer2;
        }

        public String toString() {
            return "[ChainedTransformer(" + this._t1 + ", " + this._t2 + ")]";
        }

        @Override // com.fasterxml.jackson.databind.util.NameTransformer
        public String transform(String str) {
            return this._t1.transform(this._t2.transform(str));
        }
    }

    public static final class NopTransformer extends NameTransformer implements Serializable {
        private static final long serialVersionUID = 1;

        @Override // com.fasterxml.jackson.databind.util.NameTransformer
        public String transform(String str) {
            return str;
        }
    }

    public static NameTransformer chainedTransformer(NameTransformer nameTransformer, NameTransformer nameTransformer2) {
        return new Chained(nameTransformer, nameTransformer2);
    }

    public static NameTransformer simpleTransformer(final String str, final String str2) {
        boolean z2 = false;
        boolean z3 = str != null && str.length() > 0;
        if (str2 != null && str2.length() > 0) {
            z2 = true;
        }
        if (z3) {
            return z2 ? new NameTransformer() { // from class: com.fasterxml.jackson.databind.util.NameTransformer.1
                public String toString() {
                    StringBuilder sb = new StringBuilder("[PreAndSuffixTransformer('");
                    sb.append(str);
                    sb.append("','");
                    return G$$ExternalSyntheticOutline0.m(sb, str2, "')]");
                }

                @Override // com.fasterxml.jackson.databind.util.NameTransformer
                public String transform(String str3) {
                    return str + str3 + str2;
                }
            } : new NameTransformer() { // from class: com.fasterxml.jackson.databind.util.NameTransformer.2
                public String toString() {
                    return G$$ExternalSyntheticOutline0.m(new StringBuilder("[PrefixTransformer('"), str, "')]");
                }

                @Override // com.fasterxml.jackson.databind.util.NameTransformer
                public String transform(String str3) {
                    return G$$ExternalSyntheticOutline0.m(new StringBuilder(), str, str3);
                }
            };
        }
        return z2 ? new NameTransformer() { // from class: com.fasterxml.jackson.databind.util.NameTransformer.3
            public String toString() {
                return G$$ExternalSyntheticOutline0.m(new StringBuilder("[SuffixTransformer('"), str2, "')]");
            }

            @Override // com.fasterxml.jackson.databind.util.NameTransformer
            public String transform(String str3) {
                StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m(str3);
                sbM.append(str2);
                return sbM.toString();
            }
        } : NOP;
    }

    public abstract String transform(String str);
}

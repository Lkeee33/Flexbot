package com.google.common.collect;

/* JADX INFO: loaded from: classes12.dex */
public abstract class ComparisonChain {
    private static final ComparisonChain ACTIVE = new ComparisonChain() { // from class: com.google.common.collect.ComparisonChain.1
        @Override // com.google.common.collect.ComparisonChain
        public final ComparisonChain compare(Cut cut, Cut cut2) {
            int iCompareTo = cut.compareTo(cut2);
            if (iCompareTo < 0) {
                return ComparisonChain.LESS;
            }
            return iCompareTo > 0 ? ComparisonChain.GREATER : ComparisonChain.ACTIVE;
        }

        @Override // com.google.common.collect.ComparisonChain
        public final int result() {
            return 0;
        }
    };
    private static final ComparisonChain LESS = new InactiveComparisonChain(-1);
    private static final ComparisonChain GREATER = new InactiveComparisonChain(1);

    public static final class InactiveComparisonChain extends ComparisonChain {
        public final int result;

        public InactiveComparisonChain(int i2) {
            super(0);
            this.result = i2;
        }

        @Override // com.google.common.collect.ComparisonChain
        public final ComparisonChain compare(Cut cut, Cut cut2) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        public final int result() {
            return this.result;
        }
    }

    private ComparisonChain() {
    }

    public /* synthetic */ ComparisonChain(int i2) {
        this();
    }

    public static ComparisonChain start() {
        return ACTIVE;
    }

    public abstract ComparisonChain compare(Cut cut, Cut cut2);

    public abstract int result();
}

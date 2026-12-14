package com.google.common.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes12.dex */
public final class Splitter {
    public final int limit;
    public final boolean omitEmptyStrings;
    public final Strategy strategy;
    public final CharMatcher trimmer;

    public static abstract class SplittingIterator extends AbstractIterator<String> {
        public int limit;
        public int offset = 0;
        public final boolean omitEmptyStrings;
        public final CharSequence toSplit;
        public final CharMatcher trimmer;

        public SplittingIterator(Splitter splitter, CharSequence charSequence) {
            this.trimmer = splitter.trimmer;
            this.omitEmptyStrings = splitter.omitEmptyStrings;
            this.limit = splitter.limit;
            this.toSplit = charSequence;
        }

        @Override // com.google.common.base.AbstractIterator
        public final String computeNext() {
            CharMatcher charMatcher;
            int i2 = this.offset;
            while (true) {
                int i3 = this.offset;
                if (i3 == -1) {
                    this.state = AbstractIterator.State.DONE;
                    return null;
                }
                int iSeparatorStart = separatorStart(i3);
                CharSequence charSequence = this.toSplit;
                if (iSeparatorStart == -1) {
                    iSeparatorStart = charSequence.length();
                    this.offset = -1;
                } else {
                    this.offset = separatorEnd(iSeparatorStart);
                }
                int i4 = this.offset;
                if (i4 == i2) {
                    int i5 = i4 + 1;
                    this.offset = i5;
                    if (i5 > charSequence.length()) {
                        this.offset = -1;
                    }
                } else {
                    while (true) {
                        charMatcher = this.trimmer;
                        if (i2 >= iSeparatorStart || !charMatcher.matches(charSequence.charAt(i2))) {
                            break;
                        }
                        i2++;
                    }
                    while (iSeparatorStart > i2 && charMatcher.matches(charSequence.charAt(iSeparatorStart - 1))) {
                        iSeparatorStart--;
                    }
                    if (!this.omitEmptyStrings || i2 != iSeparatorStart) {
                        int i6 = this.limit;
                        if (i6 == 1) {
                            iSeparatorStart = charSequence.length();
                            this.offset = -1;
                            while (iSeparatorStart > i2 && charMatcher.matches(charSequence.charAt(iSeparatorStart - 1))) {
                                iSeparatorStart--;
                            }
                        } else {
                            this.limit = i6 - 1;
                        }
                        return charSequence.subSequence(i2, iSeparatorStart).toString();
                    }
                    i2 = this.offset;
                }
            }
        }

        public abstract int separatorEnd(int i2);

        public abstract int separatorStart(int i2);
    }

    public interface Strategy {
        Iterator<String> iterator(Splitter splitter, CharSequence charSequence);
    }

    public Splitter(Strategy strategy) {
        this(strategy, false, CharMatcher.none(), Integer.MAX_VALUE);
    }

    public Splitter(Strategy strategy, boolean z2, CharMatcher charMatcher, int i2) {
        this.strategy = strategy;
        this.omitEmptyStrings = z2;
        this.trimmer = charMatcher;
        this.limit = i2;
    }

    public static Iterator access$000(Splitter splitter, CharSequence charSequence) {
        return splitter.strategy.iterator(splitter, charSequence);
    }

    public static Splitter fixedLength(final int i2) {
        Preconditions.checkArgument(i2 > 0, "The length may not be less than 1");
        return new Splitter(new Strategy() { // from class: com.google.common.base.Splitter$$ExternalSyntheticLambda0
            @Override // com.google.common.base.Splitter.Strategy
            public final Iterator iterator(Splitter splitter, CharSequence charSequence) {
                return Splitter.lambda$fixedLength$3(i2, splitter, charSequence);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Iterator lambda$fixedLength$3(final int i2, Splitter splitter, CharSequence charSequence) {
        return new SplittingIterator(splitter, charSequence) { // from class: com.google.common.base.Splitter.4
            @Override // com.google.common.base.Splitter.SplittingIterator
            public final int separatorEnd(int i3) {
                return i3;
            }

            @Override // com.google.common.base.Splitter.SplittingIterator
            public final int separatorStart(int i3) {
                int i4 = i3 + i2;
                if (i4 < this.toSplit.length()) {
                    return i4;
                }
                return -1;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Iterator lambda$on$0(final CharMatcher charMatcher, Splitter splitter, CharSequence charSequence) {
        return new SplittingIterator(splitter, charSequence) { // from class: com.google.common.base.Splitter.1
            @Override // com.google.common.base.Splitter.SplittingIterator
            public final int separatorEnd(int i2) {
                return i2 + 1;
            }

            @Override // com.google.common.base.Splitter.SplittingIterator
            public final int separatorStart(int i2) {
                return charMatcher.indexIn(i2, this.toSplit);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Iterator lambda$on$1(final String str, Splitter splitter, CharSequence charSequence) {
        return new SplittingIterator(splitter, charSequence) { // from class: com.google.common.base.Splitter.2
            @Override // com.google.common.base.Splitter.SplittingIterator
            public final int separatorEnd(int i2) {
                return str.length() + i2;
            }

            @Override // com.google.common.base.Splitter.SplittingIterator
            public final int separatorStart(int i2) {
                String str2 = str;
                int length = str2.length();
                CharSequence charSequence2 = this.toSplit;
                int length2 = charSequence2.length() - length;
                while (i2 <= length2) {
                    for (int i3 = 0; i3 < length; i3++) {
                        if (charSequence2.charAt(i3 + i2) != str2.charAt(i3)) {
                            i2++;
                        }
                    }
                    return i2;
                }
                return -1;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Iterator lambda$onPatternInternal$2(CommonPattern commonPattern, Splitter splitter, CharSequence charSequence) {
        final JdkPattern.JdkMatcher jdkMatcherMatcher = commonPattern.matcher(charSequence);
        return new SplittingIterator(splitter, charSequence) { // from class: com.google.common.base.Splitter.3
            @Override // com.google.common.base.Splitter.SplittingIterator
            public final int separatorEnd(int i2) {
                return jdkMatcherMatcher.end();
            }

            @Override // com.google.common.base.Splitter.SplittingIterator
            public final int separatorStart(int i2) {
                CommonMatcher commonMatcher = jdkMatcherMatcher;
                if (commonMatcher.find(i2)) {
                    return commonMatcher.start();
                }
                return -1;
            }
        };
    }

    public static Splitter on(char c2) {
        return on(CharMatcher.is(c2));
    }

    public static Splitter on(CharMatcher charMatcher) {
        Preconditions.checkNotNull(charMatcher);
        return new Splitter(new Splitter$$ExternalSyntheticLambda2(charMatcher, 0));
    }

    public static Splitter on(String str) {
        Preconditions.checkArgument(str.length() != 0, "The separator may not be the empty string.");
        return str.length() == 1 ? on(str.charAt(0)) : new Splitter(new Splitter$$ExternalSyntheticLambda1(str));
    }

    public static Splitter on(Pattern pattern) {
        return onPatternInternal(new JdkPattern(pattern));
    }

    public static Splitter onPattern(String str) {
        return onPatternInternal(Platform.compilePattern(str));
    }

    public static Splitter onPatternInternal(CommonPattern commonPattern) {
        Preconditions.checkArgument(!commonPattern.matcher("").matcher.matches(), "The pattern may not match the empty string: %s", commonPattern);
        return new Splitter(new Splitter$$ExternalSyntheticLambda3(commonPattern));
    }

    public final List<String> splitToList(CharSequence charSequence) {
        Preconditions.checkNotNull(charSequence);
        Iterator<String> it = this.strategy.iterator(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}

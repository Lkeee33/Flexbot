package com.withpersona.sdk2.markwon;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes19.dex */
public class SpannableBuilder implements Appendable, CharSequence {
    public final ArrayDeque spans = new ArrayDeque(8);
    public final StringBuilder builder = new StringBuilder((CharSequence) "");

    public static class Span {
        public final int end;
        public final int flags;
        public final int start;
        public final Object what;

        public Span(int i2, int i3, int i4, @NonNull Object obj) {
            this.what = obj;
            this.start = i2;
            this.end = i3;
            this.flags = i4;
        }
    }

    public static class SpannableStringBuilderReversed extends SpannableStringBuilder {
    }

    public SpannableBuilder() {
        copySpans(0, "");
    }

    @VisibleForTesting
    public static boolean isPositionValid(int i2, int i3, int i4) {
        return i4 > i3 && i3 >= 0 && i4 <= i2;
    }

    public static void setSpans(@NonNull SpannableBuilder spannableBuilder, @Nullable Object obj, int i2, int i3) {
        if (obj == null || !isPositionValid(spannableBuilder.builder.length(), i2, i3)) {
            return;
        }
        setSpansInternal(spannableBuilder, obj, i2, i3);
    }

    private static void setSpansInternal(@NonNull SpannableBuilder spannableBuilder, @Nullable Object obj, int i2, int i3) {
        if (obj != null) {
            if (!obj.getClass().isArray()) {
                spannableBuilder.spans.push(new Span(i2, i3, 33, obj));
                return;
            }
            for (Object obj2 : (Object[]) obj) {
                setSpansInternal(spannableBuilder, obj2, i2, i3);
            }
        }
    }

    @Override // java.lang.Appendable
    @NonNull
    public final Appendable append(char c2) throws IOException {
        this.builder.append(c2);
        return this;
    }

    @Override // java.lang.Appendable
    @NonNull
    public final Appendable append(@NonNull CharSequence charSequence) throws IOException {
        StringBuilder sb = this.builder;
        copySpans(sb.length(), charSequence);
        sb.append(charSequence);
        return this;
    }

    @Override // java.lang.Appendable
    @NonNull
    public final Appendable append(CharSequence charSequence, int i2, int i3) throws IOException {
        CharSequence charSequenceSubSequence = charSequence.subSequence(i2, i3);
        StringBuilder sb = this.builder;
        copySpans(sb.length(), charSequenceSubSequence);
        sb.append(charSequenceSubSequence);
        return this;
    }

    @Override // java.lang.Appendable
    @NonNull
    public final void append(char c2) {
        this.builder.append(c2);
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i2) {
        return this.builder.charAt(i2);
    }

    public final void copySpans(int i2, @Nullable CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            boolean z2 = spanned instanceof SpannableStringBuilderReversed;
            Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
            int length = spans != null ? spans.length : 0;
            if (length > 0) {
                ArrayDeque arrayDeque = this.spans;
                if (!z2) {
                    for (int i3 = 0; i3 < length; i3++) {
                        Object obj = spans[i3];
                        arrayDeque.push(new Span(spanned.getSpanStart(obj) + i2, spanned.getSpanEnd(obj) + i2, spanned.getSpanFlags(obj), obj));
                    }
                    return;
                }
                for (int i4 = length - 1; i4 >= 0; i4--) {
                    Object obj2 = spans[i4];
                    arrayDeque.push(new Span(spanned.getSpanStart(obj2) + i2, spanned.getSpanEnd(obj2) + i2, spanned.getSpanFlags(obj2), obj2));
                }
            }
        }
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.builder.length();
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i2, int i3) {
        List<Span> listUnmodifiableList;
        int i4;
        StringBuilder sb = this.builder;
        int length = sb.length();
        if (isPositionValid(length, i2, i3)) {
            ArrayDeque arrayDeque = this.spans;
            if (i2 == 0 && length == i3) {
                ArrayList arrayList = new ArrayList(arrayDeque);
                Collections.reverse(arrayList);
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
            } else {
                ArrayList arrayList2 = new ArrayList(0);
                Iterator itDescendingIterator = arrayDeque.descendingIterator();
                while (itDescendingIterator.hasNext()) {
                    Span span = (Span) itDescendingIterator.next();
                    int i5 = span.start;
                    if ((i5 >= i2 && i5 < i3) || (((i4 = span.end) <= i3 && i4 > i2) || (i5 < i2 && i4 > i3))) {
                        arrayList2.add(span);
                    }
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList2);
            }
        } else {
            listUnmodifiableList = Collections.EMPTY_LIST;
        }
        if (listUnmodifiableList.isEmpty()) {
            return sb.subSequence(i2, i3);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb.subSequence(i2, i3));
        int length2 = spannableStringBuilder.length();
        for (Span span2 : listUnmodifiableList) {
            int iMax = Math.max(0, span2.start - i2);
            spannableStringBuilder.setSpan(span2.what, iMax, Math.min(length2, (span2.end - span2.start) + iMax), span2.flags);
        }
        return spannableStringBuilder;
    }

    @Override // java.lang.CharSequence
    @NonNull
    public final String toString() {
        return this.builder.toString();
    }
}

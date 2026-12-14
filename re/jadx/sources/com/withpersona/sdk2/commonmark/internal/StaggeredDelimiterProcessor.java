package com.withpersona.sdk2.commonmark.internal;

import com.withpersona.sdk2.commonmark.parser.delimiter.DelimiterProcessor;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes19.dex */
public final class StaggeredDelimiterProcessor implements DelimiterProcessor {
    public final char delim;
    public int minLength = 0;
    public final LinkedList<DelimiterProcessor> processors = new LinkedList<>();

    public StaggeredDelimiterProcessor(char c2) {
        this.delim = c2;
    }

    public final void add(DelimiterProcessor delimiterProcessor) {
        int minLength = delimiterProcessor.getMinLength();
        LinkedList<DelimiterProcessor> linkedList = this.processors;
        ListIterator<DelimiterProcessor> listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            DelimiterProcessor next = listIterator.next();
            int minLength2 = next.getMinLength();
            if (minLength > minLength2) {
                listIterator.previous();
                listIterator.add(delimiterProcessor);
                return;
            } else if (minLength == minLength2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.delim + "' and minimum length " + minLength + "; conflicting processors: " + next + ", " + delimiterProcessor);
            }
        }
        linkedList.add(delimiterProcessor);
        this.minLength = minLength;
    }

    @Override // com.withpersona.sdk2.commonmark.parser.delimiter.DelimiterProcessor
    public final char getClosingCharacter() {
        return this.delim;
    }

    @Override // com.withpersona.sdk2.commonmark.parser.delimiter.DelimiterProcessor
    public final int getMinLength() {
        return this.minLength;
    }

    @Override // com.withpersona.sdk2.commonmark.parser.delimiter.DelimiterProcessor
    public final char getOpeningCharacter() {
        return this.delim;
    }

    @Override // com.withpersona.sdk2.commonmark.parser.delimiter.DelimiterProcessor
    public final int process(Delimiter delimiter, Delimiter delimiter2) {
        DelimiterProcessor first;
        int size = delimiter.characters.size();
        LinkedList<DelimiterProcessor> linkedList = this.processors;
        Iterator<DelimiterProcessor> it = linkedList.iterator();
        while (it.hasNext()) {
            first = it.next();
            if (first.getMinLength() <= size) {
                return first.process(delimiter, delimiter2);
            }
        }
        first = linkedList.getFirst();
        return first.process(delimiter, delimiter2);
    }
}

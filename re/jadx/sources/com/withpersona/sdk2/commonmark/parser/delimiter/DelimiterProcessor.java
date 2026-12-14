package com.withpersona.sdk2.commonmark.parser.delimiter;

import com.withpersona.sdk2.commonmark.internal.Delimiter;

/* JADX INFO: loaded from: classes19.dex */
public interface DelimiterProcessor {
    char getClosingCharacter();

    int getMinLength();

    char getOpeningCharacter();

    int process(Delimiter delimiter, Delimiter delimiter2);
}

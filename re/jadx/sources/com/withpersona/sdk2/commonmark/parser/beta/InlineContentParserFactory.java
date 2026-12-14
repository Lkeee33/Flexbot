package com.withpersona.sdk2.commonmark.parser.beta;

import java.util.Set;

/* JADX INFO: loaded from: classes19.dex */
public interface InlineContentParserFactory {
    InlineContentParser create();

    Set<Character> getTriggerCharacters();
}

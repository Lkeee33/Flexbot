package com.withpersona.sdk2.commonmark.internal;

import com.withpersona.sdk2.commonmark.node.Text;
import com.withpersona.sdk2.commonmark.parser.beta.Position;

/* JADX INFO: loaded from: classes19.dex */
public final class Bracket {
    public boolean allowed = true;
    public boolean bracketAfter = false;
    public final Text bracketNode;
    public final Position bracketPosition;
    public final Position contentPosition;
    public final Text markerNode;
    public final Position markerPosition;
    public final Bracket previous;
    public final Delimiter previousDelimiter;

    public Bracket(Text text, Position position, Text text2, Position position2, Position position3, Bracket bracket, Delimiter delimiter) {
        this.markerNode = text;
        this.markerPosition = position;
        this.bracketNode = text2;
        this.bracketPosition = position2;
        this.contentPosition = position3;
        this.previous = bracket;
        this.previousDelimiter = delimiter;
    }

    public static Bracket link(Text text, Position position, Position position2, Bracket bracket, Delimiter delimiter) {
        return new Bracket(null, null, text, position, position2, bracket, delimiter);
    }

    public static Bracket withMarker(Text text, Position position, Text text2, Position position2, Position position3, Bracket bracket, Delimiter delimiter) {
        return new Bracket(text, position, text2, position2, position3, bracket, delimiter);
    }
}

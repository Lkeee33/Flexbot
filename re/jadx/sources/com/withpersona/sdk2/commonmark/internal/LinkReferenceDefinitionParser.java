package com.withpersona.sdk2.commonmark.internal;

import com.withpersona.sdk2.commonmark.internal.util.Escaping;
import com.withpersona.sdk2.commonmark.node.LinkReferenceDefinition;
import com.withpersona.sdk2.commonmark.node.SourceSpan;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes19.dex */
public class LinkReferenceDefinitionParser {
    public String destination;
    public StringBuilder label;
    public StringBuilder title;
    public char titleDelimiter;
    public State state = State.START_DEFINITION;
    public final ArrayList paragraphLines = new ArrayList();
    public final ArrayList definitions = new ArrayList();
    public final ArrayList sourceSpans = new ArrayList();
    public boolean referenceValid = false;

    /* JADX INFO: renamed from: com.withpersona.sdk2.commonmark.internal.LinkReferenceDefinitionParser$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$withpersona$sdk2$commonmark$internal$LinkReferenceDefinitionParser$State;

        static {
            int[] iArr = new int[State.values().length];
            $SwitchMap$com$withpersona$sdk2$commonmark$internal$LinkReferenceDefinitionParser$State = iArr;
            try {
                iArr[State.START_DEFINITION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$withpersona$sdk2$commonmark$internal$LinkReferenceDefinitionParser$State[State.LABEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$withpersona$sdk2$commonmark$internal$LinkReferenceDefinitionParser$State[State.DESTINATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$withpersona$sdk2$commonmark$internal$LinkReferenceDefinitionParser$State[State.START_TITLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$withpersona$sdk2$commonmark$internal$LinkReferenceDefinitionParser$State[State.TITLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public enum State {
        START_DEFINITION,
        LABEL,
        DESTINATION,
        START_TITLE,
        TITLE,
        PARAGRAPH
    }

    private static <T> void removeLast(int i2, List<T> list) {
        if (i2 >= list.size()) {
            list.clear();
            return;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            list.remove(list.size() - 1);
        }
    }

    public final void finishReference() {
        if (this.referenceValid) {
            String strUnescapeString = Escaping.unescapeString(this.destination);
            StringBuilder sb = this.title;
            String strUnescapeString2 = sb != null ? Escaping.unescapeString(sb.toString()) : null;
            String string = this.label.toString();
            LinkReferenceDefinition linkReferenceDefinition = new LinkReferenceDefinition();
            linkReferenceDefinition.label = string;
            linkReferenceDefinition.destination = strUnescapeString;
            linkReferenceDefinition.title = strUnescapeString2;
            ArrayList arrayList = this.sourceSpans;
            linkReferenceDefinition.setSourceSpans(arrayList);
            arrayList.clear();
            this.definitions.add(linkReferenceDefinition);
            this.label = null;
            this.referenceValid = false;
            this.destination = null;
            this.title = null;
        }
    }

    public final List<SourceSpan> removeLines(int i2) {
        ArrayList arrayList = this.sourceSpans;
        List<SourceSpan> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(arrayList.subList(Math.max(arrayList.size() - i2, 0), arrayList.size())));
        removeLast(i2, this.paragraphLines);
        removeLast(i2, arrayList);
        return listUnmodifiableList;
    }
}

package com.caverock.androidsvg;

import a.D$$ExternalSyntheticOutline0;
import android.util.Log;
import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import io.ktor.util.date.GMTDateParser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes27.dex */
public class CSSParser {
    private static final String CLASS = "class";
    static final String CSS_MIME_TYPE = "text/css";
    private static final String ID = "id";
    private static final int SPECIFICITY_ATTRIBUTE_OR_PSEUDOCLASS = 1000;
    private static final int SPECIFICITY_ELEMENT_OR_PSEUDOELEMENT = 1;
    private static final int SPECIFICITY_ID_ATTRIBUTE = 1000000;
    private static final String TAG = "CSSParser";
    public final MediaType deviceMediaType;
    public boolean inMediaRule;
    public final Source source;

    /* JADX INFO: renamed from: com.caverock.androidsvg.CSSParser$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$caverock$androidsvg$CSSParser$AttribOp;
        static final /* synthetic */ int[] $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents;

        static {
            int[] iArr = new int[PseudoClassIdents.values().length];
            $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents = iArr;
            try {
                iArr[PseudoClassIdents.first_child.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.last_child.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.only_child.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.first_of_type.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.last_of_type.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.only_of_type.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.root.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.empty.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.nth_child.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.nth_last_child.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.nth_of_type.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.nth_last_of_type.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.not.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.target.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.lang.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.link.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.visited.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.hover.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.active.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.focus.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.enabled.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.disabled.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.checked.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[PseudoClassIdents.indeterminate.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            int[] iArr2 = new int[AttribOp.values().length];
            $SwitchMap$com$caverock$androidsvg$CSSParser$AttribOp = iArr2;
            try {
                iArr2[AttribOp.EQUALS.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$AttribOp[AttribOp.INCLUDES.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$CSSParser$AttribOp[AttribOp.DASHMATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    public static class Attrib {
        public final String name;
        public final AttribOp operation;
        public final String value;

        public Attrib(String str, AttribOp attribOp, String str2) {
            this.name = str;
            this.operation = attribOp;
            this.value = str2;
        }
    }

    public enum AttribOp {
        EXISTS,
        EQUALS,
        INCLUDES,
        DASHMATCH
    }

    public static class CSSTextScanner extends SVGParser.TextScanner {

        public static class AnPlusB {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f3167a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f3168b;

            public AnPlusB(int i2, int i3) {
                this.f3167a = i2;
                this.f3168b = i3;
            }
        }

        public CSSTextScanner(String str) {
            super(str.replaceAll("(?s)/\\*.*?\\*/", ""));
        }

        public static int hexChar(int i2) {
            if (i2 >= 48 && i2 <= 57) {
                return i2 - 48;
            }
            if (i2 >= 65 && i2 <= 70) {
                return i2 - 55;
            }
            if (i2 < 97 || i2 > 102) {
                return -1;
            }
            return i2 - 87;
        }

        public final String nextCSSString() {
            int iHexChar;
            if (empty()) {
                return null;
            }
            char cCharAt = this.input.charAt(this.position);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            this.position++;
            int iIntValue = nextChar().intValue();
            while (iIntValue != -1 && iIntValue != cCharAt) {
                if (iIntValue == 92) {
                    iIntValue = nextChar().intValue();
                    if (iIntValue != -1) {
                        if (iIntValue == 10 || iIntValue == 13 || iIntValue == 12) {
                            iIntValue = nextChar().intValue();
                        } else {
                            int iHexChar2 = hexChar(iIntValue);
                            if (iHexChar2 != -1) {
                                for (int i2 = 1; i2 <= 5 && (iHexChar = hexChar((iIntValue = nextChar().intValue()))) != -1; i2++) {
                                    iHexChar2 = (iHexChar2 * 16) + iHexChar;
                                }
                                sb.append((char) iHexChar2);
                            }
                        }
                    }
                }
                sb.append((char) iIntValue);
                iIntValue = nextChar().intValue();
            }
            return sb.toString();
        }

        public final String nextIdentifier() {
            int i2;
            int i3;
            boolean zEmpty = empty();
            String str = this.input;
            if (zEmpty) {
                i3 = this.position;
            } else {
                int i4 = this.position;
                int iCharAt = str.charAt(i4);
                if (iCharAt == 45) {
                    iCharAt = advanceChar();
                }
                if ((iCharAt < 65 || iCharAt > 90) && ((iCharAt < 97 || iCharAt > 122) && iCharAt != 95)) {
                    i2 = i4;
                } else {
                    int iAdvanceChar = advanceChar();
                    while (true) {
                        if ((iAdvanceChar < 65 || iAdvanceChar > 90) && ((iAdvanceChar < 97 || iAdvanceChar > 122) && !((iAdvanceChar >= 48 && iAdvanceChar <= 57) || iAdvanceChar == 45 || iAdvanceChar == 95))) {
                            break;
                        }
                        iAdvanceChar = advanceChar();
                    }
                    i2 = this.position;
                }
                this.position = i4;
                i3 = i2;
            }
            int i5 = this.position;
            if (i3 == i5) {
                return null;
            }
            String strSubstring = str.substring(i5, i3);
            this.position = i3;
            return strSubstring;
        }

        /* JADX WARN: Code duplicated, block: B:122:0x01e3  */
        /* JADX WARN: Code duplicated, block: B:179:0x029d  */
        /* JADX WARN: Code duplicated, block: B:22:0x004d  */
        /* JADX WARN: Code duplicated, block: B:233:0x036d  */
        /* JADX WARN: Code duplicated, block: B:249:0x041d  */
        /* JADX WARN: Code duplicated, block: B:255:0x0439  */
        /* JADX WARN: Code duplicated, block: B:257:0x043d  */
        /* JADX WARN: Code duplicated, block: B:265:0x0466  */
        /* JADX WARN: Code duplicated, block: B:281:0x0460 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:282:0x0453 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:283:0x044f A[SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v12, types: [com.caverock.androidsvg.CSSParser$AttribOp] */
        /* JADX WARN: Type inference failed for: r12v36 */
        /* JADX WARN: Type inference failed for: r12v37 */
        /* JADX WARN: Type inference failed for: r12v38, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r12v41 */
        /* JADX WARN: Type inference failed for: r12v42 */
        /* JADX WARN: Type inference failed for: r12v46 */
        /* JADX WARN: Type inference failed for: r12v47 */
        /* JADX WARN: Type inference failed for: r22v1 */
        /* JADX WARN: Type inference failed for: r22v2, types: [boolean] */
        /* JADX WARN: Type inference failed for: r22v3 */
        /* JADX WARN: Type inference failed for: r23v1 */
        /* JADX WARN: Type inference failed for: r23v2, types: [boolean] */
        /* JADX WARN: Type inference failed for: r23v3 */
        /* JADX WARN: Type inference failed for: r24v10 */
        /* JADX WARN: Type inference failed for: r24v11 */
        /* JADX WARN: Type inference failed for: r24v12 */
        /* JADX WARN: Type inference failed for: r24v13 */
        /* JADX WARN: Type inference failed for: r24v3 */
        /* JADX WARN: Type inference failed for: r24v4 */
        /* JADX WARN: Type inference failed for: r24v5 */
        /* JADX WARN: Type inference failed for: r24v6 */
        /* JADX WARN: Type inference failed for: r24v7 */
        /* JADX WARN: Type inference failed for: r24v8 */
        /* JADX WARN: Type inference failed for: r24v9 */
        /* JADX WARN: Type inference failed for: r7v1 */
        /* JADX WARN: Type inference failed for: r7v10 */
        /* JADX WARN: Type inference failed for: r7v2, types: [com.caverock.androidsvg.CSSParser$Combinator] */
        /* JADX WARN: Type inference failed for: r7v9 */
        /* JADX WARN: Type inference failed for: r9v10, types: [com.caverock.androidsvg.CSSParser$SimpleSelector] */
        /* JADX WARN: Type inference failed for: r9v11 */
        /* JADX WARN: Type inference failed for: r9v12, types: [com.caverock.androidsvg.CSSParser$SimpleSelector] */
        /* JADX WARN: Type inference failed for: r9v13, types: [com.caverock.androidsvg.CSSParser$SimpleSelector] */
        /* JADX WARN: Type inference failed for: r9v14, types: [com.caverock.androidsvg.CSSParser$SimpleSelector] */
        /* JADX WARN: Type inference failed for: r9v15, types: [com.caverock.androidsvg.CSSParser$SimpleSelector] */
        /* JADX WARN: Type inference failed for: r9v16, types: [com.caverock.androidsvg.CSSParser$SimpleSelector] */
        /* JADX WARN: Type inference failed for: r9v17 */
        /* JADX WARN: Type inference failed for: r9v23, types: [com.caverock.androidsvg.CSSParser$SimpleSelector] */
        /* JADX WARN: Type inference failed for: r9v24 */
        /* JADX WARN: Type inference failed for: r9v25, types: [com.caverock.androidsvg.CSSParser$SimpleSelector] */
        /* JADX WARN: Type inference failed for: r9v28 */
        /* JADX WARN: Type inference failed for: r9v29 */
        /* JADX WARN: Type inference failed for: r9v3 */
        /* JADX WARN: Type inference failed for: r9v30 */
        /* JADX WARN: Type inference failed for: r9v31 */
        /* JADX WARN: Type inference failed for: r9v32 */
        /* JADX WARN: Type inference failed for: r9v33 */
        /* JADX WARN: Type inference failed for: r9v34 */
        /* JADX WARN: Type inference failed for: r9v35 */
        /* JADX WARN: Type inference failed for: r9v36 */
        /* JADX WARN: Type inference failed for: r9v37 */
        /* JADX WARN: Type inference failed for: r9v38 */
        /* JADX WARN: Type inference failed for: r9v39 */
        /* JADX WARN: Type inference failed for: r9v40 */
        /* JADX WARN: Type inference failed for: r9v41 */
        /* JADX WARN: Type inference failed for: r9v42 */
        /* JADX WARN: Type inference failed for: r9v43 */
        /* JADX WARN: Type inference failed for: r9v44 */
        /* JADX WARN: Type inference failed for: r9v45 */
        /* JADX WARN: Type inference failed for: r9v46 */
        /* JADX WARN: Type inference failed for: r9v6 */
        /* JADX WARN: Type inference failed for: r9v7 */
        /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v9, types: [com.caverock.androidsvg.CSSParser$SimpleSelector] */
        public final ArrayList nextSelectorGroup() throws CSSParseException {
            ArrayList arrayList;
            ?? r7;
            ?? simpleSelector;
            Object obj;
            String strNextQuotedString;
            char c2;
            String str;
            Object obj2;
            Object obj3;
            Object obj4;
            ?? r9;
            int i2;
            IntegerParser integerParser;
            ?? r24;
            AnPlusB anPlusB;
            ?? r25;
            ?? r26;
            ?? r27;
            ?? r10;
            ArrayList arrayListNextSelectorGroup;
            ArrayList arrayList2;
            ArrayList arrayList3;
            Object obj5;
            String str2 = null;
            if (empty()) {
                return null;
            }
            int i3 = 1;
            ArrayList arrayList4 = new ArrayList(1);
            boolean z2 = false;
            Selector selector = new Selector(false ? 1 : 0);
            while (!empty() && !empty()) {
                int i4 = this.position;
                ArrayList arrayList5 = selector.simpleSelectors;
                char c3 = '+';
                if (arrayList5 == null || arrayList5.isEmpty()) {
                    r7 = str2;
                } else if (consume('>')) {
                    Combinator combinator = Combinator.CHILD;
                    skipWhitespace();
                    r7 = combinator;
                } else if (consume('+')) {
                    Combinator combinator2 = Combinator.FOLLOWS;
                    skipWhitespace();
                    r7 = combinator2;
                } else {
                    r7 = str2;
                }
                if (consume(GMTDateParser.ANY)) {
                    simpleSelector = new SimpleSelector(r7, str2);
                } else {
                    String strNextIdentifier = nextIdentifier();
                    if (strNextIdentifier != null) {
                        SimpleSelector simpleSelector2 = new SimpleSelector(r7, strNextIdentifier);
                        selector.specificity += i3;
                        simpleSelector = simpleSelector2;
                    } else {
                        simpleSelector = str2;
                    }
                }
                while (!empty()) {
                    if (consume('.')) {
                        if (simpleSelector == 0) {
                            simpleSelector = new SimpleSelector(r7, str2);
                        }
                        String strNextIdentifier2 = nextIdentifier();
                        if (strNextIdentifier2 == null) {
                            throw new CSSParseException("Invalid \".class\" simpleSelectors");
                        }
                        simpleSelector.addAttrib("class", AttribOp.EQUALS, strNextIdentifier2);
                        selector.addedAttributeOrPseudo();
                    } else if (consume('#')) {
                        if (simpleSelector == 0) {
                            simpleSelector = new SimpleSelector(r7, str2);
                        }
                        String strNextIdentifier3 = nextIdentifier();
                        if (strNextIdentifier3 == null) {
                            throw new CSSParseException("Invalid \"#id\" simpleSelectors");
                        }
                        simpleSelector.addAttrib("id", AttribOp.EQUALS, strNextIdentifier3);
                        selector.specificity += 1000000;
                    } else if (consume(AbstractJsonLexerKt.BEGIN_LIST)) {
                        if (simpleSelector == 0) {
                            simpleSelector = new SimpleSelector(r7, str2);
                        }
                        skipWhitespace();
                        String strNextIdentifier4 = nextIdentifier();
                        if (strNextIdentifier4 == null) {
                            throw new CSSParseException("Invalid attribute simpleSelectors");
                        }
                        skipWhitespace();
                        if (consume('=')) {
                            obj = AttribOp.EQUALS;
                        } else if (consume("~=")) {
                            obj = AttribOp.INCLUDES;
                        } else {
                            obj = consume("|=") ? AttribOp.DASHMATCH : str2;
                        }
                        if (obj != null) {
                            skipWhitespace();
                            if (empty()) {
                                strNextQuotedString = str2;
                            } else {
                                strNextQuotedString = nextQuotedString();
                                if (strNextQuotedString == null) {
                                    strNextQuotedString = nextIdentifier();
                                }
                            }
                            if (strNextQuotedString == null) {
                                throw new CSSParseException("Invalid attribute simpleSelectors");
                            }
                            skipWhitespace();
                        } else {
                            strNextQuotedString = str2;
                        }
                        ?? r12 = obj;
                        if (!consume(AbstractJsonLexerKt.END_LIST)) {
                            throw new CSSParseException("Invalid attribute simpleSelectors");
                        }
                        if (obj == null) {
                            r12 = AttribOp.EXISTS;
                        }
                        simpleSelector.addAttrib(strNextIdentifier4, r12, strNextQuotedString);
                        selector.addedAttributeOrPseudo();
                    } else {
                        ?? simpleSelector3 = simpleSelector;
                        if (consume(AbstractJsonLexerKt.COLON)) {
                            if (simpleSelector == 0) {
                                simpleSelector3 = new SimpleSelector(r7, str2);
                            }
                            String strNextIdentifier5 = nextIdentifier();
                            if (strNextIdentifier5 == null) {
                                throw new CSSParseException("Invalid pseudo class");
                            }
                            PseudoClassIdents pseudoClassIdentsFromString = PseudoClassIdents.fromString(strNextIdentifier5);
                            switch (AnonymousClass1.$SwitchMap$com$caverock$androidsvg$CSSParser$PseudoClassIdents[pseudoClassIdentsFromString.ordinal()]) {
                                case 1:
                                    c2 = c3;
                                    str = str2;
                                    PseudoClassAnPlusB pseudoClassAnPlusB = new PseudoClassAnPlusB(0, null, 1, true, false);
                                    selector.addedAttributeOrPseudo();
                                    obj2 = pseudoClassAnPlusB;
                                    simpleSelector = simpleSelector3;
                                    if (simpleSelector.pseudos == null) {
                                        simpleSelector.pseudos = new ArrayList();
                                    }
                                    simpleSelector.pseudos.add(obj2);
                                    str2 = str;
                                    c3 = c2;
                                    z2 = false;
                                    break;
                                case 2:
                                    c2 = c3;
                                    str = str2;
                                    PseudoClassAnPlusB pseudoClassAnPlusB2 = new PseudoClassAnPlusB(0, null, 1, false, false);
                                    selector.addedAttributeOrPseudo();
                                    obj2 = pseudoClassAnPlusB2;
                                    simpleSelector = simpleSelector3;
                                    if (simpleSelector.pseudos == null) {
                                        simpleSelector.pseudos = new ArrayList();
                                    }
                                    simpleSelector.pseudos.add(obj2);
                                    str2 = str;
                                    c3 = c2;
                                    z2 = false;
                                    break;
                                case 3:
                                    c2 = c3;
                                    str = null;
                                    PseudoClassOnlyChild pseudoClassOnlyChild = new PseudoClassOnlyChild(false, null);
                                    selector.addedAttributeOrPseudo();
                                    simpleSelector = simpleSelector3;
                                    obj2 = pseudoClassOnlyChild;
                                    if (simpleSelector.pseudos == null) {
                                        simpleSelector.pseudos = new ArrayList();
                                    }
                                    simpleSelector.pseudos.add(obj2);
                                    str2 = str;
                                    c3 = c2;
                                    z2 = false;
                                    break;
                                case 4:
                                    c2 = c3;
                                    PseudoClassAnPlusB pseudoClassAnPlusB3 = new PseudoClassAnPlusB(0, simpleSelector3.tag, 1, true, true);
                                    selector.addedAttributeOrPseudo();
                                    obj3 = pseudoClassAnPlusB3;
                                    r10 = simpleSelector3;
                                    str = null;
                                    simpleSelector = r10;
                                    obj2 = obj3;
                                    if (simpleSelector.pseudos == null) {
                                        simpleSelector.pseudos = new ArrayList();
                                    }
                                    simpleSelector.pseudos.add(obj2);
                                    str2 = str;
                                    c3 = c2;
                                    z2 = false;
                                    break;
                                case 5:
                                    c2 = c3;
                                    PseudoClassAnPlusB pseudoClassAnPlusB4 = new PseudoClassAnPlusB(0, simpleSelector3.tag, 1, false, true);
                                    selector.addedAttributeOrPseudo();
                                    obj3 = pseudoClassAnPlusB4;
                                    r10 = simpleSelector3;
                                    str = null;
                                    simpleSelector = r10;
                                    obj2 = obj3;
                                    if (simpleSelector.pseudos == null) {
                                        simpleSelector.pseudos = new ArrayList();
                                    }
                                    simpleSelector.pseudos.add(obj2);
                                    str2 = str;
                                    c3 = c2;
                                    z2 = false;
                                    break;
                                case 6:
                                    c2 = c3;
                                    i3 = 1;
                                    PseudoClassOnlyChild pseudoClassOnlyChild2 = new PseudoClassOnlyChild(true, simpleSelector3.tag);
                                    selector.addedAttributeOrPseudo();
                                    r10 = simpleSelector3;
                                    obj3 = pseudoClassOnlyChild2;
                                    str = null;
                                    simpleSelector = r10;
                                    obj2 = obj3;
                                    if (simpleSelector.pseudos == null) {
                                        simpleSelector.pseudos = new ArrayList();
                                    }
                                    simpleSelector.pseudos.add(obj2);
                                    str2 = str;
                                    c3 = c2;
                                    z2 = false;
                                    break;
                                case 7:
                                    boolean z3 = z2 ? 1 : 0;
                                    c2 = c3;
                                    PseudoClassRoot pseudoClassRoot = new PseudoClassRoot(z3 ? 1 : 0);
                                    selector.addedAttributeOrPseudo();
                                    r9 = simpleSelector3;
                                    obj4 = pseudoClassRoot;
                                    i3 = 1;
                                    r10 = r9;
                                    obj3 = obj4;
                                    str = null;
                                    simpleSelector = r10;
                                    obj2 = obj3;
                                    if (simpleSelector.pseudos == null) {
                                        simpleSelector.pseudos = new ArrayList();
                                    }
                                    simpleSelector.pseudos.add(obj2);
                                    str2 = str;
                                    c3 = c2;
                                    z2 = false;
                                    break;
                                case 8:
                                    c2 = c3;
                                    PseudoClassEmpty pseudoClassEmpty = new PseudoClassEmpty(0);
                                    selector.addedAttributeOrPseudo();
                                    r9 = simpleSelector3;
                                    obj4 = pseudoClassEmpty;
                                    i3 = 1;
                                    r10 = r9;
                                    obj3 = obj4;
                                    str = null;
                                    simpleSelector = r10;
                                    obj2 = obj3;
                                    if (simpleSelector.pseudos == null) {
                                        simpleSelector.pseudos = new ArrayList();
                                    }
                                    simpleSelector.pseudos.add(obj2);
                                    str2 = str;
                                    c3 = c2;
                                    z2 = false;
                                    break;
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                    ?? r22 = (pseudoClassIdentsFromString == PseudoClassIdents.nth_child || pseudoClassIdentsFromString == PseudoClassIdents.nth_of_type) ? i3 : z2 ? 1 : 0;
                                    ?? r23 = (pseudoClassIdentsFromString == PseudoClassIdents.nth_of_type || pseudoClassIdentsFromString == PseudoClassIdents.nth_last_of_type) ? i3 : z2 ? 1 : 0;
                                    if (empty()) {
                                        c2 = c3;
                                        r27 = simpleSelector3;
                                        anPlusB = null;
                                        r26 = r27;
                                    } else {
                                        int i5 = this.position;
                                        if (consume('(')) {
                                            skipWhitespace();
                                            if (consume("odd")) {
                                                anPlusB = new AnPlusB(2, i3);
                                            } else if (consume("even")) {
                                                anPlusB = new AnPlusB(2, z2 ? 1 : 0);
                                            } else {
                                                int i6 = (!consume(c3) && consume('-')) ? -1 : i3;
                                                int i7 = this.position;
                                                String str3 = this.input;
                                                int i8 = this.inputLength;
                                                IntegerParser integerParser2 = IntegerParser.parseInt(str3, i7, i8, z2);
                                                if (integerParser2 != null) {
                                                    this.position = integerParser2.pos;
                                                }
                                                if (consume('n') || consume('N')) {
                                                    if (integerParser2 == null) {
                                                        integerParser2 = new IntegerParser(1L, this.position);
                                                    }
                                                    skipWhitespace();
                                                    c2 = '+';
                                                    boolean zConsume = consume('+');
                                                    i2 = (zConsume || !(zConsume = consume('-'))) ? 1 : -1;
                                                    if (zConsume) {
                                                        skipWhitespace();
                                                        integerParser = IntegerParser.parseInt(str3, this.position, i8, false);
                                                        if (integerParser != null) {
                                                            this.position = integerParser.pos;
                                                            r24 = simpleSelector3;
                                                        } else {
                                                            this.position = i5;
                                                            r27 = simpleSelector3;
                                                        }
                                                    } else {
                                                        integerParser = null;
                                                        r24 = simpleSelector3;
                                                    }
                                                } else {
                                                    c2 = c3;
                                                    r24 = simpleSelector3;
                                                    i2 = i6;
                                                    integerParser = integerParser2;
                                                    i6 = 1;
                                                    integerParser2 = null;
                                                }
                                                anPlusB = new AnPlusB(integerParser2 == null ? 0 : ((int) integerParser2.value) * i6, integerParser == null ? 0 : ((int) integerParser.value) * i2);
                                                r25 = r24;
                                                skipWhitespace();
                                                r26 = r25;
                                                if (!consume(')')) {
                                                    this.position = i5;
                                                    r27 = r25;
                                                }
                                            }
                                            c2 = c3;
                                            r25 = simpleSelector3;
                                            skipWhitespace();
                                            r26 = r25;
                                            if (!consume(')')) {
                                                this.position = i5;
                                                r27 = r25;
                                            }
                                        } else {
                                            c2 = c3;
                                            r27 = simpleSelector3;
                                        }
                                        anPlusB = null;
                                        r26 = r27;
                                    }
                                    if (anPlusB == null) {
                                        throw new CSSParseException("Invalid or missing parameter section for pseudo class: ".concat(strNextIdentifier5));
                                    }
                                    ?? r11 = r26;
                                    PseudoClassAnPlusB pseudoClassAnPlusB5 = new PseudoClassAnPlusB(anPlusB.f3167a, r11.tag, anPlusB.f3168b, r22, r23);
                                    selector.addedAttributeOrPseudo();
                                    obj4 = pseudoClassAnPlusB5;
                                    r9 = r11;
                                    i3 = 1;
                                    r10 = r9;
                                    obj3 = obj4;
                                    str = null;
                                    simpleSelector = r10;
                                    obj2 = obj3;
                                    if (simpleSelector.pseudos == null) {
                                        simpleSelector.pseudos = new ArrayList();
                                    }
                                    simpleSelector.pseudos.add(obj2);
                                    str2 = str;
                                    c3 = c2;
                                    z2 = false;
                                    break;
                                    break;
                                case 13:
                                    if (empty()) {
                                        arrayListNextSelectorGroup = str2;
                                    } else {
                                        int i9 = this.position;
                                        if (consume('(')) {
                                            skipWhitespace();
                                            arrayListNextSelectorGroup = nextSelectorGroup();
                                            if (arrayListNextSelectorGroup != null && consume(')')) {
                                                Iterator it = arrayListNextSelectorGroup.iterator();
                                                while (it.hasNext() && (arrayList2 = ((Selector) it.next()).simpleSelectors) != null) {
                                                    Iterator it2 = arrayList2.iterator();
                                                    while (true) {
                                                        if (it2.hasNext() && (arrayList3 = ((SimpleSelector) it2.next()).pseudos) != null) {
                                                            Iterator it3 = arrayList3.iterator();
                                                            while (true) {
                                                                if (it3.hasNext()) {
                                                                    if (((PseudoClass) it3.next()) instanceof PseudoClassNot) {
                                                                        arrayListNextSelectorGroup = null;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                this.position = i9;
                                                arrayListNextSelectorGroup = str2;
                                            }
                                        } else {
                                            arrayListNextSelectorGroup = str2;
                                        }
                                    }
                                    if (arrayListNextSelectorGroup == null) {
                                        throw new CSSParseException("Invalid or missing parameter section for pseudo class: ".concat(strNextIdentifier5));
                                    }
                                    PseudoClassNot pseudoClassNot = new PseudoClassNot();
                                    pseudoClassNot.selectorGroup = arrayListNextSelectorGroup;
                                    Iterator it4 = arrayListNextSelectorGroup.iterator();
                                    int i10 = Integer.MIN_VALUE;
                                    while (it4.hasNext()) {
                                        int i11 = ((Selector) it4.next()).specificity;
                                        if (i11 > i10) {
                                            i10 = i11;
                                        }
                                    }
                                    selector.specificity = i10;
                                    c2 = c3;
                                    r10 = simpleSelector3;
                                    obj3 = pseudoClassNot;
                                    str = null;
                                    simpleSelector = r10;
                                    obj2 = obj3;
                                    if (simpleSelector.pseudos == null) {
                                        simpleSelector.pseudos = new ArrayList();
                                    }
                                    simpleSelector.pseudos.add(obj2);
                                    str2 = str;
                                    c3 = c2;
                                    z2 = false;
                                    break;
                                    break;
                                case 14:
                                    PseudoClassTarget pseudoClassTarget = new PseudoClassTarget(z2 ? 1 : 0);
                                    selector.addedAttributeOrPseudo();
                                    obj5 = pseudoClassTarget;
                                    c2 = c3;
                                    str = str2;
                                    simpleSelector = simpleSelector3;
                                    obj2 = obj5;
                                    if (simpleSelector.pseudos == null) {
                                        simpleSelector.pseudos = new ArrayList();
                                    }
                                    simpleSelector.pseudos.add(obj2);
                                    str2 = str;
                                    c3 = c2;
                                    z2 = false;
                                    break;
                                case 15:
                                    if (!empty()) {
                                        int i12 = this.position;
                                        if (consume('(')) {
                                            skipWhitespace();
                                            ?? arrayList6 = str2;
                                            while (true) {
                                                String strNextIdentifier6 = nextIdentifier();
                                                arrayList6 = arrayList6;
                                                if (strNextIdentifier6 == null) {
                                                    this.position = i12;
                                                } else {
                                                    if (arrayList6 == 0) {
                                                        arrayList6 = new ArrayList();
                                                    }
                                                    arrayList6.add(strNextIdentifier6);
                                                    skipWhitespace();
                                                    if (!skipCommaWhitespace()) {
                                                        if (!consume(')')) {
                                                            this.position = i12;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    PseudoClassNotSupported pseudoClassNotSupported = new PseudoClassNotSupported(strNextIdentifier5);
                                    selector.addedAttributeOrPseudo();
                                    obj5 = pseudoClassNotSupported;
                                    c2 = c3;
                                    str = str2;
                                    simpleSelector = simpleSelector3;
                                    obj2 = obj5;
                                    if (simpleSelector.pseudos == null) {
                                        simpleSelector.pseudos = new ArrayList();
                                    }
                                    simpleSelector.pseudos.add(obj2);
                                    str2 = str;
                                    c3 = c2;
                                    z2 = false;
                                    break;
                                case 16:
                                case 17:
                                case 18:
                                case 19:
                                case 20:
                                case 21:
                                case 22:
                                case 23:
                                case 24:
                                    PseudoClassNotSupported pseudoClassNotSupported2 = new PseudoClassNotSupported(strNextIdentifier5);
                                    selector.addedAttributeOrPseudo();
                                    obj5 = pseudoClassNotSupported2;
                                    c2 = c3;
                                    str = str2;
                                    simpleSelector = simpleSelector3;
                                    obj2 = obj5;
                                    if (simpleSelector.pseudos == null) {
                                        simpleSelector.pseudos = new ArrayList();
                                    }
                                    simpleSelector.pseudos.add(obj2);
                                    str2 = str;
                                    c3 = c2;
                                    z2 = false;
                                    break;
                                default:
                                    throw new CSSParseException("Unsupported pseudo class: ".concat(strNextIdentifier5));
                            }
                        } else {
                            str2 = str2;
                            if (simpleSelector != 0) {
                                this.position = i4;
                                arrayList = selector.simpleSelectors;
                                if (arrayList != null && !arrayList.isEmpty()) {
                                    arrayList4.add(selector);
                                }
                                return arrayList4;
                            }
                            if (selector.simpleSelectors == null) {
                                selector.simpleSelectors = new ArrayList();
                            }
                            selector.simpleSelectors.add(simpleSelector);
                            if (skipCommaWhitespace()) {
                                arrayList4.add(selector);
                                selector = new Selector(0);
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                        }
                    }
                }
                str2 = str2;
                if (simpleSelector != 0) {
                    this.position = i4;
                    arrayList = selector.simpleSelectors;
                    if (arrayList != null) {
                        arrayList4.add(selector);
                    }
                    return arrayList4;
                }
                if (selector.simpleSelectors == null) {
                    selector.simpleSelectors = new ArrayList();
                }
                selector.simpleSelectors.add(simpleSelector);
                if (skipCommaWhitespace()) {
                    z2 = false;
                } else {
                    arrayList4.add(selector);
                    selector = new Selector(0);
                    z2 = false;
                }
            }
            arrayList = selector.simpleSelectors;
            if (arrayList != null) {
                arrayList4.add(selector);
            }
            return arrayList4;
        }
    }

    public enum Combinator {
        DESCENDANT,
        CHILD,
        FOLLOWS
    }

    public enum MediaType {
        all,
        aural,
        braille,
        embossed,
        handheld,
        print,
        projection,
        screen,
        speech,
        tty,
        tv
    }

    public interface PseudoClass {
        boolean matches(RuleMatchContext ruleMatchContext, SVG.SvgElementBase svgElementBase);
    }

    public static class PseudoClassAnPlusB implements PseudoClass {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3170b;
        public final boolean isFromStart;
        public final boolean isOfType;
        public final String nodeName;

        public PseudoClassAnPlusB(int i2, String str, int i3, boolean z2, boolean z3) {
            this.f3169a = i2;
            this.f3170b = i3;
            this.isFromStart = z2;
            this.isOfType = z3;
            this.nodeName = str;
        }

        /* JADX WARN: Code duplicated, block: B:33:0x0064 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x0065 A[RETURN] */
        @Override // com.caverock.androidsvg.CSSParser.PseudoClass
        public final boolean matches(RuleMatchContext ruleMatchContext, SVG.SvgElementBase svgElementBase) {
            int i2;
            int i3;
            boolean z2 = this.isOfType;
            String nodeName = this.nodeName;
            if (z2 && nodeName == null) {
                nodeName = svgElementBase.getNodeName();
            }
            SVG.SvgContainer svgContainer = svgElementBase.parent;
            if (svgContainer != null) {
                Iterator<SVG.SvgObject> it = svgContainer.getChildren().iterator();
                i2 = 0;
                i3 = 0;
                while (it.hasNext()) {
                    SVG.SvgElementBase svgElementBase2 = (SVG.SvgElementBase) it.next();
                    if (svgElementBase2 == svgElementBase) {
                        i2 = i3;
                    }
                    if (nodeName == null || svgElementBase2.getNodeName().equals(nodeName)) {
                        i3++;
                    }
                }
            } else {
                i2 = 0;
                i3 = 1;
            }
            int i4 = this.isFromStart ? i2 + 1 : i3 - i2;
            int i5 = this.f3169a;
            int i6 = this.f3170b;
            if (i5 == 0) {
                if (i4 == i6) {
                    return true;
                }
                return false;
            }
            int i7 = i4 - i6;
            if (i7 % i5 == 0 && (Integer.signum(i7) == 0 || Integer.signum(i7) == Integer.signum(i5))) {
                return true;
            }
            return false;
        }

        public final String toString() {
            String str = this.isFromStart ? "" : "last-";
            boolean z2 = this.isOfType;
            int i2 = this.f3170b;
            int i3 = this.f3169a;
            return z2 ? String.format("nth-%schild(%dn%+d of type <%s>)", str, Integer.valueOf(i3), Integer.valueOf(i2), this.nodeName) : String.format("nth-%schild(%dn%+d)", str, Integer.valueOf(i3), Integer.valueOf(i2));
        }
    }

    public static class PseudoClassEmpty implements PseudoClass {
        private PseudoClassEmpty() {
        }

        public /* synthetic */ PseudoClassEmpty(int i2) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.caverock.androidsvg.CSSParser.PseudoClass
        public final boolean matches(RuleMatchContext ruleMatchContext, SVG.SvgElementBase svgElementBase) {
            return !(svgElementBase instanceof SVG.SvgContainer) || ((SVG.SvgContainer) svgElementBase).getChildren().size() == 0;
        }

        public final String toString() {
            return "empty";
        }
    }

    public enum PseudoClassIdents {
        target,
        root,
        nth_child,
        nth_last_child,
        nth_of_type,
        nth_last_of_type,
        first_child,
        last_child,
        first_of_type,
        last_of_type,
        only_child,
        only_of_type,
        empty,
        not,
        lang,
        link,
        visited,
        hover,
        active,
        focus,
        enabled,
        disabled,
        checked,
        indeterminate,
        UNSUPPORTED;

        private static final Map<String, PseudoClassIdents> cache = new HashMap();

        static {
            for (PseudoClassIdents pseudoClassIdents : values()) {
                if (pseudoClassIdents != UNSUPPORTED) {
                    cache.put(pseudoClassIdents.name().replace('_', '-'), pseudoClassIdents);
                }
            }
        }

        public static PseudoClassIdents fromString(String str) {
            PseudoClassIdents pseudoClassIdents = cache.get(str);
            return pseudoClassIdents != null ? pseudoClassIdents : UNSUPPORTED;
        }
    }

    public static class PseudoClassNot implements PseudoClass {
        public List<Selector> selectorGroup;

        @Override // com.caverock.androidsvg.CSSParser.PseudoClass
        public final boolean matches(RuleMatchContext ruleMatchContext, SVG.SvgElementBase svgElementBase) {
            Iterator<Selector> it = this.selectorGroup.iterator();
            while (it.hasNext()) {
                if (CSSParser.ruleMatch(ruleMatchContext, it.next(), svgElementBase)) {
                    return false;
                }
            }
            return true;
        }

        public final String toString() {
            return D$$ExternalSyntheticOutline0.m(new StringBuilder("not("), this.selectorGroup, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public static class PseudoClassNotSupported implements PseudoClass {
        public final String clazz;

        public PseudoClassNotSupported(String str) {
            this.clazz = str;
        }

        @Override // com.caverock.androidsvg.CSSParser.PseudoClass
        public final boolean matches(RuleMatchContext ruleMatchContext, SVG.SvgElementBase svgElementBase) {
            return false;
        }

        public final String toString() {
            return this.clazz;
        }
    }

    public static class PseudoClassOnlyChild implements PseudoClass {
        public final boolean isOfType;
        public final String nodeName;

        public PseudoClassOnlyChild(boolean z2, String str) {
            this.isOfType = z2;
            this.nodeName = str;
        }

        @Override // com.caverock.androidsvg.CSSParser.PseudoClass
        public final boolean matches(RuleMatchContext ruleMatchContext, SVG.SvgElementBase svgElementBase) {
            int i2;
            boolean z2 = this.isOfType;
            String nodeName = this.nodeName;
            if (z2 && nodeName == null) {
                nodeName = svgElementBase.getNodeName();
            }
            SVG.SvgContainer svgContainer = svgElementBase.parent;
            if (svgContainer != null) {
                Iterator<SVG.SvgObject> it = svgContainer.getChildren().iterator();
                i2 = 0;
                while (it.hasNext()) {
                    SVG.SvgElementBase svgElementBase2 = (SVG.SvgElementBase) it.next();
                    if (nodeName == null || svgElementBase2.getNodeName().equals(nodeName)) {
                        i2++;
                    }
                }
            } else {
                i2 = 1;
            }
            return i2 == 1;
        }

        public final String toString() {
            return this.isOfType ? GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("only-of-type <", this.nodeName, ">") : "only-child";
        }
    }

    public static class PseudoClassRoot implements PseudoClass {
        private PseudoClassRoot() {
        }

        public /* synthetic */ PseudoClassRoot(int i2) {
            this();
        }

        @Override // com.caverock.androidsvg.CSSParser.PseudoClass
        public final boolean matches(RuleMatchContext ruleMatchContext, SVG.SvgElementBase svgElementBase) {
            return svgElementBase.parent == null;
        }

        public final String toString() {
            return "root";
        }
    }

    public static class PseudoClassTarget implements PseudoClass {
        private PseudoClassTarget() {
        }

        public /* synthetic */ PseudoClassTarget(int i2) {
            this();
        }

        @Override // com.caverock.androidsvg.CSSParser.PseudoClass
        public final boolean matches(RuleMatchContext ruleMatchContext, SVG.SvgElementBase svgElementBase) {
            return ruleMatchContext != null && svgElementBase == null;
        }

        public final String toString() {
            return TypedValues.AttributesType.S_TARGET;
        }
    }

    public static class Rule {
        public Selector selector;
        public Source source;
        public SVG.Style style;

        public final String toString() {
            return String.valueOf(this.selector) + " {...} (src=" + this.source + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public static class RuleMatchContext {
        public final String toString() {
            return "";
        }
    }

    public static class Ruleset {
        public ArrayList rules = null;

        public final void add(Rule rule) {
            if (this.rules == null) {
                this.rules = new ArrayList();
            }
            for (int i2 = 0; i2 < this.rules.size(); i2++) {
                if (((Rule) this.rules.get(i2)).selector.specificity > rule.selector.specificity) {
                    this.rules.add(i2, rule);
                    return;
                }
            }
            this.rules.add(rule);
        }

        public final void addAll(Ruleset ruleset) {
            if (ruleset.rules == null) {
                return;
            }
            if (this.rules == null) {
                this.rules = new ArrayList(ruleset.rules.size());
            }
            Iterator it = ruleset.rules.iterator();
            while (it.hasNext()) {
                add((Rule) it.next());
            }
        }

        public final String toString() {
            if (this.rules == null) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            Iterator it = this.rules.iterator();
            while (it.hasNext()) {
                sb.append(((Rule) it.next()).toString());
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    public static class Selector {
        public ArrayList simpleSelectors;
        public int specificity;

        private Selector() {
            this.simpleSelectors = null;
            this.specificity = 0;
        }

        public /* synthetic */ Selector(int i2) {
            this();
        }

        public final void addedAttributeOrPseudo() {
            this.specificity += 1000;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            Iterator it = this.simpleSelectors.iterator();
            while (it.hasNext()) {
                sb.append((SimpleSelector) it.next());
                sb.append(' ');
            }
            sb.append(AbstractJsonLexerKt.BEGIN_LIST);
            return SieveCache$$ExternalSyntheticOutline0.m(sb, this.specificity, AbstractJsonLexerKt.END_LIST);
        }
    }

    public static class SimpleSelector {
        public final Combinator combinator;
        public final String tag;
        public ArrayList attribs = null;
        public ArrayList pseudos = null;

        public SimpleSelector(Combinator combinator, String str) {
            this.combinator = null;
            this.tag = null;
            this.combinator = combinator == null ? Combinator.DESCENDANT : combinator;
            this.tag = str;
        }

        public final void addAttrib(String str, AttribOp attribOp, String str2) {
            if (this.attribs == null) {
                this.attribs = new ArrayList();
            }
            this.attribs.add(new Attrib(str, attribOp, str2));
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            Combinator combinator = Combinator.CHILD;
            Combinator combinator2 = this.combinator;
            if (combinator2 == combinator) {
                sb.append("> ");
            } else if (combinator2 == Combinator.FOLLOWS) {
                sb.append("+ ");
            }
            String str = this.tag;
            if (str == null) {
                str = "*";
            }
            sb.append(str);
            ArrayList<Attrib> arrayList = this.attribs;
            if (arrayList != null) {
                for (Attrib attrib : arrayList) {
                    sb.append(AbstractJsonLexerKt.BEGIN_LIST);
                    String str2 = attrib.name;
                    String str3 = attrib.value;
                    sb.append(str2);
                    int i2 = AnonymousClass1.$SwitchMap$com$caverock$androidsvg$CSSParser$AttribOp[attrib.operation.ordinal()];
                    if (i2 == 1) {
                        sb.append('=');
                        sb.append(str3);
                    } else if (i2 == 2) {
                        sb.append("~=");
                        sb.append(str3);
                    } else if (i2 == 3) {
                        sb.append("|=");
                        sb.append(str3);
                    }
                    sb.append(AbstractJsonLexerKt.END_LIST);
                }
            }
            ArrayList<PseudoClass> arrayList2 = this.pseudos;
            if (arrayList2 != null) {
                for (PseudoClass pseudoClass : arrayList2) {
                    sb.append(AbstractJsonLexerKt.COLON);
                    sb.append(pseudoClass);
                }
            }
            return sb.toString();
        }
    }

    public enum Source {
        Document,
        RenderOptions
    }

    public CSSParser() {
        this(MediaType.screen, Source.Document);
    }

    public CSSParser(MediaType mediaType, Source source) {
        this.inMediaRule = false;
        this.deviceMediaType = mediaType;
        this.source = source;
    }

    private static int getChildPosition(List<SVG.SvgContainer> list, int i2, SVG.SvgElementBase svgElementBase) {
        int i3 = 0;
        if (i2 < 0) {
            return 0;
        }
        SVG.SvgContainer svgContainer = list.get(i2);
        SVG.SvgContainer svgContainer2 = svgElementBase.parent;
        if (svgContainer != svgContainer2) {
            return -1;
        }
        Iterator<SVG.SvgObject> it = svgContainer2.getChildren().iterator();
        while (it.hasNext()) {
            if (it.next() == svgElementBase) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    public static boolean mediaMatches(String str, MediaType mediaType) {
        CSSTextScanner cSSTextScanner = new CSSTextScanner(str);
        cSSTextScanner.skipWhitespace();
        return mediaMatches(parseMediaList(cSSTextScanner), mediaType);
    }

    private static boolean mediaMatches(List<MediaType> list, MediaType mediaType) {
        for (MediaType mediaType2 : list) {
            if (mediaType2 == MediaType.all || mediaType2 == mediaType) {
                return true;
            }
        }
        return false;
    }

    public static List<String> parseClassAttribute(String str) {
        CSSTextScanner cSSTextScanner = new CSSTextScanner(str);
        ArrayList arrayList = null;
        while (!cSSTextScanner.empty()) {
            String strNextToken = cSSTextScanner.nextToken();
            if (strNextToken != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(strNextToken);
                cSSTextScanner.skipWhitespace();
            }
        }
        return arrayList;
    }

    private static List<MediaType> parseMediaList(CSSTextScanner cSSTextScanner) {
        ArrayList arrayList = new ArrayList();
        while (!cSSTextScanner.empty()) {
            String str = cSSTextScanner.input;
            String strSubstring = null;
            if (!cSSTextScanner.empty()) {
                int i2 = cSSTextScanner.position;
                char cCharAt = str.charAt(i2);
                if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
                    cSSTextScanner.position = i2;
                } else {
                    int iAdvanceChar = cSSTextScanner.advanceChar();
                    while (true) {
                        if ((iAdvanceChar < 65 || iAdvanceChar > 90) && (iAdvanceChar < 97 || iAdvanceChar > 122)) {
                            break;
                        }
                        iAdvanceChar = cSSTextScanner.advanceChar();
                    }
                    strSubstring = str.substring(i2, cSSTextScanner.position);
                }
            }
            if (strSubstring == null) {
                break;
            }
            try {
                arrayList.add(MediaType.valueOf(strSubstring));
            } catch (IllegalArgumentException unused) {
            }
            if (!cSSTextScanner.skipCommaWhitespace()) {
                break;
            }
        }
        return arrayList;
    }

    private static boolean ruleMatch(RuleMatchContext ruleMatchContext, Selector selector, int i2, List<SVG.SvgContainer> list, int i3, SVG.SvgElementBase svgElementBase) {
        SimpleSelector simpleSelector = (SimpleSelector) selector.simpleSelectors.get(i2);
        if (!selectorMatch(ruleMatchContext, simpleSelector, list, i3, svgElementBase)) {
            return false;
        }
        Combinator combinator = simpleSelector.combinator;
        if (combinator == Combinator.DESCENDANT) {
            if (i2 != 0) {
                while (i3 >= 0) {
                    if (!ruleMatchOnAncestors(ruleMatchContext, selector, i2 - 1, list, i3)) {
                        i3--;
                    }
                }
                return false;
            }
            return true;
        }
        if (combinator == Combinator.CHILD) {
            return ruleMatchOnAncestors(ruleMatchContext, selector, i2 - 1, list, i3);
        }
        int childPosition = getChildPosition(list, i3, svgElementBase);
        if (childPosition <= 0) {
            return false;
        }
        return ruleMatch(ruleMatchContext, selector, i2 - 1, list, i3, (SVG.SvgElementBase) svgElementBase.parent.getChildren().get(childPosition - 1));
    }

    public static boolean ruleMatch(RuleMatchContext ruleMatchContext, Selector selector, SVG.SvgElementBase svgElementBase) {
        ArrayList arrayList = new ArrayList();
        Object obj = svgElementBase.parent;
        while (true) {
            if (obj == null) {
                break;
            }
            arrayList.add(0, obj);
            obj = ((SVG.SvgObject) obj).parent;
        }
        int size = arrayList.size() - 1;
        ArrayList arrayList2 = selector.simpleSelectors;
        if ((arrayList2 == null ? 0 : arrayList2.size()) == 1) {
            return selectorMatch(ruleMatchContext, (SimpleSelector) selector.simpleSelectors.get(0), arrayList, size, svgElementBase);
        }
        ArrayList arrayList3 = selector.simpleSelectors;
        return ruleMatch(ruleMatchContext, selector, (arrayList3 != null ? arrayList3.size() : 0) - 1, arrayList, size, svgElementBase);
    }

    private static boolean ruleMatchOnAncestors(RuleMatchContext ruleMatchContext, Selector selector, int i2, List<SVG.SvgContainer> list, int i3) {
        SimpleSelector simpleSelector = (SimpleSelector) selector.simpleSelectors.get(i2);
        SVG.SvgElementBase svgElementBase = (SVG.SvgElementBase) list.get(i3);
        if (!selectorMatch(ruleMatchContext, simpleSelector, list, i3, svgElementBase)) {
            return false;
        }
        Combinator combinator = simpleSelector.combinator;
        if (combinator == Combinator.DESCENDANT) {
            if (i2 != 0) {
                while (i3 > 0) {
                    i3--;
                    if (ruleMatchOnAncestors(ruleMatchContext, selector, i2 - 1, list, i3)) {
                    }
                }
                return false;
            }
            return true;
        }
        if (combinator == Combinator.CHILD) {
            return ruleMatchOnAncestors(ruleMatchContext, selector, i2 - 1, list, i3 - 1);
        }
        int childPosition = getChildPosition(list, i3, svgElementBase);
        if (childPosition <= 0) {
            return false;
        }
        return ruleMatch(ruleMatchContext, selector, i2 - 1, list, i3, (SVG.SvgElementBase) svgElementBase.parent.getChildren().get(childPosition - 1));
    }

    private static boolean selectorMatch(RuleMatchContext ruleMatchContext, SimpleSelector simpleSelector, List<SVG.SvgContainer> list, int i2, SVG.SvgElementBase svgElementBase) {
        List<String> list2;
        String str = simpleSelector.tag;
        if (str != null && !str.equals(svgElementBase.getNodeName().toLowerCase(Locale.US))) {
            return false;
        }
        ArrayList<Attrib> arrayList = simpleSelector.attribs;
        if (arrayList != null) {
            for (Attrib attrib : arrayList) {
                String str2 = attrib.name;
                String str3 = attrib.value;
                if (str2.equals("id")) {
                    if (!str3.equals(svgElementBase.id)) {
                        return false;
                    }
                } else if (!str2.equals("class") || (list2 = svgElementBase.classNames) == null || !list2.contains(str3)) {
                    return false;
                }
            }
        }
        ArrayList arrayList2 = simpleSelector.pseudos;
        if (arrayList2 == null) {
            return true;
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (!((PseudoClass) it.next()).matches(ruleMatchContext, svgElementBase)) {
                return false;
            }
        }
        return true;
    }

    private static void warn(String str, Object... objArr) {
        Log.w(TAG, String.format(str, objArr));
    }

    public final void parseAtRule(Ruleset ruleset, CSSTextScanner cSSTextScanner) throws CSSParseException {
        int iIntValue;
        char cCharAt;
        int iHexChar;
        String strNextIdentifier = cSSTextScanner.nextIdentifier();
        cSSTextScanner.skipWhitespace();
        if (strNextIdentifier == null) {
            throw new CSSParseException("Invalid '@' rule");
        }
        boolean z2 = this.inMediaRule;
        int i2 = 0;
        MediaType mediaType = this.deviceMediaType;
        if (!z2 && strNextIdentifier.equals(SVGParser.XML_STYLESHEET_ATTR_MEDIA)) {
            List<MediaType> mediaList = parseMediaList(cSSTextScanner);
            if (!cSSTextScanner.consume(AbstractJsonLexerKt.BEGIN_OBJ)) {
                throw new CSSParseException("Invalid @media rule: missing rule set");
            }
            cSSTextScanner.skipWhitespace();
            if (mediaMatches(mediaList, mediaType)) {
                this.inMediaRule = true;
                ruleset.addAll(parseRuleset(cSSTextScanner));
                this.inMediaRule = false;
            } else {
                parseRuleset(cSSTextScanner);
            }
            if (!cSSTextScanner.empty() && !cSSTextScanner.consume(AbstractJsonLexerKt.END_OBJ)) {
                throw new CSSParseException("Invalid @media rule: expected '}' at end of rule set");
            }
        } else if (this.inMediaRule || !strNextIdentifier.equals("import")) {
            warn("Ignoring @%s rule", strNextIdentifier);
            while (!cSSTextScanner.empty() && ((iIntValue = cSSTextScanner.nextChar().intValue()) != 59 || i2 != 0)) {
                if (iIntValue != 123) {
                    if (iIntValue == 125 && i2 > 0 && (i2 = i2 - 1) == 0) {
                        break;
                    }
                } else {
                    i2++;
                }
            }
        } else {
            String strNextCSSString = null;
            if (!cSSTextScanner.empty()) {
                int i3 = cSSTextScanner.position;
                if (cSSTextScanner.consume("url(")) {
                    cSSTextScanner.skipWhitespace();
                    String strNextCSSString2 = cSSTextScanner.nextCSSString();
                    if (strNextCSSString2 == null) {
                        String str = cSSTextScanner.input;
                        StringBuilder sb = new StringBuilder();
                        while (!cSSTextScanner.empty() && (cCharAt = str.charAt(cSSTextScanner.position)) != '\'' && cCharAt != '\"' && cCharAt != '(' && cCharAt != ')' && !SVGParser.TextScanner.isWhitespace(cCharAt) && !Character.isISOControl((int) cCharAt)) {
                            cSSTextScanner.position++;
                            if (cCharAt == '\\') {
                                if (!cSSTextScanner.empty()) {
                                    int i4 = cSSTextScanner.position;
                                    cSSTextScanner.position = i4 + 1;
                                    cCharAt = str.charAt(i4);
                                    if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\f') {
                                        int iHexChar2 = CSSTextScanner.hexChar(cCharAt);
                                        if (iHexChar2 != -1) {
                                            for (int i5 = 1; i5 <= 5 && !cSSTextScanner.empty() && (iHexChar = CSSTextScanner.hexChar(str.charAt(cSSTextScanner.position))) != -1; i5++) {
                                                cSSTextScanner.position++;
                                                iHexChar2 = (iHexChar2 * 16) + iHexChar;
                                            }
                                            sb.append((char) iHexChar2);
                                        }
                                    }
                                }
                            }
                            sb.append(cCharAt);
                        }
                        strNextCSSString2 = sb.length() == 0 ? null : sb.toString();
                    }
                    if (strNextCSSString2 == null) {
                        cSSTextScanner.position = i3;
                    } else {
                        cSSTextScanner.skipWhitespace();
                        if (cSSTextScanner.empty() || cSSTextScanner.consume(CrashDetailKeys.CLOSED_PARENTHESIS)) {
                            strNextCSSString = strNextCSSString2;
                        } else {
                            cSSTextScanner.position = i3;
                        }
                    }
                }
            }
            if (strNextCSSString == null) {
                strNextCSSString = cSSTextScanner.nextCSSString();
            }
            if (strNextCSSString == null) {
                throw new CSSParseException("Invalid @import rule: expected string or url()");
            }
            cSSTextScanner.skipWhitespace();
            List<MediaType> mediaList2 = parseMediaList(cSSTextScanner);
            if (!cSSTextScanner.empty() && !cSSTextScanner.consume(';')) {
                throw new CSSParseException("Invalid @media rule: expected '}' at end of rule set");
            }
            if (SVG.getFileResolver() != null && mediaMatches(mediaList2, mediaType)) {
                SVG.getFileResolver().getClass();
                return;
            }
        }
        cSSTextScanner.skipWhitespace();
    }

    public final boolean parseRule(Ruleset ruleset, CSSTextScanner cSSTextScanner) throws CSSParseException {
        List<Selector> listNextSelectorGroup = cSSTextScanner.nextSelectorGroup();
        if (listNextSelectorGroup == null || listNextSelectorGroup.isEmpty()) {
            return false;
        }
        if (!cSSTextScanner.consume(AbstractJsonLexerKt.BEGIN_OBJ)) {
            throw new CSSParseException("Malformed rule block: expected '{'");
        }
        cSSTextScanner.skipWhitespace();
        SVG.Style style = new SVG.Style();
        do {
            String strNextIdentifier = cSSTextScanner.nextIdentifier();
            cSSTextScanner.skipWhitespace();
            if (!cSSTextScanner.consume(AbstractJsonLexerKt.COLON)) {
                throw new CSSParseException("Expected ':'");
            }
            cSSTextScanner.skipWhitespace();
            String str = cSSTextScanner.input;
            String strSubstring = null;
            if (!cSSTextScanner.empty()) {
                int i2 = cSSTextScanner.position;
                int iCharAt = str.charAt(i2);
                int i3 = i2;
                while (iCharAt != -1 && iCharAt != 59 && iCharAt != 125 && iCharAt != 33 && iCharAt != 10 && iCharAt != 13) {
                    if (!SVGParser.TextScanner.isWhitespace(iCharAt)) {
                        i3 = cSSTextScanner.position + 1;
                    }
                    iCharAt = cSSTextScanner.advanceChar();
                }
                if (cSSTextScanner.position > i2) {
                    strSubstring = str.substring(i2, i3);
                } else {
                    cSSTextScanner.position = i2;
                }
            }
            if (strSubstring == null) {
                throw new CSSParseException("Expected property value");
            }
            cSSTextScanner.skipWhitespace();
            if (cSSTextScanner.consume('!')) {
                cSSTextScanner.skipWhitespace();
                if (!cSSTextScanner.consume("important")) {
                    throw new CSSParseException("Malformed rule set: found unexpected '!'");
                }
                cSSTextScanner.skipWhitespace();
            }
            cSSTextScanner.consume(';');
            SVGParser.processStyleProperty(style, strNextIdentifier, strSubstring);
            cSSTextScanner.skipWhitespace();
            if (cSSTextScanner.empty()) {
                break;
            }
        } while (!cSSTextScanner.consume(AbstractJsonLexerKt.END_OBJ));
        cSSTextScanner.skipWhitespace();
        for (Selector selector : listNextSelectorGroup) {
            Rule rule = new Rule();
            rule.selector = selector;
            rule.style = style;
            rule.source = this.source;
            ruleset.add(rule);
        }
        return true;
    }

    public final Ruleset parseRuleset(CSSTextScanner cSSTextScanner) {
        Ruleset ruleset = new Ruleset();
        while (!cSSTextScanner.empty()) {
            try {
                if (!cSSTextScanner.consume("<!--") && !cSSTextScanner.consume("-->")) {
                    if (!cSSTextScanner.consume('@')) {
                        if (!parseRule(ruleset, cSSTextScanner)) {
                            break;
                        }
                    } else {
                        parseAtRule(ruleset, cSSTextScanner);
                    }
                }
            } catch (CSSParseException e2) {
                Log.e(TAG, "CSS parser terminated early due to error: " + e2.getMessage());
                return ruleset;
            }
        }
        return ruleset;
    }
}

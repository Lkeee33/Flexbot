package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes13.dex */
public class CLParser {
    static boolean sDebug = false;
    private String mContent;
    private boolean mHasComment = false;
    private int mLineNumber;

    public enum TYPE {
        UNKNOWN,
        OBJECT,
        ARRAY,
        NUMBER,
        STRING,
        KEY,
        TOKEN
    }

    public CLParser(String str) {
        this.mContent = str;
    }

    private CLElement createElement(CLElement cLElement, int i2, TYPE type, boolean z2, char[] cArr) {
        CLElement cLElementAllocate;
        if (sDebug) {
            System.out.println("CREATE " + type + " at " + cArr[i2]);
        }
        switch (type.ordinal()) {
            case 1:
                cLElementAllocate = CLObject.allocate(cArr);
                i2++;
                break;
            case 2:
                cLElementAllocate = CLArray.allocate(cArr);
                i2++;
                break;
            case 3:
                cLElementAllocate = CLNumber.allocate(cArr);
                break;
            case 4:
                cLElementAllocate = CLString.allocate(cArr);
                break;
            case 5:
                cLElementAllocate = CLKey.allocate(cArr);
                break;
            case 6:
                cLElementAllocate = CLToken.allocate(cArr);
                break;
            default:
                cLElementAllocate = null;
                break;
        }
        if (cLElementAllocate == null) {
            return null;
        }
        cLElementAllocate.setLine(this.mLineNumber);
        if (z2) {
            cLElementAllocate.setStart(i2);
        }
        if (cLElement instanceof CLContainer) {
            cLElementAllocate.setContainer((CLContainer) cLElement);
        }
        return cLElementAllocate;
    }

    private CLElement getNextJsonElement(int i2, char c2, CLElement cLElement, char[] cArr) throws CLParsingException {
        if (c2 == '\t' || c2 == '\n' || c2 == '\r' || c2 == ' ') {
            return cLElement;
        }
        if (c2 == '\"' || c2 == '\'') {
            return cLElement instanceof CLObject ? createElement(cLElement, i2, TYPE.KEY, true, cArr) : createElement(cLElement, i2, TYPE.STRING, true, cArr);
        }
        if (c2 == '[') {
            return createElement(cLElement, i2, TYPE.ARRAY, true, cArr);
        }
        if (c2 != ']') {
            if (c2 == '{') {
                return createElement(cLElement, i2, TYPE.OBJECT, true, cArr);
            }
            if (c2 != '}') {
                switch (c2) {
                    case '+':
                    case '-':
                    case '.':
                    case '0':
                    case '1':
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                    case '6':
                    case '7':
                    case '8':
                    case '9':
                        return createElement(cLElement, i2, TYPE.NUMBER, true, cArr);
                    case ',':
                    case ':':
                        return cLElement;
                    case '/':
                        int i3 = i2 + 1;
                        if (i3 >= cArr.length || cArr[i3] != '/') {
                            return cLElement;
                        }
                        this.mHasComment = true;
                        return cLElement;
                    default:
                        if (!(cLElement instanceof CLContainer) || (cLElement instanceof CLObject)) {
                            return createElement(cLElement, i2, TYPE.KEY, true, cArr);
                        }
                        CLElement cLElementCreateElement = createElement(cLElement, i2, TYPE.TOKEN, true, cArr);
                        CLToken cLToken = (CLToken) cLElementCreateElement;
                        if (cLToken.validate(c2, i2)) {
                            return cLElementCreateElement;
                        }
                        throw new CLParsingException("incorrect token <" + c2 + "> at line " + this.mLineNumber, cLToken);
                }
            }
        }
        cLElement.setEnd(i2 - 1);
        CLElement container = cLElement.getContainer();
        container.setEnd(i2);
        return container;
    }

    public static CLObject parse(String str) throws CLParsingException {
        return new CLParser(str).parse();
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0050 A[EDGE_INSN: B:108:0x0050->B:24:0x0050 BREAK  A[LOOP:1: B:14:0x0036->B:89:0x014c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x014c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0062  */
    /* JADX WARN: Code duplicated, block: B:31:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0071  */
    /* JADX WARN: Code duplicated, block: B:34:0x0076  */
    /* JADX WARN: Code duplicated, block: B:36:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x007e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0085  */
    /* JADX WARN: Code duplicated, block: B:39:0x008a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0090  */
    /* JADX WARN: Code duplicated, block: B:43:0x0097  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00de  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00eb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x0121  */
    /* JADX WARN: Code duplicated, block: B:81:0x012c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0139  */
    public CLObject parse() throws CLParsingException {
        boolean z2;
        long j2;
        char c2;
        long j3;
        CLToken cLToken;
        long j4;
        char[] charArray = this.mContent.toCharArray();
        int length = charArray.length;
        int i2 = 1;
        this.mLineNumber = 1;
        boolean z3 = false;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                i3 = -1;
                break;
            }
            char c3 = charArray[i3];
            if (c3 == '{') {
                break;
            }
            if (c3 == '\n') {
                this.mLineNumber++;
            }
            i3++;
        }
        if (i3 == -1) {
            throw new CLParsingException("invalid json content", null);
        }
        CLObject cLObjectAllocate = CLObject.allocate(charArray);
        cLObjectAllocate.setLine(this.mLineNumber);
        cLObjectAllocate.setStart(i3);
        int i4 = i3 + 1;
        CLElement container = cLObjectAllocate;
        while (i4 < length) {
            char c4 = charArray[i4];
            if (c4 == '\n') {
                this.mLineNumber += i2;
            }
            if (this.mHasComment) {
                if (c4 == '\n') {
                    this.mHasComment = z3;
                    if (container == null) {
                        break;
                        break;
                    }
                    if (container.isDone()) {
                        container = getNextJsonElement(i4, c4, container, charArray);
                    } else if (container instanceof CLObject) {
                        if (c4 == '}') {
                            container.setEnd(i4 - 1);
                        } else {
                            container = getNextJsonElement(i4, c4, container, charArray);
                        }
                    } else if (container instanceof CLArray) {
                        z2 = container instanceof CLString;
                        if (z2) {
                            j4 = container.mStart;
                            if (charArray[(int) j4] == c4) {
                                container.setStart(j4 + 1);
                                container.setEnd(i4 - 1);
                            }
                        } else {
                            if (container instanceof CLToken) {
                                cLToken = (CLToken) container;
                                if (!cLToken.validate(c4, i4)) {
                                    throw new CLParsingException("parsing incorrect token " + cLToken.content() + " at line " + this.mLineNumber, cLToken);
                                }
                            }
                            if (container instanceof CLKey) {
                                j2 = container.mStart;
                                c2 = charArray[(int) j2];
                                if (c2 != '\'') {
                                    container.setStart(j2 + 1);
                                    container.setEnd(i4 - 1);
                                } else {
                                    container.setStart(j2 + 1);
                                    container.setEnd(i4 - 1);
                                }
                            } else {
                                j2 = container.mStart;
                                c2 = charArray[(int) j2];
                                if (c2 != '\'') {
                                    container.setStart(j2 + 1);
                                    container.setEnd(i4 - 1);
                                } else {
                                    container.setStart(j2 + 1);
                                    container.setEnd(i4 - 1);
                                }
                            }
                            if (!container.isDone()) {
                                j3 = i4 - 1;
                                container.setEnd(j3);
                                if (c4 != '}') {
                                    container = container.getContainer();
                                    container.setEnd(j3);
                                    if (container instanceof CLKey) {
                                        container = container.getContainer();
                                        container.setEnd(j3);
                                    }
                                } else {
                                    container = container.getContainer();
                                    container.setEnd(j3);
                                    if (container instanceof CLKey) {
                                        container = container.getContainer();
                                        container.setEnd(j3);
                                    }
                                }
                            }
                        }
                        if (!container.isDone()) {
                        }
                    } else if (c4 == ']') {
                        container.setEnd(i4 - 1);
                    } else {
                        container = getNextJsonElement(i4, c4, container, charArray);
                    }
                    i2 = i2;
                    if (!container.isDone()) {
                    }
                } else {
                    i2 = i2;
                }
            } else {
                if (container == null) {
                    break;
                }
                if (container.isDone()) {
                    container = getNextJsonElement(i4, c4, container, charArray);
                } else if (container instanceof CLObject) {
                    if (c4 == '}') {
                        container.setEnd(i4 - 1);
                    } else {
                        container = getNextJsonElement(i4, c4, container, charArray);
                    }
                } else if (container instanceof CLArray) {
                    z2 = container instanceof CLString;
                    if (z2) {
                        j4 = container.mStart;
                        if (charArray[(int) j4] == c4) {
                            container.setStart(j4 + 1);
                            container.setEnd(i4 - 1);
                        }
                    } else {
                        if (container instanceof CLToken) {
                            cLToken = (CLToken) container;
                            if (!cLToken.validate(c4, i4)) {
                                throw new CLParsingException("parsing incorrect token " + cLToken.content() + " at line " + this.mLineNumber, cLToken);
                            }
                        }
                        if ((container instanceof CLKey) || z2) {
                            j2 = container.mStart;
                            c2 = charArray[(int) j2];
                            if ((c2 != '\'' || c2 == '\"') && c2 == c4) {
                                container.setStart(j2 + 1);
                                container.setEnd(i4 - 1);
                            }
                        }
                        if (!container.isDone() && (c4 == '}' || c4 == ']' || c4 == ',' || c4 == ' ' || c4 == '\t' || c4 == '\r' || c4 == '\n' || c4 == ':')) {
                            j3 = i4 - 1;
                            container.setEnd(j3);
                            if (c4 != '}' || c4 == ']') {
                                container = container.getContainer();
                                container.setEnd(j3);
                                if (container instanceof CLKey) {
                                    container = container.getContainer();
                                    container.setEnd(j3);
                                }
                            }
                        }
                    }
                    if (!container.isDone() && (!(container instanceof CLKey) || ((CLKey) container).mElements.size() > 0)) {
                        container = container.getContainer();
                    }
                } else if (c4 == ']') {
                    container.setEnd(i4 - 1);
                } else {
                    container = getNextJsonElement(i4, c4, container, charArray);
                }
                i2 = i2;
                if (!container.isDone()) {
                }
            }
            i4++;
            i2 = i2;
            z3 = false;
        }
        while (container != null && !container.isDone()) {
            if (container instanceof CLString) {
                container.setStart(((int) container.mStart) + 1);
            }
            container.setEnd(length - 1);
            container = container.getContainer();
        }
        if (sDebug) {
            System.out.println("Root: " + cLObjectAllocate.toJSON());
        }
        return cLObjectAllocate;
    }
}

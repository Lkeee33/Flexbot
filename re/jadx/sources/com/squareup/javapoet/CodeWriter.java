package com.squareup.javapoet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Modifier;

/* JADX INFO: loaded from: classes19.dex */
public final class CodeWriter {
    private static final String NO_PACKAGE = new String();
    public final Set<String> alwaysQualify;
    public boolean comment;
    public final Multiset<String> currentTypeVariables;
    public final LinkedHashMap importableTypes;
    public final Map<String, ClassName> importedTypes;
    public final String indent;
    public int indentLevel;
    public boolean javadoc;
    public final LineWrapper out;
    public String packageName;
    public final LinkedHashSet referencedNames;
    public int statementLine;
    public final LinkedHashSet staticImportClassNames;
    public final Set<String> staticImports;
    public boolean trailingNewline;
    public final ArrayList typeSpecStack;

    public static final class Multiset<T> {
        public final LinkedHashMap map;

        private Multiset() {
            this.map = new LinkedHashMap();
        }

        public /* synthetic */ Multiset(int i2) {
            this();
        }
    }

    public CodeWriter(Appendable appendable, String str, Map<String, ClassName> map, Set<String> set, Set<String> set2) {
        this.javadoc = false;
        this.comment = false;
        this.packageName = NO_PACKAGE;
        this.typeSpecStack = new ArrayList();
        this.importableTypes = new LinkedHashMap();
        this.referencedNames = new LinkedHashSet();
        this.currentTypeVariables = new Multiset<>(0);
        this.statementLine = -1;
        this.out = new LineWrapper(str, appendable);
        this.indent = (String) Util.checkNotNull(str, "indent == null", new Object[0]);
        this.importedTypes = (Map) Util.checkNotNull(map, "importedTypes == null", new Object[0]);
        this.staticImports = (Set) Util.checkNotNull(set, "staticImports == null", new Object[0]);
        this.alwaysQualify = (Set) Util.checkNotNull(set2, "alwaysQualify == null", new Object[0]);
        this.staticImportClassNames = new LinkedHashSet();
        for (String str2 : set) {
            this.staticImportClassNames.add(str2.substring(0, str2.lastIndexOf(46)));
        }
    }

    public CodeWriter(Appendable appendable, String str, Set<String> set, Set<String> set2) {
        this(appendable, str, Collections.EMPTY_MAP, set, set2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CodeWriter(StringBuilder sb) {
        Set set = Collections.EMPTY_SET;
        this(sb, "  ", set, set);
    }

    private static String extractMemberName(String str) {
        Util.checkArgument(Character.isJavaIdentifierStart(str.charAt(0)), "not an identifier: %s", str);
        for (int i2 = 1; i2 <= str.length(); i2++) {
            if (!SourceVersion.isIdentifier(str.substring(0, i2))) {
                return str.substring(0, i2 - 1);
            }
        }
        return str;
    }

    public final CodeWriter emit(String str, Object... objArr) throws IOException {
        emit(CodeBlock.of(str, objArr), false);
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:117:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:119:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:120:0x01db  */
    /* JADX WARN: Code duplicated, block: B:122:0x01df  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    /* JADX WARN: Code duplicated, block: B:133:0x00f0 A[ADDED_TO_REGION, EDGE_INSN: B:133:0x00f0->B:67:0x00f0 BREAK  A[LOOP:1: B:4:0x000c->B:153:0x000c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x013f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x019c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x01b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x01bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x01ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x0196 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x000c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x003e  */
    /* JADX WARN: Code duplicated, block: B:165:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    /* JADX WARN: Code duplicated, block: B:170:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x006e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0070  */
    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    /* JADX WARN: Code duplicated, block: B:36:0x007b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:40:0x0086  */
    /* JADX WARN: Code duplicated, block: B:43:0x008f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0091  */
    /* JADX WARN: Code duplicated, block: B:47:0x009a  */
    /* JADX WARN: Code duplicated, block: B:48:0x009c  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:6:0x0016  */
    /* JADX WARN: Code duplicated, block: B:73:0x0103  */
    /* JADX WARN: Code duplicated, block: B:76:0x010f  */
    /* JADX WARN: Code duplicated, block: B:81:0x011b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0134  */
    /* JADX WARN: Code duplicated, block: B:8:0x0029  */
    /* JADX WARN: Code duplicated, block: B:92:0x0146  */
    /* JADX WARN: Code duplicated, block: B:96:0x0162  */
    /* JADX WARN: Code duplicated, block: B:9:0x002c  */
    /* JADX WARN: Failed to find 'out' block for switch in B:53:0x00a8. Please report as an issue. */
    /* JADX WARN: Switch 'out' block B:4:0x000c for B:53:0x00a8 already processed. Defaulting to fallback option. */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:57:0x00b5
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final void emit(com.squareup.javapoet.CodeBlock r14, boolean r15) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.javapoet.CodeWriter.emit(com.squareup.javapoet.CodeBlock, boolean):void");
    }

    public final void emitAndIndent(String str) throws IOException {
        String[] strArrSplit = str.split("\\R", -1);
        int length = strArrSplit.length;
        boolean z2 = true;
        int i2 = 0;
        while (i2 < length) {
            String str2 = strArrSplit[i2];
            String str3 = this.indent;
            LineWrapper lineWrapper = this.out;
            if (!z2) {
                if ((this.javadoc || this.comment) && this.trailingNewline) {
                    for (int i3 = 0; i3 < this.indentLevel; i3++) {
                        lineWrapper.append(str3);
                    }
                    lineWrapper.append(this.javadoc ? " *" : "//");
                }
                lineWrapper.append("\n");
                this.trailingNewline = true;
                int i4 = this.statementLine;
                if (i4 != -1) {
                    if (i4 == 0) {
                        indent(2);
                    }
                    this.statementLine++;
                }
            }
            if (!str2.isEmpty()) {
                if (this.trailingNewline) {
                    for (int i5 = 0; i5 < this.indentLevel; i5++) {
                        lineWrapper.append(str3);
                    }
                    if (this.javadoc) {
                        lineWrapper.append(" * ");
                    } else if (this.comment) {
                        lineWrapper.append("// ");
                    }
                }
                lineWrapper.append(str2);
                this.trailingNewline = false;
            }
            i2++;
            z2 = false;
        }
    }

    public final void emitAnnotations(List<AnnotationSpec> list, boolean z2) throws IOException {
        Iterator<AnnotationSpec> it = list.iterator();
        while (it.hasNext()) {
            it.next().emit(this, z2);
            emitAndIndent(z2 ? " " : "\n");
        }
    }

    public final void emitJavadoc(CodeBlock codeBlock) throws IOException {
        if (codeBlock.formatParts.isEmpty()) {
            return;
        }
        emitAndIndent("/**\n");
        this.javadoc = true;
        try {
            emit(codeBlock, true);
            this.javadoc = false;
            emitAndIndent(" */\n");
        } catch (Throwable th) {
            this.javadoc = false;
            throw th;
        }
    }

    public final void emitModifiers(Set<Modifier> set, Set<Modifier> set2) throws IOException {
        if (set.isEmpty()) {
            return;
        }
        for (Modifier modifier : EnumSet.copyOf((Collection) set)) {
            if (!set2.contains(modifier)) {
                emitAndIndent(modifier.name().toLowerCase(Locale.US));
                emitAndIndent(" ");
            }
        }
    }

    public final void emitTypeVariables(List<TypeVariableName> list) throws IOException {
        if (list.isEmpty()) {
            return;
        }
        list.forEach(new CodeWriter$$ExternalSyntheticLambda1(this, 0));
        emitAndIndent("<");
        boolean z2 = true;
        for (TypeVariableName typeVariableName : list) {
            if (!z2) {
                emitAndIndent(", ");
            }
            emitAnnotations(typeVariableName.annotations, true);
            emit("$L", typeVariableName.name);
            Iterator<TypeName> it = typeVariableName.bounds.iterator();
            boolean z3 = true;
            while (it.hasNext()) {
                emit(z3 ? " extends $T" : " & $T", it.next());
                z3 = false;
            }
            z2 = false;
        }
        emitAndIndent(">");
    }

    public final void indent(int i2) {
        this.indentLevel += i2;
    }

    public final void popPackage() {
        String str = this.packageName;
        String str2 = NO_PACKAGE;
        Util.checkState(str != str2, "package not set", new Object[0]);
        this.packageName = str2;
    }

    public final void pushPackage(String str) {
        String str2 = this.packageName;
        Util.checkState(str2 == NO_PACKAGE, "package already set: %s", str2);
        this.packageName = (String) Util.checkNotNull(str, "packageName == null", new Object[0]);
    }

    public final void unindent(int i2) {
        Util.checkArgument(this.indentLevel - i2 >= 0, "cannot unindent %s from %s", Integer.valueOf(i2), Integer.valueOf(this.indentLevel));
        this.indentLevel -= i2;
    }
}

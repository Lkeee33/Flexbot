package com.squareup.javapoet;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import java.util.stream.Collector;
import java.util.stream.StreamSupport;
import javax.lang.model.element.Element;
import javax.lang.model.type.TypeMirror;

/* JADX INFO: loaded from: classes19.dex */
public final class CodeBlock {
    public final List<Object> args;
    public final List<String> formatParts;
    private static final Pattern NAMED_ARGUMENT = Pattern.compile("\\$(?<argumentName>[\\w_]+):(?<typeChar>[\\w]).*");
    private static final Pattern LOWERCASE = Pattern.compile("[a-z]+[\\w_]*");

    public static final class Builder {
        public final ArrayList args;
        public final ArrayList formatParts;

        private Builder() {
            this.formatParts = new ArrayList();
            this.args = new ArrayList();
        }

        public /* synthetic */ Builder(int i2) {
            this();
        }

        public static TypeName argToType(Object obj) {
            if (obj instanceof TypeName) {
                return (TypeName) obj;
            }
            if (obj instanceof TypeMirror) {
                return TypeName.get((TypeMirror) obj);
            }
            if (obj instanceof Element) {
                return TypeName.get(((Element) obj).asType());
            }
            if (obj instanceof Type) {
                return TypeName.get((Type) obj);
            }
            throw new IllegalArgumentException(PendingValue$$ExternalSyntheticOutline0.m(obj, "expected type but was "));
        }

        public final void add(String str, Object... objArr) {
            int i2;
            char cCharAt;
            boolean z2;
            int i3;
            String string;
            int[] iArr = new int[objArr.length];
            int i4 = 0;
            boolean z3 = false;
            int i5 = 0;
            boolean z4 = false;
            while (i4 < str.length()) {
                char cCharAt2 = str.charAt(i4);
                ArrayList arrayList = this.formatParts;
                if (cCharAt2 != '$') {
                    int iIndexOf = str.indexOf(36, i4 + 1);
                    if (iIndexOf == -1) {
                        iIndexOf = str.length();
                    }
                    arrayList.add(str.substring(i4, iIndexOf));
                    i4 = iIndexOf;
                } else {
                    int i6 = i4 + 1;
                    int i7 = i6;
                    while (true) {
                        Util.checkArgument(i7 < str.length(), "dangling format characters in '%s'", str);
                        i2 = i7 + 1;
                        cCharAt = str.charAt(i7);
                        if (cCharAt < '0' || cCharAt > '9') {
                            break;
                        } else {
                            i7 = i2;
                        }
                    }
                    if (cCharAt == '$' || cCharAt == '>' || cCharAt == '<' || cCharAt == '[' || cCharAt == ']' || cCharAt == 'W' || cCharAt == 'Z') {
                        Util.checkArgument(i6 == i7, "$$, $>, $<, $[, $], $W, and $Z may not have an index", new Object[0]);
                        arrayList.add("$" + cCharAt);
                        i4 = i2;
                    } else {
                        if (i6 < i7) {
                            int i8 = Integer.parseInt(str.substring(i6, i7)) - 1;
                            if (objArr.length > 0) {
                                int length = i8 % objArr.length;
                                iArr[length] = iArr[length] + 1;
                            }
                            i3 = i5;
                            i5 = i8;
                            z2 = true;
                        } else {
                            z2 = z4;
                            i3 = i5 + 1;
                            z3 = true;
                        }
                        Util.checkArgument(i5 >= 0 && i5 < objArr.length, "index %d for '%s' not in range (received %s arguments)", Integer.valueOf(i5 + 1), str.substring(i4, i2), Integer.valueOf(objArr.length));
                        Util.checkArgument((z2 && z3) ? false : true, "cannot mix indexed and positional parameters", new Object[0]);
                        Object obj = objArr[i5];
                        ArrayList arrayList2 = this.args;
                        if (cCharAt == 'L') {
                            arrayList2.add(obj);
                        } else if (cCharAt == 'N') {
                            if (obj instanceof CharSequence) {
                                string = obj.toString();
                            } else if (obj instanceof ParameterSpec) {
                                string = ((ParameterSpec) obj).name;
                            } else if (obj instanceof FieldSpec) {
                                string = ((FieldSpec) obj).name;
                            } else if (obj instanceof MethodSpec) {
                                string = ((MethodSpec) obj).name;
                            } else {
                                if (!(obj instanceof TypeSpec)) {
                                    throw new IllegalArgumentException(PendingValue$$ExternalSyntheticOutline0.m(obj, "expected name but was "));
                                }
                                string = ((TypeSpec) obj).name;
                            }
                            arrayList2.add(string);
                        } else if (cCharAt == 'S') {
                            arrayList2.add(obj != null ? String.valueOf(obj) : null);
                        } else {
                            if (cCharAt != 'T') {
                                throw new IllegalArgumentException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("invalid format string: '", str, "'"));
                            }
                            arrayList2.add(argToType(obj));
                        }
                        arrayList.add("$" + cCharAt);
                        i4 = i2;
                        i5 = i3;
                        z4 = z2;
                    }
                }
            }
            if (z3) {
                Util.checkArgument(i5 >= objArr.length, "unused arguments: expected %s, received %s", Integer.valueOf(i5), Integer.valueOf(objArr.length));
            }
            if (z4) {
                ArrayList arrayList3 = new ArrayList();
                for (int i9 = 0; i9 < objArr.length; i9++) {
                    if (iArr[i9] == 0) {
                        arrayList3.add("$" + (i9 + 1));
                    }
                }
                Util.checkArgument(arrayList3.isEmpty(), "unused argument%s: %s", arrayList3.size() == 1 ? "" : "s", String.join(", ", arrayList3));
            }
        }

        public final void addStatement(String str, Object... objArr) {
            add("$[", new Object[0]);
            add(str, objArr);
            add(";\n$]", new Object[0]);
        }
    }

    public static final class CodeBlockJoiner {
        public final Builder builder;
        public final String delimiter;
        public boolean first = true;

        public CodeBlockJoiner(String str, Builder builder) {
            this.delimiter = str;
            this.builder = builder;
        }

        public final void add(CodeBlock codeBlock) {
            boolean z2 = this.first;
            Builder builder = this.builder;
            if (!z2) {
                builder.add(this.delimiter, new Object[0]);
            }
            this.first = false;
            builder.formatParts.addAll(codeBlock.formatParts);
            builder.args.addAll(codeBlock.args);
        }
    }

    public CodeBlock(Builder builder) {
        this.formatParts = Util.immutableList(builder.formatParts);
        this.args = Util.immutableList(builder.args);
    }

    public static Builder builder() {
        return new Builder(0);
    }

    public static CodeBlock join(Iterable<CodeBlock> iterable, String str) {
        return (CodeBlock) StreamSupport.stream(iterable.spliterator(), false).collect(joining(str));
    }

    public static Collector<CodeBlock, ?, CodeBlock> joining(final String str) {
        return Collector.of(new Supplier() { // from class: com.squareup.javapoet.CodeBlock$$ExternalSyntheticLambda0
            @Override // java.util.function.Supplier
            public final Object get() {
                return CodeBlock.lambda$joining$0(str);
            }
        }, new CodeBlock$$ExternalSyntheticLambda1(), new CodeBlock$$ExternalSyntheticLambda2(), new CodeBlock$$ExternalSyntheticLambda3(), new Collector.Characteristics[0]);
    }

    public static Collector<CodeBlock, ?, CodeBlock> joining(final String str, String str2, final String str3) {
        final Builder builder = builder();
        builder.add("$N", str2);
        return Collector.of(new Supplier() { // from class: com.squareup.javapoet.CodeBlock$$ExternalSyntheticLambda4
            @Override // java.util.function.Supplier
            public final Object get() {
                return CodeBlock.lambda$joining$1(str, builder);
            }
        }, new CodeBlock$$ExternalSyntheticLambda1(), new CodeBlock$$ExternalSyntheticLambda2(), new Function() { // from class: com.squareup.javapoet.CodeBlock$$ExternalSyntheticLambda5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return CodeBlock.lambda$joining$2(builder, str3, (CodeBlock.CodeBlockJoiner) obj);
            }
        }, new Collector.Characteristics[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ CodeBlockJoiner lambda$joining$0(String str) {
        return new CodeBlockJoiner(str, builder());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ CodeBlockJoiner lambda$joining$1(String str, Builder builder) {
        return new CodeBlockJoiner(str, builder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static CodeBlock lambda$joining$2(Builder builder, String str, CodeBlockJoiner codeBlockJoiner) {
        CodeBlock codeBlockOf = of("$N", str);
        builder.formatParts.addAll(codeBlockOf.formatParts);
        builder.args.addAll(codeBlockOf.args);
        Builder builder2 = codeBlockJoiner.builder;
        builder2.getClass();
        return new CodeBlock(builder2);
    }

    public static CodeBlock of(String str, Object... objArr) {
        Builder builder = new Builder(0);
        builder.add(str, objArr);
        return new CodeBlock(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && CodeBlock.class == obj.getClass()) {
            return toString().equals(obj.toString());
        }
        return false;
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        try {
            new CodeWriter(sb).emit(this, false);
            return sb.toString();
        } catch (IOException unused) {
            throw new AssertionError();
        }
    }
}

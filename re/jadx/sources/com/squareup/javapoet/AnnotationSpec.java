package com.squareup.javapoet;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.inject.internal.DeclaredMembers$$ExternalSyntheticLambda0;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.AnnotationMirror;
import javax.lang.model.element.AnnotationValue;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.util.SimpleAnnotationValueVisitor8;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
public final class AnnotationSpec {
    public final Map<String, List<CodeBlock>> members;
    public final TypeName type;

    public static final class Builder {
        public final LinkedHashMap members = new LinkedHashMap();
        public final TypeName type;

        public Builder(ClassName className) {
            this.type = className;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ List lambda$addMember$0(String str) {
            return new ArrayList();
        }

        public final void addMember(String str, String str2, Object... objArr) {
            ((List) this.members.computeIfAbsent(str, new AnnotationSpec$Builder$$ExternalSyntheticLambda0())).add(CodeBlock.of(str2, objArr));
        }

        public final void addMemberForValue(Object obj, String str) {
            Util.checkNotNull(str, "memberName == null", new Object[0]);
            Util.checkNotNull(obj, "value == null, constant non-null value expected for %s", str);
            Util.checkArgument(SourceVersion.isName(str), "not a valid name: %s", str);
            if (obj instanceof Class) {
                addMember(str, "$T.class", obj);
                return;
            }
            if (obj instanceof Enum) {
                addMember(str, "$T.$L", obj.getClass(), ((Enum) obj).name());
                return;
            }
            if (obj instanceof String) {
                addMember(str, "$S", obj);
                return;
            }
            if (obj instanceof Float) {
                addMember(str, "$Lf", obj);
            } else if (obj instanceof Character) {
                addMember(str, "'$L'", Util.characterLiteralWithoutSingleQuotes(((Character) obj).charValue()));
            } else {
                addMember(str, "$L", obj);
            }
        }

        public final AnnotationSpec build() {
            for (String str : this.members.keySet()) {
                Util.checkNotNull(str, "name == null", new Object[0]);
                Util.checkArgument(SourceVersion.isName(str), "not a valid name: %s", str);
            }
            return new AnnotationSpec(this);
        }
    }

    public static class Visitor extends SimpleAnnotationValueVisitor8<Builder, String> {
        public Visitor(Builder builder) {
            super(builder);
        }
    }

    public AnnotationSpec(Builder builder) {
        this.type = builder.type;
        this.members = Util.immutableMultimap(builder.members);
    }

    public static Builder builder(ClassName className) {
        Util.checkNotNull(className, "type == null", new Object[0]);
        return new Builder(className);
    }

    public static Builder builder(Class<?> cls) {
        return builder(ClassName.get(cls));
    }

    public static void emitAnnotationValues(CodeWriter codeWriter, String str, String str2, List list) throws IOException {
        boolean z2 = true;
        if (list.size() == 1) {
            codeWriter.indent(2);
            codeWriter.emit((CodeBlock) list.get(0), false);
            codeWriter.unindent(2);
            return;
        }
        codeWriter.emitAndIndent(VectorFormat.DEFAULT_PREFIX.concat(str));
        codeWriter.indent(2);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CodeBlock codeBlock = (CodeBlock) it.next();
            if (!z2) {
                codeWriter.emitAndIndent(str2);
            }
            codeWriter.emit(codeBlock, false);
            z2 = false;
        }
        codeWriter.unindent(2);
        codeWriter.emitAndIndent(str.concat(VectorFormat.DEFAULT_SUFFIX));
    }

    public static AnnotationSpec get(Annotation annotation) {
        return get(annotation, false);
    }

    public static AnnotationSpec get(Annotation annotation, boolean z2) {
        Builder builder = builder(annotation.annotationType());
        try {
            Method[] declaredMethods = annotation.annotationType().getDeclaredMethods();
            Arrays.sort(declaredMethods, Comparator.comparing(new DeclaredMembers$$ExternalSyntheticLambda0()));
            for (Method method : declaredMethods) {
                Object objInvoke = method.invoke(annotation, null);
                if (z2 || !Objects.deepEquals(objInvoke, method.getDefaultValue())) {
                    if (objInvoke.getClass().isArray()) {
                        for (int i2 = 0; i2 < Array.getLength(objInvoke); i2++) {
                            builder.addMemberForValue(Array.get(objInvoke, i2), method.getName());
                        }
                    } else if (objInvoke instanceof Annotation) {
                        builder.addMember(method.getName(), "$L", get((Annotation) objInvoke));
                    } else {
                        builder.addMemberForValue(objInvoke, method.getName());
                    }
                }
            }
            return builder.build();
        } catch (Exception e2) {
            throw new RuntimeException("Reflecting " + annotation + " failed!", e2);
        }
    }

    public static AnnotationSpec get(AnnotationMirror annotationMirror) {
        Builder builder = builder(ClassName.get(annotationMirror.getAnnotationType().asElement()));
        Visitor visitor = new Visitor(builder);
        for (ExecutableElement executableElement : annotationMirror.getElementValues().keySet()) {
            ((AnnotationValue) annotationMirror.getElementValues().get(executableElement)).accept(visitor, executableElement.getSimpleName().toString());
        }
        return builder.build();
    }

    public final void emit(CodeWriter codeWriter, boolean z2) throws IOException {
        String str = z2 ? "" : "\n";
        String str2 = z2 ? ", " : ",\n";
        Map<String, List<CodeBlock>> map = this.members;
        boolean zIsEmpty = map.isEmpty();
        TypeName typeName = this.type;
        if (zIsEmpty) {
            codeWriter.emit("@$T", typeName);
            return;
        }
        if (map.size() == 1 && map.containsKey("value")) {
            codeWriter.emit("@$T(", typeName);
            emitAnnotationValues(codeWriter, str, str2, map.get("value"));
            codeWriter.emitAndIndent(CrashDetailKeys.CLOSED_PARENTHESIS);
            return;
        }
        codeWriter.emit("@$T(".concat(str), typeName);
        codeWriter.indent(2);
        Iterator<Map.Entry<String, List<CodeBlock>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, List<CodeBlock>> next = it.next();
            codeWriter.emit("$L = ", next.getKey());
            emitAnnotationValues(codeWriter, str, str2, next.getValue());
            if (it.hasNext()) {
                codeWriter.emitAndIndent(str2);
            }
        }
        codeWriter.unindent(2);
        codeWriter.emitAndIndent(str.concat(CrashDetailKeys.CLOSED_PARENTHESIS));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && AnnotationSpec.class == obj.getClass()) {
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
            new CodeWriter(sb).emit("$L", this);
            return sb.toString();
        } catch (IOException unused) {
            throw new AssertionError();
        }
    }
}

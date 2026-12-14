package com.google.inject.internal;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.common.base.Equivalence;
import com.google.common.base.Objects;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.google.inject.Key;
import com.google.inject.TypeLiteral;
import com.google.inject.internal.util.Classes;
import com.google.inject.spi.ElementSource;
import com.google.inject.spi.ErrorDetail;
import com.google.inject.spi.ErrorDetail$$ExternalSyntheticLambda0;
import com.google.inject.spi.Message;
import java.lang.reflect.Member;
import java.util.Arrays;
import java.util.Collection;
import java.util.Formatter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes15.dex */
public final class Messages {
    private static final Collection<Converter<?>> converters = ImmutableList.of((AnonymousClass3) new AnonymousClass1(Class.class), (AnonymousClass3) new AnonymousClass2(Member.class), new AnonymousClass3(Key.class));

    /* JADX INFO: renamed from: com.google.inject.internal.Messages$1, reason: invalid class name */
    public class AnonymousClass1 extends Converter<Class> {
        @Override // com.google.inject.internal.Messages.Converter
        public final String toString(Class cls) {
            return cls.getName();
        }
    }

    /* JADX INFO: renamed from: com.google.inject.internal.Messages$2, reason: invalid class name */
    public class AnonymousClass2 extends Converter<Member> {
        @Override // com.google.inject.internal.Messages.Converter
        public final String toString(Member member) {
            return Classes.toString(member);
        }
    }

    /* JADX INFO: renamed from: com.google.inject.internal.Messages$3, reason: invalid class name */
    public class AnonymousClass3 extends Converter<Key> {
        @Override // com.google.inject.internal.Messages.Converter
        public final String toString(Key key) {
            Key key2 = key;
            Key.AnnotationStrategy annotationStrategy = key2.annotationStrategy;
            TypeLiteral<T> typeLiteral = key2.typeLiteral;
            if (annotationStrategy.getAnnotationType() == null) {
                return MoreTypes.typeToString(typeLiteral.type);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(typeLiteral);
            sb.append(" annotated with ");
            sb.append(annotationStrategy.getAnnotation() != null ? annotationStrategy.getAnnotation() : annotationStrategy.getAnnotationType());
            return sb.toString();
        }
    }

    public static abstract class Converter<T> {
        public final Class<T> type;

        public Converter(Class<T> cls) {
            this.type = cls;
        }

        public abstract String toString(T t2);
    }

    public enum FormatOptions {
        RED("\u001b[31m"),
        BOLD("\u001b[1m"),
        FAINT("\u001b[2m"),
        ITALIC("\u001b[3m"),
        UNDERLINE("\u001b[4m"),
        RESET("\u001b[0m");

        private final String ansiCode;

        FormatOptions(String str) {
            this.ansiCode = str;
        }

        public static /* synthetic */ String access$000(FormatOptions formatOptions) {
            return formatOptions.ansiCode;
        }
    }

    public static final class ThrowableEquivalence extends Equivalence<Throwable> {
        static final ThrowableEquivalence INSTANCE = new ThrowableEquivalence();

        private ThrowableEquivalence() {
        }

        @Override // com.google.common.base.Equivalence
        public final boolean doEquivalent(Throwable th, Throwable th2) {
            Throwable th3 = th;
            Throwable th4 = th2;
            return th3.getClass().equals(th4.getClass()) && Objects.equal(th3.getMessage(), th4.getMessage()) && Arrays.equals(th3.getStackTrace(), th4.getStackTrace()) && equivalent(th3.getCause(), th4.getCause());
        }

        @Override // com.google.common.base.Equivalence
        public final int doHash(Throwable th) {
            Throwable th2 = th;
            return Objects.hashCode(Integer.valueOf(th2.getClass().hashCode()), th2.getMessage(), Integer.valueOf(hash(th2.getCause())));
        }
    }

    private Messages() {
    }

    private static Object appendModules(Object obj, ElementSource elementSource) {
        String moduleStack = SourceFormatter.getModuleStack(elementSource);
        if (moduleStack.length() == 0) {
            return obj;
        }
        return obj + " (installed by: " + moduleStack + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    public static final String bold(String str) {
        return formatText(str, FormatOptions.BOLD);
    }

    public static Object convert(Object obj) {
        ElementSource elementSource = null;
        if (obj instanceof ElementSource) {
            elementSource = (ElementSource) obj;
            obj = null;
        }
        return convert(obj, elementSource);
    }

    public static Object convert(Object obj, ElementSource elementSource) {
        for (Converter<?> converter : converters) {
            if (obj == null) {
                converter.getClass();
            } else if (converter.type.isAssignableFrom(obj.getClass())) {
                return appendModules(converter.toString(converter.type.cast(obj)), elementSource);
            }
        }
        return appendModules(obj, elementSource);
    }

    public static Message create(ErrorId errorId, String str, Object... objArr) {
        return create(errorId, null, str, objArr);
    }

    public static Message create(ErrorId errorId, Throwable th, String str, Object... objArr) {
        return create(errorId, th, ImmutableList.of(), str, objArr);
    }

    public static Message create(ErrorId errorId, Throwable th, List<Object> list, String str, Object... objArr) {
        return new Message(errorId, format(str, objArr), th, list);
    }

    public static final String faint(String str) {
        return formatText(str, FormatOptions.FAINT);
    }

    public static String format(String str, Object... objArr) {
        for (int i2 = 0; i2 < objArr.length; i2++) {
            objArr[i2] = convert(objArr[i2]);
        }
        return String.format(str, objArr);
    }

    public static String formatMessages(String str, Collection<Message> collection) {
        Formatter formatter = new Formatter().format(str, new Object[0]).format(":%n%n", new Object[0]);
        boolean z2 = getOnlyCause(collection) == null;
        List list = (List) collection.stream().map(new Messages$$ExternalSyntheticLambda1()).collect(Collectors.toList());
        HashMap mapNewHashMap = Maps.newHashMap();
        int i2 = 1;
        while (!list.isEmpty()) {
            final ErrorDetail errorDetail = (ErrorDetail) list.get(0);
            Stream stream = list.subList(1, list.size()).stream();
            java.util.Objects.requireNonNull(errorDetail);
            Map map = (Map) stream.collect(Collectors.partitioningBy(new Predicate() { // from class: com.google.inject.internal.Messages$$ExternalSyntheticLambda2
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return errorDetail.isMergeable((ErrorDetail) obj);
                }
            }));
            List list2 = (List) map.get(Boolean.FALSE);
            List<ErrorDetail<?>> list3 = (List) map.get(Boolean.TRUE);
            formatter.format("%s) %s%s%n", Integer.valueOf(i2), (String) errorDetail.getErrorIdentifier().map(new ErrorDetail$$ExternalSyntheticLambda0()).orElse(""), errorDetail.message);
            errorDetail.formatDetail(list3, formatter);
            Optional<String> learnMoreLink = errorDetail.getLearnMoreLink();
            if (learnMoreLink.isPresent()) {
                formatter.format("%n%s%n", bold("Learn more:"));
                formatter.format("  %s%n", underline(learnMoreLink.get()));
            }
            Throwable th = errorDetail.cause;
            if (z2 && th != null) {
                ThrowableEquivalence throwableEquivalence = ThrowableEquivalence.INSTANCE;
                throwableEquivalence.getClass();
                Equivalence.Wrapper wrapper = new Equivalence.Wrapper(throwableEquivalence, th);
                if (mapNewHashMap.containsKey(wrapper)) {
                    Integer num = (Integer) mapNewHashMap.get(wrapper);
                    num.getClass();
                    formatter.format("Caused by: %s (same stack trace as error #%s)", th.getClass().getName(), num);
                } else {
                    mapNewHashMap.put(wrapper, Integer.valueOf(i2));
                    formatter.format("Caused by: %s", Throwables.getStackTraceAsString(th));
                }
            }
            formatter.format("%n", new Object[0]);
            i2++;
            list = list2;
        }
        if (i2 == 2) {
            formatter.format("1 error", new Object[0]);
        } else {
            formatter.format("%s errors", Integer.valueOf(i2 - 1));
        }
        return PackageNameCompressor.compressPackagesInMessage(formatter.toString());
    }

    private static final String formatText(String str, FormatOptions... formatOptionsArr) {
        return !InternalFlags.enableColorizeErrorMessages() ? str : String.format("%s%s%s", Arrays.stream(formatOptionsArr).map(new Messages$$ExternalSyntheticLambda0()).collect(Collectors.joining()), str, FormatOptions.RESET.ansiCode);
    }

    public static Throwable getOnlyCause(Collection<Message> collection) {
        Iterator<Message> it = collection.iterator();
        Throwable th = null;
        while (it.hasNext()) {
            Throwable th2 = it.next().errorDetail.cause;
            if (th2 != null) {
                if (th != null && !ThrowableEquivalence.INSTANCE.equivalent(th, th2)) {
                    return null;
                }
                th = th2;
            }
        }
        return th;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static Message mergeSources(List<Object> list, Message message) {
        List listSubList = message.errorDetail.sources;
        if (!list.isEmpty() && !listSubList.isEmpty() && Objects.equal(listSubList.get(0), list.get(list.size() - 1))) {
            listSubList = listSubList.subList(1, listSubList.size());
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(list);
        builder.addAll(listSubList);
        return new Message(message.errorId, message.errorDetail.withSources(builder.build()));
    }

    public static final String redBold(String str) {
        return formatText(str, FormatOptions.RED, FormatOptions.BOLD);
    }

    public static final String underline(String str) {
        return formatText(str, FormatOptions.UNDERLINE);
    }
}

package com.google.inject.internal;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Ordering;
import com.google.inject.ConfigurationException;
import com.google.inject.CreationException;
import com.google.inject.ProvisionException;
import com.google.inject.TypeLiteral;
import com.google.inject.internal.util.SourceProvider;
import com.google.inject.spi.ElementSource;
import com.google.inject.spi.Message;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes15.dex */
public final class Errors implements Serializable {
    private static final String CONSTRUCTOR_RULES = "Injectable classes must have either one (and only one) constructor annotated with @Inject or a zero-argument constructor that is not private.";
    public ArrayList errors;
    public final Errors parent;
    public final Errors root;
    public final Object source;

    /* JADX INFO: renamed from: com.google.inject.internal.Errors$1, reason: invalid class name */
    public class AnonymousClass1 extends Ordering<Message> {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Message message = (Message) obj2;
            ImmutableList<Object> immutableList = ((Message) obj).errorDetail.sources;
            String string = immutableList.isEmpty() ? SourceProvider.UNKNOWN_SOURCE.toString() : Errors.convert(Iterables.getLast(immutableList)).toString();
            ImmutableList<Object> immutableList2 = message.errorDetail.sources;
            return string.compareTo(immutableList2.isEmpty() ? SourceProvider.UNKNOWN_SOURCE.toString() : Errors.convert(Iterables.getLast(immutableList2)).toString());
        }
    }

    public Errors() {
        this.root = this;
        this.parent = null;
        this.source = SourceProvider.UNKNOWN_SOURCE;
    }

    public Errors(Errors errors, Class cls) {
        this.root = errors.root;
        this.parent = errors;
        this.source = cls;
    }

    public Errors(Object obj) {
        this.root = this;
        this.parent = null;
        this.source = obj;
    }

    public static void checkConfiguration(boolean z2, String str, Object... objArr) {
        if (z2) {
            return;
        }
        throw new ConfigurationException(ImmutableSet.of(new Message(ImmutableList.of(), format(str, objArr), (NullPointerException) null)));
    }

    public static <T> T checkNotNull(T t2, String str) {
        if (t2 != null) {
            return t2;
        }
        NullPointerException nullPointerException = new NullPointerException(str);
        throw new ConfigurationException(ImmutableSet.of(new Message(ImmutableList.of(), nullPointerException.toString(), nullPointerException)));
    }

    public static Object convert(Object obj) {
        return Messages.convert(obj);
    }

    public static Object convert(Object obj, ElementSource elementSource) {
        return Messages.convert(obj, elementSource);
    }

    public static String format(String str, Object... objArr) {
        return Messages.format(str, objArr);
    }

    public static void formatSource(Formatter formatter, Object obj) {
        formatter.format("  ", new Object[0]);
        new SourceFormatter(obj, formatter, false).format();
    }

    public static Collection<Message> getMessagesFromThrowable(Throwable th) {
        if (th instanceof ProvisionException) {
            return null;
        }
        if (th instanceof ConfigurationException) {
            return ((ConfigurationException) th).messages;
        }
        if (th instanceof CreationException) {
            return null;
        }
        return ImmutableSet.of();
    }

    public final void addMessage(ErrorId errorId, String str, Object... objArr) {
        addMessage(Messages.create(errorId, null, getSources(), str, objArr));
    }

    public final void addMessage(Message message) {
        Errors errors = this.root;
        if (errors.errors == null) {
            errors.errors = Lists.newArrayList();
        }
        errors.errors.add(message);
    }

    public final void atInjectRequired(TypeLiteral typeLiteral) {
        addMessage(new Message(GuiceInternal.GUICE_INTERNAL, ErrorId.MISSING_CONSTRUCTOR, new MissingConstructorError(typeLiteral, true, getSources())));
    }

    public final List<Message> getMessages() {
        Errors errors = this.root;
        return errors.errors == null ? ImmutableList.of() : new AnonymousClass1().sortedCopy(errors.errors);
    }

    public final ArrayList getSources() {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        while (this != null) {
            Object obj = this.source;
            if (obj != SourceProvider.UNKNOWN_SOURCE) {
                arrayListNewArrayList.add(0, obj);
            }
            this = this.parent;
        }
        return arrayListNewArrayList;
    }

    public final void merge(AbstractCollection abstractCollection) {
        ArrayList sources = getSources();
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            addMessage(Messages.mergeSources(sources, (Message) it.next()));
        }
    }

    public final void missingConstructor(TypeLiteral typeLiteral) {
        addMessage(new Message(GuiceInternal.GUICE_INTERNAL, ErrorId.MISSING_CONSTRUCTOR, new MissingConstructorError(typeLiteral, false, getSources())));
    }

    public final void throwConfigurationExceptionIfErrorsExist() {
        if (this.root.errors != null) {
            throw new ConfigurationException(getMessages());
        }
    }
}

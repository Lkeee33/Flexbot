package com.google.inject.internal;

import com.amazon.rabbit.android.amxl.onroad.util.weight.WeightUnit;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.inject.Key;
import com.google.inject.TypeLiteral;
import com.google.inject.internal.util.Classes;
import com.google.inject.internal.util.StackTraceElements;
import com.google.inject.spi.Dependency;
import com.google.inject.spi.ElementSource;
import com.google.inject.spi.InjectionPoint;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.Formatter;

/* JADX INFO: loaded from: classes15.dex */
public final class SourceFormatter {
    static final String INDENT = Strings.repeat(" ", 5);
    public final Formatter formatter;
    public final String moduleStack;
    public final boolean omitPreposition;
    public final Object source;

    public SourceFormatter(Object obj, Formatter formatter, boolean z2) {
        if (obj instanceof ElementSource) {
            this.source = null;
            this.moduleStack = getModuleStack((ElementSource) obj);
        } else {
            this.source = obj;
            this.moduleStack = "";
        }
        this.formatter = formatter;
        this.omitPreposition = z2;
    }

    public static String getModuleStack(ElementSource elementSource) {
        return "";
    }

    private static String getOrdinalSuffix(int i2) {
        Preconditions.checkArgument(i2 >= 0);
        if ((i2 / 10) % 10 == 1) {
            return "th";
        }
        int i3 = i2 % 10;
        if (i3 == 1) {
            return WeightUnit.STONES;
        }
        if (i3 != 2) {
            return i3 != 3 ? "th" : "rd";
        }
        return "nd";
    }

    public static String getParameterName(Dependency<?> dependency) {
        Parameter parameter;
        int i2 = dependency.parameterIndex;
        int i3 = i2 + 1;
        AccessibleObject accessibleObject = dependency.injectionPoint.member;
        if (accessibleObject instanceof Constructor) {
            parameter = ((Constructor) accessibleObject).getParameters()[i2];
        } else {
            parameter = accessibleObject instanceof Method ? ((Method) accessibleObject).getParameters()[i2] : null;
        }
        String str = "";
        String name = (parameter == null || !parameter.isNamePresent()) ? "" : parameter.getName();
        String ordinalSuffix = getOrdinalSuffix(i3);
        if (!name.isEmpty()) {
            str = " " + Messages.redBold(name);
        }
        return i3 + ordinalSuffix + " parameter" + str;
    }

    public final void format() {
        String str = this.moduleStack;
        boolean z2 = !str.isEmpty();
        Object obj = this.source;
        boolean z3 = obj instanceof Dependency;
        Formatter formatter = this.formatter;
        if (z3) {
            Dependency<?> dependency = (Dependency) obj;
            InjectionPoint injectionPoint = dependency.injectionPoint;
            if (injectionPoint != null) {
                formatInjectionPoint(dependency, injectionPoint);
            } else {
                formatter.format("%s%s%n", preposition("while locating "), Messages.convert(dependency.key));
            }
        } else if (obj instanceof InjectionPoint) {
            formatInjectionPoint(null, (InjectionPoint) obj);
        } else if (obj instanceof Class) {
            formatter.format("%s%s%n", preposition(CrashDetailKeys.AT), StackTraceElements.forType((Class) obj));
        } else if (obj instanceof Member) {
            formatter.format("%s%s%n", preposition(CrashDetailKeys.AT), StackTraceElements.forMember((Member) obj));
        } else if (obj instanceof TypeLiteral) {
            formatter.format("%s%s%n", preposition("while locating "), obj);
        } else if (obj instanceof Key) {
            formatter.format("%s%s%n", preposition("while locating "), Messages.convert((Key) obj));
        } else if (obj instanceof Thread) {
            formatter.format("%s%s%n", preposition("in thread "), obj);
            z2 = false;
        } else {
            formatter.format("%s%s%n", preposition(CrashDetailKeys.AT), obj);
        }
        if (z2) {
            formatter.format("%s \\_ installed by: %s%n", INDENT, str);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.reflect.AccessibleObject, java.lang.reflect.Member] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.reflect.AccessibleObject, java.lang.reflect.Member] */
    public final void formatInjectionPoint(Dependency<?> dependency, InjectionPoint injectionPoint) {
        ?? r0 = injectionPoint.member;
        Class<? extends Member> clsMemberType = Classes.memberType(r0);
        Object[] objArr = {preposition(CrashDetailKeys.AT), StackTraceElements.forMember(injectionPoint.member)};
        Formatter formatter = this.formatter;
        formatter.format("%s%s%n", objArr);
        if (clsMemberType == Field.class) {
            formatter.format("%s \\_ for field %s%n", INDENT, Messages.redBold(r0.getName()));
        } else if (dependency != null) {
            formatter.format("%s \\_ for %s%n", INDENT, getParameterName(dependency));
        }
    }

    public final String preposition(String str) {
        return this.omitPreposition ? "" : str;
    }
}

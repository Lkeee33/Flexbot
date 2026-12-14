package com.google.inject.internal.util;

import com.google.common.base.Preconditions;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes15.dex */
public final class Classes {
    public static boolean isConcrete(Class<?> cls) {
        return (cls.isInterface() || Modifier.isAbstract(cls.getModifiers())) ? false : true;
    }

    public static boolean isInnerClass(Class<?> cls) {
        return (Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null) ? false : true;
    }

    public static Class<? extends Member> memberType(Member member) {
        Preconditions.checkNotNull(member, "member");
        if (member instanceof Field) {
            return Field.class;
        }
        if (member instanceof Method) {
            return Method.class;
        }
        if (member instanceof Constructor) {
            return Constructor.class;
        }
        throw new IllegalArgumentException("Unsupported implementation class for Member, " + member.getClass());
    }

    public static String toString(Member member) {
        Class<? extends Member> clsMemberType = memberType(member);
        if (clsMemberType == Method.class) {
            return member.getDeclaringClass().getName() + '.' + member.getName() + "()";
        }
        if (clsMemberType != Field.class) {
            if (clsMemberType == Constructor.class) {
                return member.getDeclaringClass().getName().concat(".<init>()");
            }
            throw new AssertionError();
        }
        return member.getDeclaringClass().getName() + '.' + member.getName();
    }
}

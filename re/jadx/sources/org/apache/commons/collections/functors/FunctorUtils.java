package org.apache.commons.collections.functors;

import java.util.Collection;
import java.util.Iterator;
import org.apache.commons.collections.Closure;
import org.apache.commons.collections.Predicate;
import org.apache.commons.collections.Transformer;

/* JADX INFO: loaded from: classes20.dex */
public class FunctorUtils {
    private FunctorUtils() {
    }

    public static Closure[] copy(Closure[] closureArr) {
        if (closureArr == null) {
            return null;
        }
        return (Closure[]) closureArr.clone();
    }

    public static Predicate[] copy(Predicate[] predicateArr) {
        if (predicateArr == null) {
            return null;
        }
        return (Predicate[]) predicateArr.clone();
    }

    public static Transformer[] copy(Transformer[] transformerArr) {
        if (transformerArr == null) {
            return null;
        }
        return (Transformer[]) transformerArr.clone();
    }

    public static void validate(Closure[] closureArr) {
        if (closureArr == null) {
            throw new IllegalArgumentException("The closure array must not be null");
        }
        for (int i2 = 0; i2 < closureArr.length; i2++) {
            if (closureArr[i2] == null) {
                StringBuffer stringBuffer = new StringBuffer("The closure array must not contain a null closure, index ");
                stringBuffer.append(i2);
                stringBuffer.append(" was null");
                throw new IllegalArgumentException(stringBuffer.toString());
            }
        }
    }

    public static void validate(Predicate[] predicateArr) {
        if (predicateArr == null) {
            throw new IllegalArgumentException("The predicate array must not be null");
        }
        for (int i2 = 0; i2 < predicateArr.length; i2++) {
            if (predicateArr[i2] == null) {
                StringBuffer stringBuffer = new StringBuffer("The predicate array must not contain a null predicate, index ");
                stringBuffer.append(i2);
                stringBuffer.append(" was null");
                throw new IllegalArgumentException(stringBuffer.toString());
            }
        }
    }

    public static void validate(Transformer[] transformerArr) {
        if (transformerArr == null) {
            throw new IllegalArgumentException("The transformer array must not be null");
        }
        for (int i2 = 0; i2 < transformerArr.length; i2++) {
            if (transformerArr[i2] == null) {
                StringBuffer stringBuffer = new StringBuffer("The transformer array must not contain a null transformer, index ");
                stringBuffer.append(i2);
                stringBuffer.append(" was null");
                throw new IllegalArgumentException(stringBuffer.toString());
            }
        }
    }

    public static Predicate[] validate(Collection collection) {
        if (collection == null) {
            throw new IllegalArgumentException("The predicate collection must not be null");
        }
        Predicate[] predicateArr = new Predicate[collection.size()];
        Iterator it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Predicate predicate = (Predicate) it.next();
            predicateArr[i2] = predicate;
            if (predicate == null) {
                StringBuffer stringBuffer = new StringBuffer("The predicate collection must not contain a null predicate, index ");
                stringBuffer.append(i2);
                stringBuffer.append(" was null");
                throw new IllegalArgumentException(stringBuffer.toString());
            }
            i2++;
        }
        return predicateArr;
    }
}

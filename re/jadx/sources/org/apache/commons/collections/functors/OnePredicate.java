package org.apache.commons.collections.functors;

import java.io.Serializable;
import java.util.Collection;
import org.apache.commons.collections.Predicate;

/* JADX INFO: loaded from: classes20.dex */
public final class OnePredicate implements Predicate, Serializable {
    private static final long serialVersionUID = -8125389089924745785L;
    public final Predicate[] iPredicates;

    public OnePredicate(Predicate[] predicateArr) {
        this.iPredicates = predicateArr;
    }

    public static Predicate getInstance(Collection collection) {
        return new OnePredicate(FunctorUtils.validate(collection));
    }

    public static Predicate getInstance(Predicate[] predicateArr) {
        FunctorUtils.validate(predicateArr);
        if (predicateArr.length == 0) {
            return FalsePredicate.INSTANCE;
        }
        return predicateArr.length == 1 ? predicateArr[0] : new OnePredicate(FunctorUtils.copy(predicateArr));
    }

    @Override // org.apache.commons.collections.Predicate
    public final boolean evaluate(Object obj) {
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            Predicate[] predicateArr = this.iPredicates;
            if (i2 >= predicateArr.length) {
                return z2;
            }
            if (predicateArr[i2].evaluate(obj)) {
                if (z2) {
                    return false;
                }
                z2 = true;
            }
            i2++;
        }
    }
}

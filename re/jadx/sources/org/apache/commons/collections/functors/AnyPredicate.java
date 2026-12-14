package org.apache.commons.collections.functors;

import java.io.Serializable;
import java.util.Collection;
import org.apache.commons.collections.Predicate;

/* JADX INFO: loaded from: classes20.dex */
public final class AnyPredicate implements Predicate, Serializable {
    private static final long serialVersionUID = 7429999530934647542L;
    public final Predicate[] iPredicates;

    public AnyPredicate(Predicate[] predicateArr) {
        this.iPredicates = predicateArr;
    }

    public static Predicate getInstance(Collection collection) {
        Predicate[] predicateArrValidate = FunctorUtils.validate(collection);
        if (predicateArrValidate.length == 0) {
            return FalsePredicate.INSTANCE;
        }
        return predicateArrValidate.length == 1 ? predicateArrValidate[0] : new AnyPredicate(predicateArrValidate);
    }

    public static Predicate getInstance(Predicate[] predicateArr) {
        FunctorUtils.validate(predicateArr);
        if (predicateArr.length == 0) {
            return FalsePredicate.INSTANCE;
        }
        return predicateArr.length == 1 ? predicateArr[0] : new AnyPredicate(FunctorUtils.copy(predicateArr));
    }

    @Override // org.apache.commons.collections.Predicate
    public final boolean evaluate(Object obj) {
        int i2 = 0;
        while (true) {
            Predicate[] predicateArr = this.iPredicates;
            if (i2 >= predicateArr.length) {
                return false;
            }
            if (predicateArr[i2].evaluate(obj)) {
                return true;
            }
            i2++;
        }
    }
}

package org.apache.commons.collections.functors;

import java.io.Serializable;
import java.util.Collection;
import org.apache.commons.collections.Predicate;

/* JADX INFO: loaded from: classes20.dex */
public final class AllPredicate implements Predicate, Serializable {
    private static final long serialVersionUID = -3094696765038308799L;
    public final Predicate[] iPredicates;

    public AllPredicate(Predicate[] predicateArr) {
        this.iPredicates = predicateArr;
    }

    public static Predicate getInstance(Collection collection) {
        Predicate[] predicateArrValidate = FunctorUtils.validate(collection);
        if (predicateArrValidate.length == 0) {
            return TruePredicate.INSTANCE;
        }
        return predicateArrValidate.length == 1 ? predicateArrValidate[0] : new AllPredicate(predicateArrValidate);
    }

    public static Predicate getInstance(Predicate[] predicateArr) {
        FunctorUtils.validate(predicateArr);
        if (predicateArr.length == 0) {
            return TruePredicate.INSTANCE;
        }
        return predicateArr.length == 1 ? predicateArr[0] : new AllPredicate(FunctorUtils.copy(predicateArr));
    }

    @Override // org.apache.commons.collections.Predicate
    public final boolean evaluate(Object obj) {
        int i2 = 0;
        while (true) {
            Predicate[] predicateArr = this.iPredicates;
            if (i2 >= predicateArr.length) {
                return true;
            }
            if (!predicateArr[i2].evaluate(obj)) {
                return false;
            }
            i2++;
        }
    }
}

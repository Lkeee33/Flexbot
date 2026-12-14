package org.apache.commons.collections.functors;

import java.io.Serializable;
import java.util.Collection;
import org.apache.commons.collections.Predicate;

/* JADX INFO: loaded from: classes20.dex */
public final class NonePredicate implements Predicate, Serializable {
    private static final long serialVersionUID = 2007613066565892961L;
    public final Predicate[] iPredicates;

    public NonePredicate(Predicate[] predicateArr) {
        this.iPredicates = predicateArr;
    }

    public static Predicate getInstance(Collection collection) {
        Predicate[] predicateArrValidate = FunctorUtils.validate(collection);
        return predicateArrValidate.length == 0 ? TruePredicate.INSTANCE : new NonePredicate(predicateArrValidate);
    }

    public static Predicate getInstance(Predicate[] predicateArr) {
        FunctorUtils.validate(predicateArr);
        return predicateArr.length == 0 ? TruePredicate.INSTANCE : new NonePredicate(FunctorUtils.copy(predicateArr));
    }

    @Override // org.apache.commons.collections.Predicate
    public final boolean evaluate(Object obj) {
        int i2 = 0;
        while (true) {
            Predicate[] predicateArr = this.iPredicates;
            if (i2 >= predicateArr.length) {
                return true;
            }
            if (predicateArr[i2].evaluate(obj)) {
                return false;
            }
            i2++;
        }
    }
}

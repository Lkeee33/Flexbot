package com.jayway.jsonpath.internal.function;

import com.jayway.jsonpath.internal.EvaluationContext;
import com.jayway.jsonpath.internal.Path;
import com.jayway.jsonpath.internal.function.latebinding.ILateBindingValue;
import com.jayway.jsonpath.internal.path.EvaluationContextImpl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes16.dex */
public class Parameter {
    public Boolean evaluated = Boolean.FALSE;
    public String json;
    public ILateBindingValue lateBinding;
    public Path path;
    public ParamType type;

    public static void consume(Class cls, EvaluationContext evaluationContext, Collection collection, Object obj) {
        if (!((EvaluationContextImpl) evaluationContext).configuration.jsonProvider.isArray(obj)) {
            if (obj == null || !cls.isAssignableFrom(obj.getClass())) {
                return;
            }
            collection.add(obj);
            return;
        }
        for (Object obj2 : ((EvaluationContextImpl) evaluationContext).configuration.jsonProvider.toIterable(obj)) {
            if (obj2 != null && cls.isAssignableFrom(obj2.getClass())) {
                collection.add(obj2);
            } else if (obj2 != null && cls == String.class) {
                collection.add(obj2.toString());
            }
        }
    }

    public static <T> List<T> toList(Class<T> cls, EvaluationContext evaluationContext, List<Parameter> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<Parameter> it = list.iterator();
            while (it.hasNext()) {
                consume(cls, evaluationContext, arrayList, it.next().lateBinding.get());
            }
        }
        return arrayList;
    }
}

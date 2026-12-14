package com.withpersona.sdk2.jsonlogic.operations.data;

import com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation;
import com.withpersona.sdk2.jsonlogic.utils.AnyUtilsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Missing.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/operations/data/Missing;", "Lcom/withpersona/sdk2/jsonlogic/operation/StandardLogicOperation;", "<init>", "()V", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Missing implements StandardLogicOperation {
    public static final Missing INSTANCE = new Missing();

    private Missing() {
    }

    public static ArrayList evaluateLogic(Object obj, Object obj2) {
        List<Object> asList = AnyUtilsKt.getAsList(obj);
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : asList) {
            Missing missing = INSTANCE;
            Object objMo21380evaluateLogic = Var.INSTANCE.mo21380evaluateLogic(obj3, obj2);
            missing.getClass();
            if (objMo21380evaluateLogic != null && (!(objMo21380evaluateLogic instanceof String) || ((CharSequence) objMo21380evaluateLogic).length() != 0)) {
                obj3 = null;
            }
            if (obj3 != null) {
                arrayList.add(obj3);
            }
        }
        return arrayList;
    }

    @Override // com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation
    /* JADX INFO: renamed from: evaluateLogic, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object mo21380evaluateLogic(Object obj, Object obj2) {
        return evaluateLogic(obj, obj2);
    }
}

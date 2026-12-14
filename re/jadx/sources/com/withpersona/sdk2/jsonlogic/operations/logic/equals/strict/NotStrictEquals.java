package com.withpersona.sdk2.jsonlogic.operations.logic.equals.strict;

import androidx.compose.material3.internal.DropdownMenuPositionProvider$$ExternalSyntheticLambda0;
import com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: NotStrictEquals.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/operations/logic/equals/strict/NotStrictEquals;", "Lcom/withpersona/sdk2/jsonlogic/operation/StandardLogicOperation;", "Lcom/withpersona/sdk2/jsonlogic/operations/logic/equals/strict/StrictEqualsOperation;", "<init>", "()V", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NotStrictEquals implements StandardLogicOperation, StrictEqualsOperation {
    public static final NotStrictEquals INSTANCE = new NotStrictEquals();

    private NotStrictEquals() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean evaluateLogic$lambda$0(int i2, int i3) {
        return i2 == i3;
    }

    @Override // com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation
    /* JADX INFO: renamed from: evaluateLogic */
    public final Object mo21380evaluateLogic(Object obj, Object obj2) {
        return Boolean.valueOf(!super.compare(obj, new DropdownMenuPositionProvider$$ExternalSyntheticLambda0(2)));
    }

    @Override // com.withpersona.sdk2.jsonlogic.operations.ComparableUnwrapStrategy
    public final List<Comparable<?>> unwrapAsComparable(Comparable<?> comparable, Comparable<?> comparable2) {
        return unwrapAsComparableWithTypeSensitivity(comparable, comparable2);
    }
}

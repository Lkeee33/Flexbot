package kotlinx.datetime.internal.format;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: Add missing generic type declarations: [Target] */
/* JADX INFO: compiled from: FieldFormatDirective.kt */
/* JADX INFO: loaded from: classes20.dex */
public /* synthetic */ class UnsignedIntFieldFormatDirective$formatter$formatter$1<Target> extends FunctionReferenceImpl implements Function1<Target, Integer> {
    @Override // kotlin.jvm.functions.Function1
    public final Integer invoke(Object obj) {
        return (Integer) ((Accessor) this.receiver).getterNotNull(obj);
    }
}

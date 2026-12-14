package kotlinx.datetime.internal.format.parser;

/* JADX INFO: compiled from: ParserOperation.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface AssignableField<Object, Type> {
    String getName();

    Type trySetWithoutReassigning(Object object, Type type);
}

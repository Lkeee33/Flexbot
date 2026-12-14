package kotlinx.datetime.internal.format;

/* JADX INFO: compiled from: FieldSpec.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface FieldSpec<Target, Type> {
    Accessor<Target, Type> getAccessor();

    Type getDefaultValue();

    String getName();

    FieldSign<Target> getSign();
}

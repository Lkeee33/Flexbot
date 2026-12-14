package kotlinx.datetime.internal.format.formatter;

/* JADX INFO: compiled from: Formatter.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface FormatterStructure<T> {

    /* JADX INFO: compiled from: Formatter.kt */
    public static final class DefaultImpls {
        public static /* synthetic */ void format$default(FormatterStructure formatterStructure, Object obj, Appendable appendable, boolean z2, int i2, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: format");
            }
            if ((i2 & 4) != 0) {
                z2 = false;
            }
            formatterStructure.format(obj, appendable, z2);
        }
    }

    void format(T t2, Appendable appendable, boolean z2);
}

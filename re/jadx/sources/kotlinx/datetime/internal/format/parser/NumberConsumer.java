package kotlinx.datetime.internal.format.parser;

/* JADX INFO: compiled from: NumberConsumer.kt */
/* JADX INFO: loaded from: classes20.dex */
public abstract class NumberConsumer<Receiver> {
    public final Integer length;
    public final String whatThisExpects;

    public NumberConsumer(Integer num, String str) {
        this.length = num;
        this.whatThisExpects = str;
    }

    public abstract NumberConsumptionError consume(CharSequence charSequence, int i2, int i3, Object obj);

    public Integer getLength() {
        return this.length;
    }
}

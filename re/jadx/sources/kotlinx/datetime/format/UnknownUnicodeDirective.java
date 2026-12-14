package kotlinx.datetime.format;

/* JADX INFO: compiled from: Unicode.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class UnknownUnicodeDirective extends UnicodeFormat.Directive {
    public final int formatLength;
    public final char formatLetter;

    public UnknownUnicodeDirective(char c2, int i2) {
        super(0);
        this.formatLetter = c2;
        this.formatLength = i2;
    }

    @Override // kotlinx.datetime.format.UnicodeFormat.Directive
    public final int getFormatLength() {
        return this.formatLength;
    }

    @Override // kotlinx.datetime.format.UnicodeFormat.Directive
    public final char getFormatLetter() {
        return this.formatLetter;
    }
}

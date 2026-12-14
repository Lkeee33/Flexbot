package aws.sdk.kotlin.services.comprehend.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PartOfSpeechTagType.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0014\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0013\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*¨\u0006+"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType;", "", "<init>", "()V", "Companion", "Adj", "Adp", "Adv", "Aux", "Cconj", "Conj", "Det", "Intj", "Noun", "Num", "O", "Part", "Pron", "Propn", "Punct", "Sconj", "Sym", "Verb", "SdkUnknown", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Adj;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Adp;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Adv;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Aux;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Cconj;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Conj;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Det;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Intj;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Noun;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Num;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$O;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Part;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Pron;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Propn;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Punct;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Sconj;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$SdkUnknown;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Sym;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Verb;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PartOfSpeechTagType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<PartOfSpeechTagType> values = CollectionsKt__CollectionsKt.listOf((Object[]) new PartOfSpeechTagType[]{Adj.INSTANCE, Adp.INSTANCE, Adv.INSTANCE, Aux.INSTANCE, Cconj.INSTANCE, Conj.INSTANCE, Det.INSTANCE, Intj.INSTANCE, Noun.INSTANCE, Num.INSTANCE, O.INSTANCE, Part.INSTANCE, Pron.INSTANCE, Propn.INSTANCE, Punct.INSTANCE, Sconj.INSTANCE, Sym.INSTANCE, Verb.INSTANCE});

    /* JADX INFO: compiled from: PartOfSpeechTagType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Adj;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Adj extends PartOfSpeechTagType {
        public static final Adj INSTANCE = new Adj();
        private static final String value = "ADJ";

        private Adj() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.PartOfSpeechTagType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Adj";
        }
    }

    /* JADX INFO: compiled from: PartOfSpeechTagType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Adp;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Adp extends PartOfSpeechTagType {
        public static final Adp INSTANCE = new Adp();
        private static final String value = "ADP";

        private Adp() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.PartOfSpeechTagType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Adp";
        }
    }

    /* JADX INFO: compiled from: PartOfSpeechTagType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Adv;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Adv extends PartOfSpeechTagType {
        public static final Adv INSTANCE = new Adv();
        private static final String value = "ADV";

        private Adv() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.PartOfSpeechTagType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Adv";
        }
    }

    /* JADX INFO: compiled from: PartOfSpeechTagType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Aux;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Aux extends PartOfSpeechTagType {
        public static final Aux INSTANCE = new Aux();
        private static final String value = "AUX";

        private Aux() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.PartOfSpeechTagType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Aux";
        }
    }

    /* JADX INFO: compiled from: PartOfSpeechTagType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Cconj;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Cconj extends PartOfSpeechTagType {
        public static final Cconj INSTANCE = new Cconj();
        private static final String value = "CCONJ";

        private Cconj() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.PartOfSpeechTagType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Cconj";
        }
    }

    /* JADX INFO: compiled from: PartOfSpeechTagType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType;", "values", "Ljava/util/List;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static PartOfSpeechTagType fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case 79:
                    if (value.equals("O")) {
                        return O.INSTANCE;
                    }
                    break;
                case 64647:
                    if (value.equals("ADJ")) {
                        return Adj.INSTANCE;
                    }
                    break;
                case 64653:
                    if (value.equals("ADP")) {
                        return Adp.INSTANCE;
                    }
                    break;
                case 64659:
                    if (value.equals("ADV")) {
                        return Adv.INSTANCE;
                    }
                    break;
                case 65188:
                    if (value.equals("AUX")) {
                        return Aux.INSTANCE;
                    }
                    break;
                case 67571:
                    if (value.equals("DET")) {
                        return Det.INSTANCE;
                    }
                    break;
                case 77670:
                    if (value.equals("NUM")) {
                        return Num.INSTANCE;
                    }
                    break;
                case 82599:
                    if (value.equals("SYM")) {
                        return Sym.INSTANCE;
                    }
                    break;
                case 2074408:
                    if (value.equals("CONJ")) {
                        return Conj.INSTANCE;
                    }
                    break;
                case 2252379:
                    if (value.equals("INTJ")) {
                        return Intj.INSTANCE;
                    }
                    break;
                case 2402330:
                    if (value.equals("NOUN")) {
                        return Noun.INSTANCE;
                    }
                    break;
                case 2448371:
                    if (value.equals("PART")) {
                        return Part.INSTANCE;
                    }
                    break;
                case 2464609:
                    if (value.equals("PRON")) {
                        return Pron.INSTANCE;
                    }
                    break;
                case 2630943:
                    if (value.equals("VERB")) {
                        return Verb.INSTANCE;
                    }
                    break;
                case 63950315:
                    if (value.equals("CCONJ")) {
                        return Cconj.INSTANCE;
                    }
                    break;
                case 76403019:
                    if (value.equals("PROPN")) {
                        return Propn.INSTANCE;
                    }
                    break;
                case 76491034:
                    if (value.equals("PUNCT")) {
                        return Punct.INSTANCE;
                    }
                    break;
                case 78726651:
                    if (value.equals("SCONJ")) {
                        return Sconj.INSTANCE;
                    }
                    break;
            }
            return new SdkUnknown(value);
        }
    }

    /* JADX INFO: compiled from: PartOfSpeechTagType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Conj;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Conj extends PartOfSpeechTagType {
        public static final Conj INSTANCE = new Conj();
        private static final String value = "CONJ";

        private Conj() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.PartOfSpeechTagType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Conj";
        }
    }

    /* JADX INFO: compiled from: PartOfSpeechTagType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Det;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Det extends PartOfSpeechTagType {
        public static final Det INSTANCE = new Det();
        private static final String value = "DET";

        private Det() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.PartOfSpeechTagType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Det";
        }
    }

    /* JADX INFO: compiled from: PartOfSpeechTagType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Intj;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Intj extends PartOfSpeechTagType {
        public static final Intj INSTANCE = new Intj();
        private static final String value = "INTJ";

        private Intj() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.PartOfSpeechTagType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Intj";
        }
    }

    /* JADX INFO: compiled from: PartOfSpeechTagType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Noun;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Noun extends PartOfSpeechTagType {
        public static final Noun INSTANCE = new Noun();
        private static final String value = "NOUN";

        private Noun() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.PartOfSpeechTagType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Noun";
        }
    }

    /* JADX INFO: compiled from: PartOfSpeechTagType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Num;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Num extends PartOfSpeechTagType {
        public static final Num INSTANCE = new Num();
        private static final String value = "NUM";

        private Num() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.PartOfSpeechTagType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Num";
        }
    }

    /* JADX INFO: compiled from: PartOfSpeechTagType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$O;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class O extends PartOfSpeechTagType {
        public static final O INSTANCE = new O();
        private static final String value = "O";

        private O() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.PartOfSpeechTagType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "O";
        }
    }

    /* JADX INFO: compiled from: PartOfSpeechTagType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Part;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Part extends PartOfSpeechTagType {
        public static final Part INSTANCE = new Part();
        private static final String value = "PART";

        private Part() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.PartOfSpeechTagType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Part";
        }
    }

    /* JADX INFO: compiled from: PartOfSpeechTagType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Pron;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Pron extends PartOfSpeechTagType {
        public static final Pron INSTANCE = new Pron();
        private static final String value = "PRON";

        private Pron() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.PartOfSpeechTagType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Pron";
        }
    }

    /* JADX INFO: compiled from: PartOfSpeechTagType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Propn;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Propn extends PartOfSpeechTagType {
        public static final Propn INSTANCE = new Propn();
        private static final String value = "PROPN";

        private Propn() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.PartOfSpeechTagType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Propn";
        }
    }

    /* JADX INFO: compiled from: PartOfSpeechTagType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Punct;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Punct extends PartOfSpeechTagType {
        public static final Punct INSTANCE = new Punct();
        private static final String value = "PUNCT";

        private Punct() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.PartOfSpeechTagType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Punct";
        }
    }

    /* JADX INFO: compiled from: PartOfSpeechTagType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Sconj;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Sconj extends PartOfSpeechTagType {
        public static final Sconj INSTANCE = new Sconj();
        private static final String value = "SCONJ";

        private Sconj() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.PartOfSpeechTagType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Sconj";
        }
    }

    /* JADX INFO: compiled from: PartOfSpeechTagType.kt */
    public static final class SdkUnknown extends PartOfSpeechTagType {
        public final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SdkUnknown(String value) {
            super(0);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static SdkUnknown copy$default(SdkUnknown sdkUnknown, String value, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                value = sdkUnknown.value;
            }
            sdkUnknown.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            return new SdkUnknown(value);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SdkUnknown) && Intrinsics.areEqual(this.value, ((SdkUnknown) obj).value);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.PartOfSpeechTagType
        public final String getValue() {
            return this.value;
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        public final String toString() {
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.value, new StringBuilder("SdkUnknown("));
        }
    }

    /* JADX INFO: compiled from: PartOfSpeechTagType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Sym;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Sym extends PartOfSpeechTagType {
        public static final Sym INSTANCE = new Sym();
        private static final String value = "SYM";

        private Sym() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.PartOfSpeechTagType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Sym";
        }
    }

    /* JADX INFO: compiled from: PartOfSpeechTagType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType$Verb;", "Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTagType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Verb extends PartOfSpeechTagType {
        public static final Verb INSTANCE = new Verb();
        private static final String value = "VERB";

        private Verb() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.PartOfSpeechTagType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Verb";
        }
    }

    private PartOfSpeechTagType() {
    }

    public /* synthetic */ PartOfSpeechTagType(int i2) {
        this();
    }

    public abstract String getValue();
}

package aws.sdk.kotlin.services.polly.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceId.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000¢\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\bh\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:f\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghi\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001´\u0001jklmnopqrstuvwxyz{|}~\u007f\u0080\u0001\u0081\u0001\u0082\u0001\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001\u0088\u0001\u0089\u0001\u008a\u0001\u008b\u0001\u008c\u0001\u008d\u0001\u008e\u0001\u008f\u0001\u0090\u0001\u0091\u0001\u0092\u0001\u0093\u0001\u0094\u0001\u0095\u0001\u0096\u0001\u0097\u0001\u0098\u0001\u0099\u0001\u009a\u0001\u009b\u0001\u009c\u0001\u009d\u0001\u009e\u0001\u009f\u0001 \u0001¡\u0001¢\u0001£\u0001¤\u0001¥\u0001¦\u0001§\u0001¨\u0001©\u0001ª\u0001«\u0001¬\u0001\u00ad\u0001®\u0001¯\u0001°\u0001±\u0001²\u0001³\u0001´\u0001µ\u0001¶\u0001·\u0001¸\u0001¹\u0001º\u0001»\u0001¼\u0001½\u0001¾\u0001¿\u0001À\u0001Á\u0001Â\u0001Ã\u0001Ä\u0001Å\u0001Æ\u0001Ç\u0001È\u0001É\u0001Ê\u0001Ë\u0001Ì\u0001Í\u0001Î\u0001¨\u0006Ï\u0001"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId;", "", "<init>", "()V", "Companion", "Aditi", "Adriano", "Amy", "Andres", "Aria", "Arlet", "Arthur", "Astrid", "Ayanda", "Bianca", "Brian", "Burcu", "Camila", "Carla", "Carmen", "Celine", "Chantal", "Conchita", "Cristiano", "Daniel", "Danielle", "Dora", "Elin", "Emma", "Enrique", "Ewa", "Filiz", "Gabrielle", "Geraint", "Giorgio", "Gregory", "Gwyneth", "Hala", "Hannah", "Hans", "Hiujin", "Ida", "Ines", "Isabelle", "Ivy", "Jacek", "Jan", "Jasmine", "Jihye", "Jitka", "Joanna", "Joey", "Justin", "Kajal", "Karl", "Kazuha", "Kendra", "Kevin", "Kimberly", "Laura", "Lea", "Liam", "Lisa", "Liv", "Lotte", "Lucia", "Lupe", "Mads", "Maja", "Marlene", "Mathieu", "Matthew", "Maxim", "Mia", "Miguel", "Mizuki", "Naja", "Niamh", "Nicole", "Ola", "Olivia", "Pedro", "Penelope", "Raveena", "Remi", "Ricardo", "Ruben", "Russell", "Ruth", "Sabrina", "Salli", "Seoyeon", "Sergio", "Sofie", "Stephen", "Suvi", "Takumi", "Tatyana", "Thiago", "Tomoko", "Vicki", "Vitoria", "Zayd", "Zeina", "Zhiyu", "SdkUnknown", "Laws/sdk/kotlin/services/polly/model/VoiceId$Aditi;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Adriano;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Amy;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Andres;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Aria;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Arlet;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Arthur;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Astrid;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Ayanda;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Bianca;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Brian;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Burcu;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Camila;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Carla;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Carmen;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Celine;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Chantal;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Conchita;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Cristiano;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Daniel;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Danielle;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Dora;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Elin;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Emma;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Enrique;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Ewa;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Filiz;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Gabrielle;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Geraint;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Giorgio;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Gregory;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Gwyneth;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Hala;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Hannah;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Hans;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Hiujin;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Ida;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Ines;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Isabelle;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Ivy;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Jacek;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Jan;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Jasmine;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Jihye;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Jitka;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Joanna;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Joey;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Justin;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Kajal;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Karl;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Kazuha;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Kendra;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Kevin;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Kimberly;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Laura;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Lea;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Liam;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Lisa;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Liv;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Lotte;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Lucia;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Lupe;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Mads;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Maja;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Marlene;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Mathieu;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Matthew;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Maxim;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Mia;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Miguel;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Mizuki;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Naja;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Niamh;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Nicole;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Ola;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Olivia;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Pedro;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Penelope;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Raveena;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Remi;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Ricardo;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Ruben;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Russell;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Ruth;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Sabrina;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Salli;", "Laws/sdk/kotlin/services/polly/model/VoiceId$SdkUnknown;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Seoyeon;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Sergio;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Sofie;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Stephen;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Suvi;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Takumi;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Tatyana;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Thiago;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Tomoko;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Vicki;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Vitoria;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Zayd;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Zeina;", "Laws/sdk/kotlin/services/polly/model/VoiceId$Zhiyu;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class VoiceId {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<VoiceId> values = CollectionsKt__CollectionsKt.listOf((Object[]) new VoiceId[]{Aditi.INSTANCE, Adriano.INSTANCE, Amy.INSTANCE, Andres.INSTANCE, Aria.INSTANCE, Arlet.INSTANCE, Arthur.INSTANCE, Astrid.INSTANCE, Ayanda.INSTANCE, Bianca.INSTANCE, Brian.INSTANCE, Burcu.INSTANCE, Camila.INSTANCE, Carla.INSTANCE, Carmen.INSTANCE, Celine.INSTANCE, Chantal.INSTANCE, Conchita.INSTANCE, Cristiano.INSTANCE, Daniel.INSTANCE, Danielle.INSTANCE, Dora.INSTANCE, Elin.INSTANCE, Emma.INSTANCE, Enrique.INSTANCE, Ewa.INSTANCE, Filiz.INSTANCE, Gabrielle.INSTANCE, Geraint.INSTANCE, Giorgio.INSTANCE, Gregory.INSTANCE, Gwyneth.INSTANCE, Hala.INSTANCE, Hannah.INSTANCE, Hans.INSTANCE, Hiujin.INSTANCE, Ida.INSTANCE, Ines.INSTANCE, Isabelle.INSTANCE, Ivy.INSTANCE, Jacek.INSTANCE, Jan.INSTANCE, Jasmine.INSTANCE, Jihye.INSTANCE, Jitka.INSTANCE, Joanna.INSTANCE, Joey.INSTANCE, Justin.INSTANCE, Kajal.INSTANCE, Karl.INSTANCE, Kazuha.INSTANCE, Kendra.INSTANCE, Kevin.INSTANCE, Kimberly.INSTANCE, Laura.INSTANCE, Lea.INSTANCE, Liam.INSTANCE, Lisa.INSTANCE, Liv.INSTANCE, Lotte.INSTANCE, Lucia.INSTANCE, Lupe.INSTANCE, Mads.INSTANCE, Maja.INSTANCE, Marlene.INSTANCE, Mathieu.INSTANCE, Matthew.INSTANCE, Maxim.INSTANCE, Mia.INSTANCE, Miguel.INSTANCE, Mizuki.INSTANCE, Naja.INSTANCE, Niamh.INSTANCE, Nicole.INSTANCE, Ola.INSTANCE, Olivia.INSTANCE, Pedro.INSTANCE, Penelope.INSTANCE, Raveena.INSTANCE, Remi.INSTANCE, Ricardo.INSTANCE, Ruben.INSTANCE, Russell.INSTANCE, Ruth.INSTANCE, Sabrina.INSTANCE, Salli.INSTANCE, Seoyeon.INSTANCE, Sergio.INSTANCE, Sofie.INSTANCE, Stephen.INSTANCE, Suvi.INSTANCE, Takumi.INSTANCE, Tatyana.INSTANCE, Thiago.INSTANCE, Tomoko.INSTANCE, Vicki.INSTANCE, Vitoria.INSTANCE, Zayd.INSTANCE, Zeina.INSTANCE, Zhiyu.INSTANCE});

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Aditi;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Aditi extends VoiceId {
        public static final Aditi INSTANCE = new Aditi();
        private static final String value = "Aditi";

        private Aditi() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Aditi";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Adriano;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Adriano extends VoiceId {
        public static final Adriano INSTANCE = new Adriano();
        private static final String value = "Adriano";

        private Adriano() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Adriano";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Amy;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Amy extends VoiceId {
        public static final Amy INSTANCE = new Amy();
        private static final String value = "Amy";

        private Amy() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Amy";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Andres;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Andres extends VoiceId {
        public static final Andres INSTANCE = new Andres();
        private static final String value = "Andres";

        private Andres() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Andres";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Aria;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Aria extends VoiceId {
        public static final Aria INSTANCE = new Aria();
        private static final String value = "Aria";

        private Aria() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Aria";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Arlet;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Arlet extends VoiceId {
        public static final Arlet INSTANCE = new Arlet();
        private static final String value = "Arlet";

        private Arlet() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Arlet";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Arthur;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Arthur extends VoiceId {
        public static final Arthur INSTANCE = new Arthur();
        private static final String value = "Arthur";

        private Arthur() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Arthur";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Astrid;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Astrid extends VoiceId {
        public static final Astrid INSTANCE = new Astrid();
        private static final String value = "Astrid";

        private Astrid() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Astrid";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Ayanda;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Ayanda extends VoiceId {
        public static final Ayanda INSTANCE = new Ayanda();
        private static final String value = "Ayanda";

        private Ayanda() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Ayanda";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Bianca;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Bianca extends VoiceId {
        public static final Bianca INSTANCE = new Bianca();
        private static final String value = "Bianca";

        private Bianca() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Bianca";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Brian;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Brian extends VoiceId {
        public static final Brian INSTANCE = new Brian();
        private static final String value = "Brian";

        private Brian() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Brian";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Burcu;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Burcu extends VoiceId {
        public static final Burcu INSTANCE = new Burcu();
        private static final String value = "Burcu";

        private Burcu() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Burcu";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Camila;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Camila extends VoiceId {
        public static final Camila INSTANCE = new Camila();
        private static final String value = "Camila";

        private Camila() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Camila";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Carla;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Carla extends VoiceId {
        public static final Carla INSTANCE = new Carla();
        private static final String value = "Carla";

        private Carla() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Carla";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Carmen;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Carmen extends VoiceId {
        public static final Carmen INSTANCE = new Carmen();
        private static final String value = "Carmen";

        private Carmen() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Carmen";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Celine;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Celine extends VoiceId {
        public static final Celine INSTANCE = new Celine();
        private static final String value = "Celine";

        private Celine() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Celine";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Chantal;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Chantal extends VoiceId {
        public static final Chantal INSTANCE = new Chantal();
        private static final String value = "Chantal";

        private Chantal() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Chantal";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "values", "Ljava/util/List;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static VoiceId fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -2140701056:
                    if (value.equals("Hannah")) {
                        return Hannah.INSTANCE;
                    }
                    break;
                case -2133107941:
                    if (value.equals("Hiujin")) {
                        return Hiujin.INSTANCE;
                    }
                    break;
                case -2081480769:
                    if (value.equals("Gabrielle")) {
                        return Gabrielle.INSTANCE;
                    }
                    break;
                case -2070900347:
                    if (value.equals("Joanna")) {
                        return Joanna.INSTANCE;
                    }
                    break;
                case -2064817359:
                    if (value.equals("Justin")) {
                        return Justin.INSTANCE;
                    }
                    break;
                case -2054449174:
                    if (value.equals("Kazuha")) {
                        return Kazuha.INSTANCE;
                    }
                    break;
                case -2051128609:
                    if (value.equals("Kendra")) {
                        return Kendra.INSTANCE;
                    }
                    break;
                case -1990368815:
                    if (value.equals("Miguel")) {
                        return Miguel.INSTANCE;
                    }
                    break;
                case -1989802603:
                    if (value.equals("Mizuki")) {
                        return Mizuki.INSTANCE;
                    }
                    break;
                case -1961864384:
                    if (value.equals("Nicole")) {
                        return Nicole.INSTANCE;
                    }
                    break;
                case -1930279294:
                    if (value.equals("Olivia")) {
                        return Olivia.INSTANCE;
                    }
                    break;
                case -1922137868:
                    if (value.equals("Cristiano")) {
                        return Cristiano.INSTANCE;
                    }
                    break;
                case -1891357971:
                    if (value.equals("Chantal")) {
                        return Chantal.INSTANCE;
                    }
                    break;
                case -1821973619:
                    if (value.equals("Sergio")) {
                        return Sergio.INSTANCE;
                    }
                    break;
                case -1797233517:
                    if (value.equals("Takumi")) {
                        return Takumi.INSTANCE;
                    }
                    break;
                case -1791033554:
                    if (value.equals("Marlene")) {
                        return Marlene.INSTANCE;
                    }
                    break;
                case -1790847852:
                    if (value.equals("Thiago")) {
                        return Thiago.INSTANCE;
                    }
                    break;
                case -1789302095:
                    if (value.equals("Mathieu")) {
                        return Mathieu.INSTANCE;
                    }
                    break;
                case -1788945562:
                    if (value.equals("Matthew")) {
                        return Matthew.INSTANCE;
                    }
                    break;
                case -1784250463:
                    if (value.equals("Tomoko")) {
                        return Tomoko.INSTANCE;
                    }
                    break;
                case -1644996902:
                    if (value.equals("Raveena")) {
                        return Raveena.INSTANCE;
                    }
                    break;
                case -1433617560:
                    if (value.equals("Ricardo")) {
                        return Ricardo.INSTANCE;
                    }
                    break;
                case -1074767422:
                    if (value.equals("Russell")) {
                        return Russell.INSTANCE;
                    }
                    break;
                case -775572514:
                    if (value.equals("Sabrina")) {
                        return Sabrina.INSTANCE;
                    }
                    break;
                case -648845400:
                    if (value.equals("Seoyeon")) {
                        return Seoyeon.INSTANCE;
                    }
                    break;
                case -520400627:
                    if (value.equals("Kimberly")) {
                        return Kimberly.INSTANCE;
                    }
                    break;
                case -518293009:
                    if (value.equals("Conchita")) {
                        return Conchita.INSTANCE;
                    }
                    break;
                case -228908891:
                    if (value.equals("Stephen")) {
                        return Stephen.INSTANCE;
                    }
                    break;
                case -157620145:
                    if (value.equals("Jasmine")) {
                        return Jasmine.INSTANCE;
                    }
                    break;
                case 65965:
                    if (value.equals("Amy")) {
                        return Amy.INSTANCE;
                    }
                    break;
                case 70095:
                    if (value.equals("Ewa")) {
                        return Ewa.INSTANCE;
                    }
                    break;
                case 73350:
                    if (value.equals("Ida")) {
                        return Ida.INSTANCE;
                    }
                    break;
                case 73932:
                    if (value.equals("Ivy")) {
                        return Ivy.INSTANCE;
                    }
                    break;
                case 74231:
                    if (value.equals("Jan")) {
                        return Jan.INSTANCE;
                    }
                    break;
                case 76264:
                    if (value.equals("Lea")) {
                        return Lea.INSTANCE;
                    }
                    break;
                case 76409:
                    if (value.equals("Liv")) {
                        return Liv.INSTANCE;
                    }
                    break;
                case 77349:
                    if (value.equals("Mia")) {
                        return Mia.INSTANCE;
                    }
                    break;
                case 79364:
                    if (value.equals("Ola")) {
                        return Ola.INSTANCE;
                    }
                    break;
                case 2049321:
                    if (value.equals("Aria")) {
                        return Aria.INSTANCE;
                    }
                    break;
                case 2136090:
                    if (value.equals("Dora")) {
                        return Dora.INSTANCE;
                    }
                    break;
                case 2162732:
                    if (value.equals("Elin")) {
                        return Elin.INSTANCE;
                    }
                    break;
                case 2163804:
                    if (value.equals("Emma")) {
                        return Emma.INSTANCE;
                    }
                    break;
                case 2241614:
                    if (value.equals("Hala")) {
                        return Hala.INSTANCE;
                    }
                    break;
                case 2241694:
                    if (value.equals("Hans")) {
                        return Hans.INSTANCE;
                    }
                    break;
                case 2283699:
                    if (value.equals("Ines")) {
                        return Ines.INSTANCE;
                    }
                    break;
                case 2314457:
                    if (value.equals("Joey")) {
                        return Joey.INSTANCE;
                    }
                    break;
                case 2331184:
                    if (value.equals("Karl")) {
                        return Karl.INSTANCE;
                    }
                    break;
                case 2368137:
                    if (value.equals("Liam")) {
                        return Liam.INSTANCE;
                    }
                    break;
                case 2368683:
                    if (value.equals("Lisa")) {
                        return Lisa.INSTANCE;
                    }
                    break;
                case 2380126:
                    if (value.equals("Lupe")) {
                        return Lupe.INSTANCE;
                    }
                    break;
                case 2390339:
                    if (value.equals("Mads")) {
                        return Mads.INSTANCE;
                    }
                    break;
                case 2390507:
                    if (value.equals("Maja")) {
                        return Maja.INSTANCE;
                    }
                    break;
                case 2420298:
                    if (value.equals("Naja")) {
                        return Naja.INSTANCE;
                    }
                    break;
                case 2543407:
                    if (value.equals("Remi")) {
                        return Remi.INSTANCE;
                    }
                    break;
                case 2558999:
                    if (value.equals("Ruth")) {
                        return Ruth.INSTANCE;
                    }
                    break;
                case 2588853:
                    if (value.equals("Suvi")) {
                        return Suvi.INSTANCE;
                    }
                    break;
                case 2778258:
                    if (value.equals("Zayd")) {
                        return Zayd.INSTANCE;
                    }
                    break;
                case 63112571:
                    if (value.equals("Aditi")) {
                        return Aditi.INSTANCE;
                    }
                    break;
                case 63532074:
                    if (value.equals("Arlet")) {
                        return Arlet.INSTANCE;
                    }
                    break;
                case 64452582:
                    if (value.equals("Brian")) {
                        return Brian.INSTANCE;
                    }
                    break;
                case 64550673:
                    if (value.equals("Burcu")) {
                        return Burcu.INSTANCE;
                    }
                    break;
                case 64878633:
                    if (value.equals("Carla")) {
                        return Carla.INSTANCE;
                    }
                    break;
                case 67881690:
                    if (value.equals("Filiz")) {
                        return Filiz.INSTANCE;
                    }
                    break;
                case 70972929:
                    if (value.equals("Enrique")) {
                        return Enrique.INSTANCE;
                    }
                    break;
                case 71328658:
                    if (value.equals("Jacek")) {
                        return Jacek.INSTANCE;
                    }
                    break;
                case 71572405:
                    if (value.equals("Jihye")) {
                        return Jihye.INSTANCE;
                    }
                    break;
                case 71583499:
                    if (value.equals("Jitka")) {
                        return Jitka.INSTANCE;
                    }
                    break;
                case 72258783:
                    if (value.equals("Kajal")) {
                        return Kajal.INSTANCE;
                    }
                    break;
                case 72389729:
                    if (value.equals("Kevin")) {
                        return Kevin.INSTANCE;
                    }
                    break;
                case 73193391:
                    if (value.equals("Laura")) {
                        return Laura.INSTANCE;
                    }
                    break;
                case 73609570:
                    if (value.equals("Lotte")) {
                        return Lotte.INSTANCE;
                    }
                    break;
                case 73771634:
                    if (value.equals("Lucia")) {
                        return Lucia.INSTANCE;
                    }
                    break;
                case 74119528:
                    if (value.equals("Maxim")) {
                        return Maxim.INSTANCE;
                    }
                    break;
                case 75259393:
                    if (value.equals("Niamh")) {
                        return Niamh.INSTANCE;
                    }
                    break;
                case 76990316:
                    if (value.equals("Pedro")) {
                        return Pedro.INSTANCE;
                    }
                    break;
                case 79311688:
                    if (value.equals("Ruben")) {
                        return Ruben.INSTANCE;
                    }
                    break;
                case 79649211:
                    if (value.equals("Salli")) {
                        return Salli.INSTANCE;
                    }
                    break;
                case 80060422:
                    if (value.equals("Sofie")) {
                        return Sofie.INSTANCE;
                    }
                    break;
                case 82649422:
                    if (value.equals("Vicki")) {
                        return Vicki.INSTANCE;
                    }
                    break;
                case 86230193:
                    if (value.equals("Zeina")) {
                        return Zeina.INSTANCE;
                    }
                    break;
                case 86319927:
                    if (value.equals("Zhiyu")) {
                        return Zhiyu.INSTANCE;
                    }
                    break;
                case 128755394:
                    if (value.equals("Tatyana")) {
                        return Tatyana.INSTANCE;
                    }
                    break;
                case 230492619:
                    if (value.equals("Isabelle")) {
                        return Isabelle.INSTANCE;
                    }
                    break;
                case 380274500:
                    if (value.equals("Penelope")) {
                        return Penelope.INSTANCE;
                    }
                    break;
                case 529618408:
                    if (value.equals("Adriano")) {
                        return Adriano.INSTANCE;
                    }
                    break;
                case 1588071714:
                    if (value.equals("Geraint")) {
                        return Geraint.INSTANCE;
                    }
                    break;
                case 1689822072:
                    if (value.equals("Danielle")) {
                        return Danielle.INSTANCE;
                    }
                    break;
                case 1700322120:
                    if (value.equals("Giorgio")) {
                        return Giorgio.INSTANCE;
                    }
                    break;
                case 1948429545:
                    if (value.equals("Gregory")) {
                        return Gregory.INSTANCE;
                    }
                    break;
                case 1965574025:
                    if (value.equals("Andres")) {
                        return Andres.INSTANCE;
                    }
                    break;
                case 1969735650:
                    if (value.equals("Arthur")) {
                        return Arthur.INSTANCE;
                    }
                    break;
                case 1970668395:
                    if (value.equals("Astrid")) {
                        return Astrid.INSTANCE;
                    }
                    break;
                case 1975639490:
                    if (value.equals("Ayanda")) {
                        return Ayanda.INSTANCE;
                    }
                    break;
                case 1989492274:
                    if (value.equals("Bianca")) {
                        return Bianca.INSTANCE;
                    }
                    break;
                case 2011086223:
                    if (value.equals("Camila")) {
                        return Camila.INSTANCE;
                    }
                    break;
                case 2011238818:
                    if (value.equals("Carmen")) {
                        return Carmen.INSTANCE;
                    }
                    break;
                case 2014750582:
                    if (value.equals("Celine")) {
                        return Celine.INSTANCE;
                    }
                    break;
                case 2039744959:
                    if (value.equals("Daniel")) {
                        return Daniel.INSTANCE;
                    }
                    break;
                case 2110244692:
                    if (value.equals("Gwyneth")) {
                        return Gwyneth.INSTANCE;
                    }
                    break;
                case 2132514236:
                    if (value.equals("Vitoria")) {
                        return Vitoria.INSTANCE;
                    }
                    break;
            }
            return new SdkUnknown(value);
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Conchita;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Conchita extends VoiceId {
        public static final Conchita INSTANCE = new Conchita();
        private static final String value = "Conchita";

        private Conchita() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Conchita";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Cristiano;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Cristiano extends VoiceId {
        public static final Cristiano INSTANCE = new Cristiano();
        private static final String value = "Cristiano";

        private Cristiano() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Cristiano";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Daniel;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Daniel extends VoiceId {
        public static final Daniel INSTANCE = new Daniel();
        private static final String value = "Daniel";

        private Daniel() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Daniel";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Danielle;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Danielle extends VoiceId {
        public static final Danielle INSTANCE = new Danielle();
        private static final String value = "Danielle";

        private Danielle() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Danielle";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Dora;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dora extends VoiceId {
        public static final Dora INSTANCE = new Dora();
        private static final String value = "Dora";

        private Dora() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Dora";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Elin;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Elin extends VoiceId {
        public static final Elin INSTANCE = new Elin();
        private static final String value = "Elin";

        private Elin() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Elin";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Emma;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Emma extends VoiceId {
        public static final Emma INSTANCE = new Emma();
        private static final String value = "Emma";

        private Emma() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Emma";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Enrique;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Enrique extends VoiceId {
        public static final Enrique INSTANCE = new Enrique();
        private static final String value = "Enrique";

        private Enrique() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Enrique";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Ewa;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Ewa extends VoiceId {
        public static final Ewa INSTANCE = new Ewa();
        private static final String value = "Ewa";

        private Ewa() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Ewa";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Filiz;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Filiz extends VoiceId {
        public static final Filiz INSTANCE = new Filiz();
        private static final String value = "Filiz";

        private Filiz() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Filiz";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Gabrielle;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Gabrielle extends VoiceId {
        public static final Gabrielle INSTANCE = new Gabrielle();
        private static final String value = "Gabrielle";

        private Gabrielle() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Gabrielle";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Geraint;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Geraint extends VoiceId {
        public static final Geraint INSTANCE = new Geraint();
        private static final String value = "Geraint";

        private Geraint() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Geraint";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Giorgio;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Giorgio extends VoiceId {
        public static final Giorgio INSTANCE = new Giorgio();
        private static final String value = "Giorgio";

        private Giorgio() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Giorgio";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Gregory;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Gregory extends VoiceId {
        public static final Gregory INSTANCE = new Gregory();
        private static final String value = "Gregory";

        private Gregory() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Gregory";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Gwyneth;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Gwyneth extends VoiceId {
        public static final Gwyneth INSTANCE = new Gwyneth();
        private static final String value = "Gwyneth";

        private Gwyneth() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Gwyneth";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Hala;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Hala extends VoiceId {
        public static final Hala INSTANCE = new Hala();
        private static final String value = "Hala";

        private Hala() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Hala";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Hannah;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Hannah extends VoiceId {
        public static final Hannah INSTANCE = new Hannah();
        private static final String value = "Hannah";

        private Hannah() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Hannah";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Hans;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Hans extends VoiceId {
        public static final Hans INSTANCE = new Hans();
        private static final String value = "Hans";

        private Hans() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Hans";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Hiujin;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Hiujin extends VoiceId {
        public static final Hiujin INSTANCE = new Hiujin();
        private static final String value = "Hiujin";

        private Hiujin() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Hiujin";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Ida;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Ida extends VoiceId {
        public static final Ida INSTANCE = new Ida();
        private static final String value = "Ida";

        private Ida() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Ida";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Ines;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Ines extends VoiceId {
        public static final Ines INSTANCE = new Ines();
        private static final String value = "Ines";

        private Ines() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Ines";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Isabelle;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Isabelle extends VoiceId {
        public static final Isabelle INSTANCE = new Isabelle();
        private static final String value = "Isabelle";

        private Isabelle() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Isabelle";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Ivy;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Ivy extends VoiceId {
        public static final Ivy INSTANCE = new Ivy();
        private static final String value = "Ivy";

        private Ivy() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Ivy";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Jacek;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Jacek extends VoiceId {
        public static final Jacek INSTANCE = new Jacek();
        private static final String value = "Jacek";

        private Jacek() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Jacek";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Jan;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Jan extends VoiceId {
        public static final Jan INSTANCE = new Jan();
        private static final String value = "Jan";

        private Jan() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Jan";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Jasmine;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Jasmine extends VoiceId {
        public static final Jasmine INSTANCE = new Jasmine();
        private static final String value = "Jasmine";

        private Jasmine() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Jasmine";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Jihye;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Jihye extends VoiceId {
        public static final Jihye INSTANCE = new Jihye();
        private static final String value = "Jihye";

        private Jihye() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Jihye";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Jitka;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Jitka extends VoiceId {
        public static final Jitka INSTANCE = new Jitka();
        private static final String value = "Jitka";

        private Jitka() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Jitka";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Joanna;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Joanna extends VoiceId {
        public static final Joanna INSTANCE = new Joanna();
        private static final String value = "Joanna";

        private Joanna() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Joanna";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Joey;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Joey extends VoiceId {
        public static final Joey INSTANCE = new Joey();
        private static final String value = "Joey";

        private Joey() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Joey";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Justin;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Justin extends VoiceId {
        public static final Justin INSTANCE = new Justin();
        private static final String value = "Justin";

        private Justin() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Justin";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Kajal;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Kajal extends VoiceId {
        public static final Kajal INSTANCE = new Kajal();
        private static final String value = "Kajal";

        private Kajal() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Kajal";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Karl;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Karl extends VoiceId {
        public static final Karl INSTANCE = new Karl();
        private static final String value = "Karl";

        private Karl() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Karl";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Kazuha;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Kazuha extends VoiceId {
        public static final Kazuha INSTANCE = new Kazuha();
        private static final String value = "Kazuha";

        private Kazuha() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Kazuha";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Kendra;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Kendra extends VoiceId {
        public static final Kendra INSTANCE = new Kendra();
        private static final String value = "Kendra";

        private Kendra() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Kendra";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Kevin;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Kevin extends VoiceId {
        public static final Kevin INSTANCE = new Kevin();
        private static final String value = "Kevin";

        private Kevin() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Kevin";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Kimberly;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Kimberly extends VoiceId {
        public static final Kimberly INSTANCE = new Kimberly();
        private static final String value = "Kimberly";

        private Kimberly() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Kimberly";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Laura;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Laura extends VoiceId {
        public static final Laura INSTANCE = new Laura();
        private static final String value = "Laura";

        private Laura() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Laura";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Lea;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Lea extends VoiceId {
        public static final Lea INSTANCE = new Lea();
        private static final String value = "Lea";

        private Lea() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Lea";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Liam;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Liam extends VoiceId {
        public static final Liam INSTANCE = new Liam();
        private static final String value = "Liam";

        private Liam() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Liam";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Lisa;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Lisa extends VoiceId {
        public static final Lisa INSTANCE = new Lisa();
        private static final String value = "Lisa";

        private Lisa() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Lisa";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Liv;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Liv extends VoiceId {
        public static final Liv INSTANCE = new Liv();
        private static final String value = "Liv";

        private Liv() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Liv";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Lotte;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Lotte extends VoiceId {
        public static final Lotte INSTANCE = new Lotte();
        private static final String value = "Lotte";

        private Lotte() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Lotte";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Lucia;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Lucia extends VoiceId {
        public static final Lucia INSTANCE = new Lucia();
        private static final String value = "Lucia";

        private Lucia() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Lucia";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Lupe;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Lupe extends VoiceId {
        public static final Lupe INSTANCE = new Lupe();
        private static final String value = "Lupe";

        private Lupe() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Lupe";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Mads;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Mads extends VoiceId {
        public static final Mads INSTANCE = new Mads();
        private static final String value = "Mads";

        private Mads() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Mads";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Maja;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Maja extends VoiceId {
        public static final Maja INSTANCE = new Maja();
        private static final String value = "Maja";

        private Maja() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Maja";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Marlene;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Marlene extends VoiceId {
        public static final Marlene INSTANCE = new Marlene();
        private static final String value = "Marlene";

        private Marlene() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Marlene";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Mathieu;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Mathieu extends VoiceId {
        public static final Mathieu INSTANCE = new Mathieu();
        private static final String value = "Mathieu";

        private Mathieu() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Mathieu";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Matthew;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Matthew extends VoiceId {
        public static final Matthew INSTANCE = new Matthew();
        private static final String value = "Matthew";

        private Matthew() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Matthew";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Maxim;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Maxim extends VoiceId {
        public static final Maxim INSTANCE = new Maxim();
        private static final String value = "Maxim";

        private Maxim() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Maxim";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Mia;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Mia extends VoiceId {
        public static final Mia INSTANCE = new Mia();
        private static final String value = "Mia";

        private Mia() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Mia";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Miguel;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Miguel extends VoiceId {
        public static final Miguel INSTANCE = new Miguel();
        private static final String value = "Miguel";

        private Miguel() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Miguel";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Mizuki;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Mizuki extends VoiceId {
        public static final Mizuki INSTANCE = new Mizuki();
        private static final String value = "Mizuki";

        private Mizuki() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Mizuki";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Naja;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Naja extends VoiceId {
        public static final Naja INSTANCE = new Naja();
        private static final String value = "Naja";

        private Naja() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Naja";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Niamh;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Niamh extends VoiceId {
        public static final Niamh INSTANCE = new Niamh();
        private static final String value = "Niamh";

        private Niamh() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Niamh";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Nicole;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Nicole extends VoiceId {
        public static final Nicole INSTANCE = new Nicole();
        private static final String value = "Nicole";

        private Nicole() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Nicole";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Ola;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Ola extends VoiceId {
        public static final Ola INSTANCE = new Ola();
        private static final String value = "Ola";

        private Ola() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Ola";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Olivia;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Olivia extends VoiceId {
        public static final Olivia INSTANCE = new Olivia();
        private static final String value = "Olivia";

        private Olivia() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Olivia";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Pedro;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Pedro extends VoiceId {
        public static final Pedro INSTANCE = new Pedro();
        private static final String value = "Pedro";

        private Pedro() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Pedro";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Penelope;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Penelope extends VoiceId {
        public static final Penelope INSTANCE = new Penelope();
        private static final String value = "Penelope";

        private Penelope() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Penelope";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Raveena;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Raveena extends VoiceId {
        public static final Raveena INSTANCE = new Raveena();
        private static final String value = "Raveena";

        private Raveena() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Raveena";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Remi;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Remi extends VoiceId {
        public static final Remi INSTANCE = new Remi();
        private static final String value = "Remi";

        private Remi() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Remi";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Ricardo;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Ricardo extends VoiceId {
        public static final Ricardo INSTANCE = new Ricardo();
        private static final String value = "Ricardo";

        private Ricardo() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Ricardo";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Ruben;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Ruben extends VoiceId {
        public static final Ruben INSTANCE = new Ruben();
        private static final String value = "Ruben";

        private Ruben() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Ruben";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Russell;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Russell extends VoiceId {
        public static final Russell INSTANCE = new Russell();
        private static final String value = "Russell";

        private Russell() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Russell";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Ruth;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Ruth extends VoiceId {
        public static final Ruth INSTANCE = new Ruth();
        private static final String value = "Ruth";

        private Ruth() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Ruth";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Sabrina;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Sabrina extends VoiceId {
        public static final Sabrina INSTANCE = new Sabrina();
        private static final String value = "Sabrina";

        private Sabrina() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Sabrina";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Salli;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Salli extends VoiceId {
        public static final Salli INSTANCE = new Salli();
        private static final String value = "Salli";

        private Salli() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Salli";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    public static final class SdkUnknown extends VoiceId {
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

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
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

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Seoyeon;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Seoyeon extends VoiceId {
        public static final Seoyeon INSTANCE = new Seoyeon();
        private static final String value = "Seoyeon";

        private Seoyeon() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Seoyeon";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Sergio;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Sergio extends VoiceId {
        public static final Sergio INSTANCE = new Sergio();
        private static final String value = "Sergio";

        private Sergio() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Sergio";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Sofie;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Sofie extends VoiceId {
        public static final Sofie INSTANCE = new Sofie();
        private static final String value = "Sofie";

        private Sofie() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Sofie";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Stephen;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Stephen extends VoiceId {
        public static final Stephen INSTANCE = new Stephen();
        private static final String value = "Stephen";

        private Stephen() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Stephen";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Suvi;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Suvi extends VoiceId {
        public static final Suvi INSTANCE = new Suvi();
        private static final String value = "Suvi";

        private Suvi() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Suvi";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Takumi;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Takumi extends VoiceId {
        public static final Takumi INSTANCE = new Takumi();
        private static final String value = "Takumi";

        private Takumi() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Takumi";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Tatyana;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Tatyana extends VoiceId {
        public static final Tatyana INSTANCE = new Tatyana();
        private static final String value = "Tatyana";

        private Tatyana() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Tatyana";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Thiago;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Thiago extends VoiceId {
        public static final Thiago INSTANCE = new Thiago();
        private static final String value = "Thiago";

        private Thiago() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Thiago";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Tomoko;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Tomoko extends VoiceId {
        public static final Tomoko INSTANCE = new Tomoko();
        private static final String value = "Tomoko";

        private Tomoko() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Tomoko";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Vicki;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Vicki extends VoiceId {
        public static final Vicki INSTANCE = new Vicki();
        private static final String value = "Vicki";

        private Vicki() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Vicki";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Vitoria;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Vitoria extends VoiceId {
        public static final Vitoria INSTANCE = new Vitoria();
        private static final String value = "Vitoria";

        private Vitoria() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Vitoria";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Zayd;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Zayd extends VoiceId {
        public static final Zayd INSTANCE = new Zayd();
        private static final String value = "Zayd";

        private Zayd() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Zayd";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Zeina;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Zeina extends VoiceId {
        public static final Zeina INSTANCE = new Zeina();
        private static final String value = "Zeina";

        private Zeina() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Zeina";
        }
    }

    /* JADX INFO: compiled from: VoiceId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/polly/model/VoiceId$Zhiyu;", "Laws/sdk/kotlin/services/polly/model/VoiceId;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Zhiyu extends VoiceId {
        public static final Zhiyu INSTANCE = new Zhiyu();
        private static final String value = "Zhiyu";

        private Zhiyu() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.polly.model.VoiceId
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Zhiyu";
        }
    }

    private VoiceId() {
    }

    public /* synthetic */ VoiceId(int i2) {
        this();
    }

    public abstract String getValue();
}

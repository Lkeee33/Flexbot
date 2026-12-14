package i;

import androidx.core.text.util.LocalePreferences;
import com.amazon.rabbit.android.presentation.core.Extras;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: renamed from: i.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class C3405h implements GeneratedSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3405h f8801a;
    private static final SerialDescriptor descriptor;

    static {
        C3405h c3405h = new C3405h();
        f8801a = c3405h;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.iloq.sdk.plus.internal.database.AccessTimeEntity", c3405h, 10);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement(LocalePreferences.FirstDayOfWeek.MONDAY, false);
        pluginGeneratedSerialDescriptor.addElement(LocalePreferences.FirstDayOfWeek.TUESDAY, false);
        pluginGeneratedSerialDescriptor.addElement(LocalePreferences.FirstDayOfWeek.WEDNESDAY, false);
        pluginGeneratedSerialDescriptor.addElement(LocalePreferences.FirstDayOfWeek.THURSDAY, false);
        pluginGeneratedSerialDescriptor.addElement(LocalePreferences.FirstDayOfWeek.FRIDAY, false);
        pluginGeneratedSerialDescriptor.addElement(LocalePreferences.FirstDayOfWeek.SATURDAY, false);
        pluginGeneratedSerialDescriptor.addElement(LocalePreferences.FirstDayOfWeek.SUNDAY, false);
        pluginGeneratedSerialDescriptor.addElement(Extras.INSTANT_OFFER_START_TIME, false);
        pluginGeneratedSerialDescriptor.addElement("endTime", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
        return new KSerializer[]{stringSerializer, booleanSerializer, booleanSerializer, booleanSerializer, booleanSerializer, booleanSerializer, booleanSerializer, booleanSerializer, stringSerializer, stringSerializer};
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        String strDecodeStringElement;
        String strDecodeStringElement2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String str;
        boolean z6;
        boolean z7;
        boolean z8;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        int i2 = 0;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 1);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 2);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 3);
            boolean zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 4);
            boolean zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 5);
            boolean zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 6);
            boolean zDecodeBooleanElement7 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
            String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 8);
            i2 = 1023;
            strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 9);
            z2 = zDecodeBooleanElement7;
            z3 = zDecodeBooleanElement6;
            z4 = zDecodeBooleanElement5;
            z5 = zDecodeBooleanElement3;
            str = strDecodeStringElement3;
            z6 = zDecodeBooleanElement4;
            z7 = zDecodeBooleanElement2;
            z8 = zDecodeBooleanElement;
        } else {
            strDecodeStringElement = null;
            String strDecodeStringElement4 = null;
            String strDecodeStringElement5 = null;
            boolean z9 = true;
            boolean zDecodeBooleanElement8 = false;
            boolean zDecodeBooleanElement9 = false;
            boolean zDecodeBooleanElement10 = false;
            boolean zDecodeBooleanElement11 = false;
            boolean zDecodeBooleanElement12 = false;
            boolean zDecodeBooleanElement13 = false;
            boolean zDecodeBooleanElement14 = false;
            while (z9) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z9 = false;
                        break;
                    case 0:
                        i2 |= 1;
                        strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        continue;
                    case 1:
                        zDecodeBooleanElement14 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 1);
                        i2 |= 2;
                        continue;
                    case 2:
                        zDecodeBooleanElement13 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 2);
                        i2 |= 4;
                        break;
                    case 3:
                        zDecodeBooleanElement11 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 3);
                        i2 |= 8;
                        break;
                    case 4:
                        zDecodeBooleanElement12 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 4);
                        i2 |= 16;
                        break;
                    case 5:
                        zDecodeBooleanElement10 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 5);
                        i2 |= 32;
                        break;
                    case 6:
                        zDecodeBooleanElement9 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 6);
                        i2 |= 64;
                        break;
                    case 7:
                        zDecodeBooleanElement8 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
                        i2 |= 128;
                        break;
                    case 8:
                        strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 8);
                        i2 |= 256;
                        break;
                    case 9:
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 9);
                        i2 |= 512;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            strDecodeStringElement2 = strDecodeStringElement4;
            z2 = zDecodeBooleanElement8;
            z3 = zDecodeBooleanElement9;
            z4 = zDecodeBooleanElement10;
            z5 = zDecodeBooleanElement11;
            str = strDecodeStringElement5;
            z6 = zDecodeBooleanElement12;
            z7 = zDecodeBooleanElement13;
            z8 = zDecodeBooleanElement14;
        }
        String str2 = strDecodeStringElement;
        int i3 = i2;
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new C3407j(i3, str2, z8, z7, z5, z6, z4, z3, z2, str, strDecodeStringElement2);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        C3407j value = (C3407j) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        compositeEncoderBeginStructure.encodeStringElement(serialDescriptor, 0, value.f8803a);
        compositeEncoderBeginStructure.encodeBooleanElement(serialDescriptor, 1, value.f8804b);
        compositeEncoderBeginStructure.encodeBooleanElement(serialDescriptor, 2, value.f8805c);
        compositeEncoderBeginStructure.encodeBooleanElement(serialDescriptor, 3, value.f8806d);
        compositeEncoderBeginStructure.encodeBooleanElement(serialDescriptor, 4, value.f8807e);
        compositeEncoderBeginStructure.encodeBooleanElement(serialDescriptor, 5, value.f8808f);
        compositeEncoderBeginStructure.encodeBooleanElement(serialDescriptor, 6, value.f8809g);
        compositeEncoderBeginStructure.encodeBooleanElement(serialDescriptor, 7, value.f8810h);
        compositeEncoderBeginStructure.encodeStringElement(serialDescriptor, 8, value.f8811i);
        compositeEncoderBeginStructure.encodeStringElement(serialDescriptor, 9, value.f8812j);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }
}

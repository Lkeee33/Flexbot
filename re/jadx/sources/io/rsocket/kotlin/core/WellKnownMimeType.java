package io.rsocket.kotlin.core;

import androidx.media3.common.MimeTypes;
import coil3.util.UtilsKt;
import com.amazonaws.services.s3.util.Mimetypes;
import com.google.common.base.Ascii;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import net.sf.scuba.smartcards.ISO7816;

/* JADX INFO: compiled from: WellKnownMimeType.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0005\n\u0002\b9\b\u0086\u0001\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u00022\u00020\u0003:\u0001?B\u0017\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u0005H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>¨\u0006@"}, d2 = {"Lio/rsocket/kotlin/core/WellKnownMimeType;", "", "Lio/rsocket/kotlin/core/MimeTypeWithName;", "Lio/rsocket/kotlin/core/MimeTypeWithId;", "text", "", "identifier", "", "(Ljava/lang/String;ILjava/lang/String;B)V", "getIdentifier", "()B", "getText", "()Ljava/lang/String;", "toString", "ApplicationAvro", "ApplicationCbor", "ApplicationGraphql", "ApplicationGzip", "ApplicationJavascript", "ApplicationJson", "ApplicationOctetStream", "ApplicationPdf", "ApplicationThrift", "ApplicationProtoBuf", "ApplicationXml", "ApplicationZip", "AudioAac", "AudioMp3", "AudioMp4", "AudioMpeg3", "AudioMpeg", "AudioOgg", "AudioOpus", "AudioVorbis", "ImageBmp", "ImageGif", "ImageHeicSequence", "ImageHeic", "ImageHeifSequence", "ImageHeif", "ImageJpeg", "ImagePng", "ImageTiff", "MultipartMixed", "TextCss", "TextCsv", "TextHtml", "TextPlain", "TextXml", "VideoH264", "VideoH265", "VideoVp8", "ApplicationHessian", "ApplicationJavaObject", "ApplicationCloudeventsJson", "ApplicationCapnProto", "ApplicationFlatBuffers", "MessageRSocketMimeType", "MessageRSocketAcceptMimeTypes", "MessageRSocketAuthentication", "MessageRSocketTracingZipkin", "MessageRSocketRouting", "MessageRSocketCompositeMetadata", "Companion", "rsocket-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum WellKnownMimeType implements MimeTypeWithName, MimeTypeWithId {
    ApplicationAvro("application/avro", (byte) 0),
    ApplicationCbor("application/cbor", (byte) 1),
    ApplicationGraphql("application/graphql", (byte) 2),
    ApplicationGzip("application/gzip", (byte) 3),
    ApplicationJavascript("application/javascript", (byte) 4),
    ApplicationJson("application/json", (byte) 5),
    ApplicationOctetStream("application/octet-stream", (byte) 6),
    ApplicationPdf("application/pdf", (byte) 7),
    ApplicationThrift("application/vnd.apache.thrift.binary", (byte) 8),
    ApplicationProtoBuf("application/vnd.google.protobuf", (byte) 9),
    ApplicationXml(Mimetypes.MIMETYPE_XML, (byte) 10),
    ApplicationZip("application/zip", (byte) 11),
    AudioAac("audio/aac", (byte) 12),
    AudioMp3("audio/mp3", (byte) 13),
    AudioMp4(MimeTypes.AUDIO_MP4, (byte) 14),
    AudioMpeg3("audio/mpeg3", (byte) 15),
    AudioMpeg(MimeTypes.AUDIO_MPEG, (byte) 16),
    AudioOgg(MimeTypes.AUDIO_OGG, (byte) 17),
    AudioOpus(MimeTypes.AUDIO_OPUS, Ascii.DC2),
    AudioVorbis(MimeTypes.AUDIO_VORBIS, (byte) 19),
    ImageBmp(MimeTypes.IMAGE_BMP, Ascii.DC4),
    ImageGif("image/gif", Ascii.NAK),
    ImageHeicSequence("image/heic-sequence", Ascii.SYN),
    ImageHeic("image/heic", Ascii.ETB),
    ImageHeifSequence("image/heif-sequence", Ascii.CAN),
    ImageHeif("image/heif", Ascii.EM),
    ImageJpeg("image/jpeg", (byte) 26),
    ImagePng(MimeTypes.IMAGE_PNG, Ascii.ESC),
    ImageTiff("image/tiff", (byte) 28),
    MultipartMixed("multipart/mixed", (byte) 29),
    TextCss("text/css", (byte) 30),
    TextCsv("text/csv", Ascii.US),
    TextHtml(Mimetypes.MIMETYPE_HTML, (byte) 32),
    TextPlain("text/plain", (byte) 33),
    TextXml(UtilsKt.MIME_TYPE_XML, ISO7816.INS_MSE),
    VideoH264("video/H264", (byte) 35),
    VideoH265("video/H265", ISO7816.INS_CHANGE_CHV),
    VideoVp8("video/VP8", (byte) 37),
    ApplicationHessian("application/x-hessian", (byte) 38),
    ApplicationJavaObject("application/x-java-object", (byte) 39),
    ApplicationCloudeventsJson("application/cloudevents+json", (byte) 40),
    ApplicationCapnProto("application/x-capnp", (byte) 41),
    ApplicationFlatBuffers("application/x-flatbuffers", ISO7816.INS_PSO),
    MessageRSocketMimeType("message/x.rsocket.mime-type.v0", (byte) 122),
    MessageRSocketAcceptMimeTypes("message/x.rsocket.accept-mime-types.v0", (byte) 123),
    MessageRSocketAuthentication("message/x.rsocket.authentication.v0", (byte) 124),
    MessageRSocketTracingZipkin("message/x.rsocket.tracing-zipkin.v0", (byte) 125),
    MessageRSocketRouting("message/x.rsocket.routing.v0", (byte) 126),
    MessageRSocketCompositeMetadata("message/x.rsocket.composite-metadata.v0", (byte) 127);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final WellKnownMimeType[] byIdentifier = new WellKnownMimeType[128];
    private static final Map<String, WellKnownMimeType> byName = new HashMap(128);
    private final byte identifier;
    private final String text;

    /* JADX INFO: compiled from: WellKnownMimeType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lio/rsocket/kotlin/core/WellKnownMimeType$Companion;", "", "<init>", "()V", "", "Lio/rsocket/kotlin/core/WellKnownMimeType;", "byIdentifier", "[Lio/rsocket/kotlin/core/WellKnownMimeType;", "", "", "byName", "Ljava/util/Map;", "rsocket-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    static {
        int i2 = 0;
        INSTANCE = new Companion(i2);
        WellKnownMimeType[] wellKnownMimeTypeArrValues = values();
        int length = wellKnownMimeTypeArrValues.length;
        while (i2 < length) {
            WellKnownMimeType wellKnownMimeType = wellKnownMimeTypeArrValues[i2];
            byIdentifier[wellKnownMimeType.getIdentifier()] = wellKnownMimeType;
            byName.put(wellKnownMimeType.getText(), wellKnownMimeType);
            i2++;
        }
    }

    WellKnownMimeType(String str, byte b2) {
        this.text = str;
        this.identifier = b2;
    }

    @Override // io.rsocket.kotlin.core.MimeTypeWithId
    public byte getIdentifier() {
        return this.identifier;
    }

    @Override // io.rsocket.kotlin.core.MimeTypeWithName
    public String getText() {
        return this.text;
    }

    @Override // java.lang.Enum
    public String toString() {
        return getText();
    }
}

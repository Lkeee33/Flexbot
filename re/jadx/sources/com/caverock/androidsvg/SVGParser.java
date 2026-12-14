package com.caverock.androidsvg;

import a.G$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import android.graphics.Matrix;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import android.util.Xml;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazon.nebulasdk.gateways.online.BitmapUtils;
import com.amazon.rabbit.android.error.ErrorCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.smartpackage.SmartPackageBuildingMatcherImpl;
import com.amazon.transportstops.model.GeocodeConfidence;
import com.amazonaws.services.s3.internal.Constants;
import com.facebook.react.devsupport.CxxInspectorPackagerConnection;
import com.facebook.react.uimanager.ViewProps;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.bouncycastle.asn1.eac.EACTags;
import org.conscrypt.OpenSSLProvider$$ExternalSyntheticOutline0;
import org.conscrypt.OpenSSLProvider$$ExternalSyntheticOutline1;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.DefaultHandler2;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import qrcode.color.Colors;

/* JADX INFO: loaded from: classes27.dex */
public class SVGParser {
    private static final String CURRENTCOLOR = "currentColor";
    public static final int ENTITY_WATCH_BUFFER_SIZE = 4096;
    private static final String FEATURE_STRING_PREFIX = "http://www.w3.org/TR/SVG11/feature#";
    private static final String NONE = "none";
    private static final String SVG_NAMESPACE = "http://www.w3.org/2000/svg";
    private static final String TAG = "SVGParser";
    private static final String VALID_DISPLAY_VALUES = "|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|";
    private static final String VALID_VISIBILITY_VALUES = "|visible|hidden|collapse|";
    private static final String XLINK_NAMESPACE = "http://www.w3.org/1999/xlink";
    public static final String XML_STYLESHEET_ATTR_ALTERNATE = "alternate";
    public static final String XML_STYLESHEET_ATTR_ALTERNATE_NO = "no";
    public static final String XML_STYLESHEET_ATTR_HREF = "href";
    public static final String XML_STYLESHEET_ATTR_MEDIA = "media";
    public static final String XML_STYLESHEET_ATTR_MEDIA_ALL = "all";
    public static final String XML_STYLESHEET_ATTR_TYPE = "type";
    private static final String XML_STYLESHEET_PROCESSING_INSTRUCTION = "xml-stylesheet";
    public int ignoreDepth;
    public SVG svgDocument = null;
    public SVG.SvgContainer currentElement = null;
    public boolean ignoring = false;
    public boolean inMetadataElement = false;
    public SVGElem metadataTag = null;
    public StringBuilder metadataElementContents = null;
    public boolean inStyleElement = false;
    public StringBuilder styleElementContents = null;

    /* JADX INFO: renamed from: com.caverock.androidsvg.SVGParser$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr;
        static final /* synthetic */ int[] $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem;

        static {
            int[] iArr = new int[SVGAttr.values().length];
            $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr = iArr;
            try {
                iArr[SVGAttr.x.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.width.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.height.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.version.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.href.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.preserveAspectRatio.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.d.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.pathLength.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.rx.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.ry.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.cx.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.cy.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.r.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.x1.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.y1.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.x2.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.y2.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.dx.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.dy.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.requiredFeatures.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.requiredExtensions.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.systemLanguage.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.requiredFormats.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.requiredFonts.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.refX.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.refY.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.markerWidth.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.markerHeight.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.markerUnits.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.orient.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.gradientUnits.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.gradientTransform.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.spreadMethod.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.fx.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.fy.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.offset.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.clipPathUnits.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.startOffset.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.patternUnits.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.patternContentUnits.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.patternTransform.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.maskUnits.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.maskContentUnits.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.style.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.CLASS.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.fill.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.fill_rule.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.fill_opacity.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.stroke.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.stroke_opacity.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.stroke_width.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.stroke_linecap.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.stroke_linejoin.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.stroke_miterlimit.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.stroke_dasharray.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.stroke_dashoffset.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.opacity.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.color.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.font.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.font_family.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.font_size.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.font_weight.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.font_style.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.text_decoration.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.direction.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.text_anchor.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.overflow.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.marker.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.marker_start.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.marker_mid.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.marker_end.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.display.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.visibility.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.stop_color.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.stop_opacity.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.clip.ordinal()] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.clip_path.ordinal()] = 78;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.clip_rule.ordinal()] = 79;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.mask.ordinal()] = 80;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.solid_color.ordinal()] = 81;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.solid_opacity.ordinal()] = 82;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.viewport_fill.ordinal()] = 83;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.viewport_fill_opacity.ordinal()] = 84;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.vector_effect.ordinal()] = 85;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.image_rendering.ordinal()] = 86;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.viewBox.ordinal()] = 87;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.type.ordinal()] = 88;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.media.ordinal()] = 89;
            } catch (NoSuchFieldError unused89) {
            }
            int[] iArr2 = new int[SVGElem.values().length];
            $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem = iArr2;
            try {
                iArr2[SVGElem.svg.ordinal()] = 1;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.g.ordinal()] = 2;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.a.ordinal()] = 3;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.defs.ordinal()] = 4;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.use.ordinal()] = 5;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.path.ordinal()] = 6;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.rect.ordinal()] = 7;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.circle.ordinal()] = 8;
            } catch (NoSuchFieldError unused97) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.ellipse.ordinal()] = 9;
            } catch (NoSuchFieldError unused98) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.line.ordinal()] = 10;
            } catch (NoSuchFieldError unused99) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.polyline.ordinal()] = 11;
            } catch (NoSuchFieldError unused100) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.polygon.ordinal()] = 12;
            } catch (NoSuchFieldError unused101) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.text.ordinal()] = 13;
            } catch (NoSuchFieldError unused102) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.tspan.ordinal()] = 14;
            } catch (NoSuchFieldError unused103) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.tref.ordinal()] = 15;
            } catch (NoSuchFieldError unused104) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.SWITCH.ordinal()] = 16;
            } catch (NoSuchFieldError unused105) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.symbol.ordinal()] = 17;
            } catch (NoSuchFieldError unused106) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.marker.ordinal()] = 18;
            } catch (NoSuchFieldError unused107) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.linearGradient.ordinal()] = 19;
            } catch (NoSuchFieldError unused108) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.radialGradient.ordinal()] = 20;
            } catch (NoSuchFieldError unused109) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.stop.ordinal()] = 21;
            } catch (NoSuchFieldError unused110) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.title.ordinal()] = 22;
            } catch (NoSuchFieldError unused111) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.desc.ordinal()] = 23;
            } catch (NoSuchFieldError unused112) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.clipPath.ordinal()] = 24;
            } catch (NoSuchFieldError unused113) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.textPath.ordinal()] = 25;
            } catch (NoSuchFieldError unused114) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.pattern.ordinal()] = 26;
            } catch (NoSuchFieldError unused115) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.image.ordinal()] = 27;
            } catch (NoSuchFieldError unused116) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.view.ordinal()] = 28;
            } catch (NoSuchFieldError unused117) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.mask.ordinal()] = 29;
            } catch (NoSuchFieldError unused118) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.style.ordinal()] = 30;
            } catch (NoSuchFieldError unused119) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.solidColor.ordinal()] = 31;
            } catch (NoSuchFieldError unused120) {
            }
        }
    }

    public static class AspectRatioKeywords {
        private static final Map<String, PreserveAspectRatio.Alignment> aspectRatioKeywords;

        static {
            HashMap map = new HashMap(10);
            aspectRatioKeywords = map;
            map.put("none", PreserveAspectRatio.Alignment.none);
            map.put("xMinYMin", PreserveAspectRatio.Alignment.xMinYMin);
            map.put("xMidYMin", PreserveAspectRatio.Alignment.xMidYMin);
            map.put("xMaxYMin", PreserveAspectRatio.Alignment.xMaxYMin);
            map.put("xMinYMid", PreserveAspectRatio.Alignment.xMinYMid);
            map.put("xMidYMid", PreserveAspectRatio.Alignment.xMidYMid);
            map.put("xMaxYMid", PreserveAspectRatio.Alignment.xMaxYMid);
            map.put("xMinYMax", PreserveAspectRatio.Alignment.xMinYMax);
            map.put("xMidYMax", PreserveAspectRatio.Alignment.xMidYMax);
            map.put("xMaxYMax", PreserveAspectRatio.Alignment.xMaxYMax);
        }

        private AspectRatioKeywords() {
        }

        public static PreserveAspectRatio.Alignment get(String str) {
            return aspectRatioKeywords.get(str);
        }
    }

    public static class ColourKeywords {
        private static final Map<String, Integer> colourKeywords;

        static {
            HashMap map = new HashMap(47);
            colourKeywords = map;
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.ALICE_BLUE, Colors.ANTIQUE_WHITE, "aliceblue", "antiquewhite", map);
            OpenSSLProvider$$ExternalSyntheticOutline1.m(Colors.AQUAMARINE, (Integer) (-16711681), "aqua", "aquamarine", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.AZURE, Colors.BEIGE, "azure", "beige", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.BISQUE, -16777216, "bisque", "black", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.BLANCHED_ALMOND, Colors.BLUE, "blanchedalmond", "blue", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.BLUE_VIOLET, Colors.BROWN, "blueviolet", "brown", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.BURLY_WOOD, Colors.CADET_BLUE, "burlywood", "cadetblue", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.CHARTREUSE, Colors.CHOCOLATE, "chartreuse", "chocolate", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.CORAL, Colors.CORNFLOWER_BLUE, "coral", "cornflowerblue", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.CORNSILK, Colors.CRIMSON, "cornsilk", "crimson", map);
            OpenSSLProvider$$ExternalSyntheticOutline1.m(Colors.DARK_BLUE, (Integer) (-16711681), "cyan", "darkblue", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.DARK_CYAN, Colors.DARK_GOLDEN_ROD, "darkcyan", "darkgoldenrod", map);
            OpenSSLProvider$$ExternalSyntheticOutline1.m(Colors.DARK_GREEN, (Integer) (-5658199), "darkgray", "darkgreen", map);
            OpenSSLProvider$$ExternalSyntheticOutline1.m(Colors.DARK_KHAKI, (Integer) (-5658199), "darkgrey", "darkkhaki", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.DARK_MAGENTA, Colors.DARK_OLIVE_GREEN, "darkmagenta", "darkolivegreen", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.DARK_ORANGE, Colors.DARK_ORCHID, "darkorange", "darkorchid", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.DARK_RED, Colors.DARK_SALMON, "darkred", "darksalmon", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.DARK_SEA_GREEN, Colors.DARK_SLATE_BLUE, "darkseagreen", "darkslateblue", map);
            map.put("darkslategray", -13676721);
            map.put("darkslategrey", -13676721);
            OpenSSLProvider$$ExternalSyntheticOutline1.m(Colors.DARK_VIOLET, Integer.valueOf(Colors.DARK_TURQUOISE), "darkturquoise", "darkviolet", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.DEEP_PINK, Colors.DEEP_SKY_BLUE, "deeppink", "deepskyblue", map);
            map.put("dimgray", -9868951);
            map.put("dimgrey", -9868951);
            OpenSSLProvider$$ExternalSyntheticOutline1.m(Colors.FIRE_BRICK, Integer.valueOf(Colors.DODGER_BLUE), "dodgerblue", "firebrick", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.FLORAL_WHITE, Colors.FOREST_GREEN, "floralwhite", "forestgreen", map);
            OpenSSLProvider$$ExternalSyntheticOutline1.m(Colors.GAINSBORO, (Integer) (-65281), "fuchsia", "gainsboro", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.GHOST_WHITE, Colors.GOLD, "ghostwhite", "gold", map);
            map.put("goldenrod", Integer.valueOf(Colors.GOLDEN_ROD));
            map.put("gray", -8355712);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.GREEN, Colors.GREEN_YELLOW, "green", "greenyellow", map);
            OpenSSLProvider$$ExternalSyntheticOutline1.m(Colors.HONEY_DEW, (Integer) (-8355712), "grey", "honeydew", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.HOT_PINK, Colors.INDIAN_RED, "hotpink", "indianred", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.INDIGO, -16, "indigo", "ivory", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.KHAKI, Colors.LAVENDER, "khaki", "lavender", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.LAVENDER_BLUSH, Colors.LAWN_GREEN, "lavenderblush", "lawngreen", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.LEMON_CHIFFON, Colors.LIGHT_BLUE, "lemonchiffon", "lightblue", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.LIGHT_CORAL, Colors.LIGHT_CYAN, "lightcoral", "lightcyan", map);
            map.put("lightgoldenrodyellow", Integer.valueOf(Colors.LIGHT_GOLDEN_ROD_YELLOW));
            map.put("lightgray", -2894893);
            map.put("lightgreen", Integer.valueOf(Colors.LIGHT_GREEN));
            map.put("lightgrey", -2894893);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.LIGHT_PINK, Colors.LIGHT_SALMON, "lightpink", "lightsalmon", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.LIGHT_SEA_GREEN, Colors.LIGHT_SKY_BLUE, "lightseagreen", "lightskyblue", map);
            map.put("lightslategray", -8943463);
            map.put("lightslategrey", -8943463);
            OpenSSLProvider$$ExternalSyntheticOutline1.m(-32, Integer.valueOf(Colors.LIGHT_STEEL_BLUE), "lightsteelblue", "lightyellow", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.LIME, Colors.LIME_GREEN, "lime", "limegreen", map);
            map.put("linen", Integer.valueOf(Colors.LINEN));
            map.put("magenta", -65281);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.MAROON, Colors.MEDIUM_AQUA_MARINE, "maroon", "mediumaquamarine", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.MEDIUM_BLUE, Colors.MEDIUM_ORCHID, "mediumblue", "mediumorchid", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.MEDIUM_PURPLE, Colors.MEDIUM_SEA_GREEN, "mediumpurple", "mediumseagreen", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.MEDIUM_SLATE_BLUE, Colors.MEDIUM_SPRING_GREEN, "mediumslateblue", "mediumspringgreen", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.MEDIUM_TURQUOISE, Colors.MEDIUM_VIOLET_RED, "mediumturquoise", "mediumvioletred", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.MIDNIGHT_BLUE, Colors.MINT_CREAM, "midnightblue", "mintcream", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.MISTY_ROSE, Colors.MOCCASIN, "mistyrose", "moccasin", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.NAVAJO_WHITE, Colors.NAVY, "navajowhite", "navy", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.OLD_LACE, Colors.OLIVE, "oldlace", "olive", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.OLIVE_DRAB, Colors.ORANGE, "olivedrab", "orange", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.ORANGE_RED, Colors.ORCHID, "orangered", "orchid", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.PALE_GOLDEN_ROD, Colors.PALE_GREEN, "palegoldenrod", "palegreen", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.PALE_TURQUOISE, Colors.PALE_VIOLET_RED, "paleturquoise", "palevioletred", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.PAPAYA_WHIP, Colors.PEACH_PUFF, "papayawhip", "peachpuff", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.PERU, Colors.PINK, "peru", "pink", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.PLUM, Colors.POWDER_BLUE, "plum", "powderblue", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.PURPLE, Colors.REBECCA_PURPLE, "purple", "rebeccapurple", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(-65536, Colors.ROSY_BROWN, "red", "rosybrown", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.ROYAL_BLUE, Colors.SADDLE_BROWN, "royalblue", "saddlebrown", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.SALMON, Colors.SANDY_BROWN, "salmon", "sandybrown", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.SEA_GREEN, Colors.SEA_SHELL, "seagreen", "seashell", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.SIENNA, Colors.SILVER, "sienna", "silver", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.SKY_BLUE, Colors.SLATE_BLUE, "skyblue", "slateblue", map);
            map.put("slategray", -9404272);
            map.put("slategrey", -9404272);
            OpenSSLProvider$$ExternalSyntheticOutline1.m(Colors.SPRING_GREEN, Integer.valueOf(Colors.SNOW), "snow", "springgreen", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.STEEL_BLUE, Colors.TAN, "steelblue", "tan", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.TEAL, Colors.THISTLE, "teal", "thistle", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.TOMATO, Colors.TURQUOISE, "tomato", "turquoise", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(Colors.VIOLET, Colors.WHEAT, "violet", "wheat", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(-1, Colors.WHITE_SMOKE, "white", "whitesmoke", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(-256, Colors.YELLOW_GREEN, "yellow", "yellowgreen", map);
            map.put("transparent", 0);
        }

        private ColourKeywords() {
        }

        public static Integer get(String str) {
            return colourKeywords.get(str);
        }
    }

    public static class FontSizeKeywords {
        private static final Map<String, SVG.Length> fontSizeKeywords;

        static {
            HashMap map = new HashMap(9);
            fontSizeKeywords = map;
            SVG.Unit unit = SVG.Unit.pt;
            map.put("xx-small", new SVG.Length(0.694f, unit));
            map.put("x-small", new SVG.Length(0.833f, unit));
            map.put("small", new SVG.Length(10.0f, unit));
            map.put(GeocodeConfidence.MEDIUM, new SVG.Length(12.0f, unit));
            map.put("large", new SVG.Length(14.4f, unit));
            map.put("x-large", new SVG.Length(17.3f, unit));
            map.put("xx-large", new SVG.Length(20.7f, unit));
            SVG.Unit unit2 = SVG.Unit.percent;
            map.put("smaller", new SVG.Length(83.33f, unit2));
            map.put("larger", new SVG.Length(120.0f, unit2));
        }

        private FontSizeKeywords() {
        }

        public static SVG.Length get(String str) {
            return fontSizeKeywords.get(str);
        }
    }

    public static class FontWeightKeywords {
        private static final Map<String, Integer> fontWeightKeywords;

        static {
            HashMap map = new HashMap(13);
            fontWeightKeywords = map;
            map.put(BitmapUtils.EVENT_ATTRIBUTE_ORIENTATION_NORMAL, 400);
            map.put("bold", 700);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(1, -1, "bolder", "lighter", map);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(100, 200, "100", "200", map);
            map.put("300", 300);
            map.put("400", 400);
            OpenSSLProvider$$ExternalSyntheticOutline0.m(500, 600, "500", "600", map);
            OpenSSLProvider$$ExternalSyntheticOutline1.m(ErrorCode.AUTHENTICATION_FAILURE, (Integer) 700, "700", "800", map);
            map.put("900", 900);
        }

        private FontWeightKeywords() {
        }

        public static Integer get(String str) {
            return fontWeightKeywords.get(str);
        }
    }

    public class SAXHandler extends DefaultHandler2 {
        public SAXHandler() {
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void characters(char[] cArr, int i2, int i3) throws SAXException {
            SVGParser.this.text(new String(cArr, i2, i3));
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void endDocument() throws SAXException {
            SVGParser.this.getClass();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void endElement(String str, String str2, String str3) throws SAXException {
            SVGParser.this.endElement(str, str2, str3);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void processingInstruction(String str, String str2) throws SAXException {
            TextScanner textScanner = new TextScanner(str2);
            SVGParser sVGParser = SVGParser.this;
            SVGParser.access$700(sVGParser, str, SVGParser.access$600(sVGParser, textScanner));
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void startDocument() throws SAXException {
            SVGParser.access$100(SVGParser.this);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            SVGParser.this.startElement(str, str2, str3, attributes);
        }
    }

    public enum SVGAttr {
        CLASS,
        clip,
        clip_path,
        clipPathUnits,
        clip_rule,
        color,
        cx,
        cy,
        direction,
        dx,
        dy,
        fx,
        fy,
        d,
        display,
        fill,
        fill_rule,
        fill_opacity,
        font,
        font_family,
        font_size,
        font_weight,
        font_style,
        gradientTransform,
        gradientUnits,
        height,
        href,
        image_rendering,
        marker,
        marker_start,
        marker_mid,
        marker_end,
        markerHeight,
        markerUnits,
        markerWidth,
        mask,
        maskContentUnits,
        maskUnits,
        media,
        offset,
        opacity,
        orient,
        overflow,
        pathLength,
        patternContentUnits,
        patternTransform,
        patternUnits,
        points,
        preserveAspectRatio,
        r,
        refX,
        refY,
        requiredFeatures,
        requiredExtensions,
        requiredFormats,
        requiredFonts,
        rx,
        ry,
        solid_color,
        solid_opacity,
        spreadMethod,
        startOffset,
        stop_color,
        stop_opacity,
        stroke,
        stroke_dasharray,
        stroke_dashoffset,
        stroke_linecap,
        stroke_linejoin,
        stroke_miterlimit,
        stroke_opacity,
        stroke_width,
        style,
        systemLanguage,
        text_anchor,
        text_decoration,
        transform,
        type,
        vector_effect,
        version,
        viewBox,
        width,
        x,
        y,
        x1,
        y1,
        x2,
        y2,
        viewport_fill,
        viewport_fill_opacity,
        visibility,
        UNSUPPORTED;

        private static final Map<String, SVGAttr> cache = new HashMap();

        static {
            for (SVGAttr sVGAttr : values()) {
                if (sVGAttr == CLASS) {
                    cache.put("class", sVGAttr);
                } else if (sVGAttr != UNSUPPORTED) {
                    cache.put(sVGAttr.name().replace('_', '-'), sVGAttr);
                }
            }
        }

        public static SVGAttr fromString(String str) {
            SVGAttr sVGAttr = cache.get(str);
            return sVGAttr != null ? sVGAttr : UNSUPPORTED;
        }
    }

    public enum SVGElem {
        svg,
        a,
        circle,
        clipPath,
        defs,
        desc,
        ellipse,
        g,
        image,
        line,
        linearGradient,
        marker,
        mask,
        path,
        pattern,
        polygon,
        polyline,
        radialGradient,
        rect,
        solidColor,
        stop,
        style,
        SWITCH,
        symbol,
        text,
        textPath,
        title,
        tref,
        tspan,
        use,
        view,
        UNSUPPORTED;

        private static final Map<String, SVGElem> cache = new HashMap();

        static {
            for (SVGElem sVGElem : values()) {
                if (sVGElem == SWITCH) {
                    cache.put("switch", sVGElem);
                } else if (sVGElem != UNSUPPORTED) {
                    cache.put(sVGElem.name(), sVGElem);
                }
            }
        }

        public static SVGElem fromString(String str) {
            SVGElem sVGElem = cache.get(str);
            return sVGElem != null ? sVGElem : UNSUPPORTED;
        }
    }

    public static class TextScanner {
        public final String input;
        public final int inputLength;
        public int position = 0;
        public final NumberParser numberParser = new NumberParser();

        public TextScanner(String str) {
            this.inputLength = 0;
            String strTrim = str.trim();
            this.input = strTrim;
            this.inputLength = strTrim.length();
        }

        public static boolean isWhitespace(int i2) {
            return i2 == 32 || i2 == 10 || i2 == 13 || i2 == 9;
        }

        public final int advanceChar() {
            int i2 = this.position;
            int i3 = this.inputLength;
            if (i2 == i3) {
                return -1;
            }
            int i4 = i2 + 1;
            this.position = i4;
            if (i4 < i3) {
                return this.input.charAt(i4);
            }
            return -1;
        }

        public final Boolean checkedNextFlag(Object obj) {
            if (obj == null) {
                return null;
            }
            skipCommaWhitespace();
            int i2 = this.position;
            if (i2 == this.inputLength) {
                return null;
            }
            char cCharAt = this.input.charAt(i2);
            if (cCharAt != '0' && cCharAt != '1') {
                return null;
            }
            this.position++;
            return Boolean.valueOf(cCharAt == '1');
        }

        public final float checkedNextFloat(float f2) {
            if (Float.isNaN(f2)) {
                return Float.NaN;
            }
            skipCommaWhitespace();
            return nextFloat();
        }

        public final boolean consume(char c2) {
            int i2 = this.position;
            boolean z2 = i2 < this.inputLength && this.input.charAt(i2) == c2;
            if (z2) {
                this.position++;
            }
            return z2;
        }

        public final boolean consume(String str) {
            int length = str.length();
            int i2 = this.position;
            boolean z2 = i2 <= this.inputLength - length && this.input.substring(i2, i2 + length).equals(str);
            if (z2) {
                this.position += length;
            }
            return z2;
        }

        public final boolean empty() {
            return this.position == this.inputLength;
        }

        public final Integer nextChar() {
            int i2 = this.position;
            if (i2 == this.inputLength) {
                return null;
            }
            this.position = i2 + 1;
            return Integer.valueOf(this.input.charAt(i2));
        }

        public final float nextFloat() {
            int i2 = this.position;
            int i3 = this.inputLength;
            NumberParser numberParser = this.numberParser;
            float number = numberParser.parseNumber(i2, i3, this.input);
            if (!Float.isNaN(number)) {
                this.position = numberParser.pos;
            }
            return number;
        }

        public final SVG.Length nextLength() {
            float fNextFloat = nextFloat();
            if (Float.isNaN(fNextFloat)) {
                return null;
            }
            SVG.Unit unitNextUnit = nextUnit();
            return unitNextUnit == null ? new SVG.Length(fNextFloat, SVG.Unit.px) : new SVG.Length(fNextFloat, unitNextUnit);
        }

        public final String nextQuotedString() {
            if (empty()) {
                return null;
            }
            int i2 = this.position;
            String str = this.input;
            char cCharAt = str.charAt(i2);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            int iAdvanceChar = advanceChar();
            while (iAdvanceChar != -1 && iAdvanceChar != cCharAt) {
                iAdvanceChar = advanceChar();
            }
            if (iAdvanceChar == -1) {
                this.position = i2;
                return null;
            }
            int i3 = this.position;
            this.position = i3 + 1;
            return str.substring(i2 + 1, i3);
        }

        public final String nextToken() {
            return nextToken(false, ' ');
        }

        public final String nextToken(boolean z2, char c2) {
            if (empty()) {
                return null;
            }
            int i2 = this.position;
            String str = this.input;
            char cCharAt = str.charAt(i2);
            if ((!z2 && isWhitespace(cCharAt)) || cCharAt == c2) {
                return null;
            }
            int i3 = this.position;
            int iAdvanceChar = advanceChar();
            while (iAdvanceChar != -1 && iAdvanceChar != c2 && (z2 || !isWhitespace(iAdvanceChar))) {
                iAdvanceChar = advanceChar();
            }
            return str.substring(i3, this.position);
        }

        public final SVG.Unit nextUnit() {
            if (empty()) {
                return null;
            }
            int i2 = this.position;
            String str = this.input;
            if (str.charAt(i2) == '%') {
                this.position++;
                return SVG.Unit.percent;
            }
            int i3 = this.position;
            if (i3 > this.inputLength - 2) {
                return null;
            }
            try {
                SVG.Unit unitValueOf = SVG.Unit.valueOf(str.substring(i3, i3 + 2).toLowerCase(Locale.US));
                this.position += 2;
                return unitValueOf;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public final float possibleNextFloat() {
            skipCommaWhitespace();
            int i2 = this.position;
            int i3 = this.inputLength;
            NumberParser numberParser = this.numberParser;
            float number = numberParser.parseNumber(i2, i3, this.input);
            if (!Float.isNaN(number)) {
                this.position = numberParser.pos;
            }
            return number;
        }

        public final boolean skipCommaWhitespace() {
            skipWhitespace();
            int i2 = this.position;
            if (i2 == this.inputLength || this.input.charAt(i2) != ',') {
                return false;
            }
            this.position++;
            skipWhitespace();
            return true;
        }

        public final void skipWhitespace() {
            while (true) {
                int i2 = this.position;
                if (i2 >= this.inputLength || !isWhitespace(this.input.charAt(i2))) {
                    return;
                } else {
                    this.position++;
                }
            }
        }
    }

    public class XPPAttributesWrapper implements Attributes {
        public XmlPullParser parser;

        @Override // org.xml.sax.Attributes
        public final int getIndex(String str) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public final int getIndex(String str, String str2) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public final int getLength() {
            return this.parser.getAttributeCount();
        }

        @Override // org.xml.sax.Attributes
        public final String getLocalName(int i2) {
            return this.parser.getAttributeName(i2);
        }

        @Override // org.xml.sax.Attributes
        public final String getQName(int i2) {
            XmlPullParser xmlPullParser = this.parser;
            String attributeName = xmlPullParser.getAttributeName(i2);
            if (xmlPullParser.getAttributePrefix(i2) == null) {
                return attributeName;
            }
            return xmlPullParser.getAttributePrefix(i2) + AbstractJsonLexerKt.COLON + attributeName;
        }

        @Override // org.xml.sax.Attributes
        public final String getType(int i2) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public final String getType(String str) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public final String getType(String str, String str2) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public final String getURI(int i2) {
            return this.parser.getAttributeNamespace(i2);
        }

        @Override // org.xml.sax.Attributes
        public final String getValue(int i2) {
            return this.parser.getAttributeValue(i2);
        }

        @Override // org.xml.sax.Attributes
        public final String getValue(String str) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public final String getValue(String str, String str2) {
            return null;
        }
    }

    public static void access$100(SVGParser sVGParser) {
        sVGParser.getClass();
        sVGParser.svgDocument = new SVG();
    }

    public static /* synthetic */ Map access$600(SVGParser sVGParser, TextScanner textScanner) {
        sVGParser.getClass();
        return parseProcessingInstructionAttributes(textScanner);
    }

    public static /* synthetic */ void access$700(SVGParser sVGParser, String str, Map map) {
        sVGParser.getClass();
        handleProcessingInstruction(str, map);
    }

    private static int clamp255(float f2) {
        if (f2 < 0.0f) {
            return 0;
        }
        if (f2 > 255.0f) {
            return 255;
        }
        return Math.round(f2);
    }

    public static void handleProcessingInstruction(String str, Map map) {
        if (!str.equals(XML_STYLESHEET_PROCESSING_INSTRUCTION) || SVG.getFileResolver() == null) {
            return;
        }
        if (((String) map.get("type")) == null || "text/css".equals(map.get("type"))) {
            if ((((String) map.get(XML_STYLESHEET_ATTR_ALTERNATE)) == null || "no".equals(map.get(XML_STYLESHEET_ATTR_ALTERNATE))) && ((String) map.get(XML_STYLESHEET_ATTR_HREF)) != null) {
                SVG.getFileResolver().getClass();
            }
        }
    }

    private static int hslToRgb(float f2, float f3, float f4) {
        float f5 = 0.0f;
        float f6 = f2 % 360.0f;
        if (f2 < 0.0f) {
            f6 += 360.0f;
        }
        float f7 = f6 / 60.0f;
        float f8 = f3 / 100.0f;
        float f9 = f4 / 100.0f;
        if (f8 < 0.0f) {
            f8 = 0.0f;
        } else if (f8 > 1.0f) {
            f8 = 1.0f;
        }
        if (f9 >= 0.0f) {
            f5 = f9 > 1.0f ? 1.0f : f9;
        }
        float f10 = f5 <= 0.5f ? (f8 + 1.0f) * f5 : (f5 + f8) - (f8 * f5);
        float f11 = (f5 * 2.0f) - f10;
        return clamp255(hueToRgb(f11, f10, f7 - 2.0f) * 256.0f) | (clamp255(hueToRgb(f11, f10, f7 + 2.0f) * 256.0f) << 16) | (clamp255(hueToRgb(f11, f10, f7) * 256.0f) << 8);
    }

    private static float hueToRgb(float f2, float f3, float f4) {
        if (f4 < 0.0f) {
            f4 += 6.0f;
        }
        if (f4 >= 6.0f) {
            f4 -= 6.0f;
        }
        if (f4 < 1.0f) {
            return V$$ExternalSyntheticOutline0.m(f3, f2, f4, f2);
        }
        if (f4 < 3.0f) {
            return f3;
        }
        return f4 < 4.0f ? V$$ExternalSyntheticOutline0.m(4.0f, f4, f3 - f2, f2) : f2;
    }

    public static void parseAttributesConditional(SVG.SvgConditional svgConditional, Attributes attributes) throws SVGParseException {
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            String strTrim = attributes.getValue(i2).trim();
            switch (AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i2)]) {
                case 21:
                    svgConditional.setRequiredFeatures(parseRequiredFeatures(strTrim));
                    break;
                case 22:
                    svgConditional.setRequiredExtensions(strTrim);
                    break;
                case 23:
                    svgConditional.setSystemLanguage(parseSystemLanguage(strTrim));
                    break;
                case 24:
                    svgConditional.setRequiredFormats(parseRequiredFormats(strTrim));
                    break;
                case 25:
                    List<String> fontFamily = parseFontFamily(strTrim);
                    svgConditional.setRequiredFonts(fontFamily != null ? new HashSet(fontFamily) : new HashSet(0));
                    break;
            }
        }
    }

    public static void parseAttributesCore(SVG.SvgElementBase svgElementBase, Attributes attributes) throws SVGParseException {
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            String qName = attributes.getQName(i2);
            if (qName.equals("id") || qName.equals("xml:id")) {
                svgElementBase.id = attributes.getValue(i2).trim();
                return;
            }
            if (qName.equals("xml:space")) {
                String strTrim = attributes.getValue(i2).trim();
                if ("default".equals(strTrim)) {
                    svgElementBase.spacePreserve = Boolean.FALSE;
                    return;
                } else {
                    if (!"preserve".equals(strTrim)) {
                        throw new SVGParseException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Invalid value for \"xml:space\" attribute: ", strTrim));
                    }
                    svgElementBase.spacePreserve = Boolean.TRUE;
                    return;
                }
            }
        }
    }

    public static void parseAttributesGradient(SVG.GradientElement gradientElement, Attributes attributes) throws SVGParseException {
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            String strTrim = attributes.getValue(i2).trim();
            int i3 = AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i2)];
            if (i3 != 6) {
                switch (i3) {
                    case 32:
                        if (!"objectBoundingBox".equals(strTrim)) {
                            if (!"userSpaceOnUse".equals(strTrim)) {
                                throw new SVGParseException("Invalid value for attribute gradientUnits");
                            }
                            gradientElement.gradientUnitsAreUser = Boolean.TRUE;
                        } else {
                            gradientElement.gradientUnitsAreUser = Boolean.FALSE;
                        }
                        break;
                    case 33:
                        gradientElement.gradientTransform = parseTransformList(strTrim);
                        break;
                    case 34:
                        try {
                            gradientElement.spreadMethod = SVG.GradientSpread.valueOf(strTrim);
                        } catch (IllegalArgumentException unused) {
                            throw new SVGParseException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Invalid spreadMethod attribute. \"", strTrim, "\" is not a valid value."));
                        }
                        break;
                }
            } else if ("".equals(attributes.getURI(i2)) || XLINK_NAMESPACE.equals(attributes.getURI(i2))) {
                gradientElement.href = strTrim;
            }
        }
    }

    public static void parseAttributesPolyLine(SVG.PolyLine polyLine, Attributes attributes, String str) throws SVGParseException {
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            if (SVGAttr.fromString(attributes.getLocalName(i2)) == SVGAttr.points) {
                TextScanner textScanner = new TextScanner(attributes.getValue(i2));
                ArrayList arrayList = new ArrayList();
                textScanner.skipWhitespace();
                while (!textScanner.empty()) {
                    float fNextFloat = textScanner.nextFloat();
                    if (Float.isNaN(fNextFloat)) {
                        throw new SVGParseException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Invalid <", str, "> points attribute. Non-coordinate content found in list."));
                    }
                    textScanner.skipCommaWhitespace();
                    float fNextFloat2 = textScanner.nextFloat();
                    if (Float.isNaN(fNextFloat2)) {
                        throw new SVGParseException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Invalid <", str, "> points attribute. There should be an even number of coordinates."));
                    }
                    textScanner.skipCommaWhitespace();
                    arrayList.add(Float.valueOf(fNextFloat));
                    arrayList.add(Float.valueOf(fNextFloat2));
                }
                polyLine.points = new float[arrayList.size()];
                Iterator it = arrayList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    polyLine.points[i3] = ((Float) it.next()).floatValue();
                    i3++;
                }
            }
        }
    }

    public static void parseAttributesStyle(SVG.SvgElementBase svgElementBase, Attributes attributes) throws SVGParseException {
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            String strTrim = attributes.getValue(i2).trim();
            if (strTrim.length() != 0) {
                int i3 = AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i2)];
                if (i3 == 45) {
                    parseStyle(svgElementBase, strTrim);
                } else if (i3 != 46) {
                    if (svgElementBase.baseStyle == null) {
                        svgElementBase.baseStyle = new SVG.Style();
                    }
                    processStyleProperty(svgElementBase.baseStyle, attributes.getLocalName(i2), attributes.getValue(i2).trim());
                } else {
                    svgElementBase.classNames = CSSParser.parseClassAttribute(strTrim);
                }
            }
        }
    }

    public static void parseAttributesTextPosition(SVG.TextPositionedContainer textPositionedContainer, Attributes attributes) throws SVGParseException {
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            String strTrim = attributes.getValue(i2).trim();
            int i3 = AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i2)];
            if (i3 == 1) {
                textPositionedContainer.f3182x = parseLengthList(strTrim);
            } else if (i3 == 2) {
                textPositionedContainer.f3183y = parseLengthList(strTrim);
            } else if (i3 == 19) {
                textPositionedContainer.dx = parseLengthList(strTrim);
            } else if (i3 == 20) {
                textPositionedContainer.dy = parseLengthList(strTrim);
            }
        }
    }

    public static void parseAttributesTransform(SVG.HasTransform hasTransform, Attributes attributes) throws SVGParseException {
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            if (SVGAttr.fromString(attributes.getLocalName(i2)) == SVGAttr.transform) {
                hasTransform.setTransform(parseTransformList(attributes.getValue(i2)));
            }
        }
    }

    public static void parseAttributesViewBox(SVG.SvgViewBoxContainer svgViewBoxContainer, Attributes attributes) throws SVGParseException {
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            String strTrim = attributes.getValue(i2).trim();
            int i3 = AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i2)];
            if (i3 == 7) {
                parsePreserveAspectRatio(svgViewBoxContainer, strTrim);
            } else if (i3 == 87) {
                svgViewBoxContainer.viewBox = parseViewBox(strTrim);
            }
        }
    }

    private static SVG.CSSClipRect parseClip(String str) {
        if ("auto".equals(str) || !str.startsWith("rect(")) {
            return null;
        }
        TextScanner textScanner = new TextScanner(str.substring(5));
        textScanner.skipWhitespace();
        SVG.Length lengthOrAuto = parseLengthOrAuto(textScanner);
        textScanner.skipCommaWhitespace();
        SVG.Length lengthOrAuto2 = parseLengthOrAuto(textScanner);
        textScanner.skipCommaWhitespace();
        SVG.Length lengthOrAuto3 = parseLengthOrAuto(textScanner);
        textScanner.skipCommaWhitespace();
        SVG.Length lengthOrAuto4 = parseLengthOrAuto(textScanner);
        textScanner.skipWhitespace();
        if (!textScanner.consume(')') && !textScanner.empty()) {
            return null;
        }
        SVG.CSSClipRect cSSClipRect = new SVG.CSSClipRect();
        cSSClipRect.top = lengthOrAuto;
        cSSClipRect.right = lengthOrAuto2;
        cSSClipRect.bottom = lengthOrAuto3;
        cSSClipRect.left = lengthOrAuto4;
        return cSSClipRect;
    }

    private static SVG.Colour parseColour(String str) throws SVGParseException {
        if (str.charAt(0) == '#') {
            IntegerParser hex = IntegerParser.parseHex(str, 1, str.length());
            if (hex == null) {
                throw new SVGParseException("Bad hex colour value: ".concat(str));
            }
            long j2 = hex.value;
            int i2 = hex.pos;
            if (i2 == 4) {
                int i3 = (int) j2;
                int i4 = i3 & 3840;
                int i5 = i3 & 240;
                int i6 = i3 & 15;
                return new SVG.Colour(i6 | (i4 << 8) | (-16777216) | (i4 << 12) | (i5 << 8) | (i5 << 4) | (i6 << 4));
            }
            if (i2 != 5) {
                if (i2 == 7) {
                    return new SVG.Colour(((int) j2) | (-16777216));
                }
                if (i2 == 9) {
                    return new SVG.Colour((((int) j2) << 24) | (((int) j2) >>> 8));
                }
                throw new SVGParseException("Bad hex colour value: ".concat(str));
            }
            int i7 = (int) j2;
            int i8 = 61440 & i7;
            int i9 = i7 & 3840;
            int i10 = i7 & 240;
            int i11 = i7 & 15;
            return new SVG.Colour((i11 << 24) | (i11 << 28) | (i8 << 8) | (i8 << 4) | (i9 << 4) | i9 | i10 | (i10 >> 4));
        }
        String lowerCase = str.toLowerCase(Locale.US);
        boolean zStartsWith = lowerCase.startsWith("rgba(");
        if (!zStartsWith && !lowerCase.startsWith("rgb(")) {
            boolean zStartsWith2 = lowerCase.startsWith("hsla(");
            if (!zStartsWith2 && !lowerCase.startsWith("hsl(")) {
                return parseColourKeyword(lowerCase);
            }
            TextScanner textScanner = new TextScanner(str.substring(zStartsWith2 ? 5 : 4));
            textScanner.skipWhitespace();
            float fNextFloat = textScanner.nextFloat();
            float fCheckedNextFloat = textScanner.checkedNextFloat(fNextFloat);
            if (!Float.isNaN(fCheckedNextFloat)) {
                textScanner.consume('%');
            }
            float fCheckedNextFloat2 = textScanner.checkedNextFloat(fCheckedNextFloat);
            if (!Float.isNaN(fCheckedNextFloat2)) {
                textScanner.consume('%');
            }
            if (!zStartsWith2) {
                textScanner.skipWhitespace();
                if (Float.isNaN(fCheckedNextFloat2) || !textScanner.consume(')')) {
                    throw new SVGParseException("Bad hsl() colour value: ".concat(str));
                }
                return new SVG.Colour(hslToRgb(fNextFloat, fCheckedNextFloat, fCheckedNextFloat2) | (-16777216));
            }
            float fCheckedNextFloat3 = textScanner.checkedNextFloat(fCheckedNextFloat2);
            textScanner.skipWhitespace();
            if (Float.isNaN(fCheckedNextFloat3) || !textScanner.consume(')')) {
                throw new SVGParseException("Bad hsla() colour value: ".concat(str));
            }
            return new SVG.Colour((clamp255(fCheckedNextFloat3 * 256.0f) << 24) | hslToRgb(fNextFloat, fCheckedNextFloat, fCheckedNextFloat2));
        }
        TextScanner textScanner2 = new TextScanner(str.substring(zStartsWith ? 5 : 4));
        textScanner2.skipWhitespace();
        float fNextFloat2 = textScanner2.nextFloat();
        if (!Float.isNaN(fNextFloat2) && textScanner2.consume('%')) {
            fNextFloat2 = (fNextFloat2 * 256.0f) / 100.0f;
        }
        float fCheckedNextFloat4 = textScanner2.checkedNextFloat(fNextFloat2);
        if (!Float.isNaN(fCheckedNextFloat4) && textScanner2.consume('%')) {
            fCheckedNextFloat4 = (fCheckedNextFloat4 * 256.0f) / 100.0f;
        }
        float fCheckedNextFloat5 = textScanner2.checkedNextFloat(fCheckedNextFloat4);
        if (!Float.isNaN(fCheckedNextFloat5) && textScanner2.consume('%')) {
            fCheckedNextFloat5 = (fCheckedNextFloat5 * 256.0f) / 100.0f;
        }
        if (!zStartsWith) {
            textScanner2.skipWhitespace();
            if (Float.isNaN(fCheckedNextFloat5) || !textScanner2.consume(')')) {
                throw new SVGParseException("Bad rgb() colour value: ".concat(str));
            }
            return new SVG.Colour((clamp255(fNextFloat2) << 16) | (-16777216) | (clamp255(fCheckedNextFloat4) << 8) | clamp255(fCheckedNextFloat5));
        }
        float fCheckedNextFloat6 = textScanner2.checkedNextFloat(fCheckedNextFloat5);
        textScanner2.skipWhitespace();
        if (Float.isNaN(fCheckedNextFloat6) || !textScanner2.consume(')')) {
            throw new SVGParseException("Bad rgba() colour value: ".concat(str));
        }
        return new SVG.Colour((clamp255(fCheckedNextFloat6 * 256.0f) << 24) | (clamp255(fNextFloat2) << 16) | (clamp255(fCheckedNextFloat4) << 8) | clamp255(fCheckedNextFloat5));
    }

    private static SVG.Colour parseColourKeyword(String str) throws SVGParseException {
        Integer num = ColourKeywords.get(str);
        if (num != null) {
            return new SVG.Colour(num.intValue());
        }
        throw new SVGParseException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Invalid colour keyword: ", str));
    }

    private static SVG.SvgPaint parseColourSpecifer(String str) {
        str.getClass();
        if (str.equals("none")) {
            return SVG.Colour.TRANSPARENT;
        }
        if (str.equals(CURRENTCOLOR)) {
            return SVG.CurrentColor.getInstance();
        }
        try {
            return parseColour(str);
        } catch (SVGParseException unused) {
            return null;
        }
    }

    private static SVG.Style.FillRule parseFillRule(String str) {
        if ("nonzero".equals(str)) {
            return SVG.Style.FillRule.NonZero;
        }
        if ("evenodd".equals(str)) {
            return SVG.Style.FillRule.EvenOdd;
        }
        return null;
    }

    private static float parseFloat(String str) throws SVGParseException {
        int length = str.length();
        if (length != 0) {
            return parseFloat(str, 0, length);
        }
        throw new SVGParseException("Invalid float value (empty string)");
    }

    private static float parseFloat(String str, int i2, int i3) throws SVGParseException {
        float number = new NumberParser().parseNumber(i2, i3, str);
        if (Float.isNaN(number)) {
            throw new SVGParseException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Invalid float value: ", str));
        }
        return number;
    }

    private static void parseFont(SVG.Style style, String str) {
        String strNextToken;
        if ("|caption|icon|menu|message-box|small-caption|status-bar|".contains(SmartPackageBuildingMatcherImpl.PIPE_DELIMITER + str + '|')) {
            TextScanner textScanner = new TextScanner(str);
            String strSubstring = null;
            Integer num = null;
            SVG.Style.FontStyle fontStyle = null;
            String str2 = null;
            while (true) {
                strNextToken = textScanner.nextToken(false, '/');
                textScanner.skipWhitespace();
                if (strNextToken != null) {
                    if (num != null && fontStyle != null) {
                        break;
                    }
                    if (!strNextToken.equals(BitmapUtils.EVENT_ATTRIBUTE_ORIENTATION_NORMAL) && (num != null || (num = FontWeightKeywords.get(strNextToken)) == null)) {
                        if (fontStyle != null || (fontStyle = parseFontStyle(strNextToken)) == null) {
                            if (str2 != null || !strNextToken.equals("small-caps")) {
                                break;
                            } else {
                                str2 = strNextToken;
                            }
                        }
                    }
                } else {
                    return;
                }
            }
            SVG.Length fontSize = parseFontSize(strNextToken);
            if (textScanner.consume('/')) {
                textScanner.skipWhitespace();
                String strNextToken2 = textScanner.nextToken();
                if (strNextToken2 != null) {
                    try {
                        parseLength(strNextToken2);
                    } catch (SVGParseException unused) {
                        return;
                    }
                }
                textScanner.skipWhitespace();
            }
            if (!textScanner.empty()) {
                int i2 = textScanner.position;
                textScanner.position = textScanner.inputLength;
                strSubstring = textScanner.input.substring(i2);
            }
            style.fontFamily = parseFontFamily(strSubstring);
            style.fontSize = fontSize;
            style.fontWeight = Integer.valueOf(num == null ? 400 : num.intValue());
            if (fontStyle == null) {
                fontStyle = SVG.Style.FontStyle.Normal;
            }
            style.fontStyle = fontStyle;
            style.specifiedFlags |= 122880;
        }
    }

    private static List<String> parseFontFamily(String str) {
        TextScanner textScanner = new TextScanner(str);
        ArrayList arrayList = null;
        do {
            String strNextQuotedString = textScanner.nextQuotedString();
            if (strNextQuotedString == null) {
                strNextQuotedString = textScanner.nextToken(true, AbstractJsonLexerKt.COMMA);
            }
            if (strNextQuotedString == null) {
                return arrayList;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(strNextQuotedString);
            textScanner.skipCommaWhitespace();
        } while (!textScanner.empty());
        return arrayList;
    }

    private static SVG.Length parseFontSize(String str) {
        try {
            SVG.Length length = FontSizeKeywords.get(str);
            return length == null ? parseLength(str) : length;
        } catch (SVGParseException unused) {
            return null;
        }
    }

    private static SVG.Style.FontStyle parseFontStyle(String str) {
        str.getClass();
        switch (str) {
            case "oblique":
                return SVG.Style.FontStyle.Oblique;
            case "italic":
                return SVG.Style.FontStyle.Italic;
            case "normal":
                return SVG.Style.FontStyle.Normal;
            default:
                return null;
        }
    }

    private static Integer parseFontWeight(String str) {
        return FontWeightKeywords.get(str);
    }

    private static String parseFunctionalIRI(String str, String str2) {
        if (!str.equals("none") && str.startsWith("url(")) {
            return str.endsWith(CrashDetailKeys.CLOSED_PARENTHESIS) ? str.substring(4, str.length() - 1).trim() : str.substring(4).trim();
        }
        return null;
    }

    public static SVG.Length parseLength(String str) throws SVGParseException {
        if (str.length() == 0) {
            throw new SVGParseException("Invalid length value (empty string)");
        }
        int length = str.length();
        SVG.Unit unitValueOf = SVG.Unit.px;
        char cCharAt = str.charAt(length - 1);
        if (cCharAt == '%') {
            length--;
            unitValueOf = SVG.Unit.percent;
        } else if (length > 2 && Character.isLetter(cCharAt) && Character.isLetter(str.charAt(length - 2))) {
            length -= 2;
            try {
                unitValueOf = SVG.Unit.valueOf(str.substring(length).toLowerCase(Locale.US));
            } catch (IllegalArgumentException unused) {
                throw new SVGParseException("Invalid length unit specifier: ".concat(str));
            }
        }
        try {
            return new SVG.Length(parseFloat(str, 0, length), unitValueOf);
        } catch (NumberFormatException e2) {
            throw new SVGParseException("Invalid length value: ".concat(str), e2);
        }
    }

    private static List<SVG.Length> parseLengthList(String str) throws SVGParseException {
        String str2;
        if (str.length() == 0) {
            throw new SVGParseException("Invalid length list (empty string)");
        }
        ArrayList arrayList = new ArrayList(1);
        TextScanner textScanner = new TextScanner(str);
        textScanner.skipWhitespace();
        while (!textScanner.empty()) {
            float fNextFloat = textScanner.nextFloat();
            if (Float.isNaN(fNextFloat)) {
                StringBuilder sb = new StringBuilder("Invalid length list value: ");
                int i2 = textScanner.position;
                while (true) {
                    boolean zEmpty = textScanner.empty();
                    str2 = textScanner.input;
                    if (zEmpty || TextScanner.isWhitespace(str2.charAt(textScanner.position))) {
                        break;
                    }
                    textScanner.position++;
                }
                String strSubstring = str2.substring(i2, textScanner.position);
                textScanner.position = i2;
                sb.append(strSubstring);
                throw new SVGParseException(sb.toString());
            }
            SVG.Unit unitNextUnit = textScanner.nextUnit();
            if (unitNextUnit == null) {
                unitNextUnit = SVG.Unit.px;
            }
            arrayList.add(new SVG.Length(fNextFloat, unitNextUnit));
            textScanner.skipCommaWhitespace();
        }
        return arrayList;
    }

    private static SVG.Length parseLengthOrAuto(TextScanner textScanner) {
        return textScanner.consume("auto") ? new SVG.Length(0.0f) : textScanner.nextLength();
    }

    private static Float parseOpacity(String str) {
        try {
            float f2 = parseFloat(str);
            float f3 = 0.0f;
            if (f2 < 0.0f) {
                f2 = f3;
            } else {
                f3 = 1.0f;
                if (f2 > 1.0f) {
                    f2 = f3;
                }
            }
            return Float.valueOf(f2);
        } catch (SVGParseException unused) {
            return null;
        }
    }

    private static Boolean parseOverflow(String str) {
        str.getClass();
        switch (str) {
            case "hidden":
            case "scroll":
                return Boolean.FALSE;
            case "auto":
            case "visible":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    private static SVG.SvgPaint parsePaintSpecifier(String str) {
        if (!str.startsWith("url(")) {
            return parseColourSpecifer(str);
        }
        int iIndexOf = str.indexOf(CrashDetailKeys.CLOSED_PARENTHESIS);
        if (iIndexOf == -1) {
            return new SVG.PaintReference(str.substring(4).trim(), null);
        }
        String strTrim = str.substring(4, iIndexOf).trim();
        String strTrim2 = str.substring(iIndexOf + 1).trim();
        return new SVG.PaintReference(strTrim, strTrim2.length() > 0 ? parseColourSpecifer(strTrim2) : null);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x027a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0281  */
    /* JADX WARN: Code duplicated, block: B:133:0x0279 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x029f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private static SVG.PathDefinition parsePath(String str) {
        float fNextFloat;
        float f2;
        float f3;
        float f4;
        int i2;
        char cCharAt;
        TextScanner textScanner = new TextScanner(str);
        SVG.PathDefinition pathDefinition = new SVG.PathDefinition();
        if (!textScanner.empty()) {
            int iIntValue = textScanner.nextChar().intValue();
            int i3 = 109;
            if (iIntValue == 77 || iIntValue == 109) {
                int iIntValue2 = iIntValue;
                float f5 = 0.0f;
                float fNextFloat2 = 0.0f;
                float f6 = 0.0f;
                float fCheckedNextFloat = 0.0f;
                float f7 = 0.0f;
                float f8 = 0.0f;
                while (true) {
                    textScanner.skipWhitespace();
                    switch (iIntValue2) {
                        case 65:
                        case 97:
                            float f9 = f5;
                            float fNextFloat3 = textScanner.nextFloat();
                            float fCheckedNextFloat2 = textScanner.checkedNextFloat(fNextFloat3);
                            float f10 = f6;
                            float fCheckedNextFloat3 = textScanner.checkedNextFloat(fCheckedNextFloat2);
                            Boolean boolCheckedNextFlag = textScanner.checkedNextFlag(Float.valueOf(fCheckedNextFloat3));
                            Boolean boolCheckedNextFlag2 = textScanner.checkedNextFlag(boolCheckedNextFlag);
                            if (boolCheckedNextFlag2 == null) {
                                fNextFloat = Float.NaN;
                            } else {
                                textScanner.skipCommaWhitespace();
                                fNextFloat = textScanner.nextFloat();
                            }
                            float f11 = fNextFloat;
                            float fCheckedNextFloat4 = textScanner.checkedNextFloat(f11);
                            if (!Float.isNaN(fCheckedNextFloat4) && fNextFloat3 >= 0.0f && fCheckedNextFloat2 >= 0.0f) {
                                SVG.PathDefinition pathDefinition2 = pathDefinition;
                                if (iIntValue2 == 97) {
                                    f11 += f9;
                                    fCheckedNextFloat4 += f10;
                                }
                                float f12 = f11;
                                float f13 = fCheckedNextFloat4;
                                pathDefinition = pathDefinition2;
                                pathDefinition.arcTo(fNextFloat3, fCheckedNextFloat2, fCheckedNextFloat3, boolCheckedNextFlag.booleanValue(), boolCheckedNextFlag2.booleanValue(), f12, f13);
                                f5 = f12;
                                fNextFloat2 = f5;
                                f6 = f13;
                                fCheckedNextFloat = f6;
                                textScanner.skipCommaWhitespace();
                                if (textScanner.empty()) {
                                    i2 = textScanner.position;
                                    if (i2 != textScanner.inputLength && (((cCharAt = textScanner.input.charAt(i2)) >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z'))) {
                                        iIntValue2 = textScanner.nextChar().intValue();
                                    }
                                    i3 = 109;
                                }
                            } else {
                                Log.e(TAG, "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 67:
                        case 99:
                            float fNextFloat4 = textScanner.nextFloat();
                            float fCheckedNextFloat5 = textScanner.checkedNextFloat(fNextFloat4);
                            float fCheckedNextFloat6 = textScanner.checkedNextFloat(fCheckedNextFloat5);
                            float fCheckedNextFloat7 = textScanner.checkedNextFloat(fCheckedNextFloat6);
                            float fCheckedNextFloat8 = textScanner.checkedNextFloat(fCheckedNextFloat7);
                            float fCheckedNextFloat9 = textScanner.checkedNextFloat(fCheckedNextFloat8);
                            if (!Float.isNaN(fCheckedNextFloat9)) {
                                if (iIntValue2 == 99) {
                                    fCheckedNextFloat8 += f5;
                                    fCheckedNextFloat9 += f6;
                                    fNextFloat4 += f5;
                                    fCheckedNextFloat5 += f6;
                                    fCheckedNextFloat6 += f5;
                                    fCheckedNextFloat7 += f6;
                                }
                                float f14 = fNextFloat4;
                                float f15 = fCheckedNextFloat5;
                                f2 = fCheckedNextFloat6;
                                fCheckedNextFloat = fCheckedNextFloat7;
                                f3 = fCheckedNextFloat8;
                                f4 = fCheckedNextFloat9;
                                pathDefinition.cubicTo(f14, f15, f2, fCheckedNextFloat, f3, f4);
                                fNextFloat2 = f2;
                                f5 = f3;
                                f6 = f4;
                                textScanner.skipCommaWhitespace();
                                if (textScanner.empty()) {
                                    i2 = textScanner.position;
                                    if (i2 != textScanner.inputLength) {
                                        iIntValue2 = textScanner.nextChar().intValue();
                                    }
                                    i3 = 109;
                                }
                            } else {
                                Log.e(TAG, "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 72:
                        case 104:
                            float fNextFloat5 = textScanner.nextFloat();
                            if (!Float.isNaN(fNextFloat5)) {
                                if (iIntValue2 == 104) {
                                    fNextFloat5 += f5;
                                }
                                f5 = fNextFloat5;
                                pathDefinition.lineTo(f5, f6);
                                fNextFloat2 = f5;
                                textScanner.skipCommaWhitespace();
                                if (textScanner.empty()) {
                                    i2 = textScanner.position;
                                    if (i2 != textScanner.inputLength) {
                                        iIntValue2 = textScanner.nextChar().intValue();
                                    }
                                    i3 = 109;
                                }
                            } else {
                                Log.e(TAG, "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 76:
                        case 108:
                            float fNextFloat6 = textScanner.nextFloat();
                            float fCheckedNextFloat10 = textScanner.checkedNextFloat(fNextFloat6);
                            if (!Float.isNaN(fCheckedNextFloat10)) {
                                if (iIntValue2 == 108) {
                                    fNextFloat6 += f5;
                                    fCheckedNextFloat10 += f6;
                                }
                                f5 = fNextFloat6;
                                f6 = fCheckedNextFloat10;
                                pathDefinition.lineTo(f5, f6);
                                fNextFloat2 = f5;
                                fCheckedNextFloat = f6;
                                textScanner.skipCommaWhitespace();
                                if (textScanner.empty()) {
                                    i2 = textScanner.position;
                                    if (i2 != textScanner.inputLength) {
                                        iIntValue2 = textScanner.nextChar().intValue();
                                    }
                                    i3 = 109;
                                }
                            } else {
                                Log.e(TAG, "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
                        case 109:
                            float fNextFloat7 = textScanner.nextFloat();
                            float fCheckedNextFloat11 = textScanner.checkedNextFloat(fNextFloat7);
                            if (!Float.isNaN(fCheckedNextFloat11)) {
                                if (iIntValue2 == i3 && pathDefinition.commandsLength != 0) {
                                    fNextFloat7 += f5;
                                    fCheckedNextFloat11 += f6;
                                }
                                f5 = fNextFloat7;
                                f6 = fCheckedNextFloat11;
                                pathDefinition.moveTo(f5, f6);
                                fNextFloat2 = f5;
                                f7 = fNextFloat2;
                                fCheckedNextFloat = f6;
                                f8 = fCheckedNextFloat;
                                iIntValue2 = iIntValue2 != i3 ? 76 : 108;
                                textScanner.skipCommaWhitespace();
                                if (textScanner.empty()) {
                                    i2 = textScanner.position;
                                    if (i2 != textScanner.inputLength) {
                                        iIntValue2 = textScanner.nextChar().intValue();
                                    }
                                    i3 = 109;
                                }
                            } else {
                                Log.e(TAG, "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 81:
                        case 113:
                            fNextFloat2 = textScanner.nextFloat();
                            fCheckedNextFloat = textScanner.checkedNextFloat(fNextFloat2);
                            float fCheckedNextFloat12 = textScanner.checkedNextFloat(fCheckedNextFloat);
                            float fCheckedNextFloat13 = textScanner.checkedNextFloat(fCheckedNextFloat12);
                            if (!Float.isNaN(fCheckedNextFloat13)) {
                                if (iIntValue2 == 113) {
                                    fCheckedNextFloat12 += f5;
                                    fCheckedNextFloat13 += f6;
                                    fNextFloat2 += f5;
                                    fCheckedNextFloat += f6;
                                }
                                f5 = fCheckedNextFloat12;
                                f6 = fCheckedNextFloat13;
                                pathDefinition.quadTo(fNextFloat2, fCheckedNextFloat, f5, f6);
                                textScanner.skipCommaWhitespace();
                                if (textScanner.empty()) {
                                    i2 = textScanner.position;
                                    if (i2 != textScanner.inputLength) {
                                        iIntValue2 = textScanner.nextChar().intValue();
                                    }
                                    i3 = 109;
                                }
                            } else {
                                Log.e(TAG, "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 83:
                        case 115:
                            float f16 = (f5 * 2.0f) - fNextFloat2;
                            float f17 = (f6 * 2.0f) - fCheckedNextFloat;
                            float fNextFloat8 = textScanner.nextFloat();
                            float fCheckedNextFloat14 = textScanner.checkedNextFloat(fNextFloat8);
                            float fCheckedNextFloat15 = textScanner.checkedNextFloat(fCheckedNextFloat14);
                            float fCheckedNextFloat16 = textScanner.checkedNextFloat(fCheckedNextFloat15);
                            if (!Float.isNaN(fCheckedNextFloat16)) {
                                if (iIntValue2 == 115) {
                                    fCheckedNextFloat15 += f5;
                                    fCheckedNextFloat16 += f6;
                                    fNextFloat8 += f5;
                                    fCheckedNextFloat14 += f6;
                                }
                                f2 = fNextFloat8;
                                fCheckedNextFloat = fCheckedNextFloat14;
                                f3 = fCheckedNextFloat15;
                                f4 = fCheckedNextFloat16;
                                pathDefinition.cubicTo(f16, f17, f2, fCheckedNextFloat, f3, f4);
                                fNextFloat2 = f2;
                                f5 = f3;
                                f6 = f4;
                                textScanner.skipCommaWhitespace();
                                if (textScanner.empty()) {
                                    i2 = textScanner.position;
                                    if (i2 != textScanner.inputLength) {
                                        iIntValue2 = textScanner.nextChar().intValue();
                                    }
                                    i3 = 109;
                                }
                            } else {
                                Log.e(TAG, "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 84:
                        case 116:
                            fNextFloat2 = (f5 * 2.0f) - fNextFloat2;
                            fCheckedNextFloat = (f6 * 2.0f) - fCheckedNextFloat;
                            float fNextFloat9 = textScanner.nextFloat();
                            float fCheckedNextFloat17 = textScanner.checkedNextFloat(fNextFloat9);
                            if (!Float.isNaN(fCheckedNextFloat17)) {
                                if (iIntValue2 == 116) {
                                    fNextFloat9 += f5;
                                    fCheckedNextFloat17 += f6;
                                }
                                f5 = fNextFloat9;
                                f6 = fCheckedNextFloat17;
                                pathDefinition.quadTo(fNextFloat2, fCheckedNextFloat, f5, f6);
                                textScanner.skipCommaWhitespace();
                                if (textScanner.empty()) {
                                    i2 = textScanner.position;
                                    if (i2 != textScanner.inputLength) {
                                        iIntValue2 = textScanner.nextChar().intValue();
                                    }
                                    i3 = 109;
                                }
                            } else {
                                Log.e(TAG, "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 86:
                        case 118:
                            float fNextFloat10 = textScanner.nextFloat();
                            if (!Float.isNaN(fNextFloat10)) {
                                if (iIntValue2 == 118) {
                                    fNextFloat10 += f6;
                                }
                                f6 = fNextFloat10;
                                pathDefinition.lineTo(f5, f6);
                                fCheckedNextFloat = f6;
                                textScanner.skipCommaWhitespace();
                                if (textScanner.empty()) {
                                    i2 = textScanner.position;
                                    if (i2 != textScanner.inputLength) {
                                        iIntValue2 = textScanner.nextChar().intValue();
                                    }
                                    i3 = 109;
                                }
                            } else {
                                Log.e(TAG, "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 90:
                        case 122:
                            pathDefinition.close();
                            f5 = f7;
                            fNextFloat2 = f5;
                            f6 = f8;
                            fCheckedNextFloat = f6;
                            textScanner.skipCommaWhitespace();
                            if (textScanner.empty()) {
                                i2 = textScanner.position;
                                if (i2 != textScanner.inputLength) {
                                    iIntValue2 = textScanner.nextChar().intValue();
                                }
                                i3 = 109;
                            }
                            break;
                        default:
                            break;
                    }
                    return pathDefinition;
                }
            }
        }
        return pathDefinition;
    }

    public static PreserveAspectRatio parsePreserveAspectRatio(String str) throws SVGParseException {
        PreserveAspectRatio.Scale scale;
        TextScanner textScanner = new TextScanner(str);
        textScanner.skipWhitespace();
        String strNextToken = textScanner.nextToken();
        if ("defer".equals(strNextToken)) {
            textScanner.skipWhitespace();
            strNextToken = textScanner.nextToken();
        }
        PreserveAspectRatio.Alignment alignment = AspectRatioKeywords.get(strNextToken);
        textScanner.skipWhitespace();
        if (textScanner.empty()) {
            scale = null;
        } else {
            String strNextToken2 = textScanner.nextToken();
            strNextToken2.getClass();
            if (strNextToken2.equals("meet")) {
                scale = PreserveAspectRatio.Scale.meet;
            } else {
                if (!strNextToken2.equals("slice")) {
                    throw new SVGParseException("Invalid preserveAspectRatio definition: ".concat(str));
                }
                scale = PreserveAspectRatio.Scale.slice;
            }
        }
        return new PreserveAspectRatio(alignment, scale);
    }

    private static void parsePreserveAspectRatio(SVG.SvgPreserveAspectRatioContainer svgPreserveAspectRatioContainer, String str) throws SVGParseException {
        svgPreserveAspectRatioContainer.preserveAspectRatio = parsePreserveAspectRatio(str);
    }

    public static HashMap parseProcessingInstructionAttributes(TextScanner textScanner) {
        HashMap map = new HashMap();
        textScanner.skipWhitespace();
        String strNextToken = textScanner.nextToken(false, '=');
        while (strNextToken != null) {
            textScanner.consume('=');
            map.put(strNextToken, textScanner.nextQuotedString());
            textScanner.skipWhitespace();
            strNextToken = textScanner.nextToken(false, '=');
        }
        return map;
    }

    private static SVG.Style.RenderQuality parseRenderQuality(String str) {
        str.getClass();
        switch (str) {
            case "optimizeQuality":
                return SVG.Style.RenderQuality.optimizeQuality;
            case "auto":
                return SVG.Style.RenderQuality.auto;
            case "optimizeSpeed":
                return SVG.Style.RenderQuality.optimizeSpeed;
            default:
                return null;
        }
    }

    private static Set<String> parseRequiredFeatures(String str) {
        TextScanner textScanner = new TextScanner(str);
        HashSet hashSet = new HashSet();
        while (!textScanner.empty()) {
            String strNextToken = textScanner.nextToken();
            if (strNextToken.startsWith(FEATURE_STRING_PREFIX)) {
                hashSet.add(strNextToken.substring(35));
            } else {
                hashSet.add("UNSUPPORTED");
            }
            textScanner.skipWhitespace();
        }
        return hashSet;
    }

    private static Set<String> parseRequiredFormats(String str) {
        TextScanner textScanner = new TextScanner(str);
        HashSet hashSet = new HashSet();
        while (!textScanner.empty()) {
            hashSet.add(textScanner.nextToken());
            textScanner.skipWhitespace();
        }
        return hashSet;
    }

    private static SVG.Length[] parseStrokeDashArray(String str) {
        SVG.Length lengthNextLength;
        TextScanner textScanner = new TextScanner(str);
        textScanner.skipWhitespace();
        if (textScanner.empty() || (lengthNextLength = textScanner.nextLength()) == null || lengthNextLength.isNegative()) {
            return null;
        }
        float f2 = lengthNextLength.value;
        ArrayList arrayList = new ArrayList();
        arrayList.add(lengthNextLength);
        while (!textScanner.empty()) {
            textScanner.skipCommaWhitespace();
            SVG.Length lengthNextLength2 = textScanner.nextLength();
            if (lengthNextLength2 == null || lengthNextLength2.isNegative()) {
                return null;
            }
            arrayList.add(lengthNextLength2);
            f2 += lengthNextLength2.value;
        }
        if (f2 == 0.0f) {
            return null;
        }
        return (SVG.Length[]) arrayList.toArray(new SVG.Length[arrayList.size()]);
    }

    private static SVG.Style.LineCap parseStrokeLineCap(String str) {
        if ("butt".equals(str)) {
            return SVG.Style.LineCap.Butt;
        }
        if ("round".equals(str)) {
            return SVG.Style.LineCap.Round;
        }
        if ("square".equals(str)) {
            return SVG.Style.LineCap.Square;
        }
        return null;
    }

    private static SVG.Style.LineJoin parseStrokeLineJoin(String str) {
        if ("miter".equals(str)) {
            return SVG.Style.LineJoin.Miter;
        }
        if ("round".equals(str)) {
            return SVG.Style.LineJoin.Round;
        }
        if ("bevel".equals(str)) {
            return SVG.Style.LineJoin.Bevel;
        }
        return null;
    }

    private static void parseStyle(SVG.SvgElementBase svgElementBase, String str) {
        TextScanner textScanner = new TextScanner(str.replaceAll("/\\*.*?\\*/", ""));
        while (true) {
            String strNextToken = textScanner.nextToken(false, AbstractJsonLexerKt.COLON);
            textScanner.skipWhitespace();
            if (!textScanner.consume(AbstractJsonLexerKt.COLON)) {
                return;
            }
            textScanner.skipWhitespace();
            String strNextToken2 = textScanner.nextToken(true, ';');
            if (strNextToken2 == null) {
                return;
            }
            textScanner.skipWhitespace();
            if (textScanner.empty() || textScanner.consume(';')) {
                if (svgElementBase.style == null) {
                    svgElementBase.style = new SVG.Style();
                }
                processStyleProperty(svgElementBase.style, strNextToken, strNextToken2);
                textScanner.skipWhitespace();
            }
        }
    }

    private static Set<String> parseSystemLanguage(String str) {
        TextScanner textScanner = new TextScanner(str);
        HashSet hashSet = new HashSet();
        while (!textScanner.empty()) {
            String strNextToken = textScanner.nextToken();
            int iIndexOf = strNextToken.indexOf(45);
            if (iIndexOf != -1) {
                strNextToken = strNextToken.substring(0, iIndexOf);
            }
            hashSet.add(new Locale(strNextToken, "", "").getLanguage());
            textScanner.skipWhitespace();
        }
        return hashSet;
    }

    private static SVG.Style.TextAnchor parseTextAnchor(String str) {
        str.getClass();
        switch (str) {
            case "middle":
                return SVG.Style.TextAnchor.Middle;
            case "end":
                return SVG.Style.TextAnchor.End;
            case "start":
                return SVG.Style.TextAnchor.Start;
            default:
                return null;
        }
    }

    private static SVG.Style.TextDecoration parseTextDecoration(String str) {
        str.getClass();
        switch (str) {
            case "line-through":
                return SVG.Style.TextDecoration.LineThrough;
            case "underline":
                return SVG.Style.TextDecoration.Underline;
            case "none":
                return SVG.Style.TextDecoration.None;
            case "blink":
                return SVG.Style.TextDecoration.Blink;
            case "overline":
                return SVG.Style.TextDecoration.Overline;
            default:
                return null;
        }
    }

    private static SVG.Style.TextDirection parseTextDirection(String str) {
        str.getClass();
        if (str.equals("ltr")) {
            return SVG.Style.TextDirection.LTR;
        }
        if (str.equals("rtl")) {
            return SVG.Style.TextDirection.RTL;
        }
        return null;
    }

    public static Matrix parseTransformList(String str) throws SVGParseException {
        Matrix matrix = new Matrix();
        TextScanner textScanner = new TextScanner(str);
        textScanner.skipWhitespace();
        while (!textScanner.empty()) {
            String strSubstring = null;
            if (!textScanner.empty()) {
                int i2 = textScanner.position;
                String str2 = textScanner.input;
                int iCharAt = str2.charAt(i2);
                while (true) {
                    if ((iCharAt >= 97 && iCharAt <= 122) || (iCharAt >= 65 && iCharAt <= 90)) {
                        iCharAt = textScanner.advanceChar();
                    }
                }
                int i3 = textScanner.position;
                while (TextScanner.isWhitespace(iCharAt)) {
                    iCharAt = textScanner.advanceChar();
                }
                if (iCharAt == 40) {
                    textScanner.position++;
                    strSubstring = str2.substring(i2, i3);
                } else {
                    textScanner.position = i2;
                }
            }
            if (strSubstring == null) {
                throw new SVGParseException("Bad transform function encountered in transform list: ".concat(str));
            }
            switch (strSubstring) {
                case "matrix":
                    textScanner.skipWhitespace();
                    float fNextFloat = textScanner.nextFloat();
                    textScanner.skipCommaWhitespace();
                    float fNextFloat2 = textScanner.nextFloat();
                    textScanner.skipCommaWhitespace();
                    float fNextFloat3 = textScanner.nextFloat();
                    textScanner.skipCommaWhitespace();
                    float fNextFloat4 = textScanner.nextFloat();
                    textScanner.skipCommaWhitespace();
                    float fNextFloat5 = textScanner.nextFloat();
                    textScanner.skipCommaWhitespace();
                    float fNextFloat6 = textScanner.nextFloat();
                    textScanner.skipWhitespace();
                    if (Float.isNaN(fNextFloat6) || !textScanner.consume(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    Matrix matrix2 = new Matrix();
                    matrix2.setValues(new float[]{fNextFloat, fNextFloat3, fNextFloat5, fNextFloat2, fNextFloat4, fNextFloat6, 0.0f, 0.0f, 1.0f});
                    matrix.preConcat(matrix2);
                    break;
                    break;
                case "rotate":
                    textScanner.skipWhitespace();
                    float fNextFloat7 = textScanner.nextFloat();
                    float fPossibleNextFloat = textScanner.possibleNextFloat();
                    float fPossibleNextFloat2 = textScanner.possibleNextFloat();
                    textScanner.skipWhitespace();
                    if (Float.isNaN(fNextFloat7) || !textScanner.consume(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    if (Float.isNaN(fPossibleNextFloat)) {
                        matrix.preRotate(fNextFloat7);
                    } else {
                        if (Float.isNaN(fPossibleNextFloat2)) {
                            throw new SVGParseException("Invalid transform list: ".concat(str));
                        }
                        matrix.preRotate(fNextFloat7, fPossibleNextFloat, fPossibleNextFloat2);
                    }
                    break;
                    break;
                case "scale":
                    textScanner.skipWhitespace();
                    float fNextFloat8 = textScanner.nextFloat();
                    float fPossibleNextFloat3 = textScanner.possibleNextFloat();
                    textScanner.skipWhitespace();
                    if (Float.isNaN(fNextFloat8) || !textScanner.consume(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    if (!Float.isNaN(fPossibleNextFloat3)) {
                        matrix.preScale(fNextFloat8, fPossibleNextFloat3);
                    } else {
                        matrix.preScale(fNextFloat8, fNextFloat8);
                    }
                    break;
                    break;
                case "skewX":
                    textScanner.skipWhitespace();
                    float fNextFloat9 = textScanner.nextFloat();
                    textScanner.skipWhitespace();
                    if (Float.isNaN(fNextFloat9) || !textScanner.consume(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    matrix.preSkew((float) Math.tan(Math.toRadians(fNextFloat9)), 0.0f);
                    break;
                    break;
                case "skewY":
                    textScanner.skipWhitespace();
                    float fNextFloat10 = textScanner.nextFloat();
                    textScanner.skipWhitespace();
                    if (Float.isNaN(fNextFloat10) || !textScanner.consume(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    matrix.preSkew(0.0f, (float) Math.tan(Math.toRadians(fNextFloat10)));
                    break;
                    break;
                case "translate":
                    textScanner.skipWhitespace();
                    float fNextFloat11 = textScanner.nextFloat();
                    float fPossibleNextFloat4 = textScanner.possibleNextFloat();
                    textScanner.skipWhitespace();
                    if (Float.isNaN(fNextFloat11) || !textScanner.consume(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    if (!Float.isNaN(fPossibleNextFloat4)) {
                        matrix.preTranslate(fNextFloat11, fPossibleNextFloat4);
                    } else {
                        matrix.preTranslate(fNextFloat11, 0.0f);
                    }
                    break;
                    break;
                default:
                    throw new SVGParseException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Invalid transform list fn: ", strSubstring, CrashDetailKeys.CLOSED_PARENTHESIS));
            }
            if (textScanner.empty()) {
                return matrix;
            }
            textScanner.skipCommaWhitespace();
        }
        return matrix;
    }

    private static SVG.Style.VectorEffect parseVectorEffect(String str) {
        str.getClass();
        if (str.equals("none")) {
            return SVG.Style.VectorEffect.None;
        }
        if (str.equals("non-scaling-stroke")) {
            return SVG.Style.VectorEffect.NonScalingStroke;
        }
        return null;
    }

    private static SVG.Box parseViewBox(String str) throws SVGParseException {
        TextScanner textScanner = new TextScanner(str);
        textScanner.skipWhitespace();
        float fNextFloat = textScanner.nextFloat();
        textScanner.skipCommaWhitespace();
        float fNextFloat2 = textScanner.nextFloat();
        textScanner.skipCommaWhitespace();
        float fNextFloat3 = textScanner.nextFloat();
        textScanner.skipCommaWhitespace();
        float fNextFloat4 = textScanner.nextFloat();
        if (Float.isNaN(fNextFloat) || Float.isNaN(fNextFloat2) || Float.isNaN(fNextFloat3) || Float.isNaN(fNextFloat4)) {
            throw new SVGParseException("Invalid viewBox definition - should have four numbers");
        }
        if (fNextFloat3 < 0.0f) {
            throw new SVGParseException("Invalid viewBox. width cannot be negative");
        }
        if (fNextFloat4 >= 0.0f) {
            return new SVG.Box(fNextFloat, fNextFloat2, fNextFloat3, fNextFloat4);
        }
        throw new SVGParseException("Invalid viewBox. height cannot be negative");
    }

    public static void processStyleProperty(SVG.Style style, String str, String str2) {
        if (str2.length() == 0 || str2.equals("inherit")) {
            return;
        }
        try {
            switch (AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGAttr.fromString(str).ordinal()]) {
                case 47:
                    SVG.SvgPaint paintSpecifier = parsePaintSpecifier(str2);
                    style.fill = paintSpecifier;
                    if (paintSpecifier != null) {
                        style.specifiedFlags |= 1;
                    }
                    break;
                case 48:
                    SVG.Style.FillRule fillRule = parseFillRule(str2);
                    style.fillRule = fillRule;
                    if (fillRule != null) {
                        style.specifiedFlags |= 2;
                    }
                    break;
                case 49:
                    Float opacity = parseOpacity(str2);
                    style.fillOpacity = opacity;
                    if (opacity != null) {
                        style.specifiedFlags |= 4;
                    }
                    break;
                case 50:
                    SVG.SvgPaint paintSpecifier2 = parsePaintSpecifier(str2);
                    style.stroke = paintSpecifier2;
                    if (paintSpecifier2 != null) {
                        style.specifiedFlags |= 8;
                    }
                    break;
                case 51:
                    Float opacity2 = parseOpacity(str2);
                    style.strokeOpacity = opacity2;
                    if (opacity2 != null) {
                        style.specifiedFlags |= 16;
                    }
                    break;
                case 52:
                    style.strokeWidth = parseLength(str2);
                    style.specifiedFlags |= 32;
                    break;
                case 53:
                    SVG.Style.LineCap strokeLineCap = parseStrokeLineCap(str2);
                    style.strokeLineCap = strokeLineCap;
                    if (strokeLineCap != null) {
                        style.specifiedFlags |= 64;
                    }
                    break;
                case 54:
                    SVG.Style.LineJoin strokeLineJoin = parseStrokeLineJoin(str2);
                    style.strokeLineJoin = strokeLineJoin;
                    if (strokeLineJoin != null) {
                        style.specifiedFlags |= 128;
                    }
                    break;
                case 55:
                    style.strokeMiterLimit = Float.valueOf(parseFloat(str2));
                    style.specifiedFlags |= 256;
                    break;
                case 56:
                    if (!"none".equals(str2)) {
                        SVG.Length[] strokeDashArray = parseStrokeDashArray(str2);
                        style.strokeDashArray = strokeDashArray;
                        if (strokeDashArray != null) {
                            style.specifiedFlags |= 512;
                        }
                    } else {
                        style.strokeDashArray = null;
                        style.specifiedFlags |= 512;
                    }
                    break;
                case 57:
                    style.strokeDashOffset = parseLength(str2);
                    style.specifiedFlags |= 1024;
                    break;
                case 58:
                    style.opacity = parseOpacity(str2);
                    style.specifiedFlags |= 2048;
                    break;
                case 59:
                    style.color = parseColour(str2);
                    style.specifiedFlags |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
                    break;
                case 60:
                    parseFont(style, str2);
                    break;
                case 61:
                    List<String> fontFamily = parseFontFamily(str2);
                    style.fontFamily = fontFamily;
                    if (fontFamily != null) {
                        style.specifiedFlags |= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                    }
                    break;
                case 62:
                    SVG.Length fontSize = parseFontSize(str2);
                    style.fontSize = fontSize;
                    if (fontSize != null) {
                        style.specifiedFlags |= 16384;
                    }
                    break;
                case 63:
                    Integer fontWeight = parseFontWeight(str2);
                    style.fontWeight = fontWeight;
                    if (fontWeight != null) {
                        style.specifiedFlags |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
                    }
                    break;
                case 64:
                    SVG.Style.FontStyle fontStyle = parseFontStyle(str2);
                    style.fontStyle = fontStyle;
                    if (fontStyle != null) {
                        style.specifiedFlags |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
                    }
                    break;
                case 65:
                    SVG.Style.TextDecoration textDecoration = parseTextDecoration(str2);
                    style.textDecoration = textDecoration;
                    if (textDecoration != null) {
                        style.specifiedFlags |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
                    }
                    break;
                case 66:
                    SVG.Style.TextDirection textDirection = parseTextDirection(str2);
                    style.direction = textDirection;
                    if (textDirection != null) {
                        style.specifiedFlags |= 68719476736L;
                    }
                    break;
                case 67:
                    SVG.Style.TextAnchor textAnchor = parseTextAnchor(str2);
                    style.textAnchor = textAnchor;
                    if (textAnchor != null) {
                        style.specifiedFlags |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                    }
                    break;
                case 68:
                    Boolean overflow = parseOverflow(str2);
                    style.overflow = overflow;
                    if (overflow != null) {
                        style.specifiedFlags |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
                    }
                    break;
                case 69:
                    String functionalIRI = parseFunctionalIRI(str2, str);
                    style.markerStart = functionalIRI;
                    style.markerMid = functionalIRI;
                    style.markerEnd = functionalIRI;
                    style.specifiedFlags |= 14680064;
                    break;
                case 70:
                    style.markerStart = parseFunctionalIRI(str2, str);
                    style.specifiedFlags |= 2097152;
                    break;
                case 71:
                    style.markerMid = parseFunctionalIRI(str2, str);
                    style.specifiedFlags |= 4194304;
                    break;
                case 72:
                    style.markerEnd = parseFunctionalIRI(str2, str);
                    style.specifiedFlags |= 8388608;
                    break;
                case 73:
                    if (str2.indexOf(124) < 0) {
                        if (VALID_DISPLAY_VALUES.contains(SmartPackageBuildingMatcherImpl.PIPE_DELIMITER + str2 + '|')) {
                            style.display = Boolean.valueOf(!str2.equals("none"));
                            style.specifiedFlags |= CxxInspectorPackagerConnection.MAX_QUEUE_SIZE;
                            break;
                        }
                    }
                    break;
                case 74:
                    if (str2.indexOf(124) < 0) {
                        if (VALID_VISIBILITY_VALUES.contains(SmartPackageBuildingMatcherImpl.PIPE_DELIMITER + str2 + '|')) {
                            style.visibility = Boolean.valueOf(str2.equals(ViewProps.VISIBLE));
                            style.specifiedFlags |= 33554432;
                            break;
                        }
                    }
                    break;
                case 75:
                    if (str2.equals(CURRENTCOLOR)) {
                        style.stopColor = SVG.CurrentColor.getInstance();
                    } else {
                        try {
                            style.stopColor = parseColour(str2);
                        } catch (SVGParseException e2) {
                            Log.w(TAG, e2.getMessage());
                            return;
                        }
                    }
                    style.specifiedFlags |= 67108864;
                    break;
                case 76:
                    style.stopOpacity = parseOpacity(str2);
                    style.specifiedFlags |= 134217728;
                    break;
                case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
                    SVG.CSSClipRect clip = parseClip(str2);
                    style.clip = clip;
                    if (clip != null) {
                        style.specifiedFlags |= 1048576;
                    }
                    break;
                case 78:
                    style.clipPath = parseFunctionalIRI(str2, str);
                    style.specifiedFlags |= 268435456;
                    break;
                case 79:
                    style.clipRule = parseFillRule(str2);
                    style.specifiedFlags |= 536870912;
                    break;
                case 80:
                    style.mask = parseFunctionalIRI(str2, str);
                    style.specifiedFlags |= Constants.GB;
                    break;
                case 81:
                    if (str2.equals(CURRENTCOLOR)) {
                        style.solidColor = SVG.CurrentColor.getInstance();
                    } else {
                        try {
                            style.solidColor = parseColour(str2);
                        } catch (SVGParseException e3) {
                            Log.w(TAG, e3.getMessage());
                            return;
                        }
                    }
                    style.specifiedFlags |= 2147483648L;
                    break;
                case 82:
                    style.solidOpacity = parseOpacity(str2);
                    style.specifiedFlags |= 4294967296L;
                    break;
                case 83:
                    if (str2.equals(CURRENTCOLOR)) {
                        style.viewportFill = SVG.CurrentColor.getInstance();
                    } else {
                        try {
                            style.viewportFill = parseColour(str2);
                        } catch (SVGParseException e4) {
                            Log.w(TAG, e4.getMessage());
                            return;
                        }
                    }
                    style.specifiedFlags |= 8589934592L;
                    break;
                case 84:
                    style.viewportFillOpacity = parseOpacity(str2);
                    style.specifiedFlags |= 17179869184L;
                    break;
                case 85:
                    SVG.Style.VectorEffect vectorEffect = parseVectorEffect(str2);
                    style.vectorEffect = vectorEffect;
                    if (vectorEffect != null) {
                        style.specifiedFlags |= 34359738368L;
                    }
                    break;
                case 86:
                    SVG.Style.RenderQuality renderQuality = parseRenderQuality(str2);
                    style.imageRendering = renderQuality;
                    if (renderQuality != null) {
                        style.specifiedFlags |= 137438953472L;
                    }
                    break;
            }
        } catch (SVGParseException unused) {
        }
    }

    public final void appendToTextContainer(String str) throws SVGParseException {
        SVG.SvgConditionalContainer svgConditionalContainer = (SVG.SvgConditionalContainer) this.currentElement;
        int size = svgConditionalContainer.children.size();
        SVG.SvgObject svgObject = size == 0 ? null : svgConditionalContainer.children.get(size - 1);
        if (svgObject instanceof SVG.TextSequence) {
            SVG.TextSequence textSequence = (SVG.TextSequence) svgObject;
            textSequence.text = G$$ExternalSyntheticOutline0.m(new StringBuilder(), textSequence.text, str);
        } else {
            SVG.SvgContainer svgContainer = this.currentElement;
            SVG.TextSequence textSequence2 = new SVG.TextSequence();
            textSequence2.text = str;
            svgContainer.addChild(textSequence2);
        }
    }

    public final void endElement(String str, String str2, String str3) throws SVGParseException {
        if (this.ignoring) {
            int i2 = this.ignoreDepth - 1;
            this.ignoreDepth = i2;
            if (i2 == 0) {
                this.ignoring = false;
                return;
            }
        }
        if (SVG_NAMESPACE.equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            int i3 = AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[SVGElem.fromString(str2).ordinal()];
            if (i3 != 1 && i3 != 2 && i3 != 4 && i3 != 5 && i3 != 13 && i3 != 14) {
                switch (i3) {
                    case 22:
                    case 23:
                        this.inMetadataElement = false;
                        if (this.metadataElementContents != null) {
                            SVGElem sVGElem = this.metadataTag;
                            if (sVGElem == SVGElem.title || sVGElem == SVGElem.desc) {
                                this.svgDocument.getClass();
                            }
                            this.metadataElementContents.setLength(0);
                        }
                        break;
                    case 30:
                        StringBuilder sb = this.styleElementContents;
                        if (sb != null) {
                            this.inStyleElement = false;
                            String string = sb.toString();
                            CSSParser cSSParser = new CSSParser(CSSParser.MediaType.screen, CSSParser.Source.Document);
                            SVG svg = this.svgDocument;
                            CSSParser.CSSTextScanner cSSTextScanner = new CSSParser.CSSTextScanner(string);
                            cSSTextScanner.skipWhitespace();
                            svg.cssRules.addAll(cSSParser.parseRuleset(cSSTextScanner));
                            this.styleElementContents.setLength(0);
                        }
                        break;
                }
                return;
            }
            this.currentElement = ((SVG.SvgObject) this.currentElement).parent;
        }
    }

    public final SVG parse(InputStream inputStream, boolean z2) throws SVGParseException {
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int i2 = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (i2 == 35615) {
                inputStream = new BufferedInputStream(new GZIPInputStream(inputStream));
            }
        } catch (IOException unused) {
        }
        try {
            inputStream.mark(4096);
            parseUsingXmlPullParser(inputStream, z2);
            return this.svgDocument;
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
                Log.e(TAG, "Exception thrown closing input stream");
            }
        }
    }

    public final void parseUsingSAX(InputStream inputStream) throws SVGParseException {
        try {
            SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            XMLReader xMLReader = sAXParserFactoryNewInstance.newSAXParser().getXMLReader();
            SAXHandler sAXHandler = new SAXHandler();
            xMLReader.setContentHandler(sAXHandler);
            xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", sAXHandler);
            xMLReader.parse(new InputSource(inputStream));
        } catch (IOException e2) {
            throw new SVGParseException("Stream error", e2);
        } catch (ParserConfigurationException e3) {
            throw new SVGParseException("XML parser problem", e3);
        } catch (SAXException e4) {
            throw new SVGParseException("SVG parse error", e4);
        }
    }

    public final void parseUsingXmlPullParser(InputStream inputStream, boolean z2) throws SVGParseException {
        try {
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                XPPAttributesWrapper xPPAttributesWrapper = new XPPAttributesWrapper();
                xPPAttributesWrapper.parser = xmlPullParserNewPullParser;
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", false);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                xmlPullParserNewPullParser.setInput(inputStream, null);
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.nextToken()) {
                    if (eventType == 0) {
                        this.svgDocument = new SVG();
                    } else if (eventType == 8) {
                        xmlPullParserNewPullParser.getText();
                        TextScanner textScanner = new TextScanner(xmlPullParserNewPullParser.getText());
                        handleProcessingInstruction(textScanner.nextToken(), parseProcessingInstructionAttributes(textScanner));
                    } else if (eventType == 10) {
                        if (z2 && this.svgDocument.rootElement == null && xmlPullParserNewPullParser.getText().contains("<!ENTITY ")) {
                            try {
                                inputStream.reset();
                                parseUsingSAX(inputStream);
                                return;
                            } catch (IOException unused) {
                                Log.w(TAG, "Detected internal entity definitions, but could not parse them.");
                                return;
                            }
                        }
                    } else if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name = xmlPullParserNewPullParser.getPrefix() + AbstractJsonLexerKt.COLON + name;
                        }
                        startElement(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name, xPPAttributesWrapper);
                    } else if (eventType == 3) {
                        String name2 = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name2 = xmlPullParserNewPullParser.getPrefix() + AbstractJsonLexerKt.COLON + name2;
                        }
                        endElement(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name2);
                    } else if (eventType == 4) {
                        int[] iArr = new int[2];
                        text(iArr[0], xmlPullParserNewPullParser.getTextCharacters(iArr), iArr[1]);
                    } else if (eventType == 5) {
                        text(xmlPullParserNewPullParser.getText());
                    }
                }
            } catch (XmlPullParserException e2) {
                throw new SVGParseException("XML parser problem", e2);
            }
        } catch (IOException e3) {
            throw new SVGParseException("Stream error", e3);
        }
    }

    public final void startElement(String str, String str2, String str3, Attributes attributes) throws SVGParseException {
        boolean z2;
        if (this.ignoring) {
            this.ignoreDepth++;
            return;
        }
        if (SVG_NAMESPACE.equals(str) || "".equals(str)) {
            SVGElem sVGElemFromString = SVGElem.fromString(str2.length() > 0 ? str2 : str3);
            switch (AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGElem[sVGElemFromString.ordinal()]) {
                case 1:
                    SVG.Svg svg = new SVG.Svg();
                    svg.document = this.svgDocument;
                    svg.parent = this.currentElement;
                    parseAttributesCore(svg, attributes);
                    parseAttributesStyle(svg, attributes);
                    parseAttributesConditional(svg, attributes);
                    parseAttributesViewBox(svg, attributes);
                    for (int i2 = 0; i2 < attributes.getLength(); i2++) {
                        String strTrim = attributes.getValue(i2).trim();
                        int i3 = AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i2)];
                        if (i3 == 1) {
                            svg.f3179x = parseLength(strTrim);
                        } else if (i3 == 2) {
                            svg.f3180y = parseLength(strTrim);
                        } else if (i3 == 3) {
                            SVG.Length length = parseLength(strTrim);
                            svg.width = length;
                            if (length.isNegative()) {
                                throw new SVGParseException("Invalid <svg> element. width cannot be negative");
                            }
                        } else if (i3 != 4) {
                            continue;
                        } else {
                            SVG.Length length2 = parseLength(strTrim);
                            svg.height = length2;
                            if (length2.isNegative()) {
                                throw new SVGParseException("Invalid <svg> element. height cannot be negative");
                            }
                        }
                    }
                    SVG.SvgContainer svgContainer = this.currentElement;
                    if (svgContainer == null) {
                        this.svgDocument.rootElement = svg;
                    } else {
                        svgContainer.addChild(svg);
                    }
                    this.currentElement = svg;
                    return;
                case 2:
                case 3:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.Group group = new SVG.Group();
                    group.document = this.svgDocument;
                    group.parent = this.currentElement;
                    parseAttributesCore(group, attributes);
                    parseAttributesStyle(group, attributes);
                    parseAttributesTransform(group, attributes);
                    parseAttributesConditional(group, attributes);
                    this.currentElement.addChild(group);
                    this.currentElement = group;
                    return;
                case 4:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.Defs defs = new SVG.Defs();
                    defs.document = this.svgDocument;
                    defs.parent = this.currentElement;
                    parseAttributesCore(defs, attributes);
                    parseAttributesStyle(defs, attributes);
                    parseAttributesTransform(defs, attributes);
                    this.currentElement.addChild(defs);
                    this.currentElement = defs;
                    return;
                case 5:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.Use use = new SVG.Use();
                    use.document = this.svgDocument;
                    use.parent = this.currentElement;
                    parseAttributesCore(use, attributes);
                    parseAttributesStyle(use, attributes);
                    parseAttributesTransform(use, attributes);
                    parseAttributesConditional(use, attributes);
                    for (int i4 = 0; i4 < attributes.getLength(); i4++) {
                        String strTrim2 = attributes.getValue(i4).trim();
                        int i5 = AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i4)];
                        if (i5 == 1) {
                            use.f3184x = parseLength(strTrim2);
                        } else if (i5 == 2) {
                            use.f3185y = parseLength(strTrim2);
                        } else if (i5 == 3) {
                            SVG.Length length3 = parseLength(strTrim2);
                            use.width = length3;
                            if (length3.isNegative()) {
                                throw new SVGParseException("Invalid <use> element. width cannot be negative");
                            }
                        } else if (i5 == 4) {
                            SVG.Length length4 = parseLength(strTrim2);
                            use.height = length4;
                            if (length4.isNegative()) {
                                throw new SVGParseException("Invalid <use> element. height cannot be negative");
                            }
                        } else if (i5 == 6 && ("".equals(attributes.getURI(i4)) || XLINK_NAMESPACE.equals(attributes.getURI(i4)))) {
                            use.href = strTrim2;
                        }
                    }
                    this.currentElement.addChild(use);
                    this.currentElement = use;
                    return;
                case 6:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.Path path = new SVG.Path();
                    path.document = this.svgDocument;
                    path.parent = this.currentElement;
                    parseAttributesCore(path, attributes);
                    parseAttributesStyle(path, attributes);
                    parseAttributesTransform(path, attributes);
                    parseAttributesConditional(path, attributes);
                    for (int i6 = 0; i6 < attributes.getLength(); i6++) {
                        String strTrim3 = attributes.getValue(i6).trim();
                        int i7 = AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i6)];
                        if (i7 == 8) {
                            path.f3174d = parsePath(strTrim3);
                        } else if (i7 == 9 && parseFloat(strTrim3) < 0.0f) {
                            throw new SVGParseException("Invalid <path> element. pathLength cannot be negative");
                        }
                    }
                    this.currentElement.addChild(path);
                    return;
                case 7:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.Rect rect = new SVG.Rect();
                    rect.document = this.svgDocument;
                    rect.parent = this.currentElement;
                    parseAttributesCore(rect, attributes);
                    parseAttributesStyle(rect, attributes);
                    parseAttributesTransform(rect, attributes);
                    parseAttributesConditional(rect, attributes);
                    for (int i8 = 0; i8 < attributes.getLength(); i8++) {
                        String strTrim4 = attributes.getValue(i8).trim();
                        int i9 = AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i8)];
                        if (i9 == 1) {
                            rect.f3177x = parseLength(strTrim4);
                        } else if (i9 == 2) {
                            rect.f3178y = parseLength(strTrim4);
                        } else if (i9 == 3) {
                            SVG.Length length5 = parseLength(strTrim4);
                            rect.width = length5;
                            if (length5.isNegative()) {
                                throw new SVGParseException("Invalid <rect> element. width cannot be negative");
                            }
                        } else if (i9 == 4) {
                            SVG.Length length6 = parseLength(strTrim4);
                            rect.height = length6;
                            if (length6.isNegative()) {
                                throw new SVGParseException("Invalid <rect> element. height cannot be negative");
                            }
                        } else if (i9 == 10) {
                            SVG.Length length7 = parseLength(strTrim4);
                            rect.rx = length7;
                            if (length7.isNegative()) {
                                throw new SVGParseException("Invalid <rect> element. rx cannot be negative");
                            }
                        } else if (i9 != 11) {
                            continue;
                        } else {
                            SVG.Length length8 = parseLength(strTrim4);
                            rect.ry = length8;
                            if (length8.isNegative()) {
                                throw new SVGParseException("Invalid <rect> element. ry cannot be negative");
                            }
                        }
                    }
                    this.currentElement.addChild(rect);
                    return;
                case 8:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.Circle circle = new SVG.Circle();
                    circle.document = this.svgDocument;
                    circle.parent = this.currentElement;
                    parseAttributesCore(circle, attributes);
                    parseAttributesStyle(circle, attributes);
                    parseAttributesTransform(circle, attributes);
                    parseAttributesConditional(circle, attributes);
                    for (int i10 = 0; i10 < attributes.getLength(); i10++) {
                        String strTrim5 = attributes.getValue(i10).trim();
                        switch (AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i10)]) {
                            case 12:
                                circle.cx = parseLength(strTrim5);
                                break;
                            case 13:
                                circle.cy = parseLength(strTrim5);
                                break;
                            case 14:
                                SVG.Length length9 = parseLength(strTrim5);
                                circle.f3171r = length9;
                                if (length9.isNegative()) {
                                    throw new SVGParseException("Invalid <circle> element. r cannot be negative");
                                }
                                break;
                                break;
                        }
                    }
                    this.currentElement.addChild(circle);
                    return;
                case 9:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.Ellipse ellipse = new SVG.Ellipse();
                    ellipse.document = this.svgDocument;
                    ellipse.parent = this.currentElement;
                    parseAttributesCore(ellipse, attributes);
                    parseAttributesStyle(ellipse, attributes);
                    parseAttributesTransform(ellipse, attributes);
                    parseAttributesConditional(ellipse, attributes);
                    for (int i11 = 0; i11 < attributes.getLength(); i11++) {
                        String strTrim6 = attributes.getValue(i11).trim();
                        switch (AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i11)]) {
                            case 10:
                                SVG.Length length10 = parseLength(strTrim6);
                                ellipse.rx = length10;
                                if (length10.isNegative()) {
                                    throw new SVGParseException("Invalid <ellipse> element. rx cannot be negative");
                                }
                                break;
                                break;
                            case 11:
                                SVG.Length length11 = parseLength(strTrim6);
                                ellipse.ry = length11;
                                if (length11.isNegative()) {
                                    throw new SVGParseException("Invalid <ellipse> element. ry cannot be negative");
                                }
                                break;
                                break;
                            case 12:
                                ellipse.cx = parseLength(strTrim6);
                                break;
                            case 13:
                                ellipse.cy = parseLength(strTrim6);
                                break;
                        }
                    }
                    this.currentElement.addChild(ellipse);
                    return;
                case 10:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.Line line = new SVG.Line();
                    line.document = this.svgDocument;
                    line.parent = this.currentElement;
                    parseAttributesCore(line, attributes);
                    parseAttributesStyle(line, attributes);
                    parseAttributesTransform(line, attributes);
                    parseAttributesConditional(line, attributes);
                    for (int i12 = 0; i12 < attributes.getLength(); i12++) {
                        String strTrim7 = attributes.getValue(i12).trim();
                        switch (AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i12)]) {
                            case 15:
                                line.x1 = parseLength(strTrim7);
                                break;
                            case 16:
                                line.y1 = parseLength(strTrim7);
                                break;
                            case 17:
                                line.x2 = parseLength(strTrim7);
                                break;
                            case 18:
                                line.y2 = parseLength(strTrim7);
                                break;
                        }
                    }
                    this.currentElement.addChild(line);
                    return;
                case 11:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.PolyLine polyLine = new SVG.PolyLine();
                    polyLine.document = this.svgDocument;
                    polyLine.parent = this.currentElement;
                    parseAttributesCore(polyLine, attributes);
                    parseAttributesStyle(polyLine, attributes);
                    parseAttributesTransform(polyLine, attributes);
                    parseAttributesConditional(polyLine, attributes);
                    parseAttributesPolyLine(polyLine, attributes, "polyline");
                    this.currentElement.addChild(polyLine);
                    return;
                case 12:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.Polygon polygon = new SVG.Polygon();
                    polygon.document = this.svgDocument;
                    polygon.parent = this.currentElement;
                    parseAttributesCore(polygon, attributes);
                    parseAttributesStyle(polygon, attributes);
                    parseAttributesTransform(polygon, attributes);
                    parseAttributesConditional(polygon, attributes);
                    parseAttributesPolyLine(polygon, attributes, "polygon");
                    this.currentElement.addChild(polygon);
                    return;
                case 13:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.Text text = new SVG.Text();
                    text.document = this.svgDocument;
                    text.parent = this.currentElement;
                    parseAttributesCore(text, attributes);
                    parseAttributesStyle(text, attributes);
                    parseAttributesTransform(text, attributes);
                    parseAttributesConditional(text, attributes);
                    parseAttributesTextPosition(text, attributes);
                    this.currentElement.addChild(text);
                    this.currentElement = text;
                    return;
                case 14:
                    SVG.SvgContainer svgContainer2 = this.currentElement;
                    if (svgContainer2 == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    if (!(svgContainer2 instanceof SVG.TextContainer)) {
                        throw new SVGParseException("Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements.");
                    }
                    SVG.TSpan tSpan = new SVG.TSpan();
                    tSpan.document = this.svgDocument;
                    tSpan.parent = this.currentElement;
                    parseAttributesCore(tSpan, attributes);
                    parseAttributesStyle(tSpan, attributes);
                    parseAttributesConditional(tSpan, attributes);
                    parseAttributesTextPosition(tSpan, attributes);
                    this.currentElement.addChild(tSpan);
                    this.currentElement = tSpan;
                    SVG.SvgContainer svgContainer3 = tSpan.parent;
                    if (svgContainer3 instanceof SVG.TextRoot) {
                        tSpan.textRoot = (SVG.TextRoot) svgContainer3;
                        return;
                    } else {
                        tSpan.textRoot = ((SVG.TextChild) svgContainer3).getTextRoot();
                        return;
                    }
                case 15:
                    SVG.SvgContainer svgContainer4 = this.currentElement;
                    if (svgContainer4 == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    if (!(svgContainer4 instanceof SVG.TextContainer)) {
                        throw new SVGParseException("Invalid document. <tref> elements are only valid inside <text> or <tspan> elements.");
                    }
                    SVG.TRef tRef = new SVG.TRef();
                    tRef.document = this.svgDocument;
                    tRef.parent = this.currentElement;
                    parseAttributesCore(tRef, attributes);
                    parseAttributesStyle(tRef, attributes);
                    parseAttributesConditional(tRef, attributes);
                    for (int i13 = 0; i13 < attributes.getLength(); i13++) {
                        String strTrim8 = attributes.getValue(i13).trim();
                        if (AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i13)] == 6 && ("".equals(attributes.getURI(i13)) || XLINK_NAMESPACE.equals(attributes.getURI(i13)))) {
                            tRef.href = strTrim8;
                        }
                    }
                    this.currentElement.addChild(tRef);
                    SVG.SvgContainer svgContainer5 = tRef.parent;
                    if (svgContainer5 instanceof SVG.TextRoot) {
                        tRef.textRoot = (SVG.TextRoot) svgContainer5;
                        return;
                    } else {
                        tRef.textRoot = ((SVG.TextChild) svgContainer5).getTextRoot();
                        return;
                    }
                case 16:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.Switch r1 = new SVG.Switch();
                    r1.document = this.svgDocument;
                    r1.parent = this.currentElement;
                    parseAttributesCore(r1, attributes);
                    parseAttributesStyle(r1, attributes);
                    parseAttributesTransform(r1, attributes);
                    parseAttributesConditional(r1, attributes);
                    this.currentElement.addChild(r1);
                    this.currentElement = r1;
                    return;
                case 17:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.Symbol symbol = new SVG.Symbol();
                    symbol.document = this.svgDocument;
                    symbol.parent = this.currentElement;
                    parseAttributesCore(symbol, attributes);
                    parseAttributesStyle(symbol, attributes);
                    parseAttributesConditional(symbol, attributes);
                    parseAttributesViewBox(symbol, attributes);
                    this.currentElement.addChild(symbol);
                    this.currentElement = symbol;
                    return;
                case 18:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.Marker marker = new SVG.Marker();
                    marker.document = this.svgDocument;
                    marker.parent = this.currentElement;
                    parseAttributesCore(marker, attributes);
                    parseAttributesStyle(marker, attributes);
                    parseAttributesConditional(marker, attributes);
                    parseAttributesViewBox(marker, attributes);
                    for (int i14 = 0; i14 < attributes.getLength(); i14++) {
                        String strTrim9 = attributes.getValue(i14).trim();
                        switch (AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i14)]) {
                            case 26:
                                marker.refX = parseLength(strTrim9);
                                continue;
                                break;
                            case 27:
                                marker.refY = parseLength(strTrim9);
                                continue;
                                break;
                            case 28:
                                SVG.Length length12 = parseLength(strTrim9);
                                marker.markerWidth = length12;
                                if (length12.isNegative()) {
                                    throw new SVGParseException("Invalid <marker> element. markerWidth cannot be negative");
                                }
                                continue;
                                break;
                                break;
                            case 29:
                                SVG.Length length13 = parseLength(strTrim9);
                                marker.markerHeight = length13;
                                if (length13.isNegative()) {
                                    throw new SVGParseException("Invalid <marker> element. markerHeight cannot be negative");
                                }
                                continue;
                                break;
                                break;
                            case 30:
                                if ("strokeWidth".equals(strTrim9)) {
                                    marker.markerUnitsAreUser = false;
                                    continue;
                                } else {
                                    if (!"userSpaceOnUse".equals(strTrim9)) {
                                        throw new SVGParseException("Invalid value for attribute markerUnits");
                                    }
                                    marker.markerUnitsAreUser = true;
                                }
                                break;
                            case 31:
                                if ("auto".equals(strTrim9)) {
                                    marker.orient = Float.valueOf(Float.NaN);
                                } else {
                                    marker.orient = Float.valueOf(parseFloat(strTrim9));
                                }
                                break;
                        }
                    }
                    this.currentElement.addChild(marker);
                    this.currentElement = marker;
                    return;
                case 19:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.SvgLinearGradient svgLinearGradient = new SVG.SvgLinearGradient();
                    svgLinearGradient.document = this.svgDocument;
                    svgLinearGradient.parent = this.currentElement;
                    parseAttributesCore(svgLinearGradient, attributes);
                    parseAttributesStyle(svgLinearGradient, attributes);
                    parseAttributesGradient(svgLinearGradient, attributes);
                    for (int i15 = 0; i15 < attributes.getLength(); i15++) {
                        String strTrim10 = attributes.getValue(i15).trim();
                        switch (AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i15)]) {
                            case 15:
                                svgLinearGradient.x1 = parseLength(strTrim10);
                                break;
                            case 16:
                                svgLinearGradient.y1 = parseLength(strTrim10);
                                break;
                            case 17:
                                svgLinearGradient.x2 = parseLength(strTrim10);
                                break;
                            case 18:
                                svgLinearGradient.y2 = parseLength(strTrim10);
                                break;
                        }
                    }
                    this.currentElement.addChild(svgLinearGradient);
                    this.currentElement = svgLinearGradient;
                    return;
                case 20:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.SvgRadialGradient svgRadialGradient = new SVG.SvgRadialGradient();
                    svgRadialGradient.document = this.svgDocument;
                    svgRadialGradient.parent = this.currentElement;
                    parseAttributesCore(svgRadialGradient, attributes);
                    parseAttributesStyle(svgRadialGradient, attributes);
                    parseAttributesGradient(svgRadialGradient, attributes);
                    for (int i16 = 0; i16 < attributes.getLength(); i16++) {
                        String strTrim11 = attributes.getValue(i16).trim();
                        int i17 = AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i16)];
                        if (i17 == 35) {
                            svgRadialGradient.fx = parseLength(strTrim11);
                        } else if (i17 != 36) {
                            switch (i17) {
                                case 12:
                                    svgRadialGradient.cx = parseLength(strTrim11);
                                    break;
                                case 13:
                                    svgRadialGradient.cy = parseLength(strTrim11);
                                    break;
                                case 14:
                                    SVG.Length length14 = parseLength(strTrim11);
                                    svgRadialGradient.f3181r = length14;
                                    if (length14.isNegative()) {
                                        throw new SVGParseException("Invalid <radialGradient> element. r cannot be negative");
                                    }
                                    break;
                                    break;
                            }
                        } else {
                            svgRadialGradient.fy = parseLength(strTrim11);
                        }
                    }
                    this.currentElement.addChild(svgRadialGradient);
                    this.currentElement = svgRadialGradient;
                    return;
                case 21:
                    SVG.SvgContainer svgContainer6 = this.currentElement;
                    if (svgContainer6 == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    if (!(svgContainer6 instanceof SVG.GradientElement)) {
                        throw new SVGParseException("Invalid document. <stop> elements are only valid inside <linearGradient> or <radialGradient> elements.");
                    }
                    SVG.Stop stop = new SVG.Stop();
                    stop.document = this.svgDocument;
                    stop.parent = this.currentElement;
                    parseAttributesCore(stop, attributes);
                    parseAttributesStyle(stop, attributes);
                    for (int i18 = 0; i18 < attributes.getLength(); i18++) {
                        String strTrim12 = attributes.getValue(i18).trim();
                        if (AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i18)] == 37) {
                            if (strTrim12.length() == 0) {
                                throw new SVGParseException("Invalid offset value in <stop> (empty string)");
                            }
                            int length15 = strTrim12.length();
                            if (MetricSchema$$ExternalSyntheticOutline1.m(1, strTrim12) == '%') {
                                length15--;
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            try {
                                float f2 = parseFloat(strTrim12, 0, length15);
                                float f3 = 100.0f;
                                if (z2) {
                                    f2 /= 100.0f;
                                }
                                if (f2 < 0.0f) {
                                    f3 = 0.0f;
                                } else if (f2 <= 100.0f) {
                                    f3 = f2;
                                }
                                stop.offset = Float.valueOf(f3);
                            } catch (NumberFormatException e2) {
                                throw new SVGParseException("Invalid offset value in <stop>: ".concat(strTrim12), e2);
                            }
                        }
                    }
                    this.currentElement.addChild(stop);
                    this.currentElement = stop;
                    return;
                case 22:
                case 23:
                    this.inMetadataElement = true;
                    this.metadataTag = sVGElemFromString;
                    return;
                case 24:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.ClipPath clipPath = new SVG.ClipPath();
                    clipPath.document = this.svgDocument;
                    clipPath.parent = this.currentElement;
                    parseAttributesCore(clipPath, attributes);
                    parseAttributesStyle(clipPath, attributes);
                    parseAttributesTransform(clipPath, attributes);
                    parseAttributesConditional(clipPath, attributes);
                    for (int i19 = 0; i19 < attributes.getLength(); i19++) {
                        String strTrim13 = attributes.getValue(i19).trim();
                        if (AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i19)] == 38) {
                            if ("objectBoundingBox".equals(strTrim13)) {
                                clipPath.clipPathUnitsAreUser = Boolean.FALSE;
                            } else {
                                if (!"userSpaceOnUse".equals(strTrim13)) {
                                    throw new SVGParseException("Invalid value for attribute clipPathUnits");
                                }
                                clipPath.clipPathUnitsAreUser = Boolean.TRUE;
                            }
                        }
                    }
                    this.currentElement.addChild(clipPath);
                    this.currentElement = clipPath;
                    return;
                case 25:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.TextPath textPath = new SVG.TextPath();
                    textPath.document = this.svgDocument;
                    textPath.parent = this.currentElement;
                    parseAttributesCore(textPath, attributes);
                    parseAttributesStyle(textPath, attributes);
                    parseAttributesConditional(textPath, attributes);
                    for (int i20 = 0; i20 < attributes.getLength(); i20++) {
                        String strTrim14 = attributes.getValue(i20).trim();
                        int i21 = AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i20)];
                        if (i21 != 6) {
                            if (i21 == 39) {
                                textPath.startOffset = parseLength(strTrim14);
                            }
                        } else if ("".equals(attributes.getURI(i20)) || XLINK_NAMESPACE.equals(attributes.getURI(i20))) {
                            textPath.href = strTrim14;
                        }
                    }
                    this.currentElement.addChild(textPath);
                    this.currentElement = textPath;
                    SVG.SvgContainer svgContainer7 = textPath.parent;
                    if (svgContainer7 instanceof SVG.TextRoot) {
                        textPath.textRoot = (SVG.TextRoot) svgContainer7;
                        return;
                    } else {
                        textPath.textRoot = ((SVG.TextChild) svgContainer7).getTextRoot();
                        return;
                    }
                case 26:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.Pattern pattern = new SVG.Pattern();
                    pattern.document = this.svgDocument;
                    pattern.parent = this.currentElement;
                    parseAttributesCore(pattern, attributes);
                    parseAttributesStyle(pattern, attributes);
                    parseAttributesConditional(pattern, attributes);
                    parseAttributesViewBox(pattern, attributes);
                    for (int i22 = 0; i22 < attributes.getLength(); i22++) {
                        String strTrim15 = attributes.getValue(i22).trim();
                        int i23 = AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i22)];
                        if (i23 == 1) {
                            pattern.f3175x = parseLength(strTrim15);
                        } else if (i23 == 2) {
                            pattern.f3176y = parseLength(strTrim15);
                        } else if (i23 == 3) {
                            SVG.Length length16 = parseLength(strTrim15);
                            pattern.width = length16;
                            if (length16.isNegative()) {
                                throw new SVGParseException("Invalid <pattern> element. width cannot be negative");
                            }
                        } else if (i23 == 4) {
                            SVG.Length length17 = parseLength(strTrim15);
                            pattern.height = length17;
                            if (length17.isNegative()) {
                                throw new SVGParseException("Invalid <pattern> element. height cannot be negative");
                            }
                        } else if (i23 != 6) {
                            switch (i23) {
                                case 40:
                                    if (!"objectBoundingBox".equals(strTrim15)) {
                                        if (!"userSpaceOnUse".equals(strTrim15)) {
                                            throw new SVGParseException("Invalid value for attribute patternUnits");
                                        }
                                        pattern.patternUnitsAreUser = Boolean.TRUE;
                                    } else {
                                        pattern.patternUnitsAreUser = Boolean.FALSE;
                                    }
                                    break;
                                case 41:
                                    if (!"objectBoundingBox".equals(strTrim15)) {
                                        if (!"userSpaceOnUse".equals(strTrim15)) {
                                            throw new SVGParseException("Invalid value for attribute patternContentUnits");
                                        }
                                        pattern.patternContentUnitsAreUser = Boolean.TRUE;
                                    } else {
                                        pattern.patternContentUnitsAreUser = Boolean.FALSE;
                                    }
                                    break;
                                case 42:
                                    pattern.patternTransform = parseTransformList(strTrim15);
                                    break;
                            }
                        } else if ("".equals(attributes.getURI(i22)) || XLINK_NAMESPACE.equals(attributes.getURI(i22))) {
                            pattern.href = strTrim15;
                        }
                    }
                    this.currentElement.addChild(pattern);
                    this.currentElement = pattern;
                    return;
                case 27:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.Image image = new SVG.Image();
                    image.document = this.svgDocument;
                    image.parent = this.currentElement;
                    parseAttributesCore(image, attributes);
                    parseAttributesStyle(image, attributes);
                    parseAttributesTransform(image, attributes);
                    parseAttributesConditional(image, attributes);
                    for (int i24 = 0; i24 < attributes.getLength(); i24++) {
                        String strTrim16 = attributes.getValue(i24).trim();
                        int i25 = AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i24)];
                        if (i25 == 1) {
                            image.f3172x = parseLength(strTrim16);
                        } else if (i25 == 2) {
                            image.f3173y = parseLength(strTrim16);
                        } else if (i25 == 3) {
                            SVG.Length length18 = parseLength(strTrim16);
                            image.width = length18;
                            if (length18.isNegative()) {
                                throw new SVGParseException("Invalid <use> element. width cannot be negative");
                            }
                        } else if (i25 == 4) {
                            SVG.Length length19 = parseLength(strTrim16);
                            image.height = length19;
                            if (length19.isNegative()) {
                                throw new SVGParseException("Invalid <use> element. height cannot be negative");
                            }
                        } else if (i25 != 6) {
                            if (i25 == 7) {
                                parsePreserveAspectRatio(image, strTrim16);
                            }
                        } else if ("".equals(attributes.getURI(i24)) || XLINK_NAMESPACE.equals(attributes.getURI(i24))) {
                            image.href = strTrim16;
                        }
                    }
                    this.currentElement.addChild(image);
                    this.currentElement = image;
                    return;
                case 28:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.View view = new SVG.View();
                    view.document = this.svgDocument;
                    view.parent = this.currentElement;
                    parseAttributesCore(view, attributes);
                    parseAttributesConditional(view, attributes);
                    parseAttributesViewBox(view, attributes);
                    this.currentElement.addChild(view);
                    this.currentElement = view;
                    return;
                case 29:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.Mask mask = new SVG.Mask();
                    mask.document = this.svgDocument;
                    mask.parent = this.currentElement;
                    parseAttributesCore(mask, attributes);
                    parseAttributesStyle(mask, attributes);
                    parseAttributesConditional(mask, attributes);
                    for (int i26 = 0; i26 < attributes.getLength(); i26++) {
                        String strTrim17 = attributes.getValue(i26).trim();
                        int i27 = AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i26)];
                        if (i27 == 1) {
                            parseLength(strTrim17);
                        } else if (i27 == 2) {
                            parseLength(strTrim17);
                        } else if (i27 == 3) {
                            SVG.Length length20 = parseLength(strTrim17);
                            mask.width = length20;
                            if (length20.isNegative()) {
                                throw new SVGParseException("Invalid <mask> element. width cannot be negative");
                            }
                        } else if (i27 == 4) {
                            SVG.Length length21 = parseLength(strTrim17);
                            mask.height = length21;
                            if (length21.isNegative()) {
                                throw new SVGParseException("Invalid <mask> element. height cannot be negative");
                            }
                        } else if (i27 != 43) {
                            if (i27 != 44) {
                                continue;
                            } else if ("objectBoundingBox".equals(strTrim17)) {
                                mask.maskContentUnitsAreUser = Boolean.FALSE;
                            } else {
                                if (!"userSpaceOnUse".equals(strTrim17)) {
                                    throw new SVGParseException("Invalid value for attribute maskContentUnits");
                                }
                                mask.maskContentUnitsAreUser = Boolean.TRUE;
                            }
                        } else if ("objectBoundingBox".equals(strTrim17)) {
                            mask.maskUnitsAreUser = Boolean.FALSE;
                        } else {
                            if (!"userSpaceOnUse".equals(strTrim17)) {
                                throw new SVGParseException("Invalid value for attribute maskUnits");
                            }
                            mask.maskUnitsAreUser = Boolean.TRUE;
                        }
                    }
                    this.currentElement.addChild(mask);
                    this.currentElement = mask;
                    return;
                case 30:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    String str4 = "all";
                    boolean zEquals = true;
                    for (int i28 = 0; i28 < attributes.getLength(); i28++) {
                        String strTrim18 = attributes.getValue(i28).trim();
                        int i29 = AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVGParser$SVGAttr[SVGParser$$ExternalSyntheticOutline0.m(attributes, i28)];
                        if (i29 == 88) {
                            zEquals = strTrim18.equals("text/css");
                        } else if (i29 == 89) {
                            str4 = strTrim18;
                        }
                    }
                    if (zEquals && CSSParser.mediaMatches(str4, CSSParser.MediaType.screen)) {
                        this.inStyleElement = true;
                        return;
                    } else {
                        this.ignoring = true;
                        this.ignoreDepth = 1;
                        return;
                    }
                case 31:
                    if (this.currentElement == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    SVG.SolidColor solidColor = new SVG.SolidColor();
                    solidColor.document = this.svgDocument;
                    solidColor.parent = this.currentElement;
                    parseAttributesCore(solidColor, attributes);
                    parseAttributesStyle(solidColor, attributes);
                    this.currentElement.addChild(solidColor);
                    this.currentElement = solidColor;
                    return;
                default:
                    this.ignoring = true;
                    this.ignoreDepth = 1;
                    return;
            }
        }
    }

    public final void text(int i2, char[] cArr, int i3) throws SVGParseException {
        if (this.ignoring) {
            return;
        }
        if (this.inMetadataElement) {
            if (this.metadataElementContents == null) {
                this.metadataElementContents = new StringBuilder(i3);
            }
            this.metadataElementContents.append(cArr, i2, i3);
        } else if (this.inStyleElement) {
            if (this.styleElementContents == null) {
                this.styleElementContents = new StringBuilder(i3);
            }
            this.styleElementContents.append(cArr, i2, i3);
        } else if (this.currentElement instanceof SVG.TextContainer) {
            appendToTextContainer(new String(cArr, i2, i3));
        }
    }

    public final void text(String str) throws SVGParseException {
        if (this.ignoring) {
            return;
        }
        if (this.inMetadataElement) {
            if (this.metadataElementContents == null) {
                this.metadataElementContents = new StringBuilder(str.length());
            }
            this.metadataElementContents.append(str);
        } else if (this.inStyleElement) {
            if (this.styleElementContents == null) {
                this.styleElementContents = new StringBuilder(str.length());
            }
            this.styleElementContents.append(str);
        } else if (this.currentElement instanceof SVG.TextContainer) {
            appendToTextContainer(str);
        }
    }
}

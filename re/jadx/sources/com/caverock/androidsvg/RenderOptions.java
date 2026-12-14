package com.caverock.androidsvg;

/* JADX INFO: loaded from: classes27.dex */
public class RenderOptions {
    public CSSParser.Ruleset css = null;
    public SVG.Box viewPort = null;

    public static RenderOptions create() {
        return new RenderOptions();
    }

    public final void css(String str) {
        CSSParser cSSParser = new CSSParser(CSSParser.MediaType.screen, CSSParser.Source.RenderOptions);
        CSSParser.CSSTextScanner cSSTextScanner = new CSSParser.CSSTextScanner(str);
        cSSTextScanner.skipWhitespace();
        this.css = cSSParser.parseRuleset(cSSTextScanner);
    }
}

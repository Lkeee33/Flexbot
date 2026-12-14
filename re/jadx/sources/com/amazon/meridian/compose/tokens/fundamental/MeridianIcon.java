package com.amazon.meridian.compose.tokens.fundamental;

import androidx.annotation.DrawableRes;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.meridian.compose.tokens.R;
import com.facebook.common.util.UriUtil;
import kotlin.Metadata;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'AlertFilled' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: MeridianIcon.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0003\b¸\u0001\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002¼\u0001B\u0019\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bkj\u0002\blj\u0002\bmj\u0002\bnj\u0002\boj\u0002\bpj\u0002\bqj\u0002\brj\u0002\bsj\u0002\btj\u0002\buj\u0002\bvj\u0002\bwj\u0002\bxj\u0002\byj\u0002\bzj\u0002\b{j\u0002\b|j\u0002\b}j\u0002\b~j\u0002\b\u007fj\u0003\b\u0080\u0001j\u0003\b\u0081\u0001j\u0003\b\u0082\u0001j\u0003\b\u0083\u0001j\u0003\b\u0084\u0001j\u0003\b\u0085\u0001j\u0003\b\u0086\u0001j\u0003\b\u0087\u0001j\u0003\b\u0088\u0001j\u0003\b\u0089\u0001j\u0003\b\u008a\u0001j\u0003\b\u008b\u0001j\u0003\b\u008c\u0001j\u0003\b\u008d\u0001j\u0003\b\u008e\u0001j\u0003\b\u008f\u0001j\u0003\b\u0090\u0001j\u0003\b\u0091\u0001j\u0003\b\u0092\u0001j\u0003\b\u0093\u0001j\u0003\b\u0094\u0001j\u0003\b\u0095\u0001j\u0003\b\u0096\u0001j\u0003\b\u0097\u0001j\u0003\b\u0098\u0001j\u0003\b\u0099\u0001j\u0003\b\u009a\u0001j\u0003\b\u009b\u0001j\u0003\b\u009c\u0001j\u0003\b\u009d\u0001j\u0003\b\u009e\u0001j\u0003\b\u009f\u0001j\u0003\b \u0001j\u0003\b¡\u0001j\u0003\b¢\u0001j\u0003\b£\u0001j\u0003\b¤\u0001j\u0003\b¥\u0001j\u0003\b¦\u0001j\u0003\b§\u0001j\u0003\b¨\u0001j\u0003\b©\u0001j\u0003\bª\u0001j\u0003\b«\u0001j\u0003\b¬\u0001j\u0003\b\u00ad\u0001j\u0003\b®\u0001j\u0003\b¯\u0001j\u0003\b°\u0001j\u0003\b±\u0001j\u0003\b²\u0001j\u0003\b³\u0001j\u0003\b´\u0001j\u0003\bµ\u0001j\u0003\b¶\u0001j\u0003\b·\u0001j\u0003\b¸\u0001j\u0003\b¹\u0001j\u0003\bº\u0001j\u0003\b»\u0001¨\u0006½\u0001"}, d2 = {"Lcom/amazon/meridian/compose/tokens/fundamental/MeridianIcon;", "", UriUtil.LOCAL_RESOURCE_SCHEME, "", "artboardSize", "Lcom/amazon/meridian/compose/tokens/fundamental/MeridianIcon$Size;", "(Ljava/lang/String;IILcom/amazon/meridian/compose/tokens/fundamental/MeridianIcon$Size;)V", "getArtboardSize", "()Lcom/amazon/meridian/compose/tokens/fundamental/MeridianIcon$Size;", "getRes", "()I", "AlertFilled", "AlertKnockout", "Alert", "Archive", "ArrowDownLarge", "ArrowDownSmall", "ArrowLeftLarge", "ArrowLeftLargeRtl", "ArrowLeftSmall", "ArrowLeftSmallRtl", "ArrowRightLarge", "ArrowRightLargeRtl", "ArrowRightSmall", "ArrowRightSmallRtl", "ArrowUpLarge", "ArrowUpSmall", "ArrowsUpAndDown", "Asleep", "Battery0", "Battery100", "Battery25", "Battery50", "Battery75", "Bell", "BlockLarge", "BlockSmall", "BookmarkFilled", "Bookmark", "Brightness", "Bulb", "Calendar", "Camera", "CaretDown", "CaretLeft", "CaretLeftRtl", "CaretRight", "CaretRightRtl", "CaretUp", "Chat", "CheckCircleFilled", "CheckCircle", "CheckKnockout", "CheckLarge", "CheckSmall", "ChevronDoubleLeft", "ChevronDoubleLeftRtl", "ChevronDoubleRight", "ChevronDoubleRightRtl", "ChevronDownLarge", "ChevronDownSmall", "ChevronLeftLarge", "ChevronLeftLargeRtl", "ChevronLeftSmall", "ChevronLeftSmallRtl", "ChevronRightLarge", "ChevronRightLargeRtl", "ChevronRightSmall", "ChevronRightSmallRtl", "ChevronSelect", "ChevronUpLarge", "ChevronUpSmall", "Clipboard", "Clock", "CloseCircle", "CloseKnockout", "CloseLarge", "CloseMedium", "CloseSmall", "Cog", "Collapse", "Copy", "CopyRtl", "CreditCard", "Dashboard", "Delete", "Desktop", "Document", "DownloadLarge", "DownloadSmall", "DragLarge", "DragSmall", "Edit", "ErrorFilled", "ErrorKnockout", "Error", "Expand", "ExportLarge", "ExportSmall", "FaceFrown", "FaceNeutral", "FaceSlightFrown", "FaceSlightSmile", "FaceSmile", "FilterFilled", "Filter", ExifInterface.TAG_FLASH, "Folder", "Geopin", "Globe", "Grid", "Handle", "HeartFilled", "Heart", "Help", "HelpKnockout", "Hide", "Home", "Image", "InfoKnockout", "Info", "Link", "Location", "Lock", "Mail", "MenuMeatball", "Menu", "Merge", "MergeRtl", "Metrics", "Microphone", "MinusCircle", "MinusKnockout", "Minus", "Pause", "Pencil", "PhoneMobile", "PhoneNumbers", "Phone", "Play", "PlusCircle", "PlusKnockout", "Plus", "Print", "PushpinFilled", "Pushpin", "Redo", "Refresh", "Repeat", "Save", "Search", "SendLarge", "SendSmall", "Share", "Shuffle", "SignOut", "Signal0", "Signal100", "Signal25", "Signal50", "Signal75", "SkipNext", "SkipPrevious", "SoundOff", "SoundOn", "SparklesLarge", "SparklesSmall", "StarFilled", "StarHalf", "Star", "Stop", "SupportChat", "SupportHeadphones", "Sync", "System", "Theme", "ThumbsDown", "ThumbsUp", "Training", "Trash", "Undo", "Update", "UploadLarge", "UploadSmall", "User", "Vehicle", "ViewFilled", "View", "Size", "MeridianTokensAndroid_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MeridianIcon {
    private static final /* synthetic */ MeridianIcon[] $VALUES;
    public static final MeridianIcon Alert;
    public static final MeridianIcon AlertFilled;
    public static final MeridianIcon AlertKnockout;
    public static final MeridianIcon Archive;
    public static final MeridianIcon ArrowDownLarge;
    public static final MeridianIcon ArrowDownSmall;
    public static final MeridianIcon ArrowLeftLarge;
    public static final MeridianIcon ArrowLeftLargeRtl;
    public static final MeridianIcon ArrowLeftSmall;
    public static final MeridianIcon ArrowLeftSmallRtl;
    public static final MeridianIcon ArrowRightLarge;
    public static final MeridianIcon ArrowRightLargeRtl;
    public static final MeridianIcon ArrowRightSmall;
    public static final MeridianIcon ArrowRightSmallRtl;
    public static final MeridianIcon ArrowUpLarge;
    public static final MeridianIcon ArrowUpSmall;
    public static final MeridianIcon ArrowsUpAndDown;
    public static final MeridianIcon Asleep;
    public static final MeridianIcon Battery0;
    public static final MeridianIcon Battery100;
    public static final MeridianIcon Battery25;
    public static final MeridianIcon Battery50;
    public static final MeridianIcon Battery75;
    public static final MeridianIcon Bell;
    public static final MeridianIcon BlockLarge;
    public static final MeridianIcon BlockSmall;
    public static final MeridianIcon Bookmark;
    public static final MeridianIcon BookmarkFilled;
    public static final MeridianIcon Brightness;
    public static final MeridianIcon Bulb;
    public static final MeridianIcon Calendar;
    public static final MeridianIcon Camera;
    public static final MeridianIcon CaretDown;
    public static final MeridianIcon CaretLeft;
    public static final MeridianIcon CaretLeftRtl;
    public static final MeridianIcon CaretRight;
    public static final MeridianIcon CaretRightRtl;
    public static final MeridianIcon CaretUp;
    public static final MeridianIcon Chat;
    public static final MeridianIcon CheckCircle;
    public static final MeridianIcon CheckCircleFilled;
    public static final MeridianIcon CheckKnockout;
    public static final MeridianIcon CheckLarge;
    public static final MeridianIcon CheckSmall;
    public static final MeridianIcon ChevronDoubleLeft;
    public static final MeridianIcon ChevronDoubleLeftRtl;
    public static final MeridianIcon ChevronDoubleRight;
    public static final MeridianIcon ChevronDoubleRightRtl;
    public static final MeridianIcon ChevronDownLarge;
    public static final MeridianIcon ChevronDownSmall;
    public static final MeridianIcon ChevronLeftLarge;
    public static final MeridianIcon ChevronLeftLargeRtl;
    public static final MeridianIcon ChevronLeftSmall;
    public static final MeridianIcon ChevronLeftSmallRtl;
    public static final MeridianIcon ChevronRightLarge;
    public static final MeridianIcon ChevronRightLargeRtl;
    public static final MeridianIcon ChevronRightSmall;
    public static final MeridianIcon ChevronRightSmallRtl;
    public static final MeridianIcon ChevronSelect;
    public static final MeridianIcon ChevronUpLarge;
    public static final MeridianIcon ChevronUpSmall;
    public static final MeridianIcon Clipboard;
    public static final MeridianIcon Clock;
    public static final MeridianIcon CloseCircle;
    public static final MeridianIcon CloseKnockout;
    public static final MeridianIcon CloseLarge;
    public static final MeridianIcon CloseMedium;
    public static final MeridianIcon CloseSmall;
    public static final MeridianIcon Cog;
    public static final MeridianIcon Collapse;
    public static final MeridianIcon Copy;
    public static final MeridianIcon CopyRtl;
    public static final MeridianIcon CreditCard;
    public static final MeridianIcon Dashboard;
    public static final MeridianIcon Delete;
    public static final MeridianIcon Desktop;
    public static final MeridianIcon Document;
    public static final MeridianIcon DownloadLarge;
    public static final MeridianIcon DownloadSmall;
    public static final MeridianIcon DragLarge;
    public static final MeridianIcon DragSmall;
    public static final MeridianIcon Edit;
    public static final MeridianIcon Error;
    public static final MeridianIcon ErrorFilled;
    public static final MeridianIcon ErrorKnockout;
    public static final MeridianIcon Expand;
    public static final MeridianIcon ExportLarge;
    public static final MeridianIcon ExportSmall;
    public static final MeridianIcon FaceFrown;
    public static final MeridianIcon FaceNeutral;
    public static final MeridianIcon FaceSlightFrown;
    public static final MeridianIcon FaceSlightSmile;
    public static final MeridianIcon FaceSmile;
    public static final MeridianIcon Filter;
    public static final MeridianIcon FilterFilled;
    public static final MeridianIcon Flash;
    public static final MeridianIcon Folder;
    public static final MeridianIcon Geopin;
    public static final MeridianIcon Globe;
    public static final MeridianIcon Grid;
    public static final MeridianIcon Handle;
    public static final MeridianIcon Heart;
    public static final MeridianIcon HeartFilled;
    public static final MeridianIcon Help;
    public static final MeridianIcon HelpKnockout;
    public static final MeridianIcon Hide;
    public static final MeridianIcon Home;
    public static final MeridianIcon Image;
    public static final MeridianIcon Info;
    public static final MeridianIcon InfoKnockout;
    public static final MeridianIcon Link;
    public static final MeridianIcon Location;
    public static final MeridianIcon Lock;
    public static final MeridianIcon Mail;
    public static final MeridianIcon Menu;
    public static final MeridianIcon MenuMeatball;
    public static final MeridianIcon Merge;
    public static final MeridianIcon MergeRtl;
    public static final MeridianIcon Metrics;
    public static final MeridianIcon Microphone;
    public static final MeridianIcon Minus;
    public static final MeridianIcon MinusCircle;
    public static final MeridianIcon MinusKnockout;
    public static final MeridianIcon Pause;
    public static final MeridianIcon Pencil;
    public static final MeridianIcon Phone;
    public static final MeridianIcon PhoneMobile;
    public static final MeridianIcon PhoneNumbers;
    public static final MeridianIcon Play;
    public static final MeridianIcon Plus;
    public static final MeridianIcon PlusCircle;
    public static final MeridianIcon PlusKnockout;
    public static final MeridianIcon Print;
    public static final MeridianIcon Pushpin;
    public static final MeridianIcon PushpinFilled;
    public static final MeridianIcon Redo;
    public static final MeridianIcon Refresh;
    public static final MeridianIcon Repeat;
    public static final MeridianIcon Save;
    public static final MeridianIcon Search;
    public static final MeridianIcon SendLarge;
    public static final MeridianIcon SendSmall;
    public static final MeridianIcon Share;
    public static final MeridianIcon Shuffle;
    public static final MeridianIcon SignOut;
    public static final MeridianIcon Signal0;
    public static final MeridianIcon Signal100;
    public static final MeridianIcon Signal25;
    public static final MeridianIcon Signal50;
    public static final MeridianIcon Signal75;
    public static final MeridianIcon SkipNext;
    public static final MeridianIcon SkipPrevious;
    public static final MeridianIcon SoundOff;
    public static final MeridianIcon SoundOn;
    public static final MeridianIcon SparklesLarge;
    public static final MeridianIcon SparklesSmall;
    public static final MeridianIcon Star;
    public static final MeridianIcon StarFilled;
    public static final MeridianIcon StarHalf;
    public static final MeridianIcon Stop;
    public static final MeridianIcon SupportChat;
    public static final MeridianIcon SupportHeadphones;
    public static final MeridianIcon Sync;
    public static final MeridianIcon System;
    public static final MeridianIcon Theme;
    public static final MeridianIcon ThumbsDown;
    public static final MeridianIcon ThumbsUp;
    public static final MeridianIcon Training;
    public static final MeridianIcon Trash;
    public static final MeridianIcon Undo;
    public static final MeridianIcon Update;
    public static final MeridianIcon UploadLarge;
    public static final MeridianIcon UploadSmall;
    public static final MeridianIcon User;
    public static final MeridianIcon Vehicle;
    public static final MeridianIcon View;
    public static final MeridianIcon ViewFilled;
    private final Size artboardSize;
    private final int res;

    /* JADX INFO: compiled from: MeridianIcon.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0012\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0002\u0010\u0004R\u001c\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\t\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\n"}, d2 = {"Lcom/amazon/meridian/compose/tokens/fundamental/MeridianIcon$Size;", "", TypedValues.Custom.S_DIMENSION, "Landroidx/compose/ui/unit/Dp;", "(Ljava/lang/String;IF)V", "getDimension-D9Ej5fM", "()F", "F", "Standard", "Utility", "MeridianTokensAndroid_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum Size {
        Standard(Dp.m9505constructorimpl(24)),
        Utility(Dp.m9505constructorimpl(16));

        private final float dimension;

        Size(float f2) {
            this.dimension = f2;
        }

        /* JADX INFO: renamed from: getDimension-D9Ej5fM, reason: not valid java name and from getter */
        public final float getDimension() {
            return this.dimension;
        }
    }

    private static final /* synthetic */ MeridianIcon[] $values() {
        return new MeridianIcon[]{AlertFilled, AlertKnockout, Alert, Archive, ArrowDownLarge, ArrowDownSmall, ArrowLeftLarge, ArrowLeftLargeRtl, ArrowLeftSmall, ArrowLeftSmallRtl, ArrowRightLarge, ArrowRightLargeRtl, ArrowRightSmall, ArrowRightSmallRtl, ArrowUpLarge, ArrowUpSmall, ArrowsUpAndDown, Asleep, Battery0, Battery100, Battery25, Battery50, Battery75, Bell, BlockLarge, BlockSmall, BookmarkFilled, Bookmark, Brightness, Bulb, Calendar, Camera, CaretDown, CaretLeft, CaretLeftRtl, CaretRight, CaretRightRtl, CaretUp, Chat, CheckCircleFilled, CheckCircle, CheckKnockout, CheckLarge, CheckSmall, ChevronDoubleLeft, ChevronDoubleLeftRtl, ChevronDoubleRight, ChevronDoubleRightRtl, ChevronDownLarge, ChevronDownSmall, ChevronLeftLarge, ChevronLeftLargeRtl, ChevronLeftSmall, ChevronLeftSmallRtl, ChevronRightLarge, ChevronRightLargeRtl, ChevronRightSmall, ChevronRightSmallRtl, ChevronSelect, ChevronUpLarge, ChevronUpSmall, Clipboard, Clock, CloseCircle, CloseKnockout, CloseLarge, CloseMedium, CloseSmall, Cog, Collapse, Copy, CopyRtl, CreditCard, Dashboard, Delete, Desktop, Document, DownloadLarge, DownloadSmall, DragLarge, DragSmall, Edit, ErrorFilled, ErrorKnockout, Error, Expand, ExportLarge, ExportSmall, FaceFrown, FaceNeutral, FaceSlightFrown, FaceSlightSmile, FaceSmile, FilterFilled, Filter, Flash, Folder, Geopin, Globe, Grid, Handle, HeartFilled, Heart, Help, HelpKnockout, Hide, Home, Image, InfoKnockout, Info, Link, Location, Lock, Mail, MenuMeatball, Menu, Merge, MergeRtl, Metrics, Microphone, MinusCircle, MinusKnockout, Minus, Pause, Pencil, PhoneMobile, PhoneNumbers, Phone, Play, PlusCircle, PlusKnockout, Plus, Print, PushpinFilled, Pushpin, Redo, Refresh, Repeat, Save, Search, SendLarge, SendSmall, Share, Shuffle, SignOut, Signal0, Signal100, Signal25, Signal50, Signal75, SkipNext, SkipPrevious, SoundOff, SoundOn, SparklesLarge, SparklesSmall, StarFilled, StarHalf, Star, Stop, SupportChat, SupportHeadphones, Sync, System, Theme, ThumbsDown, ThumbsUp, Training, Trash, Undo, Update, UploadLarge, UploadSmall, User, Vehicle, ViewFilled, View};
    }

    static {
        int i2 = R.drawable.meridian_alert_filled;
        Size size = Size.Standard;
        AlertFilled = new MeridianIcon("AlertFilled", 0, i2, size);
        int i3 = R.drawable.meridian_alert_knockout;
        Size size2 = Size.Utility;
        AlertKnockout = new MeridianIcon("AlertKnockout", 1, i3, size2);
        Alert = new MeridianIcon("Alert", 2, R.drawable.meridian_alert, size);
        Archive = new MeridianIcon("Archive", 3, R.drawable.meridian_archive, size);
        ArrowDownLarge = new MeridianIcon("ArrowDownLarge", 4, R.drawable.meridian_arrow_down_large, size);
        ArrowDownSmall = new MeridianIcon("ArrowDownSmall", 5, R.drawable.meridian_arrow_down_small, size2);
        ArrowLeftLarge = new MeridianIcon("ArrowLeftLarge", 6, R.drawable.meridian_arrow_left_large, size);
        ArrowLeftLargeRtl = new MeridianIcon("ArrowLeftLargeRtl", 7, R.drawable.meridian_arrow_right_large, size);
        ArrowLeftSmall = new MeridianIcon("ArrowLeftSmall", 8, R.drawable.meridian_arrow_left_small, size2);
        ArrowLeftSmallRtl = new MeridianIcon("ArrowLeftSmallRtl", 9, R.drawable.meridian_arrow_right_small, size2);
        ArrowRightLarge = new MeridianIcon("ArrowRightLarge", 10, R.drawable.meridian_arrow_right_large, size);
        ArrowRightLargeRtl = new MeridianIcon("ArrowRightLargeRtl", 11, R.drawable.meridian_arrow_left_large, size);
        ArrowRightSmall = new MeridianIcon("ArrowRightSmall", 12, R.drawable.meridian_arrow_right_small, size2);
        ArrowRightSmallRtl = new MeridianIcon("ArrowRightSmallRtl", 13, R.drawable.meridian_arrow_left_small, size2);
        ArrowUpLarge = new MeridianIcon("ArrowUpLarge", 14, R.drawable.meridian_arrow_up_large, size);
        ArrowUpSmall = new MeridianIcon("ArrowUpSmall", 15, R.drawable.meridian_arrow_up_small, size2);
        ArrowsUpAndDown = new MeridianIcon("ArrowsUpAndDown", 16, R.drawable.meridian_arrows_up_and_down, size);
        Asleep = new MeridianIcon("Asleep", 17, R.drawable.meridian_asleep, size2);
        Battery0 = new MeridianIcon("Battery0", 18, R.drawable.meridian_battery_0, size);
        Battery100 = new MeridianIcon("Battery100", 19, R.drawable.meridian_battery_100, size);
        Battery25 = new MeridianIcon("Battery25", 20, R.drawable.meridian_battery_25, size);
        Battery50 = new MeridianIcon("Battery50", 21, R.drawable.meridian_battery_50, size);
        Battery75 = new MeridianIcon("Battery75", 22, R.drawable.meridian_battery_75, size);
        Bell = new MeridianIcon("Bell", 23, R.drawable.meridian_bell, size);
        BlockLarge = new MeridianIcon("BlockLarge", 24, R.drawable.meridian_block_large, size);
        BlockSmall = new MeridianIcon("BlockSmall", 25, R.drawable.meridian_block_small, size2);
        BookmarkFilled = new MeridianIcon("BookmarkFilled", 26, R.drawable.meridian_bookmark_filled, size);
        Bookmark = new MeridianIcon("Bookmark", 27, R.drawable.meridian_bookmark, size);
        Brightness = new MeridianIcon("Brightness", 28, R.drawable.meridian_brightness, size2);
        Bulb = new MeridianIcon("Bulb", 29, R.drawable.meridian_bulb, size);
        Calendar = new MeridianIcon("Calendar", 30, R.drawable.meridian_calendar, size);
        Camera = new MeridianIcon("Camera", 31, R.drawable.meridian_camera, size);
        CaretDown = new MeridianIcon("CaretDown", 32, R.drawable.meridian_caret_down, size2);
        CaretLeft = new MeridianIcon("CaretLeft", 33, R.drawable.meridian_caret_left, size2);
        CaretLeftRtl = new MeridianIcon("CaretLeftRtl", 34, R.drawable.meridian_caret_right, size2);
        CaretRight = new MeridianIcon("CaretRight", 35, R.drawable.meridian_caret_right, size2);
        CaretRightRtl = new MeridianIcon("CaretRightRtl", 36, R.drawable.meridian_caret_left, size2);
        CaretUp = new MeridianIcon("CaretUp", 37, R.drawable.meridian_caret_up, size2);
        Chat = new MeridianIcon("Chat", 38, R.drawable.meridian_chat, size);
        CheckCircleFilled = new MeridianIcon("CheckCircleFilled", 39, R.drawable.meridian_check_circle_filled, size);
        CheckCircle = new MeridianIcon("CheckCircle", 40, R.drawable.meridian_check_circle, size);
        CheckKnockout = new MeridianIcon("CheckKnockout", 41, R.drawable.meridian_check_knockout, size2);
        CheckLarge = new MeridianIcon("CheckLarge", 42, R.drawable.meridian_check_large, size);
        CheckSmall = new MeridianIcon("CheckSmall", 43, R.drawable.meridian_check_small, size2);
        ChevronDoubleLeft = new MeridianIcon("ChevronDoubleLeft", 44, R.drawable.meridian_chevron_double_left, size);
        ChevronDoubleLeftRtl = new MeridianIcon("ChevronDoubleLeftRtl", 45, R.drawable.meridian_chevron_double_right, size);
        ChevronDoubleRight = new MeridianIcon("ChevronDoubleRight", 46, R.drawable.meridian_chevron_double_right, size);
        ChevronDoubleRightRtl = new MeridianIcon("ChevronDoubleRightRtl", 47, R.drawable.meridian_chevron_double_left, size);
        ChevronDownLarge = new MeridianIcon("ChevronDownLarge", 48, R.drawable.meridian_chevron_down_large, size);
        ChevronDownSmall = new MeridianIcon("ChevronDownSmall", 49, R.drawable.meridian_chevron_down_small, size2);
        ChevronLeftLarge = new MeridianIcon("ChevronLeftLarge", 50, R.drawable.meridian_chevron_left_large, size);
        ChevronLeftLargeRtl = new MeridianIcon("ChevronLeftLargeRtl", 51, R.drawable.meridian_chevron_right_large, size);
        ChevronLeftSmall = new MeridianIcon("ChevronLeftSmall", 52, R.drawable.meridian_chevron_left_small, size2);
        ChevronLeftSmallRtl = new MeridianIcon("ChevronLeftSmallRtl", 53, R.drawable.meridian_chevron_right_small, size2);
        ChevronRightLarge = new MeridianIcon("ChevronRightLarge", 54, R.drawable.meridian_chevron_right_large, size);
        ChevronRightLargeRtl = new MeridianIcon("ChevronRightLargeRtl", 55, R.drawable.meridian_chevron_left_large, size);
        ChevronRightSmall = new MeridianIcon("ChevronRightSmall", 56, R.drawable.meridian_chevron_right_small, size2);
        ChevronRightSmallRtl = new MeridianIcon("ChevronRightSmallRtl", 57, R.drawable.meridian_chevron_left_small, size2);
        ChevronSelect = new MeridianIcon("ChevronSelect", 58, R.drawable.meridian_chevron_select, size);
        ChevronUpLarge = new MeridianIcon("ChevronUpLarge", 59, R.drawable.meridian_chevron_up_large, size);
        ChevronUpSmall = new MeridianIcon("ChevronUpSmall", 60, R.drawable.meridian_chevron_up_small, size2);
        Clipboard = new MeridianIcon("Clipboard", 61, R.drawable.meridian_clipboard, size);
        Clock = new MeridianIcon("Clock", 62, R.drawable.meridian_clock, size);
        CloseCircle = new MeridianIcon("CloseCircle", 63, R.drawable.meridian_close_circle, size);
        CloseKnockout = new MeridianIcon("CloseKnockout", 64, R.drawable.meridian_close_knockout, size2);
        CloseLarge = new MeridianIcon("CloseLarge", 65, R.drawable.meridian_close_large, size);
        CloseMedium = new MeridianIcon("CloseMedium", 66, R.drawable.meridian_close_medium, size);
        CloseSmall = new MeridianIcon("CloseSmall", 67, R.drawable.meridian_close_small, size);
        Cog = new MeridianIcon("Cog", 68, R.drawable.meridian_cog, size);
        Collapse = new MeridianIcon("Collapse", 69, R.drawable.meridian_collapse, size);
        Copy = new MeridianIcon("Copy", 70, R.drawable.meridian_copy, size);
        CopyRtl = new MeridianIcon("CopyRtl", 71, R.drawable.meridian_copy_rtl, size);
        CreditCard = new MeridianIcon("CreditCard", 72, R.drawable.meridian_credit_card, size);
        Dashboard = new MeridianIcon("Dashboard", 73, R.drawable.meridian_dashboard, size);
        Delete = new MeridianIcon("Delete", 74, R.drawable.meridian_delete, size);
        Desktop = new MeridianIcon("Desktop", 75, R.drawable.meridian_desktop, size);
        Document = new MeridianIcon("Document", 76, R.drawable.meridian_document, size);
        DownloadLarge = new MeridianIcon("DownloadLarge", 77, R.drawable.meridian_download_large, size);
        DownloadSmall = new MeridianIcon("DownloadSmall", 78, R.drawable.meridian_download_small, size2);
        DragLarge = new MeridianIcon("DragLarge", 79, R.drawable.meridian_drag_large, size);
        DragSmall = new MeridianIcon("DragSmall", 80, R.drawable.meridian_drag_small, size2);
        Edit = new MeridianIcon("Edit", 81, R.drawable.meridian_edit, size);
        ErrorFilled = new MeridianIcon("ErrorFilled", 82, R.drawable.meridian_error_filled, size);
        ErrorKnockout = new MeridianIcon("ErrorKnockout", 83, R.drawable.meridian_error_knockout, size2);
        Error = new MeridianIcon("Error", 84, R.drawable.meridian_error, size);
        Expand = new MeridianIcon("Expand", 85, R.drawable.meridian_expand, size);
        ExportLarge = new MeridianIcon("ExportLarge", 86, R.drawable.meridian_export_large, size);
        ExportSmall = new MeridianIcon("ExportSmall", 87, R.drawable.meridian_export_small, size2);
        FaceFrown = new MeridianIcon("FaceFrown", 88, R.drawable.meridian_face_frown, size);
        FaceNeutral = new MeridianIcon("FaceNeutral", 89, R.drawable.meridian_face_neutral, size);
        FaceSlightFrown = new MeridianIcon("FaceSlightFrown", 90, R.drawable.meridian_face_slight_frown, size);
        FaceSlightSmile = new MeridianIcon("FaceSlightSmile", 91, R.drawable.meridian_face_slight_smile, size);
        FaceSmile = new MeridianIcon("FaceSmile", 92, R.drawable.meridian_face_smile, size);
        FilterFilled = new MeridianIcon("FilterFilled", 93, R.drawable.meridian_filter_filled, size);
        Filter = new MeridianIcon("Filter", 94, R.drawable.meridian_filter, size);
        Flash = new MeridianIcon(ExifInterface.TAG_FLASH, 95, R.drawable.meridian_flash, size);
        Folder = new MeridianIcon("Folder", 96, R.drawable.meridian_folder, size);
        Geopin = new MeridianIcon("Geopin", 97, R.drawable.meridian_geopin, size);
        Globe = new MeridianIcon("Globe", 98, R.drawable.meridian_globe, size);
        Grid = new MeridianIcon("Grid", 99, R.drawable.meridian_grid, size);
        Handle = new MeridianIcon("Handle", 100, R.drawable.meridian_handle, size);
        HeartFilled = new MeridianIcon("HeartFilled", 101, R.drawable.meridian_heart_filled, size);
        Heart = new MeridianIcon("Heart", 102, R.drawable.meridian_heart, size);
        Help = new MeridianIcon("Help", 103, R.drawable.meridian_help, size);
        HelpKnockout = new MeridianIcon("HelpKnockout", 104, R.drawable.meridian_help_knockout, size2);
        Hide = new MeridianIcon("Hide", 105, R.drawable.meridian_hide, size);
        Home = new MeridianIcon("Home", 106, R.drawable.meridian_home, size);
        Image = new MeridianIcon("Image", 107, R.drawable.meridian_image, size);
        InfoKnockout = new MeridianIcon("InfoKnockout", 108, R.drawable.meridian_info_knockout, size2);
        Info = new MeridianIcon("Info", 109, R.drawable.meridian_info, size);
        Link = new MeridianIcon("Link", 110, R.drawable.meridian_link, size);
        Location = new MeridianIcon("Location", 111, R.drawable.meridian_location, size);
        Lock = new MeridianIcon("Lock", 112, R.drawable.meridian_lock, size);
        Mail = new MeridianIcon("Mail", 113, R.drawable.meridian_mail, size);
        MenuMeatball = new MeridianIcon("MenuMeatball", 114, R.drawable.meridian_menu_meatball, size);
        Menu = new MeridianIcon("Menu", 115, R.drawable.meridian_menu, size);
        Merge = new MeridianIcon("Merge", 116, R.drawable.meridian_merge, size);
        MergeRtl = new MeridianIcon("MergeRtl", 117, R.drawable.meridian_merge_rtl, size);
        Metrics = new MeridianIcon("Metrics", 118, R.drawable.meridian_metrics, size);
        Microphone = new MeridianIcon("Microphone", 119, R.drawable.meridian_microphone, size);
        MinusCircle = new MeridianIcon("MinusCircle", 120, R.drawable.meridian_minus_circle, size);
        MinusKnockout = new MeridianIcon("MinusKnockout", 121, R.drawable.meridian_minus_knockout, size2);
        Minus = new MeridianIcon("Minus", 122, R.drawable.meridian_minus, size);
        Pause = new MeridianIcon("Pause", 123, R.drawable.meridian_pause, size);
        Pencil = new MeridianIcon("Pencil", 124, R.drawable.meridian_pencil, size);
        PhoneMobile = new MeridianIcon("PhoneMobile", 125, R.drawable.meridian_phone_mobile, size);
        PhoneNumbers = new MeridianIcon("PhoneNumbers", 126, R.drawable.meridian_phone_numbers, size);
        Phone = new MeridianIcon("Phone", 127, R.drawable.meridian_phone, size);
        Play = new MeridianIcon("Play", 128, R.drawable.meridian_play, size);
        PlusCircle = new MeridianIcon("PlusCircle", 129, R.drawable.meridian_plus_circle, size);
        PlusKnockout = new MeridianIcon("PlusKnockout", 130, R.drawable.meridian_plus_knockout, size2);
        Plus = new MeridianIcon("Plus", 131, R.drawable.meridian_plus, size);
        Print = new MeridianIcon("Print", 132, R.drawable.meridian_print, size);
        PushpinFilled = new MeridianIcon("PushpinFilled", 133, R.drawable.meridian_pushpin_filled, size);
        Pushpin = new MeridianIcon("Pushpin", 134, R.drawable.meridian_pushpin, size);
        Redo = new MeridianIcon("Redo", 135, R.drawable.meridian_redo, size);
        Refresh = new MeridianIcon("Refresh", 136, R.drawable.meridian_refresh, size);
        Repeat = new MeridianIcon("Repeat", 137, R.drawable.meridian_repeat, size);
        Save = new MeridianIcon("Save", 138, R.drawable.meridian_save, size);
        Search = new MeridianIcon("Search", 139, R.drawable.meridian_search, size);
        SendLarge = new MeridianIcon("SendLarge", 140, R.drawable.meridian_send_large, size);
        SendSmall = new MeridianIcon("SendSmall", 141, R.drawable.meridian_send_small, size2);
        Share = new MeridianIcon("Share", 142, R.drawable.meridian_share, size);
        Shuffle = new MeridianIcon("Shuffle", 143, R.drawable.meridian_shuffle, size);
        SignOut = new MeridianIcon("SignOut", 144, R.drawable.meridian_sign_out, size);
        Signal0 = new MeridianIcon("Signal0", 145, R.drawable.meridian_signal_0, size);
        Signal100 = new MeridianIcon("Signal100", 146, R.drawable.meridian_signal_100, size);
        Signal25 = new MeridianIcon("Signal25", 147, R.drawable.meridian_signal_25, size);
        Signal50 = new MeridianIcon("Signal50", 148, R.drawable.meridian_signal_50, size);
        Signal75 = new MeridianIcon("Signal75", 149, R.drawable.meridian_signal_75, size);
        SkipNext = new MeridianIcon("SkipNext", 150, R.drawable.meridian_skip_next, size);
        SkipPrevious = new MeridianIcon("SkipPrevious", 151, R.drawable.meridian_skip_previous, size);
        SoundOff = new MeridianIcon("SoundOff", 152, R.drawable.meridian_sound_off, size);
        SoundOn = new MeridianIcon("SoundOn", 153, R.drawable.meridian_sound_on, size);
        SparklesLarge = new MeridianIcon("SparklesLarge", 154, R.drawable.meridian_sparkles_large, size);
        SparklesSmall = new MeridianIcon("SparklesSmall", 155, R.drawable.meridian_sparkles_small, size2);
        StarFilled = new MeridianIcon("StarFilled", 156, R.drawable.meridian_star_filled, size);
        StarHalf = new MeridianIcon("StarHalf", 157, R.drawable.meridian_star_half, size);
        Star = new MeridianIcon("Star", 158, R.drawable.meridian_star, size);
        Stop = new MeridianIcon("Stop", 159, R.drawable.meridian_stop, size);
        SupportChat = new MeridianIcon("SupportChat", 160, R.drawable.meridian_support_chat, size);
        SupportHeadphones = new MeridianIcon("SupportHeadphones", 161, R.drawable.meridian_support_headphones, size);
        Sync = new MeridianIcon("Sync", 162, R.drawable.meridian_sync, size);
        System = new MeridianIcon("System", 163, R.drawable.meridian_system, size2);
        Theme = new MeridianIcon("Theme", 164, R.drawable.meridian_theme, size);
        ThumbsDown = new MeridianIcon("ThumbsDown", 165, R.drawable.meridian_thumbs_down, size);
        ThumbsUp = new MeridianIcon("ThumbsUp", 166, R.drawable.meridian_thumbs_up, size);
        Training = new MeridianIcon("Training", 167, R.drawable.meridian_training, size);
        Trash = new MeridianIcon("Trash", 168, R.drawable.meridian_trash, size);
        Undo = new MeridianIcon("Undo", 169, R.drawable.meridian_undo, size);
        Update = new MeridianIcon("Update", 170, R.drawable.meridian_update, size);
        UploadLarge = new MeridianIcon("UploadLarge", 171, R.drawable.meridian_upload_large, size);
        UploadSmall = new MeridianIcon("UploadSmall", 172, R.drawable.meridian_upload_small, size2);
        User = new MeridianIcon("User", 173, R.drawable.meridian_user, size);
        Vehicle = new MeridianIcon("Vehicle", 174, R.drawable.meridian_vehicle, size);
        ViewFilled = new MeridianIcon("ViewFilled", 175, R.drawable.meridian_view_filled, size);
        View = new MeridianIcon("View", 176, R.drawable.meridian_view, size);
        $VALUES = $values();
    }

    private MeridianIcon(@DrawableRes String str, int i2, int i3, Size size) {
        super(str, i2);
        this.res = i3;
        this.artboardSize = size;
    }

    public static MeridianIcon valueOf(String str) {
        return (MeridianIcon) Enum.valueOf(MeridianIcon.class, str);
    }

    public static MeridianIcon[] values() {
        return (MeridianIcon[]) $VALUES.clone();
    }

    public final Size getArtboardSize() {
        return this.artboardSize;
    }

    public final int getRes() {
        return this.res;
    }
}

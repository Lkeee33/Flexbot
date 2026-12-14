package com.withpersona.sdk2.commonmark.internal.util;

import com.withpersona.sdk2.commonmark.parser.beta.Scanner;
import com.withpersona.sdk2.inquiry.nfc.NfcUtils;

/* JADX INFO: loaded from: classes19.dex */
public class LinkScanner {
    private static boolean isEscapable(char c2) {
        switch (c2) {
            case '!':
            case '\"':
            case '#':
            case '$':
            case '%':
            case '&':
            case '\'':
            case '(':
            case ')':
            case '*':
            case '+':
            case ',':
            case '-':
            case '.':
            case '/':
                return true;
            default:
                switch (c2) {
                    case ':':
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                    case '?':
                    case '@':
                        return true;
                    default:
                        switch (c2) {
                            case '[':
                            case '\\':
                            case ']':
                            case '^':
                            case '_':
                            case '`':
                                return true;
                            default:
                                switch (c2) {
                                    case '{':
                                    case '|':
                                    case '}':
                                    case '~':
                                        return true;
                                    default:
                                        return false;
                                }
                        }
                }
        }
    }

    public static boolean scanLinkDestination(Scanner scanner) {
        char cPeek;
        if (!scanner.hasNext()) {
            return false;
        }
        if (!scanner.next(NfcUtils.PASSPORT_KEY_FILLER_CHAR)) {
            return scanLinkDestinationWithBalancedParens(scanner);
        }
        while (scanner.hasNext() && (cPeek = scanner.peek()) != '\n' && cPeek != '<') {
            if (cPeek == '>') {
                scanner.next();
                return true;
            }
            if (cPeek != '\\') {
                scanner.next();
            } else {
                scanner.next();
                if (isEscapable(scanner.peek())) {
                    scanner.next();
                }
            }
        }
        return false;
    }

    private static boolean scanLinkDestinationWithBalancedParens(Scanner scanner) {
        int i2 = 0;
        boolean z2 = true;
        while (scanner.hasNext()) {
            char cPeek = scanner.peek();
            if (cPeek == ' ') {
                return !z2;
            }
            if (cPeek == '\\') {
                scanner.next();
                if (isEscapable(scanner.peek())) {
                    scanner.next();
                }
            } else if (cPeek == '(') {
                i2++;
                if (i2 > 32) {
                    return false;
                }
                scanner.next();
            } else if (cPeek != ')') {
                if (Character.isISOControl(cPeek)) {
                    return !z2;
                }
                scanner.next();
            } else {
                if (i2 == 0) {
                    return true;
                }
                i2--;
                scanner.next();
            }
            z2 = false;
        }
        return true;
    }

    public static boolean scanLinkLabelContent(Scanner scanner) {
        while (scanner.hasNext()) {
            switch (scanner.peek()) {
                case '[':
                    return false;
                case '\\':
                    scanner.next();
                    if (isEscapable(scanner.peek())) {
                        scanner.next();
                    }
                    break;
                case ']':
                    return true;
                default:
                    scanner.next();
                    break;
            }
        }
        return true;
    }

    public static boolean scanLinkTitle(Scanner scanner) {
        if (!scanner.hasNext()) {
            return false;
        }
        char cPeek = scanner.peek();
        char c2 = '\"';
        if (cPeek != '\"') {
            c2 = '\'';
            if (cPeek != '\'') {
                if (cPeek != '(') {
                    return false;
                }
                c2 = ')';
            }
        }
        scanner.next();
        if (!scanLinkTitleContent(scanner, c2) || !scanner.hasNext()) {
            return false;
        }
        scanner.next();
        return true;
    }

    public static boolean scanLinkTitleContent(Scanner scanner, char c2) {
        while (scanner.hasNext()) {
            char cPeek = scanner.peek();
            if (cPeek == '\\') {
                scanner.next();
                if (isEscapable(scanner.peek())) {
                    scanner.next();
                }
            } else {
                if (cPeek == c2) {
                    return true;
                }
                if (c2 == ')' && cPeek == '(') {
                    return false;
                }
                scanner.next();
            }
        }
        return true;
    }
}

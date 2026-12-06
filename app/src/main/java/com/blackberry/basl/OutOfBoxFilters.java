package com.blackberry.basl;

import java.util.regex.Pattern;
import org.jsoup.Jsoup;
import org.jsoup.safety.Whitelist;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;

/* JADX INFO: loaded from: classes.dex */
enum OutOfBoxFilters {
    MESSAGE_HTML_FILTER(new OutOfBoxContentFilter() { // from class: com.blackberry.basl.HtmlContentFilter
        private static final String BB_SIGNATURE_ELEMENT_ID1 = "#_signaturePlaceholder";
        private static final String BB_SIGNATURE_ELEMENT_ID2 = "#blackberry_signature";
        private final String COLON = ":";
        private static final String HTML_DEFINITION_TERM = "dt";
        private static final String HTML_DEFINTION_DEF = "dd";
        private static final String HTML_DIVISION = "div";
        private static final String HTML_GREATER_THAN = "&gt;";
        private static final String HTML_HEADER_1 = "h1";
        private static final String HTML_HEADER_2 = "h2";
        private static final String HTML_HEADER_3 = "h3";
        private static final String HTML_HEADER_4 = "h4";
        private static final String HTML_HEADER_5 = "h5";
        private static final String HTML_HEADER_6 = "h6";
        private static final String HTML_LESSER_THAN = "&lt;";
        private static final String HTML_LINE_BREAK = "br";
        private static final String HTML_LIST_ITEM = "li";
        private static final String HTML_NON_BREAKING_SPACE = "&nbsp;";
        private static final String HTML_PARAGRAPH = "p";
        private static final String NEWLINE_REPLACE = "\uf000謁\uf852\uf4d5";
        private final String SPACE = " ";
        private final String STAR = "*";
        private final Document.OutputSettings OUTPUT_SETTINGS = new Document.OutputSettings().prettyPrint(false);
        private final Pattern BB_HUB_QUOTED_CONTENT_DELIMITER = Pattern.compile("<!--\\s*start of _originalContent\\s*-->", 2);

        @Override // com.blackberry.basl.OutOfBoxContentFilter
        public String filter(String str) {
            if (str == null) {
                return "";
            }
            Document document = Jsoup.parse(str);
            document.outputSettings(OUTPUT_SETTINGS);
            Element elementBody = document.body();
            if (elementBody == null) {
                return "";
            }
            filterUnwantedSections(document);
            filterBBSignature(document);
            markNewLines(document);
            String strText = elementBody.text();
            return strText == null ? "" : removeHtmlAngleBrackets(addNewLines(Jsoup.clean(strText, "", Whitelist.none(), OUTPUT_SETTINGS)));
        }

        private void markNewLines(Document document) {
            document.select(HTML_PARAGRAPH).prepend(NEWLINE_REPLACE);
            document.select(HTML_LINE_BREAK).prepend(NEWLINE_REPLACE);
            document.select(HTML_DIVISION).prepend(NEWLINE_REPLACE);
            document.select(HTML_LIST_ITEM).prepend(NEWLINE_REPLACE);
            document.select(HTML_DEFINITION_TERM).prepend(NEWLINE_REPLACE);
            document.select(HTML_DEFINTION_DEF).prepend(NEWLINE_REPLACE);
            document.select(HTML_HEADER_1).prepend(NEWLINE_REPLACE);
            document.select(HTML_HEADER_2).prepend(NEWLINE_REPLACE);
            document.select(HTML_HEADER_3).prepend(NEWLINE_REPLACE);
            document.select(HTML_HEADER_4).prepend(NEWLINE_REPLACE);
            document.select(HTML_HEADER_5).prepend(NEWLINE_REPLACE);
            document.select(HTML_HEADER_6).prepend(NEWLINE_REPLACE);
        }

        private String removeHtmlAngleBrackets(String str) {
            String[] strArrSplit = str.split(NEW_LINE);
            StringBuilder sb = new StringBuilder();
            for (String str2 : strArrSplit) {
                if (!str2.isEmpty() && !str2.contains(HTML_GREATER_THAN) && !str2.contains(HTML_LESSER_THAN)) {
                    sb.append(str2);
                    sb.append(NEW_LINE);
                }
            }
            return sb.toString();
        }

        private void filterBBSignature(Document document) {
            document.select(BB_SIGNATURE_ELEMENT_ID1).remove();
            document.select(BB_SIGNATURE_ELEMENT_ID2).remove();
        }

        private void filterUnwantedSections(Document document) {
            for (CssSelectQueries cssSelectQueries : CssSelectQueries.values()) {
                document.select(cssSelectQueries.getCssQuery()).remove();
            }
            for (Element element : document.select(STAR)) {
                String[] strArrSplit = element.tagName().split(COLON);
                if (strArrSplit.length > 0 && strArrSplit.length <= 2) {
                    removeIfBlackListedOrRename(element, strArrSplit[strArrSplit.length - 1]);
                } else {
                    element.remove();
                }
            }
            removeContentDelimitedByComment(document);
        }

        private void removeContentDelimitedByComment(Node node) {
            int i = 0;
            while (i < node.childNodes().size()) {
                Node nodeChildNode = node.childNode(i);
                if ((nodeChildNode instanceof Comment) && marksBeginningOfQuotedContent(nodeChildNode.toString())) {
                    while (nodeChildNode != null) {
                        Node nodeNextSibling = nodeChildNode.nextSibling();
                        nodeChildNode.remove();
                        nodeChildNode = nodeNextSibling;
                    }
                } else {
                    removeContentDelimitedByComment(nodeChildNode);
                    i++;
                }
            }
        }

        private boolean marksBeginningOfQuotedContent(String str) {
            return BB_HUB_QUOTED_CONTENT_DELIMITER.matcher(str).matches();
        }

        private void removeIfBlackListedOrRename(Element element, String str) {
            if (HtmlElementBlackList.BLACKLISTED_HTML_TAGS.contains(str)) {
                element.remove();
            } else {
                element.tagName(str);
            }
        }

        private String addNewLines(String str) {
            return str.replace(NEWLINE_REPLACE, NEW_LINE).replace(HTML_NON_BREAKING_SPACE, SPACE);
        }
    }),
    MESSAGE_CONTENT_FILTER(new OutOfBoxContentFilter() { // from class: com.blackberry.basl.MessageContentFilter
        private static final String REGEX_PASSWORD_SELECT = "(\\bAdgangskode\\b|\\bAðg\\b|\\bAðgangsorð\\b|\\bContrasenya\\b|\\bContraseña\\b|\\bContrasinal\\b|\\bFjalëkalimi\\b|\\bGeslo\\b|\\bHasło\\b|\\bHeslo\\b|\\bJelszó\\b|\\bKata laluan\\b|\\bKata sandi\\b|\\bLösenord\\b|\\bL-o\\b|\\bMot de passe\\b|\\bMật mã\\b|\\bPalavra-passe\\b|\\bParol\\b|\\bParole\\b|\\bParolă\\b|\\bParool\\b|\\bPas\\b|\\bPasahitza\\b|\\bPasfhocal\\b|\\bPassord\\b|\\bPassword\\b|\\bPasswort\\b|\\bP[/-]?W|\\b\\bSalasana\\b|\\bSenha\\b|\\bSlaptažodis\\b|\\bWachtwoord\\b|\\bŞifre\\b|\\bŞifrə\\b|\\bŠifra\\b|\\bКілтсөз\\b|\\bЛоз\\b|\\bЛозинка\\b|\\bПАР\\b|\\bПарола\\b|\\bПароль\\b|\\bԳԲՌ\\b|\\bԳաղտնաբառ\\b|\\bסיס\\b|\\bסיסמה\\b|\\bرمز\\b|\\bكلمة المرور\\b|\\bپاس ورڈ\\b|\\bპაროლი\\b|\\bპრლ\\b|\\b비밀번호\\b|\\bΚωδικός πρόσβασης\\b|\\bκωδ\\b|密码|密碼|รหัสผ่าน|パスワード)";
        private final Pattern PASSWORD_PATTERN = Pattern.compile(REGEX_PASSWORD_SELECT, 2);
        private static final String REGEX_FILTER_FULL_CONTENT = "(((http|ftp|https|file|smb):(\\/\\/)?)?[\\w0-9@:%\\._\\+~#=]{1,256}\\.[a-z]{2,12}\\b([\\w0-9@:%_\\+\\.~#\\?&\\-\\/=]*))|([က-႟]+)|([\\u0000-\\u0009\\u000b-\\u001f]+)|(\\b[\\(\\d\\-\\+\\)]*\\d[\\(\\d\\-\\+\\)]*\\b)";
        private final Pattern FULL_FILE_FILTER_PATTERN = Pattern.compile(REGEX_FILTER_FULL_CONTENT);
        private static final String REGEX_PUNCTUATION_SELECT = "[\\p{Punct}\\+\\|&&[^=\\.\\,\\-\\(\\)£\\$'!\\\\%\\&:;\\?@]]";
        private final Pattern PUNCTUATION_PATTERN = Pattern.compile(REGEX_PUNCTUATION_SELECT);
        private static final String REGEX_SIGNATURE_AND_QUOTE_REGEX = "(^(\\-\\-|\\.\\.\\.\\.))|((?i:^on .*[_a-z0-9-]+(\\.[_a-z0-9-]+)*@[a-z0-9-]+(\\.[a-z0-9-]+)*(\\.[a-z]{2,4}).* wrote:$))";
        private final Pattern SIGNATURE_AND_QUOTE_PATTERN = Pattern.compile(REGEX_SIGNATURE_AND_QUOTE_REGEX);

        @Override // com.blackberry.basl.OutOfBoxContentFilter
        public String filter(String str) {
            return hasPassword(str) ? "" : filterFullContent(filterLineByLine(str));
        }

        private String filterFullContent(String str) {
            return FULL_FILE_FILTER_PATTERN.matcher(str).replaceAll("");
        }

        private String filterLineByLine(String str) {
            StringBuilder sb = new StringBuilder();
            for (String str2 : str.split(NEW_LINE)) {
                if (SIGNATURE_AND_QUOTE_PATTERN.matcher(str2).find()) {
                    break;
                }
                if (!hasInvalidPunctuation(str2)) {
                    sb.append(str2);
                    sb.append(NEW_LINE);
                }
            }
            return sb.toString();
        }

        private boolean hasInvalidPunctuation(String str) {
            return PUNCTUATION_PATTERN.matcher(str).find();
        }

        private boolean hasPassword(String str) {
            return PASSWORD_PATTERN.matcher(str).find();
        }
    });

    private final OutOfBoxContentFilter mFilter;

    OutOfBoxFilters(OutOfBoxContentFilter outOfBoxContentFilter) {
        this.mFilter = outOfBoxContentFilter;
    }

    protected String filter(String str) {
        return this.mFilter.filter(str);
    }
}

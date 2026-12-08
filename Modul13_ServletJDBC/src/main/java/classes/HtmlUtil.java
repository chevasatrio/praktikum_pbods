package classes;

public class HtmlUtil {

    // Menampilkan input user sebagai teks biasa (tag HTML tidak ikut dijalankan)
    public static String escape(Object value) {
        if (value == null) {
            return "";
        }
        return value.toString()
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }
}

package schpapps.recette.domain.util;

import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Classe utilitaire pour les manipulations de String.
 */
public final class TextUtils {

    private static final Pattern DIACRITICS = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");

    private TextUtils() {
    }

    /**
     * Nettoie une chaîne de caractères pour l'utiliser comme un identifiant ou une URL.
     * "Farine de Blé !" -> "farine-de-ble"
     *
     * @param input La chaine de caractères à normaliser.
     * @return La chaine de caractère nettoyée.
     */
    public static String slugifier(String input) {
        if (input == null) return "";
        String nonAccentue = Normalizer.normalize(input, Normalizer.Form.NFD);
        String propre = DIACRITICS.matcher(nonAccentue).replaceAll("");

        return propre.toLowerCase(Locale.FRENCH)
                .replaceAll("[^a-z0-9]", "-")
                .replaceAll("-+", "-")
                .replaceAll("^-|-$", "");
    }
}

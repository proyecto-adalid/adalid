/*
 * Copyright 2017 Jorge Campins y David Uzcategui
 *
 * Este archivo forma parte de Adalid.
 *
 * Adalid es software libre; usted puede redistribuirlo y/o modificarlo bajo los terminos de la
 * licencia "GNU General Public License" publicada por la Fundacion "Free Software Foundation".
 * Adalid se distribuye con la esperanza de que pueda ser util, pero SIN NINGUNA GARANTIA; sin
 * siquiera las garantias implicitas de COMERCIALIZACION e IDONEIDAD PARA UN PROPOSITO PARTICULAR.
 *
 * Para mas detalles vea la licencia "GNU General Public License" en http://www.gnu.org/licenses
 */
package adalid.jee2;

import java.util.Collection;
import java.util.Set;
import java.util.TreeSet;
import org.apache.commons.lang.StringUtils;

/**
 * @author Jorge Campins
 */
public class StrongPasswordValidatorRules {

    private static final int min_length = 4;

    private static final int max_length = 128;

    private static final int range_lower_bound = 100_000_000;

    private static final int range_upper_bound = 1_000_000_000;

    private static final Set<String> prohibited_substrings = Set.of(
        "admin", "change", "clave", "contrase", "demo", "guest", "letmein", "login", "passw", "root", "secret", "test", "welcome"
    );

    /**
     * Specifies the minimum length of a password.
     */
    public int minimumLength = 8;

    public int getMinimumLength() {
        return minimumLength < min_length ? min_length : minimumLength > max_length ? max_length : minimumLength;
    }

    /**
     * Specifies the maximum length of a password.
     */
    public int maximumLength = 32;

    public int getMaximumLength() {
        int min = getMinimumLength();
        return maximumLength < min ? min : maximumLength > max_length ? max_length : maximumLength;
    }

    /**
     * Specifies the minimum number of uppercase characters that a password must have.
     */
    public int minimumUpperCaseNumber = 1;

    public int getMinimumUpperCaseNumber() {
        return betweenZeroAndMaximumLength(minimumUpperCaseNumber);
    }

    /**
     * Specifies the minimum number of lowercase characters that a password must have.
     */
    public int minimumLowerCaseNumber = 1;

    public int getMinimumLowerCaseNumber() {
        return betweenZeroAndMaximumLength(minimumLowerCaseNumber);
    }

    /**
     * Specifies the minimum number of digits that a password must have.
     */
    public int minimumDigitNumber = 1;

    public int getMinimumDigitNumber() {
        return betweenZeroAndMaximumLength(minimumDigitNumber);
    }

    /**
     * Specifies the minimum number of special characters that a password must have.
     */
    public int minimumSpecialNumber = 1;

    public int getMinimumSpecialNumber() {
        return betweenZeroAndMaximumLength(minimumSpecialNumber);
    }

    /**
     * Specifies the maximum number of consecutive repeated characters that a password can have.
     */
    public int maximumRepeatingCharacters = 3;

    public int getMaximumRepeatingCharacters() {
        return betweenZeroAndMaximumLength(maximumRepeatingCharacters);
    }

    /**
     * Specifies the maximum number of consecutive alphabetical sequences that a password can have.
     */
    public int maximumAlphabeticalSequence = 3;

    public int getMaximumAlphabeticalSequence() {
        return betweenZeroAndMaximumLength(maximumAlphabeticalSequence);
    }

    /**
     * Specifies the maximum number of consecutive numeric sequences that a password can have.
     */
    public int maximumNumericalSequence = 3;

    public int getMaximumNumericalSequence() {
        return betweenZeroAndMaximumLength(maximumNumericalSequence);
    }

    /**
     * Specifies the maximum number of consecutive keyboard sequences that a password can have.
     */
    public int maximumKeyboardSequence = 4;

    public int getMaximumKeyboardSequence() {
        return betweenZeroAndMaximumLength(maximumKeyboardSequence);
    }

    /**
     * Specifies the lower bound of the number range that a password can have.
     */
    public int rangeLowerBound = 1000;

    public int getRangeLowerBound() {
        return rangeLowerBound < 0 ? 0 : rangeLowerBound > range_lower_bound ? range_lower_bound : rangeLowerBound;
    }

    /**
     * Specifies the upper bound of the number range that a password can have.
     */
    public int rangeUpperBound = 10_000;

    public int getRangeUpperBound() {
        int lowerBound = getRangeLowerBound();
        return rangeUpperBound < lowerBound ? lowerBound : rangeUpperBound > range_upper_bound ? range_upper_bound : rangeUpperBound;
    }

    /**
     * Specifies the the number of previous passwords that a user cannot reuse.
     */
    public int passwordHistorySize = 5;

    public int getPasswordHistorySize() {
        return passwordHistorySize < 0 ? 0 : passwordHistorySize > 5 ? 5 : passwordHistorySize;
    }

    /**
     * Specifies the substrings set that a password cannot contain, not even reversed or in a different case.
     */
    private final Set<String> prohibitedSubstrings = new TreeSet<>();

    public Set<String> getProhibitedSubstrings() {
        return prohibitedSubstrings;
    }

    public boolean prohibit() {
        return prohibitedSubstrings.addAll(prohibited_substrings);
    }

    public boolean prohibit(String... substrings) {
        boolean added = false;
        if (substrings != null && substrings.length > 0) {
            for (String substring : substrings) {
                added |= prohibit(substring);
            }
        }
        return added;
    }

    public boolean prohibit(Collection<String> substrings) {
        boolean added = false;
        if (substrings != null && !substrings.isEmpty()) {
            for (String substring : substrings) {
                added |= prohibit(substring);
            }
        }
        return added;
    }

    private boolean prohibit(String substring) {
        return StringUtils.isNotBlank(substring) && prohibitedSubstrings.add(substring);
    }

    /**
     * Specifies whether a password can have spaces or not.
     */
    public boolean prohibitSpaces = true;

    public boolean isProhibitSpaces() {
        return prohibitSpaces;
    }

    /**
     * Specifies whether a password can contain the user code or not.
     */
    public boolean prohibitUserCode = true;

    public boolean isProhibitUserCode() {
        return prohibitUserCode;
    }

    /**
     * Specifies whether a password can contain substrings (parts) of the user name or not.
     */
    public boolean prohibitUserSubstrings = true;

    public boolean isProhibitUserSubstrings() {
        return prohibitUserSubstrings;
    }

    /**
     * Specifies whether the password validator is enabled or not.
     */
    public boolean enabled = true;

    public boolean isEnabled() {
        return enabled;
    }

    private int betweenZeroAndMaximumLength(int i) {
        int maximum = getMaximumLength();
        return i < 0 ? 0 : i > maximum ? maximum : i;
    }

}

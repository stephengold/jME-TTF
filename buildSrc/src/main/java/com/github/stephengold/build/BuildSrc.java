/*
 * Free Public License 1.0.0
 * Permission to use, copy, modify, and/or distribute this software
 * for any purpose with or without fee is hereby granted.
 * 
 * THE SOFTWARE IS PROVIDED "AS IS" AND THE AUTHOR DISCLAIMS ALL
 * WARRANTIES WITH REGARD TO THIS SOFTWARE INCLUDING ALL IMPLIED
 * WARRANTIES OF MERCHANTABILITY AND FITNESS. IN NO EVENT SHALL
 * THE AUTHOR BE LIABLE FOR ANY SPECIAL, DIRECT, INDIRECT, OR
 * CONSEQUENTIAL DAMAGES OR ANY DAMAGES WHATSOEVER RESULTING FROM
 * LOSS OF USE, DATA OR PROFITS, WHETHER IN AN ACTION OF CONTRACT,
 * NEGLIGENCE OR OTHER TORTIOUS ACTION, ARISING OUT OF OR IN
 * CONNECTION WITH THE USE OR PERFORMANCE OF THIS SOFTWARE.
 */
package com.github.stephengold.build;

import java.util.Base64;

/**
 * Utility methods used in Gradle builds.
 *
 * @author Stephen Gold sgold@sonic.net
 */
final public class BuildSrc {
    // *************************************************************************
    // constructors

    /**
     * A private constructor to inhibit instantiation of this class.
     */
    private BuildSrc() {
    }
    // *************************************************************************
    // new methods exposed

    /**
     * Decode a string from Base64-encoded text. Used to recover signing keys
     * that have been stored in properties.
     *
     * @param encodedText the text to decode (may be {@code null})
     * @return a String or {@code null}
     */
    public static String decodeBase64(String encodedText) {
        String result;
        if (encodedText == null) {
            result = null;
        } else {
            byte[] decoded = Base64.getDecoder().decode(encodedText);
            result = new String(decoded);
        }

        return result;
    }
}

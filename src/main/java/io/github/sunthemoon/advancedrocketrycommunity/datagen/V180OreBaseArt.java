package io.github.sunthemoon.advancedrocketrycommunity.datagen;

import java.util.LinkedHashMap;
import java.util.Map;

/** Opaque, untinted ore substrates. RGB palettes and grids are original drawings for this project. */
final class V180OreBaseArt {
    private V180OreBaseArt() {
    }

    static Map<String, int[]> textures() {
        Map<String, int[]> textures = new LinkedHashMap<>();
        textures.put("block/material/stone_ore_base", pixels(
                new int[] {0x54514B, 0x65625A, 0x76736A, 0x87847A, 0x969389, 0xA4A196},
                "ccdddeeeffddcccb",
                "bbcccdddeeedccbb",
                "aaabbbcccddccbaa",
                "ccddaaaaabbbcccc",
                "eeddddcccaaaaddd",
                "ffffeeeddddcccee",
                "eeffffffeeedddde",
                "dddeeeffffeedddd",
                "ccdddeeeffeeddcc",
                "bbcddddddeeedcbb",
                "aabbbccccdddcbaa",
                "ccaaaaabbbbcccbb",
                "dddccccaaaabbbcc",
                "eeeddddccccaaadd",
                "ffeeeedddddcccee",
                "deffeeeeeddddccd"));
        textures.put("block/material/stone_crystal_ore_base", pixels(
                new int[] {0x4C5357, 0x5D656A, 0x6F787E, 0x828C92, 0x949FA5, 0xA6B1B7},
                "dddeeeabbbcccddd",
                "ccdddeabbbbcccdd",
                "bccddeaaabbbcccb",
                "abccdddeaaabbbba",
                "aabccdddeeeaaaab",
                "ccabccdddeeeffcc",
                "dccabccdddefffdd",
                "ddccabccddefffed",
                "eedccabccdeefffe",
                "ffedccabccdeefff",
                "fffedccabcdeeeff",
                "eeffedccabbcddde",
                "deeffedccaabccdd",
                "cdeeffedccabbbcc",
                "ccdeeffedcabbbbc",
                "ddcdeeffedabbbcd"));
        textures.put("block/material/deepslate_ore_base", pixels(
                new int[] {0x22242A, 0x2D3038, 0x393D47, 0x464B57, 0x535966, 0x606775},
                "ccdddeeeeeddccbb",
                "aabbbccccddccbaa",
                "cccaaaaaabbbbccc",
                "ddddccccccaaaadd",
                "eeeeddddddccccee",
                "ffffeeeeeeddddee",
                "ddffffffeeeeeedd",
                "ccddddffffffeecc",
                "bbccccddddddeebb",
                "aaabbbbccccccbaa",
                "dddaaaaaabbbbbdd",
                "eeeddddddcccccee",
                "ffeeeeeeddddddff",
                "ddffffffeeeeeedd",
                "ccddddddffffffcc",
                "bbccccccddddddee"));
        textures.put("block/material/deepslate_crystal_ore_base", pixels(
                new int[] {0x1C2228, 0x272F37, 0x333D47, 0x404C58, 0x4E5B69, 0x5C6B7A},
                "ccdddaabbbcccdde",
                "bccddaabbbbcccdd",
                "abccdaaaabbbcccb",
                "aabccddaaaabbbba",
                "eaabccdddaaaabbe",
                "eeaabccdddeefffe",
                "feeaabccddefffff",
                "ffeeaabccdefffee",
                "fffeaaabcdeffeee",
                "efffeaaabdeffedd",
                "defffeaabccfeddc",
                "ddefffeabcccedcc",
                "cddefffabccccdcb",
                "ccddeffabbcccccb",
                "bccddefaabbcccca",
                "dbccddeaaabbcccd"));
        return textures;
    }

    private static int[] pixels(int[] palette, String... rows) {
        if (rows.length != 16) {
            throw new IllegalArgumentException("An ore tile must have 16 rows");
        }
        int[] argb = new int[256];
        for (int y = 0; y < rows.length; y++) {
            String row = rows[y];
            if (row.length() != 16) {
                throw new IllegalArgumentException("An ore tile row must have 16 pixels");
            }
            for (int x = 0; x < row.length(); x++) {
                int index = row.charAt(x) - 'a';
                if (index < 0 || index >= palette.length) {
                    throw new IllegalArgumentException("Unknown ore tile palette entry");
                }
                argb[y * 16 + x] = 0xFF000000 | palette[index];
            }
        }
        return argb;
    }
}

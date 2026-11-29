package com.example.lib.android_related.strings



fun main() {
    val testCases = listOf(
        arrayOf("flower", "flow", "flight"), // Output: "fl"
//        arrayOf("dog", "racecar", "car"),    // Output: ""
//        arrayOf("", "b"),                   // Output: ""
//        arrayOf("dog"),                     // Output: "dog"
//        arrayOf("aaa", "aa", "aaa")          // Output: "aa"
    )

    for (strs in testCases) {
        println("Input: ${strs.joinToString(prefix = "[", postfix = "]") { "\"$it\"" }} -> LCP: \"${longestCommonPrefix(strs)}\"")
    }
}

/**
 * Finds the longest common prefix string amongst an array of strings.
 * If there is no common prefix, returns an empty string "".
 */
fun longestCommonPrefix(ustrs: Array<String>): String {
    if (ustrs.isEmpty()) return ""

    val first = ustrs[0]
    for (i in first.indices) {
        val char = first[i]
        for (j in 1 until ustrs.size) {
            val charJ = ustrs[j][i]
            // If character matches and index i is within bounds, continue to check the next string
            if (i < ustrs[j].length && charJ == char) continue
            // Otherwise (mismatch or end of string reached), return common prefix found so far
            return first.substring(0, i)
        }
    }
    return first
}
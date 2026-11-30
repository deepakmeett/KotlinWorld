package com.example.lib.android_related.hashMap

fun main() {
    val testCases = listOf(
        Pair("abba", "dog cat cat dog"),  // Output: true
        Pair("abba", "dog cat cat fish"), // Output: false
        Pair("aaaa", "dog cat cat dog"),  // Output: false
        Pair("abba", "dog dog dog dog")   // Output: false
    )

    for ((pattern, s) in testCases) {
        println("pattern: \"$pattern\", s: \"$s\" -> ${wordPattern(pattern, s)}")
    }
}

fun wordPattern(pattern: String, s: String): Boolean {
    val words = s.split(" ")
    if (words.size != pattern.length) return false

    val charToWord = mutableMapOf<Char, String>()

    for (i in pattern.indices) {
        val ch = pattern[i]
        val word = words[i]

        val hasKey = charToWord.containsKey(ch)

        if (!hasKey && charToWord.containsValue(word)) {
            return false
        } else if (hasKey && charToWord[ch] != word) {
            return false
        } else {
            charToWord[ch] = word
        }
    }
    return true
}

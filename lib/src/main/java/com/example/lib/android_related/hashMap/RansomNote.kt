package com.example.lib.android_related.hashMap

fun main() {
//    val ransomNote = "a"
//    val magazine = "b"

//    val ransomNote = "aa"
//    val magazine = "ab"

    val ransomNote = "aa"
    val magazine = "aab"

    println(ransomNote(ransomNote, magazine))
}

fun ransomNote(ransomNote: String, magazine: String): Boolean {
    val freq = IntArray(26)
    val mArr = magazine.toCharArray()
    val rArr = ransomNote.toCharArray()

    for (i in mArr) {
        freq[i - 'a']++
    }

    for (i in rArr) {
        if (freq[i - 'a'] == 0) {
            return false
        }
        freq[i - 'a']--
    }

    return true
}

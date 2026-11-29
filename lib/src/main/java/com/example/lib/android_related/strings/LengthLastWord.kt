package com.example.lib.android_related.strings

//Input: s = "Hello World"
//Output: 5
//Explanation: The last word is "World" with length 5.

fun main() {
    val s = "Hello World"
//    val s = "   fly me   to   the moon  "
//    val s = "luffy is still joyboy"
    println(lengthOfLastWord(s))
}

fun lengthOfLastWord(s: String): Int {
    val arr = s.toCharArray()
    var charCounted = 0
    for (i in arr.size - 1 downTo 0) {
        if (arr[i] == ' ' && charCounted > 0) {
            break
        } else if (arr[i] != ' ') {
            charCounted++
        }
    }
    return charCounted

//    val arr = s.trim().split(" ")
//    return arr[arr.size - 1].length
}
package com.example.lib.android_related.arrays

//Input: nums = [1,2,3,4,5,6,7], k = 3
//Output: [5,6,7,1,2,3,4]
//Explanation:
//rotate 1 steps to the right: [7,1,2,3,4,5,6]
//rotate 2 steps to the right: [6,7,1,2,3,4,5]
//rotate 3 steps to the right: [5,6,7,1,2,3,4]
//
fun main() {

    val nums = intArrayOf(1, 2, 3, 4, 5, 6, 7)
    val k = 3
//    val nums = intArrayOf(-1, -100, 3, 99)
//    val k = 2
//    val nums = intArrayOf(1, 2)
//    val k = 3
//    val nums = intArrayOf(-2147483648, 0, 2147483647)
//    val k = 100000

    rotate(nums, k)
}

fun rotate(nums: IntArray, k: Int) {
    val rotations = k % nums.size
    val s = nums.size - rotations

    reverse(nums.size - 1, 0, nums)
    reverse((nums.size - 1) - s, 0, nums)
    reverse(nums.size - 1, (nums.size) - s, nums)

    println(nums.contentToString())
}

private fun reverse(start: Int, end: Int, nums: IntArray) {
    var i = start
    var j = end
    while (i > j) {
        val temp = nums[i]
        nums[i] = nums[j]
        nums[j] = temp
        i--
        j++
    }
}

//fun rotate(nums: IntArray, k: Int) {
//    val rotations = k % nums.size
//    val s = nums.size - rotations
//    val ml = mutableListOf<Int>()
//    var l = 0
//    for (i in nums.indices) {
//        if (i >= s) {
//            ml.add(nums[i])
//            l++
//        }
//    }
//
//    for (i in nums.indices) {
//        if (i < s) {
//            ml.add(nums[i])
//            l++
//        }
//    }
//
//    for (i in ml.indices) {
//        nums[i] = ml[i]
//    }
//}
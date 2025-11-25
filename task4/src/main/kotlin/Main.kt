package org.example

fun main() {
    val intList: List<Int?> = listOf(11, 245, 3, null, 5)
    val nullsList: List<Int?> = listOf(null, null, null)
    val emptyList: List<Int?> = emptyList()

    println(intList.shakerSorting())
    println(nullsList.shakerSorting())
    println(emptyList.shakerSorting())
}

fun List<Int?>?.shakerSorting() : List<Int?> {
    if (this == null){
        return emptyList()
    }

    val notNulls = this.filterNotNull()
    val nulls = this.filter { it == null }
    val mutableIntList = notNulls.toMutableList()

    var start = 0
    var end = mutableIntList.size - 1
    var swapped: Boolean

    do {
        swapped = false

        for (i in start until end) {
            if (mutableIntList[i] > mutableIntList[i+1]){
                mutableIntList.swap(i, i+1)
                swapped = true
            }
        }
        end--

        for (i in end downTo start+1) {
            if (mutableIntList[i-1] > mutableIntList[i]){
                mutableIntList.swap(i-1, i)
                swapped = true
            }
        }
        start++
    } while (swapped)
    return mutableIntList + nulls
}

fun MutableList<Int>.swap(i: Int, j: Int) {
    val temporaryValue = this[i]
    this[i] = this[j]
    this[j] = temporaryValue
}
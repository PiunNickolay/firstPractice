package ru.nickolay.tasksecond

fun List<Any?>.findnt() : Int? {
    for (item in this){
        if (item is Int) {
            return item
        }
    }
    return null
}